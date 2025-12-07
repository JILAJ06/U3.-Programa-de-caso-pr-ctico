package Nodo;
import Pesona.Persona;

public class Nodo {
    private Persona dato;
    private Nodo izq;
    private Nodo der;

    public Nodo (Persona dato){
        this.dato= dato;
    }
    public Nodo (){    }
    public Nodo getIzq(){
        return izq;
    }
    public Nodo getDer(){
        return der;
    }
    public Persona getDato(){
        return dato;
    }
    public void setDato(Persona dato){
        this.dato= dato;
    }
    public void setIzq(Nodo nodo){
        this.izq=nodo;
    }
    public void setDer(Nodo nodo){
        this.der=nodo;
    }
}
