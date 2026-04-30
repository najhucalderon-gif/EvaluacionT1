/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package empresainnovadores;

/**
 *
 * @author Usuario
 */
public class Trabajador {
    private String nombre;
    private String tipoDocumento;
    private String nroDocumento;
    private String regimen;
    private int pago;
    private String tipoPension;
    private int fondoPension;
    private String bonificacion;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        if(tipoDocumento.equalsIgnoreCase("DNI") || tipoDocumento.equalsIgnoreCase("RT")){
            this.tipoDocumento=tipoDocumento;
            System.out.println("valor correcto");
        }else{
            System.out.println("Error tipo docuemnto inválido");
        }
    }

    public String getNroDocumento() {
        return nroDocumento;
    }

    public void setNroDocumento(String nroDocumento) {
        if(this.tipoDocumento.equalsIgnoreCase("DNI")){
            if(nroDocumento.length()==8){
                this.nroDocumento = nroDocumento;
            }
            else{
                System.out.println("Error cantidad de digitos debe ser 8");
            }
        }else if(this.tipoDocumento.equalsIgnoreCase("RT")){
            if(nroDocumento.length()==11){
                this.nroDocumento = nroDocumento;
            }else{
                System.out.println("Error cantidad de digitos debe ser 11");
            }
        }
    }

    public String getRegimen() {
        return regimen;
    }

    public void setRegimen(String regimen) {
        if(regimen.equalsIgnoreCase("Regimen 728") || regimen.equalsIgnoreCase("Locación de servicios")){
            this.regimen=regimen;
            System.out.println("valor correcto");
        }else{
            System.out.println("Error tipo docuemnto inválido");
        }
    }

    public int getPago() {
        return pago;
    }

    public void setPago(int pago) {
        this.pago = pago;
    }

    public String getTipoPension() {
        return tipoPension;
    }

    public void setTipoPension(String tipoPension) {
        if(tipoPension.equalsIgnoreCase("AFP integrada") || tipoDocumento.equalsIgnoreCase("AFP prima")
                || tipoDocumento.equalsIgnoreCase("AFP habitat")|| tipoDocumento.equalsIgnoreCase("ONP")){
            this.tipoPension=tipoPension;
            System.out.println("valor correcto");
        }else{
            System.out.println("Error tipo docuemnto inválido");
        }
    }

    public int getFondoPension() {
        return fondoPension;
    }

    public void setFondoPension(int fondoPension) {
        this.fondoPension = fondoPension;
    }

    public String getBonificacion() {
        return bonificacion;
    }

    public void setBonificacion(String bonificacion) {
        if(regimen.equalsIgnoreCase("Locación de servicios")){
             if(bonificacion.equalsIgnoreCase("Asignacion familiar")
                || bonificacion.equalsIgnoreCase("Bono nocturno")){
            this.bonificacion=bonificacion;
            System.out.println("valor correcto");
        }else{
            System.out.println("Error tipo docuemnto inválido");
        }
        }else{
             if(bonificacion.equalsIgnoreCase("Pacto colectivo") || bonificacion.equalsIgnoreCase("Asignacion familiar")
                || bonificacion.equalsIgnoreCase("Bono nocturno")){
            this.bonificacion=bonificacion;
            System.out.println("valor correcto");
        }else{
            System.out.println("Error tipo docuemnto inválido");
        }
        }
       
    }
    
    public void Pago(){
        if(tipoPension.equalsIgnoreCase("AFP integrada")){
            this.pago = 100;
        }else if(tipoPension.equalsIgnoreCase("AFP prima")){
            this.pago = 110;
        }else if(tipoPension.equalsIgnoreCase("AFP habitat")){
            this.pago = 120;
        }else if(tipoPension.equalsIgnoreCase("ONP")){
            this.pago = 130;
        }
    }
    
    public void Pension() {
        if(tipoPension.equalsIgnoreCase("AFP integrada")){
            this.fondoPension = (int) (this.pago*0.121);
        }else if(tipoPension.equalsIgnoreCase("AFP prima")){
            this.fondoPension = (int) (this.pago*0.125);
        }else if(tipoPension.equalsIgnoreCase("AFP habitat")){
            this.fondoPension = (int) (this.pago*0.127);
        }else if(tipoPension.equalsIgnoreCase("ONP")){
            this.fondoPension = (int) (this.pago*0.13);
        }
    }
    
    public void Bono(){
        if(bonificacion.equalsIgnoreCase("Pacto colectivo")){
            this.pago = (int) (this.pago+20);
        }else if(bonificacion.equalsIgnoreCase("Asignacion familiar")){
            this.pago = (int) (this.pago+30);
        }else if(bonificacion.equalsIgnoreCase("Bono nocturno")){
            this.pago = (int) (this.pago+40);
        }
    }

    
    public void VerDatos(){
        System.out.println("TRABAJADORES: Nombre: " + this.nombre + " Documento: " + this.tipoDocumento +
                " Regimen: " + this.regimen + " Pencion: " + this.fondoPension);
    }
}
