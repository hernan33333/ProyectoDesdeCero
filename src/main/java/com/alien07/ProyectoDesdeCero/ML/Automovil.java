/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alien07.ProyectoDesdeCero.ML;

/**
 *
 * @author Alien 7
 */
public class Automovil {
    
    private int IdAutomovil;
    private String Color;
    private String Modelo;
    private Double Precio;
    private int Anio;
    private int Puertas;
    private String Pais;
    private int Status;
    public Agencia Agencia;
    
    public int getIdAutomovil(){
        return IdAutomovil;
    }
    
    public void setIdAutomovil(int IdAutomovil){
        this.IdAutomovil = IdAutomovil;
    }
    
    public String getColor(){
        return Color;
    }
    
    public void setColor(String Color){
        this.Color = Color;
    }
    
    public String getModelo(){
        return Modelo;
    }
    
    public void setModelo(String Modelo){
        this.Modelo = Modelo;
    }
    
    public Double getPrecio(){
        return Precio;
    }
    
    public void setPrecio(Double Precio){
        this.Precio = Precio;
    }
    
    public int getAnio(){
        return Anio;
    }
    
    public void setAnio(int Anio){
        this.Anio = Anio;
    }
    
    public int getPuertas(){
        return Puertas;
    }
    
    public void setPuertas(int Puertas){
        this.Puertas = Puertas;
    }
    
    public String getPais(){
        return Pais;
    }
    
    public void setPais(String Pais){
        this.Pais = Pais;
    }
    
    public int getStatus(){
        return Status;
    }
    
    public void setStatus(int Status){
        this.Status = Status;
    }
    
    public Agencia getAgencia(){
        return Agencia;
    }
    
    public void setAgencia(Agencia Agencia){
        this.Agencia = Agencia;
    }
    
}
