import Interfaces.MotorInterface;
import Interfaces.RelDifercsInterface;
import Interfaces.SuspensionInterface;
//============ CARRO DIESEL =================
public class CarroDiesel extends Carro {
 
   private final MotorInterface motor;
   private RelDifercsInterface relaciones;
   private SuspensionInterface suspension;
// INYECCCION DEPENDENCIAS
   public CarroDiesel(MotorInterface motor, RelDifercsInterface relaciones, SuspensionInterface suspension){
    this.motor = motor;
    this.relaciones = relaciones;
    this.suspension = suspension;
    System.out.println("Carro de Diesel");
   }
  
   //SOBREESCRITURA Y POLIMORFISMO
     public String  tipoCarroOffRoad(){
       return "=== Carro de tipo diesel ===" +
           "\n" + motor.tipo() +
           "\n" + relaciones.tipo() +
           "\n" + suspension.tipo() +
           "\n" + "Carro Diesel configurado";
   }
   

}
