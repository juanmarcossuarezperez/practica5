package practica6;

public class Recursivo {

    public static void mensaje(String cadena, int n){
     if (n<10) {
        System.out.println(n + " " + cadena);
        mensaje(cadena + "_" , n + 1);
     }

    }

    public static void main(String[] args) {
        mensaje( "_",1);

    }
    
}
