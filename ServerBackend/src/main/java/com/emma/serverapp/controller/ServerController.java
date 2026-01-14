package com.emma.serverapp.controller;

import com.emma.serverapp.entity.Response;
import com.emma.serverapp.entity.Server;
import com.emma.serverapp.enumeration.Status;
import com.emma.serverapp.exceptions.ServerNotFoundException;
import com.emma.serverapp.service.impl.ServerServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static java.time.LocalDateTime.now;
import static org.springframework.http.HttpStatus.*;
import static org.springframework.http.MediaType.IMAGE_PNG_VALUE;


@RestController
@RequestMapping("/server")
public class ServerController {
    /**
     * Explicite pour le Test du controller
     */
    @Autowired
    private  ServerServiceImpl serverService;


//    public ServerController(ServerServiceImpl serverService) {
//        this.serverService = serverService;
//    }

    @GetMapping("/liste")
    public ResponseEntity<Response> listeServer() throws InterruptedException {
        TimeUnit.SECONDS.sleep(3);
        return ResponseEntity.ok(
                Response.builder()
                        .timeStamp(now())
                        .data(Map.of("servers",serverService.getServers(30)))
                        .message("Servers retrieved")
                        .status(OK)
                        .statusCode(OK.value())
                        .build()
        );
    }

    /**
     * Pour le Test du controller
     * @param ipAddress
     * @return
     * @throws IOException
     */
//    @GetMapping("/liste")
//    public List<Server> listeServer() throws InterruptedException {
//        return serverService.getAllServers();
//    }

    @GetMapping("/ping/{ipAddress}")
    public ResponseEntity<Response> pingServer(@PathVariable("ipAddress") String ipAddress) throws IOException {
        Server server= serverService.ping(ipAddress);
        return ResponseEntity.ok(
                Response.builder()
                        .timeStamp(now())
                        .data(Map.of("server",server))
                        .message(server.getStatus() == Status.SERVER_UP ? "Ping success":"Ping failed")
                        .status(OK)
                        .statusCode(OK.value())
                        .build()
        );
    }

    @PostMapping("/save")
    public ResponseEntity<Response> saveServer(@RequestBody @Valid Server server) throws IOException {
        return ResponseEntity.ok(
                Response.builder()
                        .timeStamp(now())
                        .data(Map.of("server",serverService.createServer(server)))
                        .message("Server created")
                        .status(CREATED)
                        .statusCode(CREATED.value())
                        .build()
        );
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Response> getServer(@PathVariable("id") Long id) throws IOException {
        Server server =serverService.getServerById(id);
            return ResponseEntity.ok(
                    Response.builder()
                            .timeStamp(now())
                            .data(Map.of("servers",server))
                            .message("Server found")
                            .status(OK)
                            .statusCode(OK.value())
                            .build()
            );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Response> updateServer(@PathVariable("id") Long id, @RequestBody @Valid Server server) throws IOException {
        Server updateServer= serverService.updateServer(id, server);
        return ResponseEntity.ok(
                Response.builder()
                        .timeStamp(now())
                        .data(Map.of("server",updateServer))
                        .message("Server updated")
                        .status(OK)
                        .statusCode(OK.value())
                        .build()
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteServer(@PathVariable("id") Long id) throws IOException {
        return ResponseEntity.ok(
                Response.builder()
                        .timeStamp(now())
                        .data(Map.of("servers",serverService.deleteServer(id)))
                        .message("Server deleted")
                        .status(OK)
                        .statusCode(OK.value())
                        .build()
        );
    }

    @GetMapping(path = "/image/{fileName}", produces = IMAGE_PNG_VALUE)
    public byte[] getImage(@PathVariable("fileName") String fileName) throws IOException {
        return Files.readAllBytes(Paths.get("ServerBackend/src/main/resources/image/"+fileName));
    }

    @ExceptionHandler({ServerNotFoundException.class})
    public ResponseEntity<String> handleServerNotFoundException(ServerNotFoundException e) {
        return ResponseEntity.status(NOT_FOUND).body(e.getMessage());
    }
}