/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresainnovadores;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class Controlador {
     ArrayList<Trabajador> tbjd = new ArrayList();
    public void agregar(Trabajador nuevo_usuario){
        tbjd.add(nuevo_usuario);
    }
    public void listar(){
        for(int i=0; i<tbjd.size();i++){
            tbjd.get(i).VerDatos();
        }
    }
}
