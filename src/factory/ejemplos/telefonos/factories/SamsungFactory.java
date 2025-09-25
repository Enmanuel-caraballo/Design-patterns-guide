package factory.ejemplos.telefonos.factories;
import factory.ejemplos.telefonos.products.*;

public class SamsungFactory extends PhoneFactory{

    // ? Aquí extendemos de PhoneFactory SUPERCLASE
    @Override
    // ! Obligatorio implementar cualquier metodo
        // ! que tengamos dentro de nuestra superclase
    public Phone createPhone(String productName){  
        
        Phone phone = null;// ? Declaramos objeto de tipo Phone ya que nuestra interfaz
        // ? debe retornar un obseto de tipo Phone

        if(productName.equalsIgnoreCase("A21s")){
            phone = new A21S();
        }

        return phone;//? Retornamos objeto de tipo Phone
    }   
}