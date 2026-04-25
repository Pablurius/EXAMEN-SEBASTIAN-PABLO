import Interfaces.MotorInterface;
import Interfaces.RelDifercsInterface;
import Interfaces.SuspensionInterface;
//============ CARRO GASOLINA =================
public class CarroGasolina extends Carro {

       private final MotorInterface motor;
   private RelDifercsInterface relaciones;
   private SuspensionInterface suspension;
// INYECCCION DEPENDENCIAS
   public CarroGasolina(MotorInterface motor, RelDifercsInterface relaciones, SuspensionInterface suspension){
    this.motor = motor;
    this.relaciones = relaciones;
    this.suspension = suspension;
    System.out.println("Carro de Gasolina");
   }
  //SOBREESCRITURA Y POLIMORFISMO
     public String  tipoCarroOffRoad(){
       return "=== Carro de tipo diesel ===" +
           "\n" + motor.tipo() +
           "\n" + relaciones.tipo() +
           "\n" + suspension.tipo() +
           "\n" + "Carro Gasolina configurado";
   }

}
