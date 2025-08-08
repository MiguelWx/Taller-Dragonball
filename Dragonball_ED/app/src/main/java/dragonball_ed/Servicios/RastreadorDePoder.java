package dragonball_ed.Servicios;

import java.util.List;
import java.util.Stack;


import dragonball_ed.PersonajesDBZ;

public class RastreadorDePoder {
    private Stack<PersonajesDBZ> pila = new Stack<>();

    public void escanearPoderosos(List<PersonajesDBZ> personajes) {
        for (PersonajesDBZ p : personajes) {
            try {
                String kiStr = p.getKi().replaceAll("[^0-9]", "");
                if (!kiStr.isEmpty() && Long.parseLong(kiStr) > 1_000_000) {
                    pila.push(p);
                }
            } catch (NumberFormatException ignored) {}
        }
    }

    public void mostrarResultados() {
        System.out.println("\n=== Rastreador de poder ===");
        while (!pila.isEmpty()) {
            PersonajesDBZ p = pila.pop();
            System.out.println(p.getName() + " - Ki: " + p.getKi());
        }
    }
}

