package dragonball_ed.Servicios;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.logging.LogManager;
import org.apache.logging.log4j.Logger;
import dragonball_ed.App;
import dragonball_ed.PersonajesDBZ;

public class TorneoDelPoder {
    
    

    private Queue<PersonajesDBZ> fila = new LinkedList<>();

    public void registrarParticipantes(List<PersonajesDBZ> personajes) {
        // Solo registramos si hay al menos 2 participantes
        fila.addAll(personajes);
    }

    public void mostrarEnfrentamientos() {
        System.out.println("\n=== Tabla de enfrentamientos ===");

        int total = fila.size();

        // Convertimos la cola a lista para acceder por índice
        List<PersonajesDBZ> lista = new LinkedList<>(fila);

        for (int i = 0; i < total / 2; i++) {
            PersonajesDBZ p1 = lista.get(i);
            PersonajesDBZ p2 = lista.get(i + total / 2);
            System.out.println("Enfrentamiento " + (i + 1) + ": " + p1.getName() + " vs " + p2.getName());
        }
    }
}

