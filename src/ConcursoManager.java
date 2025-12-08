import Nodo.Nodo;
import Pesona.Persona;

public class ConcursoManager {
    private Nodo raiz = null;

    public void agregarParticipante(String nombre, int matricula, int edad, String categoria) {
        Persona p = new Persona(nombre, matricula, edad, categoria);
        raiz = insertar(raiz, p);
    }

    private Nodo insertar(Nodo actual, Persona p) {
        if (actual == null) {
            return new Nodo(p);
        }
        if (p.getMatricula() < actual.getDato().getMatricula()) {
            actual.setIzq(insertar(actual.getIzq(), p));
        } else if (p.getMatricula() > actual.getDato().getMatricula()) {
            actual.setDer(insertar(actual.getDer(), p));
        } else {
            System.out.println("La matrícula ya existe, no se puede agregar.");
        }
        return actual;
    }

    public void mostrarParticipantes() {
        mostrarParticipantesRec(raiz);
    }
    private void mostrarParticipantesRec(Nodo actual) {
        if (actual != null) {
            mostrarParticipantesRec(actual.getIzq());
            Persona p = actual.getDato();
            System.out.println("Matrícula: " + p.getMatricula() + ", Categoría: " + p.getCategoria());
            mostrarParticipantesRec(actual.getDer());
        }
    }

    public void mostrarEstadisticas() {
        int[] sumaEdad = {0};
        int[] total = {0};
        int[] principiantes = {0};
        int[] intermedios = {0};
        int[] avanzados = {0};
        estadisticasRec(raiz, sumaEdad, total, principiantes, intermedios, avanzados);
        if (total[0] > 0) {
            double promedio = (double)sumaEdad[0] / total[0];
            System.out.printf("Promedio de edades: %.2f\n", promedio);
        } else {
            System.out.println("No hay participantes.");
        }
        System.out.println("Cantidad por categoría:");
        System.out.println("Principiante: " + principiantes[0]);
        System.out.println("Intermedio: " + intermedios[0]);
        System.out.println("Avanzado: " + avanzados[0]);
    }
    private void estadisticasRec(Nodo actual, int[] sumaEdad, int[] total, int[] principiantes, int[] intermedios, int[] avanzados) {
        if (actual != null) {
            Persona p = actual.getDato();
            sumaEdad[0] += p.getEdad();
            total[0]++;
            switch (p.getCategoria().toLowerCase()) {
                case "principiante": principiantes[0]++; break;
                case "intermedio": intermedios[0]++; break;
                case "avanzado": avanzados[0]++; break;
            }
            estadisticasRec(actual.getIzq(), sumaEdad, total, principiantes, intermedios, avanzados);
            estadisticasRec(actual.getDer(), sumaEdad, total, principiantes, intermedios, avanzados);
        }
    }
    public boolean matriculaExiste(int matricula) {
        return buscarMatricula(raiz, matricula);
    }

    private boolean buscarMatricula(Nodo actual, int matricula) {
        if (actual == null) return false;
        int actualMat = actual.getDato().getMatricula();
        if (matricula == actualMat) return true;
        if (matricula < actualMat) return buscarMatricula(actual.getIzq(), matricula);
        else return buscarMatricula(actual.getDer(), matricula);
    }
}
