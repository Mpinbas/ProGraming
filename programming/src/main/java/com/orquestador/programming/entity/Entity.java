package com.orquestador.programming.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


public class Entity {
 @Id
 @GeneratedValue(strategy = GenerationType.AUTO)

    Long id;
    String nombre;
    Double calculo;
}
