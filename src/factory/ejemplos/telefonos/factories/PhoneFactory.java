package factory.ejemplos.telefonos.factories;

import factory.ejemplos.telefonos.products.Phone;
// ? Factory Method es un patrón de diseño creacional
// ? que proporciona una interfaz para crear objetos en una superclase, 
// ? mientras permite a las subclases alterar el tipo de objetos que se crearán.

public abstract class PhoneFactory {
    public abstract Phone createPhone(String productName);
     // ! Aquí decimos que toda clase que herede de PhoneFactory debera implementar
     // ! createPhone() y devolver un objeto de tipo Phone.
}