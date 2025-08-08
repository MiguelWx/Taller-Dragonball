package dragonball_ed.Servicios;

import java.util.ArrayList;
import java.util.List;

import dragonball_ed.PersonajesDBZ;

public class CensoRazas {
    private List<String> bag = new ArrayList<>();

    public void registrarRazas(List<PersonajesDBZ> personajes) {
        for (PersonajesDBZ p : personajes) {
            if (p.getRace() != null && !p.getRace().isEmpty()) {
                bag.add(p.getRace());
            }
        }
    }

    public void mostrarCenso() {
        System.out.println("\n=== Censo de Razas ===");
        for (String raza : bag) {
            System.out.println(raza);
        }
        System.out.println("Total de registros (con repeticiones): " + bag.size());
    }
}

