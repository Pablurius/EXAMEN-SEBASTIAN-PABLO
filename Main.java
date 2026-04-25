import Interfaces.MotorInterface;
import Interfaces.RelDifercsInterface;
import Interfaces.SuspensionInterface;
// EXAMEN HECHO POR: SEBASTIAN SEGURA ROJAS Y PABLO GONZALEZ RODRIGUEZ
public class Main {
      public static void main(String[] args) {
       //COMPONENTES
        MotorInterface[] motores = {new Motor500(), new Motor6000()};
        RelDifercsInterface[] relaciones = {new Relacions47(), new Relacions49()};
        SuspensionInterface[] suspensiones = {new SuspensionTJM(), new SuspensionARB()};

        int combinacion = 1;
//POLIMORFISMO 
// COMBINACIONES
        for (MotorInterface motor : motores) {
            for (RelDifercsInterface relacion : relaciones) {
                for (SuspensionInterface suspension : suspensiones) {

                    System.out.println("========================================");
                    System.out.println("Combinacion #" + combinacion);
                    System.out.println("========================================");

                    CarroDiesel diesel = new CarroDiesel(motor, relacion, suspension);
                    System.out.println(diesel.tipoCarroOffRoad());

                    System.out.println("----------------------------------------");

                    CarroGasolina gasolina = new CarroGasolina(motor, relacion, suspension);
                    System.out.println(gasolina.tipoCarroOffRoad());

                    combinacion++;
                }
            }
        }
    }
}
