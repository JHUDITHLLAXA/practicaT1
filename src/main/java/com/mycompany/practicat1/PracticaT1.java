/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.practicat1;


import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author jhudi
 */
public class PracticaT1 {

    public static void main(String[] args) {
        System.out.println("practicando para la t1");
        Scanner sc=new Scanner(System.in);
        String respuesta = "h";
        RegistroControlador rc=new RegistroControlador();
        PersonaT1 pt=new PersonaT1();
        while(respuesta.equals("h"))
        { 
         //sistema de control de errores para nombre
          
         System.out.println("ingrese su nombre completo");
         String nc=sc.nextLine();
         System.out.println("Ingrese sus apellidos");
         String a=sc.nextLine();
         //implementación de gestión de errores InputMismatchException
         int e=0;
         int sw=0;
         while(sw==0){
             
             System.out.println("Ingrese su edad");
         try{
             e=sc.nextInt();
             sw=1;
         }catch(InputMismatchException exception){
             System.out.println("Error, ingrese solamente numeros");
             sw=0;
             sc.next();
         }
        }
         
         
         sc.nextLine();
         System.out.println("Ingrese su tipo de documento DNI/CE ");
         String td=sc.nextLine();
                    
         PersonaT1 per=new PersonaT1();
         per.setNombre_completo(nc);
         per.setApellidos(a);
         per.setEdad(e);
         per.setTipo_documento(td);
         
         String nd=null;
         while(per.getNro_documento()==null){
         System.out.println("Ingrese su numero de documento ");
          nd=sc.nextLine();
          per.setNro_documento(nd);
         }
         
         System.out.println("Ingrese su tipo de sangre: ");
         String ts=sc.nextLine();
         
         String respuesta_alergia="si";
         while(respuesta_alergia.equals("si")){
             System.out.println("Ingrese una alergia");
             String al=sc.nextLine();
             per.setLista_Alergias(al);
             System.out.println("Desea agregar otra alergia? (si) ");
             respuesta_alergia=sc.nextLine();
         }
    
         per.setTipo_sangre(ts);
         per.VerDatosT1();
                    
         rc.AgregarPersonaT1(per);
         System.out.println("Desea agregar otra persona? ");
         respuesta=sc.nextLine();
        }
        System.out.println("Listanto persona");
        rc.Listar_T();
    }
}
