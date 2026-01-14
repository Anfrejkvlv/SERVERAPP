package com.emma.serverapp.repository;

import com.emma.serverapp.entity.Server;
import com.emma.serverapp.enumeration.Status;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ServerRepositoryTest {

    @Autowired
    ServerRepository repository;
    @Test
    public void testSaveServer() {

        // arrange
        Server server = new Server(null,"Server to save","127.0.0.2","PC","4G",Status.SERVER_UP,"test.png");
        // act
        Server savedServer = repository.save(server);

        // assert
        assertNotNull(savedServer);
        assertEquals("Server to save", savedServer.getName());
    }

    @Test
    void testFindServerById() {
        // arrange
        Server server = new Server(null,"Server to find","127.0.0.2","PC","4G",Status.SERVER_UP,"test.png");
        repository.save(server);
        // act
        Optional<Server> foundServer = repository.findById(server.getId());

        // assert
        assertFalse(foundServer.isEmpty());
        assertEquals(server.getId() , foundServer.get().getId());
    }


    @Test
    void testFindAllServers() {

        // arrange
        Server server1 = new Server(null,"Server1 to save","127.0.0.2","PC","4G",Status.SERVER_UP,"test.png");
        repository.save(server1);

        Server server2 = new Server(null,"Server2 to save","127.0.0.3","Printer","2G",Status.SERVER_DOWN,"test.png");
        repository.save(server2);

        // act
        List<Server> servers = repository.findAll();

        // assert
        assertEquals(6, servers.size());
    }

    @Test
    void testUpdateServerStatus() {
        // arrange
        Server server = new Server(null,"Server to existing","127.0.0.2","PC","4G",Status.SERVER_UP,"test.png");
        repository.save(server);

        // act
        server.setStatus(Status.SERVER_UP);
        repository.save(server);
        Optional<Server> foundServer = repository.findById(server.getId());

        // assert
        assertFalse(foundServer.isEmpty());
        assertEquals(server.getId() , foundServer.get().getId());
    }

    @Test
    void testDeleteServer() {
        // arrange
        Server server = new Server(null,"Server to delete","127.0.0.3","PC","4G",Status.SERVER_UP,"test.png");
        repository.save(server);

        // act
        repository.delete(server);
        Optional<Server> deleteServer = repository.findById(server.getId());

        //
        assertFalse(deleteServer.isPresent());
    }

}

