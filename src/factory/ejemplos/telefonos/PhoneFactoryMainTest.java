package factory.ejemplos.telefonos;

import factory.ejemplos.telefonos.factories.AppleFactory;
import factory.ejemplos.telefonos.factories.PhoneFactory;
import factory.ejemplos.telefonos.factories.SamsungFactory;
import factory.ejemplos.telefonos.products.Phone;

public class PhoneFactoryMainTest {

    public static void main(String[] args) {
        PhoneFactory factory;
        Phone phoneCreated;

        factory = new AppleFactory();

        System.out.println("Creacion 17 Promax");
        phoneCreated = factory.createPhone("Promax17");

        if (phoneCreated != null) {
            System.out.println(phoneCreated.getInformation());
        }else{
            System.out.println("No se pudo crear el telefono");
        }


        factory = new SamsungFactory();

        System.out.println("Creacion A21s");
        phoneCreated = factory.createPhone("A21s");

        if (phoneCreated != null) {
            System.out.println(phoneCreated.getInformation());
        }else{
            System.out.println("No se pudo crear el telefono");
        }
        
    }
}