package Pesona;

public class Persona {
    private String nombre;
    private int matricula;
    private int edad;
    private String categoria; // "Principiante", "Intermedio", "Avanzado"

    public Persona(String n, int m){
        this.nombre=n;
        this.matricula=m;
    }
    public Persona(String n, int m, int edad, String categoria){
        this.nombre = n;
        this.matricula = m;
        this.edad = edad;
        this.categoria = categoria;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public int getMatricula(){
        return matricula;
    }
    public void setMatricula(int matricula){
        this.matricula = matricula;
    }
    public int getEdad(){
        return edad;
    }
    public void setEdad(int edad){
        this.edad = edad;
    }
    public String getCategoria(){
        return categoria;
    }
    public void setCategoria(String categoria){
        this.categoria = categoria;
    }
}
