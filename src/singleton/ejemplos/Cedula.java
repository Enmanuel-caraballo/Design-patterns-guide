package singleton.ejemplos;

// ? Singleton es un patrón de diseño creacional que nos permite asegurarnos de que una clase 
// ? tenga una única instancia, a la vez que proporciona un punto de acceso global a dicha instancia.
 public class Cedula {
    
    static Cedula cedula;

    private Cedula(){} 
    // ! importante hacer el constructor private para no permitir "Cedula cedula = new Cedula();".
    
    public static Cedula getCedula(){

        if (cedula == null) {  // ? Verificar si la intancia existe
            cedula = new Cedula();// ? Si no existe la creamos
        }

        return cedula;// ? Si esta ya existe simplemente la retornamos
    }

    public String showName(){ //? Cualquier metodo dentro de esta clase sera accesible luego 
       return "Enmanuel";// ?  de hacer "Cedula cedula = Cedula.getCedula()" osea luego de instanciar
    }

}
// ! Podras ver un ejemplo de uso en SingletonTest.java :)
