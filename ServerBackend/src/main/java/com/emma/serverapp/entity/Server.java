package com.emma.serverapp.entity;

import com.emma.serverapp.enumeration.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Server {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true)
    @NotEmpty(message = "IP Address can not be empty or null")
    private String ipAddress;
    private String typ;
    private String memory;
    private Status status;
    private String imageUrl;

}
