package org.alphalabs.simulation;

import org.alphalabs.pathogens.Pathogen;
import org.alphalabs.pathogens.PathogenFactory;
import org.alphalabs.system.Host;

import java.util.Arrays;

/**
 * VaccinationSimulator Class - Immunization and Prevention Modeling
 *
 * Simulates vaccination programs and tests vaccine efficacy by exposing the immune
 * system to neutralized pathogens for memory formation. Models how vaccines work
 * by providing safe pathogen exposure that triggers immunity without disease.
 * Demonstrates preventive medicine concepts and the biological basis of herd immunity.
 *
 * Key to: Vaccination modeling, preventive immunity, vaccine efficacy testing
 */

public class VaccinationSimulator {
    public static void simulateVaccinationProgram(Host host) {
        System.out.println("💉 VACCINATION PROGRAM SIMULATION");
        System.out.println("═══════════════════════════════════════");

        // Administer common vaccines
        host.vaccinate("Influenza A", Arrays.asList("H1N1", "H3N2"));

        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            // Handle interruption
        }

        host.vaccinate("SARS-CoV-2", Arrays.asList("Spike protein", "Nucleocapsid"));

        System.out.println("\n🛡️ Vaccination program complete!");
        System.out.println("   Host now has immunological protection against multiple pathogens");
    }

    public static void testVaccineEfficacy(Host host, String pathogenName) {
        System.out.println("\n🧪 VACCINE EFFICACY TEST");
        System.out.println("Testing protection against: " + pathogenName);

        // Create the actual pathogen
        Pathogen actualPathogen = PathogenFactory.createVirus(pathogenName);

        // Expose to pathogen
        host.exposeToPathogen(actualPathogen);

        // The immune system should respond faster due to vaccination
        if (actualPathogen.isNeutralized()) {
            System.out.println("✅ Vaccine efficacy confirmed - rapid pathogen neutralization!");
        } else {
            System.out.println("⚠️ Vaccine may need boosters - pathogen not fully neutralized");
        }
    }
}
