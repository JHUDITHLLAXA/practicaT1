/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicat1;

import java.util.ArrayList;

/**
 *
 * @author jhudi
 */
public class RegistroControlador {
    ArrayList<PersonaT1> rda = new ArrayList();
    public void AgregarPersonaT1 (PersonaT1 Regist_T){
        rda.add(Regist_T);
    }
    public void Listar_T(){
        for(int i=0 ; i<rda.size(); i++){
            rda.get(i).VerDatosT1();
        }
    }
    
    
}
