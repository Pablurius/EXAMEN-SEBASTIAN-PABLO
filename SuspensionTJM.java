import Interfaces.SuspensionInterface;
//IMPLEMENTACIONES Suspension
public class SuspensionTJM implements SuspensionInterface{
       @Override
    public String tipo(){
         System.out.println("TJM de 3.5");
        return "TJM de 3.5";
    }
}
