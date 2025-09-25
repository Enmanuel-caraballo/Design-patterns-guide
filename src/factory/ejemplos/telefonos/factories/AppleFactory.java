package factory.ejemplos.telefonos.factories;
import factory.ejemplos.telefonos.products.*;
public class AppleFactory extends PhoneFactory {
    
 @Override // ? Preguntar porque override es opcional en este caso
 public Phone createPhone(String productName){
    Phone phone = null;

    if (productName.equalsIgnoreCase("PROMAX17")) {    
        phone = new Promax17();

    }
    return phone;
 }
}
