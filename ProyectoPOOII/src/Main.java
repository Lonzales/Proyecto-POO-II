import java.util.*;

public class Main
{
	public static void main(String[] args) {
	    Pila <Mobs> mipila = new Pila<>(20);
	    Scanner sc = new Scanner(System.in);
	    for (int x = 0; x < 20; x++) {
	        String nombre = sc.nextLine();
	        String imagen = sc.nextLine();
	        String caracteristica1 = sc.nextLine();
	        String caracteristica2 = sc.nextLine();
	        String caracteristica3 = sc.nextLine();
	        String caracteristica4 = sc.nextLine();
	        String caracteristica5 = sc.nextLine();
	        String caracteristica6 = sc.nextLine();
	        mipila.push(new Mobs(nombre,imagen,caracteristica1,caracteristica2,caracteristica3,caracteristica4,caracteristica5,caracteristica6));
	    }
	    Archivo ar = new Archivo(mipila);
	}
}