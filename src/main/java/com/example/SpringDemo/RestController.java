/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.SpringDemo;


import com.example.domain.Individuo;
import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author cr430
 */
@Controller
@Slf4j
public class RestController {

    @GetMapping("/")
    public String comenzar(Model model) {
        
        String saludo = "Hola desde una variable";
        model.addAttribute("saludo", saludo);

        Individuo I = new Individuo();
        I.setNombre("carlos");
        I.setApellido("rodriguez");
        I.setEdad("20");
        I.setCorreo("cr234@icloud.com");
        I.setTelefono("4152162291");
        model.addAttribute("Individuo", I);
        
       
        int[] miArreglo = {64, 34, 25, 12, 22, 11, 90};
        
        
        String originalComoTexto = Arrays.toString(miArreglo);
        model.addAttribute("arregloOriginal", originalComoTexto);
        
        
        bubbleSort(miArreglo);
        
        
        String ordenadoComoTexto = Arrays.toString(miArreglo);
        model.addAttribute("arregloOrdenado", ordenadoComoTexto);

        log.info("comienzo el servidor");
        return "indice";
    }

   
    public void bubbleSort(int[] arreglo) {
        int n = arreglo.length;
        boolean intercambiado;

        for (int i = 0; i < n - 1; i++) {
            intercambiado = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temporal = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temporal;
                    intercambiado = true;
                }
            }
            if (!intercambiado) {
                break;
            }
        }
    }
}