/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alien07.ProyectoDesdeCero.DAO;


import com.alien07.ProyectoDesdeCero.ML.Agencia;
import com.alien07.ProyectoDesdeCero.ML.Automovil;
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
public class automovilDAOImplmentation implements IAutomovil {

    @Autowired
    JdbcTemplate jdbcTemplate;
    
    @Override
    public Result add(Automovil automovil) {
        
        Result resultAdd = new Result();
        
        try {
            
            jdbcTemplate.execute("{CALL AutomovilAddSP(?,?,?,?,?,?,?)}", (CallableStatementCallback<Boolean>) callableStatement -> {
            
                callableStatement.setString(1, automovil.getColor());
                callableStatement.setString(2, automovil.getModelo());
                callableStatement.setDouble(3, automovil.getPrecio());
                callableStatement.setInt(4, automovil.getAnio());
                callableStatement.setInt(5, automovil.getPuertas());
                callableStatement.setString(6, automovil.getPais());
                callableStatement.setInt(7, automovil.Agencia.getIdAgencia());
                
                int add = callableStatement.executeUpdate();
                
                if (add == 1) {
                    
                    resultAdd.correct = true;
                    
                } else {
                
                    resultAdd.correct = false;
                    resultAdd.errorMessage = "No se obtuvieron datos de la base de datos.";
                
                }
                
                return true;
            
            });
            
        } catch (Exception ex) {
        
            resultAdd.correct = true;
            resultAdd.errorMessage = ex.getLocalizedMessage();
            resultAdd.ex = ex;
            
        }
        
        return resultAdd;
        
    }

    @Override
    public Result getById(int IdAutomovil) {
       
        Result resultGet = new Result();
        
        try {
            
            jdbcTemplate.execute("{CALL AutomovilAgenciaGetById(?,?)}", (CallableStatementCallback<Boolean>) callableStatement -> {
            
                callableStatement.registerOutParameter(1, java.sql.Types.REF_CURSOR);
                
                return true;
            
            });
            
        } catch (Exception ex) {
        
            resultGet.correct = false;
            resultGet.errorMessage = ex.getLocalizedMessage();
            resultGet.ex = ex;
            
        }
        
        return resultGet;
        
    }

    @Override
    public Result getAll() {
        
        Result resultAll = new Result();
        
        try {
            
            jdbcTemplate.execute("{CALL AutomovilAgenciaGetAll(?)}", (CallableStatementCallback<Boolean>) callableStatement -> {
            
                callableStatement.registerOutParameter(1, java.sql.Types.REF_CURSOR);
                
                callableStatement.execute();
                
                ResultSet resultset = (ResultSet) callableStatement.getObject(1);
                
                if (resultset.next()) {
                    
                    resultAll.objects = new ArrayList<>();
                    
                    do {
                        
                        Automovil automovil = new Automovil();
                        automovil.Agencia = new Agencia();
                        automovil.setIdAutomovil(resultset.getInt("IdAutomovil"));
                        automovil.setColor(resultset.getString("Color"));
                        automovil.setModelo(resultset.getString("Modelo"));
                        automovil.setPrecio(resultset.getDouble("Precio"));
                        automovil.setAnio(resultset.getInt("Anio"));
                        automovil.setPuertas(resultset.getInt("Puertas"));
                        automovil.setPais(resultset.getString("Pais"));
                        automovil.setStatus(resultset.getInt("Status"));
                        automovil.Agencia.setIdAgencia(resultset.getInt("IdAgencia"));
                        automovil.Agencia.setNombre(resultset.getString("Nombre"));
                        automovil.Agencia.setTelefono(resultset.getString("Telefono"));
                        automovil.Agencia.setCorreo(resultset.getString("Correo"));
                        automovil.Agencia.setWeb(resultset.getString("Web"));
                        automovil.Agencia.setLocalidad(resultset.getString("Localidad"));
                        
                        resultAll.objects.add(automovil);
                        
                    } while (resultset.next());
                    
                    resultAll.correct = true;
                    
                } else {
                
                    resultAll.correct = true;
                    resultAll.errorMessage = "No se obtuvo respuesta de la base de datos";
                
                }
                
                return true;
                
            });
            
        } catch (Exception ex) {
            
            resultAll.correct = true;
            resultAll.errorMessage = ex.getLocalizedMessage();
            resultAll.ex = ex;
            
        }
        
        return resultAll;
        
    }

    @Override
    public Result update(Automovil automovil) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Result delete(int IdAutomovil) {
        
        Result resultDelete = new Result();
        
        try {
            
            jdbcTemplate.execute("{CALL AutomovilDeleteSP(?)}", (CallableStatementCallback<Boolean>) callableStatement -> {
            
                callableStatement.setInt(1, IdAutomovil);
                
                int delete = callableStatement.executeUpdate();
                
                if (delete == 1) {
                    
                    resultDelete.correct = true;
                    
                } else {
                
                    resultDelete.correct = false;
                    resultDelete.errorMessage = "Hubo un problema el eliminar el automóvil";
                
                }
                
                return true;
            
            });
            
        } catch (Exception ex) {
            
            resultDelete.correct = true;
            resultDelete.errorMessage = ex.getLocalizedMessage();
            resultDelete.ex = ex;
            
        }
        
        return resultDelete;
        
    }
    
}
