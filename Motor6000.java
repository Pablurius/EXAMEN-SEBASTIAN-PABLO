import Interfaces.MotorInterface;
//IMPLEMENTACIONES MOTOR
public class Motor6000 implements MotorInterface {
    @Override
    public String tipo(){
         System.out.println("Motor 6000cc");
        return "Motor 6000cc";
    }
}
