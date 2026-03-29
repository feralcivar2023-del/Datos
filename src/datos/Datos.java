/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package datos;
import java.util.HashMap;

/**
 *
 * @author Usuario
 */
public class Datos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        HashMap<String,String> datos=new HashMap<>();
        datos.put("Mariana" ,"0945267812");
        datos.put("Cesar","0985741265");
        datos.put("Gloria", "0965483254");
        datos.put("Jipson", "0941236578");
        datos.put("Cristhian", "096547245");
        System.out.println("Nombre: Mariana");
        System.out.println("Teléfono: " + datos.get("Mariana"));
        System.out.println("Nombre: Cristhian");
        System.out.println("Teléfono: " + datos.get("Cristhian"));
    }
    
}
