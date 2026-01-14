package com.emma.serverapp.controller;

import com.emma.serverapp.entity.Server;
import com.emma.serverapp.enumeration.Status;
import com.emma.serverapp.exceptions.ServerNotFoundException;
import com.emma.serverapp.repository.ServerRepository;
import com.emma.serverapp.service.impl.ServerServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static org.hamcrest.collection.IsCollectionWithSize.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ServerController.class)
public class ServerControllerTest {

    @MockBean
    private ServerRepository serverRepository;

    @MockBean
    private ServerServiceImpl serverService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper ;

    @Test
    void testGetAllServers() throws Exception {
        // arrange
//        List<Server> servers = Arrays.asList(
//                new Server(null,"Server1","127.0.0.2","PC","4G", Status.SERVER_UP,"test.png"),
//                new Server(null,"Server2","127.0.0.3","Printer","2G", Status.SERVER_DOWN,"test.png")
//        );
        Collection<Server> serverCollection = Arrays.asList(
                new Server(1L,"Server1","127.0.0.2","PC","4G", Status.SERVER_UP,"test.png"),
                new Server(2L,"Server2","127.0.0.3","Printer","2G", Status.SERVER_DOWN,"test.png")
        );

        when(serverService.getServers(30)).thenReturn(serverCollection);
        // act & assert
        mockMvc.perform(get("/server/liste").contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$",hasSize(2)))
                .andExpect(jsonPath("$.data.servers[0].name").value("Server1"))
                .andExpect(jsonPath("$.data.servers[1].name").value("Server2"));

    }

    @Test
    void testCreateServer() throws Exception {
        // arrange
        Server server=new Server();
        server.setId(null);
        server.setName("Server1");
        server.setStatus(Status.SERVER_UP);
        server.setIpAddress("127.0.0.2");
        server.setTyp("PC");
        server.setMemory("4G");
        when(serverService.createServer(any(Server.class))).thenReturn(server);

        // act & assert
        mockMvc.perform(post("/server/save")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(server))
        )
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.server.name").value("Server1"));
    }

    @Test
    void testCreateServer_InvalidInput() throws Exception {
        // arrange
        Server server=new Server(null,"Server1","","PC","4G", Status.SERVER_UP,"test.png");

        // act & assert
        mockMvc.perform(post("/server/save")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(server))
        )
                .andDo(print())
                .andExpect(status().isBadRequest());
    }

    @Test
    void testGetServerById() throws Exception {
        // arrange
        Server server=new Server(1L,"Server1","127.0.0.1","PC","4G", Status.SERVER_UP,"test.png");
        when(serverService.getServerById(1L)).thenReturn(server);

        // act & assert
        mockMvc.perform(get("/server/get/1", 1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.servers.id").value(1L))
                .andExpect(jsonPath("$.data.servers.name").value("Server1"));
    }

    @Test
    void testGetServerById_NotFound() throws Exception {
        // arrange
        when(serverService.getServerById(1L)).thenThrow(new ServerNotFoundException("Server not found"));

        // act & assert
        mockMvc.perform(get("/server/get/1"))
                .andDo(print())
                .andExpect(status().isNotFound());
    }

    @Test
    void testUpdateServer() throws Exception {
        // arrange
        Server updateServer=new Server(1L,"Server Updated","127.0.0.2","PC","4G", Status.SERVER_UP,"test.png");
        when(serverService.updateServer(eq(1L),any(Server.class))).thenReturn(updateServer);

        String updateServerJson=objectMapper.writeValueAsString(updateServer);

        // act & assert
        mockMvc.perform(put("/server/update/1",1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateServerJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.server.id").value(1L))
                .andExpect(jsonPath("$.data.server.name").value("Server Updated"));
        verify(serverService).updateServer(eq(1L),any(Server.class));
    }

    @Test
    void testDeleteServer() throws Exception {
        // arrange
        when(serverService.deleteServer(1L)).thenReturn(Boolean.TRUE);

        // act & assert
        mockMvc.perform(delete("/server/delete/1"))
                .andDo(print())
                .andExpect(status().isOk());

        verify(serverService).deleteServer(eq(1L));
    }
}
