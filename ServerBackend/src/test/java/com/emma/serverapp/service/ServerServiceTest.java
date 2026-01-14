package com.emma.serverapp.service;

import com.emma.serverapp.entity.Server;
import com.emma.serverapp.enumeration.Status;
import com.emma.serverapp.exceptions.ServerNotFoundException;
import com.emma.serverapp.repository.ServerRepository;
import com.emma.serverapp.service.impl.ServerServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ServerServiceTest {
    @Mock
    private ServerRepository serverRepository;

    @InjectMocks
    private ServerServiceImpl serverService;

    @Test
    void testCreateServer() {
        // arrange
        Server server = new Server(null,"Server to created","127.0.0.2","PC","4G", Status.SERVER_UP,"test.png");
        when(serverRepository.save(any(Server.class))).thenReturn(server);

        // act
        Server createdServer = serverService.createServer(server);

        // assert
        assertNotNull(createdServer);
        assertEquals("Server to created", createdServer.getName());
        verify(serverRepository,times(1)).save(server);
    }

    @Test
    void testGetAllServers() {
        // arrange
        List<Server> servers = Arrays.asList(
                new Server(null,"Server1","127.0.0.2","PC","4G", Status.SERVER_UP,"test.png"),
                new Server(null,"Server2","127.0.0.3","Printer","2G", Status.SERVER_DOWN,"test.png")
        );
        when(serverRepository.findAll()).thenReturn(servers);

        // act
        List<Server> retrievedServers=serverService.getAllServers();

        // assert
        assertNotNull(retrievedServers);
        assertEquals(2, retrievedServers.size());
        verify(serverRepository, times(1)).findAll();
    }

    @Test
    void testGetServerById() {
        // arrange
        Server server = new Server(null,"Server to found","127.0.0.2","PC","4G", Status.SERVER_UP,"test.png");
        when(serverRepository.findById(5L)).thenReturn(Optional.of(server));

        // act
        Server retrievedServer = serverService.getServerById(5L);

        // assert
        assertNotNull(retrievedServer);
        assertEquals("Server to found", retrievedServer.getName());
        assertEquals(Status.SERVER_UP, retrievedServer.getStatus());
        verify(serverRepository, times(1)).findById(5L);
    }

    @Test
    void testGetServerById_NotFound() {
        // arrange
        when(serverRepository.findById(6L)).thenReturn(Optional.empty());
        // act & assert
        assertThrows(ServerNotFoundException.class,()->serverService.getServerById(6L));
        verify(serverRepository,times(1)).findById(6L);
    }

    @Test
    void testUpdateServerStatus() {
        // arrange
        Server server = new Server(null,"Server to existing","127.0.0.2","PC","4G", Status.SERVER_UP,"test.png");

        when(serverRepository.findById(5L)).thenReturn(Optional.of(server));
        when(serverRepository.save(any(Server.class))).thenReturn(server);

        // act
        Server updateServer= serverService.updateServerStatus(5L,Status.SERVER_DOWN);

        // assert
        assertNotNull(updateServer);
        assertEquals(Status.SERVER_DOWN,updateServer.getStatus());
        verify(serverRepository, times(1)).findById(5L);
        verify(serverRepository, times(1)).save(server);
    }

    @Test
    void testUpdateServer(){
        // arrange
        Server existingServer = new Server(null,"Old Server created","127.0.0.2","PC","4G", Status.SERVER_UP,"test.png");
        Server updateServerData = new Server(null,"New Server created","127.0.0.3","PRINTER","4G", Status.SERVER_DOWN,"test.png");

        when(serverRepository.findById(1L)).thenReturn(Optional.of(existingServer));
        when(serverRepository.save(any(Server.class)))
                .thenAnswer(invocation
                        -> invocation.getArgument(0));

        // act
        Server updateServer = serverService.updateServer(1L,updateServerData);

        // assert
        assertNotNull(updateServer);
        assertEquals("New Server created", updateServer.getName());
        assertEquals(Status.SERVER_DOWN,updateServer.getStatus());
        verify(serverRepository).save(existingServer);
    }

    @Test
    void testDeleteServer() {
        // arrange
        Server server = new Server(null,"Server to created","127.0.0.2","PC","4G", Status.SERVER_UP,"test.png");
        when(serverRepository.findById(5L)).thenReturn(Optional.empty());

        // act & assert
        assertThrows(ServerNotFoundException.class,()->serverService.deleteServer(5L));
        verify(serverRepository).findById(5L);
    }
}
