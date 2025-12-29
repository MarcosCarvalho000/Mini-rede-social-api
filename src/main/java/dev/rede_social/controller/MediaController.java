package dev.rede_social.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import dev.rede_social.models.media.Media;
import dev.rede_social.repository.MediaRepository;

@RestController
@RequestMapping("/media")
public class MediaController {

    @Autowired
    private MediaRepository mediaRepository;

    @PostMapping(path = "/upload" ,consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String upload(@RequestParam("file") MultipartFile file) {
        try {
            String nomeSeguro = UUID.randomUUID() + ".jpg";
            Path destino = Path.of("midia", nomeSeguro);
            Files.createDirectories(destino.getParent());
            file.transferTo(destino);
            Media media = new Media(nomeSeguro);
            mediaRepository.save(media);
    
            return "success";
            
        } catch (Exception e) {
            return "erro";
        }
    }

    @DeleteMapping("/{id}")
    public String deleteMedia(@PathVariable @NonNull Long id) {

        try {
            Media media = mediaRepository.findById(id).get();
            Path path = Path.of("midia").resolve(media.getUuid());
            if (Files.exists(path)) {
                Files.delete(path);
                mediaRepository.delete(media);
                return "success";
            } else return "essa media não existe.";
        } catch (Exception e) {
            return "erro";
        }
    }

    @GetMapping("/{filename}/media")
    public ResponseEntity<Resource> getImage(
            @PathVariable String filename) throws IOException {

        Path path = Path.of("midia").resolve(filename);
        Resource resource = new UrlResource(Objects.requireNonNull(path.toUri()));

        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(Objects.requireNonNull(MediaType.IMAGE_JPEG))
                .body(resource);
    }
}
