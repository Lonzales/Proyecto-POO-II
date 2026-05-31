import java.io.*;

public class Archivo {
    Pila<Mobs> mipila;
    
    public Archivo(Pila mipila) {
        this.mipila = mipila;
        
        guardarEnArchivo();
    }
    
    public void guardarEnArchivo() {
        try {
            ObjectOutputStream a = new ObjectOutputStream(new FileOutputStream("abad.dat"));
            a.writeObject(mipila);
        } catch(Exception e){
           System.out.println("No"); 
        }
    }
}