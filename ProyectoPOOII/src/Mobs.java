import java.io.Serializable;

public class Mobs implements Serializable {
    private String nombre;
    private String imagen;
    private String caracteristica1;
    private String caracteristica2;
    private String caracteristica3;
    private String caracteristica4;
    private String caracteristica5;
    private String caracteristica6;
    
    public Mobs(String nombre, String imagen, String caracteristica1, String caracteristica2, String caracteristica3, String caracteristica4, String caracteristica5, String caracteristica6) {
        this.nombre = nombre;
        this.imagen = imagen;
        this.caracteristica1 = caracteristica1;
        this.caracteristica2 = caracteristica2;
        this.caracteristica3 = caracteristica3;
        this.caracteristica4 = caracteristica4;
        this.caracteristica5 = caracteristica5;
        this.caracteristica6 = caracteristica6;
    }
    
    private String getNombre() {
        return nombre;
    }
    
    private String getImagen() {
        return imagen;
    }
    
    private String getCaracteristica1() {
        return caracteristica1;
    }
    
    private String getCaracteristica2() {
        return caracteristica2;
    }
    
    private String getCaracteristica3() {
        return caracteristica3;
    }
    
    private String getCaracteristica4() {
        return caracteristica4;
    }
    
    private String getCaracteristica5() {
        return caracteristica5;
    }
    
    private String getCaracteristica6() {
        return caracteristica6;
    }
}