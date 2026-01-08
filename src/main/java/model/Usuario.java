package model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    @Id
    @GeneratedValue
    private Long id;
    private String nombre;
    private int numTarjeta;
    private int pin;
    private double saldo;

    @ManyToOne
    private List<Usuario> usuarios = new ArrayList<>();
}
