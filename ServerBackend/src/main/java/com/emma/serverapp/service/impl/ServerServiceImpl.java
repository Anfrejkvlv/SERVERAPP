package com.emma.serverapp.service.impl;

import com.emma.serverapp.entity.Server;
import com.emma.serverapp.enumeration.Status;
import com.emma.serverapp.exceptions.ServerNotFoundException;
import com.emma.serverapp.repository.ServerRepository;
import com.emma.serverapp.service.ServerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.net.InetAddress;
import java.util.Collection;
import java.util.List;
import java.util.Random;

import static com.emma.serverapp.enumeration.Status.SERVER_DOWN;
import static com.emma.serverapp.enumeration.Status.SERVER_UP;
import static java.lang.Boolean.TRUE;
import static org.springframework.data.domain.PageRequest.of;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class ServerServiceImpl implements ServerService {
    private final ServerRepository serverRepo;

    @Override
    public Server createServer(Server server) {
        log.info("Server created successfully, server name: {}", server.getName());
        server.setImageUrl(setServerImageUrl());
        return serverRepo.save(server);
    }

    @Override
    public Server updateServer(Server server) {
        log.info("Server updated successfully, server name: {}", server.getName());
        return serverRepo.save(server);
    }

    /**
     * @param id
     * @param server
     * @return
     */
    @Override
    public Server updateServer(Long id, Server server) {
        Server existingServer = getServerById(id);
        existingServer.setName(server.getName());
        existingServer.setStatus(server.getStatus());
        existingServer.setTyp(server.getTyp());
        return serverRepo.save(existingServer);
    }

    @Override
    public Boolean deleteServer(Long id) {
        log.info("Server deleted successfully, server id: {}", id);
        Server server = getServerById(id);
        serverRepo.delete(server);
        return TRUE;
    }

    @Override
    public Collection<Server> getServers(int limit) {
        log.info("Fetching all servers");
        return serverRepo
                .findAll(of(0 , limit))
                .toList();
    }

    @Override
    public Server getServer(Long id) {
        log.info("Fetching server by id: {}", id);
        return serverRepo
                .findById(id)
                .orElse(null);
    }

    @Override
    public Server ping(String ip) throws IOException {
        log.info("Pinging Server IP: {}", ip);
        Server server = serverRepo.findByIpAddress(ip);
        InetAddress address = InetAddress.getByName(ip);
        server.setStatus(
                address
                        .isReachable(10000)? SERVER_UP: SERVER_DOWN);
        serverRepo.save(server);
        return server;
    }

    /**
     * @param id
     * @param status
     * @return
     */
    @Override
    public Server updateServerStatus(Long id, Status status) {
        Server serverToUpdate = getServerById(id);
        serverToUpdate.setStatus(status);
        return serverRepo.save(serverToUpdate);
    }

    /**
     * @return
     */
    @Override
    public List<Server> getAllServers() {
        return serverRepo.findAll();
    }

    public Server getServerById(Long id) {
        log.info("Fetching server by id: {}", id);
        return serverRepo
                .findById(id)
                .orElseThrow(()-> new ServerNotFoundException("Server not found, id: " + id));
    }

    private String setServerImageUrl() {
        String[] imageNames={"server1.png","server2.png","server3.png","server4.png",};
        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/server/image/"+imageNames[new Random().nextInt(4)])
                .toUriString();
    }
}
