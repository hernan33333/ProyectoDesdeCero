/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.alien07.ProyectoDesdeCero.DAO;

import com.alien07.ProyectoDesdeCero.ML.Agencia;
import com.alien07.ProyectoDesdeCero.ML.Result;

/**
 *
 * @author Alien 7
 */
public interface IAgencia {
    
    Result add(Agencia agencia);
    Result getById(int IdAgencia);
    Result getAll();
    Result update(Agencia agencia);
    Result delete(int IdAgencia);
    
}
