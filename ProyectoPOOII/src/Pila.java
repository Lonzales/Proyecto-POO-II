import java.io.Serializable;

public class Pila <E> implements Serializable {
    Mobs[] pila;
    int tope;
    
    public Pila(int size) {
        pila = (Mobs[]) new Mobs[size];
        tope = -1;
    }
    
    public Mobs push(Mobs elemento) {
        if(!full()) {
            tope++;
            pila[tope] = elemento;
        }
        return null;
    }
    
    public Mobs pop() {
        if (empty())
        return null;
        Mobs elemento = pila[tope];
        tope--;
        return elemento;
    }
    
    public Mobs tope() {
        return empty() ? null : pila[tope];
    }
    
    boolean full() {
        return tope == (pila.length - 1);
    }
    
    boolean empty() {
        return tope == -1;
    }
    
    int getTope() {
        return tope;
    }
    
}