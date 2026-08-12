package com.pargo.test_project.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
// Crea un constructor con todos los argumentos
@AllArgsConstructor

// Crea un constructor sin argumentos
@NoArgsConstructor
public class Message {
    private int id;
    private String content;

}