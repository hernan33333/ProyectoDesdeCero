/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alien07.ProyectoDesdeCero.Controller;

import com.alien07.ProyectoDesdeCero.DAO.agenciaDAOImplmentation;
import com.alien07.ProyectoDesdeCero.DAO.automovilDAOImplmentation;
import com.alien07.ProyectoDesdeCero.ML.Automovil;
import com.alien07.ProyectoDesdeCero.ML.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author Alien 7
 */
@Controller
@RequestMapping("automovil")
public class automovilController {
    
    @Autowired
    automovilDAOImplmentation automovilDAOImplementation;
    
    @Autowired
    agenciaDAOImplmentation agenciaDAOImplementation;
    
    @GetMapping
    public String Index(Model model){
        
        Result resultAll = automovilDAOImplementation.getAll();
        
        model.addAttribute("automoviles", resultAll.objects);
        
        return "Automovil";
        
    }
    
    @GetMapping("agregar")
    public String Agregar(Model model){
        
        model.addAttribute("agencias", agenciaDAOImplementation.getAll().objects);
        model.addAttribute("automovil", new Automovil());
        
        return "FormularioAgregar";
    
    }
    
    @PostMapping("agregar")
    public String Agregar(@ModelAttribute("automovil") Automovil automovil, Model model, RedirectAttributes redirectAttributes){
    
        Result resultAdd = automovilDAOImplementation.add(automovil);
        
        if (resultAdd.correct) {
            
            redirectAttributes.addFlashAttribute("successMessage", "¡Se agregó al automóvil con éxito!");
            
        } else {
        
            redirectAttributes.addFlashAttribute("errorMessage", "Hubo un problema al agregar el automóvil: " + resultAdd.errorMessage);
        
        }
        
        return "redirect:/automovil";
    
    }
    
    @PostMapping("eliminar/{IdAutomovil}")
    @ResponseBody
    public Result EliminarAutomovil(@PathVariable("IdAutomovil") int IdAutomovil){
    
        Result resultDelete = automovilDAOImplementation.delete(IdAutomovil);
        
        return resultDelete;
    }
    
    @GetMapping("getbyid/{IdAutomovil}")
    public String AutomovilDetail(@PathVariable("IdAutomovil") int IdAutomovil, Model model){
        
        Automovil automovil = (Automovil) automovilDAOImplementation.getById(IdAutomovil).object;
        
        model.addAttribute("automovil", automovil);
        
        return "AutomovilDetail";
    
    }
    
}
