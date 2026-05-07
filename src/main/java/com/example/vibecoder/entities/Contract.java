package com.example.vibecoder.entities;

import com.example.vibecoder.entities.actions.Client;
import com.example.vibecoder.entities.actions.Freelancer;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Client client;

    @ManyToOne
    private Freelancer freelancer;

    @ManyToOne
    private Mission mission;

    private String status;
}
