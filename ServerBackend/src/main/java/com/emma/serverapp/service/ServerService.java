package com.emma.serverapp.service;

import com.emma.serverapp.entity.Server;
import com.emma.serverapp.enumeration.Status;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

public interface ServerService {
    Server createServer(Server server);
    Server updateServer(Server server);
    Server updateServer(Long id,Server server);
    Boolean deleteServer(Long id);
    Collection<Server> getServers(int limit);
    Server getServer(Long id);
    Server ping(String ip) throws IOException;

    Server updateServerStatus(Long id, Status status);

    List<Server> getAllServers();
}
