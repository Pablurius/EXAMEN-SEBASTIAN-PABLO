import Interfaces.MotorInterface;
//IMPLEMENTACIONES MOTOR
public class Motor500 implements MotorInterface {
    @Override
    public String tipo(){
         System.out.println("Motor 5000cc");
        return "Motor 5000cc";
    }
}
