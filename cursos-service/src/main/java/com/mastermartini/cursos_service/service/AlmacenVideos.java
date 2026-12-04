package com.mastermartini.cursos_service.service;

import com.mastermartini.cursos_service.exception.ApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.UUID;

/**
 * Guarda los videos subidos en una carpeta del servidor. En la base de datos
 * solo queda el nombre del archivo, no el video completo.
 */
@Service
public class AlmacenVideos {

    // El tipo de archivo se decide por el Content-Type, nunca por el nombre que manda el cliente
    private static final Map<String, String> EXTENSION_POR_TIPO = Map.of(
            "video/mp4", "mp4",
            "video/webm", "webm",
            "video/x-matroska", "mkv",
            "video/quicktime", "mov",
            "video/3gpp", "3gp");

    private final Path raiz;

    public AlmacenVideos(@Value("${videos.directorio:./videos}") String directorio) throws IOException {
        this.raiz = Path.of(directorio).toAbsolutePath().normalize();
        Files.createDirectories(raiz);
    }

    /** Guarda el archivo y devuelve el nombre con el que quedó. */
    public String guardar(MultipartFile archivo) {
        if (archivo == null || archivo.isEmpty())
            throw new ApiException(HttpStatus.BAD_REQUEST, "Falta el archivo de video");

        String tipo = archivo.getContentType() == null ? "" : archivo.getContentType().toLowerCase();
        String extension = EXTENSION_POR_TIPO.get(tipo);
        if (extension == null)
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Formato de video no permitido (usa MP4, WebM, MKV, MOV o 3GP)");

        String nombre = UUID.randomUUID() + "." + extension;
        try (InputStream in = archivo.getInputStream()) {
            Files.copy(in, raiz.resolve(nombre));
        } catch (IOException e) {
            throw new ApiException(HttpStatus.INTERNAL_SERVER_ERROR, "No se pudo guardar el video");
        }
        return nombre;
    }

    public Resource cargar(String nombre) {
        Path ruta = raiz.resolve(nombre).normalize();
        if (!ruta.startsWith(raiz) || !Files.isReadable(ruta))
            throw new ApiException(HttpStatus.NOT_FOUND, "El archivo de video no está disponible");
        return new FileSystemResource(ruta);
    }

    public void borrar(String nombre) {
        if (nombre == null) return;
        try {
            Path ruta = raiz.resolve(nombre).normalize();
            if (ruta.startsWith(raiz)) Files.deleteIfExists(ruta);
        } catch (IOException ignorado) {
            // si no se puede borrar, queda un archivo huérfano; no debe romper la operación
        }
    }
}
