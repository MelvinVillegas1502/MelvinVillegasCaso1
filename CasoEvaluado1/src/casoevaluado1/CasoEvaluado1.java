/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casoevaluado1;
import javax.swing.JOptionPane;
/**
 *
 * @author melvi
 */
public class CasoEvaluado1 {
 
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      String nombre = JOptionPane.showInputDialog("Digite su nombre");
      String apellidos = JOptionPane.showInputDialog("Digite sus apellidos(ambos)");
      double salario = Double.parseDouble(JOptionPane.showInputDialog("Cual es su salario"));
      
      double SEM = salario * 0.0925;
      double IVM = salario * 0.0508;
      double Impuesto = 0;
      if (salario > 237300 ){
             Impuesto = (salario - 2373000) * 0.2;
  }   else if (salario > 135200) {
             Impuesto = (salario - 135200) * 0.15;
  }   else if (salario > 922000){
             Impuesto = (salario-922000) * 0.10;
            
  }   else if (salario < 922000){
             Impuesto = 0;
  }
      double AsoEmpleados = salario * 0.025;
      
      double SalarioFinal = salario - (SEM + IVM + Impuesto + AsoEmpleados);
      
      JOptionPane.showMessageDialog (null, "La empresa debera abonar a la CCSS el monto de "+ (IVM + SEM)+" por concepto de SEM y IVM \n La empresa deberá abonar al gobierno un monto de "+ Impuesto + " por concepto de impuesto al salario \n Para la asociacion de la empresa se le asigna un valor"+ AsoEmpleados + "\n El salario del empleado es de :"+ SalarioFinal);
      
    
       
       
               
    }
    
}
