/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empresainnovadores;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 *
 * @author Usuario
 */
public class EmpresaInnovadores {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        String rpta="s";
        Controlador con = new Controlador();
        while(rpta.equals("s"))
        {
            Trabajador trab = new Trabajador();
            try{
                System.out.println("Ingrese el nombre del trabajador");
            String n=sc.nextLine();
            trab.setNombre(n);
            System.out.println("Ingrese el tipo de documento: DNI o RT");
            String d=sc.nextLine();
            trab.setTipoDocumento(d);
            System.out.println("Ingrese el numero de documento");
            String nd=sc.nextLine();
            trab.setNroDocumento(nd);
            System.out.println("Ingrese el regimen: Regimen 728 o Locacion de servicios");
            String r=sc.nextLine();
            trab.setRegimen(r);
            System.out.println("Ingrese el tipo de pension: AFP integrada, AFP prima, AFP habitat");
            String p=sc.nextLine();
            trab.setTipoPension(p);
            System.out.println("Ingrese el tipo de bonificacion: Pacto colectivo, Asignacion familiar o Bono nocturno");
            String b=sc.nextLine();
            trab.setBonificacion(b);
            }catch(NullPointerException x){
                System.out.println("Error vuelva a ingresar los datos");
                return;
            }
            trab.Pago();
            trab.Pension();
            trab.Bono();
            trab.VerDatos();
            
            con.agregar(trab);
            
            System.out.println("Desea agregar otro estudiante: s/n");
            rpta=sc.nextLine();
            
        }   
        System.out.println("Listando los estudiantes");
        con.listar();
    }
    
}
