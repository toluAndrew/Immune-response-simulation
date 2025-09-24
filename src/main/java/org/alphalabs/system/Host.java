package org.alphalabs.system;

import org.alphalabs.pathogens.Pathogen;
import org.alphalabs.pathogens.PathogenFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Host Class - Protected Organism Entity
 *
 * Represents the organism being protected by the immune system, serving as the
 * integration point between external pathogen exposure and internal immune responses.
 * Models the host's health state, infection status, and vaccination history.
 * This class bridges the gap between environmental threats and biological defense,
 * demonstrating how the immune system serves the broader organism's survival needs.
 *
 * Key to: Organism-level health modeling, infection tracking, vaccination simulation
 */

public class Host {
    private String species;
    private ImmuneSystem immuneSystem;
    private List<Pathogen> currentInfections;
    private boolean healthy;

    public Host(String species) {
        this.species = species;
        this.immuneSystem = new ImmuneSystem();
        this.currentInfections = new ArrayList<>();
        this.healthy = true;
    }

    public void exposeToPathogen(Pathogen pathogen) {
        if (!pathogen.isNeutralized()) {
            currentInfections.add(pathogen);
            healthy = false;
            immuneSystem.encounterPathogen(pathogen);
        }
    }

    public void recoverFromInfection(Pathogen pathogen) {
        currentInfections.remove(pathogen);
        if (currentInfections.isEmpty()) {
            healthy = true;
            System.out.println("🎉 " + species + " has recovered and is healthy!");
        }
    }

    public void vaccinate(String pathogenName, List<String> antigens) {
        System.out.println("💉 Vaccination administered for " + pathogenName);

        // Create a weakened/dead pathogen for immune training
        Pathogen vaccine = PathogenFactory.createVirus(pathogenName + " (vaccine)");
        vaccine.neutralize(); // Vaccine is safe

        // Expose immune system for memory formation
        immuneSystem.encounterPathogen(vaccine);

        System.out.println("   ✅ Vaccination complete - immunity acquired!");
    }

    // Getters
    public String getSpecies() { return species; }
    public ImmuneSystem getImmuneSystem() { return immuneSystem; }
    public boolean isHealthy() { return healthy; }
    public List<Pathogen> getCurrentInfections() { return new ArrayList<>(currentInfections); }
}