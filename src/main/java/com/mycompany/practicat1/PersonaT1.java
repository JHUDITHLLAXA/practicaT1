/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicat1;


import java.time.Period;
import java.util.ArrayList;

/**
 *
 * @author jhudi
 */
public class PersonaT1 {
    private String nombre_completo; 
    private String apellidos;
    private String tipo_documento;
    private String nro_documento=null;
   
    private String tipo_sangre;
    
    private ArrayList<String> Lista_Alergias=new ArrayList<>();
    private int edad;

    public ArrayList<String> getLista_Alergias() {
        return Lista_Alergias;
    }

    public void setLista_Alergias(String alergia) {
        this.Lista_Alergias.add(alergia);
    }

    
    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    

    public String getNombre_completo() {
        return nombre_completo;
    }

    public void setNombre_completo(String nombre_completo) {
        this.nombre_completo = nombre_completo;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTipo_documento() {
        return tipo_documento;
    }

    public void setTipo_documento(String tipo_documento) {
        this.tipo_documento = tipo_documento.trim().toUpperCase();
        System.out.println("Tipo de documento guardado: "+this.tipo_documento);
    }

    public String getNro_documento() {
        
        return nro_documento;
    }

    public void setNro_documento(String nro_documento) {
        this.nro_documento=null;
        System.out.println("El tipo de documento que ingresaste es: "+tipo_documento+" , con la longitud de : " +nro_documento.length()+" digitos ");
        if(tipo_documento.equals("DNI")&&nro_documento.length()!=8){
        System.out.println("El DNI debe tener solo 8 digitos");
        return;
        }
        if(tipo_documento.equals("CE")&& nro_documento.length()!=9 ){
            System.out.println("El carnet de extranjería debe tener solo 9 digitos");
            return;
        }
        this.nro_documento = nro_documento;
    }

    public String getTipo_sangre() {
        return tipo_sangre;
    }

    public void setTipo_sangre(String tipo_sangre) {
        this.tipo_sangre = tipo_sangre;
    }

   
    
    
    void VerDatosT1(){
        System.out.println("-----Su registro ha sido completado--------");
        System.out.println("se ha registrado con el nombre de: "+this.nombre_completo);
        System.out.println("sus apellidos son: "+this.apellidos);
        System.out.println("con la edad de: "+this.edad);
        System.out.println("Con el tipo de documento de: "+this.tipo_documento);
        System.out.println("con el numero de documento de: "+this.nro_documento);
        System.out.println("Con el tipo de sangre : "+this.tipo_sangre);
        System.out.println("Con las alergias: "+this.Lista_Alergias);
       
            
    }
    
    
}
