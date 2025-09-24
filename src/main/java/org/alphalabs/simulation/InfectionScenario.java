package org.alphalabs.simulation;

import org.alphalabs.pathogens.Pathogen;
import org.alphalabs.system.Host;

import java.util.ArrayList;
import java.util.List;

/**
 * InfectionScenario Class - Controlled Pathogen Exposure Simulator
 *
 * Creates structured infection scenarios to test immune system responses under
 * controlled conditions. Models real-world epidemiological situations by exposing
 * hosts to specific pathogens in defined sequences. This class enables systematic
 * testing of immune responses, co-infections, and complex pathogen interactions
 * that occur in natural disease scenarios.
 *
 * Key to: Controlled testing, epidemiological modeling, scenario-based simulation
 */

public class InfectionScenario {
    private String scenarioName;
    private Host host;
    private List<Pathogen> pathogens;

    public InfectionScenario(String scenarioName, Host host) {
        this.scenarioName = scenarioName;
        this.host = host;
        this.pathogens = new ArrayList<>();
    }

    public void addPathogen(Pathogen pathogen) {
        pathogens.add(pathogen);
    }

    public void runScenario() {
        System.out.println("🧪 INFECTION SCENARIO: " + scenarioName);
        System.out.println("═══════════════════════════════════════════");

        for (Pathogen pathogen : pathogens) {
            System.out.println("\n--- Pathogen Exposure ---");
            host.exposeToPathogen(pathogen);

            // Wait for immune response to complete
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                break;
            }

            if (pathogen.isNeutralized()) {
                host.recoverFromInfection(pathogen);
            }
        }

        System.out.println("\n📋 SCENARIO COMPLETE");
        host.getImmuneSystem().printSystemStatus();
    }
}
