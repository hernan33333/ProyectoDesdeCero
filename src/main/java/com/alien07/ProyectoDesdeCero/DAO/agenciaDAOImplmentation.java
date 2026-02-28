/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alien07.ProyectoDesdeCero.DAO;

import com.alien07.ProyectoDesdeCero.ML.Agencia;
import com.alien07.ProyectoDesdeCero.ML.Result;
import java.sql.ResultSet;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


/**
 *
 * @author Alien 7
 */
@Repository
public class agenciaDAOImplmentation implements IAgencia {
    
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public Result add(Agencia agencia) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Result getById(int IdAgencia) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Result getAll() {
        
        Result resultAgencias = new Result();
        
        try {
            
            jdbcTemplate.execute("{CALL AgenciaGetAllSP(?)}", (CallableStatementCallback<Boolean>) callableStatement -> {
            
                callableStatement.registerOutParameter(1, java.sql.Types.REF_CURSOR);
                
                callableStatement.execute();
                
                ResultSet resultset = (ResultSet) callableStatement.getObject(1);
                
                if (resultset.next()) {
                    
                    resultAgencias.objects = new ArrayList<>();
                    
                    do {
                        
                        Agencia agencia = new Agencia();
                        agencia.setIdAgencia(resultset.getInt("IdAgencia"));
                        agencia.setNombre(resultset.getString("Nombre"));
                        agencia.setTelefono(resultset.getString("Telefono"));
                        agencia.setCorreo(resultset.getString("Correo"));
                        agencia.setWeb(resultset.getString("Web"));
                        agencia.setLocalidad(resultset.getString("Localidad"));
                        
                        resultAgencias.objects.add(agencia);
                        
                    } while (resultset.next());
                    
                    resultAgencias.correct = true;
                    
                } else {
                
                    resultAgencias.correct = false;
                    resultAgencias.errorMessage = "No hhubo respuesta de la base de datos.";
                
                }
                
                return true;
            
            });
            
        } catch (Exception ex) {
        
            resultAgencias.correct = true;
            resultAgencias.errorMessage = ex.getLocalizedMessage();
            resultAgencias.ex = ex;
            
        }
        
        return resultAgencias;
        
    }

    @Override
    public Result update(Agencia agencia) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Result delete(int IdAgencia) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
