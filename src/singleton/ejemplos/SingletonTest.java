package singleton.ejemplos;
public class SingletonTest {
    
    public static void main(String[] args) {
        
       Cedula cedula = Cedula.getCedula();

      String name = cedula.showName();

      System.out.println(name);
    }
}
