import Interfaces.SuspensionInterface;
//IMPLEMENTACIONES Suspension
public class SuspensionARB implements SuspensionInterface{
       @Override
    public String tipo(){
         System.out.println("ARB de 3.5");
        return "ARB de 3.5";
    }
}
