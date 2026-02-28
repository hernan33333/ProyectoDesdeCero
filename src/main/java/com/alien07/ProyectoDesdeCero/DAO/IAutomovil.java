/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.alien07.ProyectoDesdeCero.DAO;

import com.alien07.ProyectoDesdeCero.ML.Automovil;
import com.alien07.ProyectoDesdeCero.ML.Result;

/**
 *
 * @author Alien 7
 */
public interface IAutomovil {
    
    Result add(Automovil automovil);
    Result getById(int IdAutomovil);
    Result getAll();
    Result update(Automovil automovil);
    Result delete(int IdAutomovil);
    
}
