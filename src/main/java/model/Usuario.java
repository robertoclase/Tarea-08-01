package model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

public class Usuario {

    @Id
    @GeneratedValue
    private Long id;
    private String nombre;
    private int numTarjeta;
    private int pin;
    private double saldo;

    @ManyToOne(optional = false)
    private Usuario usuario;

    @ManyToOne(optional = false)
    private Bicicleta bicicleta;

    @ManyToOne
    private Estacion estacion;
}
