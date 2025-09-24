package org.alphalabs.pathogens;


import org.alphalabs.components.Antibody;
import org.alphalabs.enums.PathogenType;
import org.alphalabs.enums.ThreatLevel;
import org.alphalabs.interfaces.Recognizable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Pathogen Class - Abstract Base for All Biological Threats
 *
 * The foundation class for all disease-causing organisms in the simulation. Models core
 * pathogen characteristics like antigens (surface proteins that immune system recognizes),
 * virulence (how harmful), and replication ability. Each pathogen generates unique
 * antigen signatures that serve as "molecular fingerprints" for immune recognition.
 *
 * Key to: Threat modeling, antigen presentation, immune system target definition
 */

public abstract class Pathogen implements Recognizable {
    private static int nextId = 1;

    protected int id;
    protected String name;
    protected PathogenType type;
    protected List<String> antigens;
    protected ThreatLevel threatLevel;
    protected double virulence;
    protected boolean neutralized;

    public Pathogen(String name, PathogenType type, ThreatLevel threatLevel) {
        this.id = nextId++;
        this.name = name;
        this.type = type;
        this.threatLevel = threatLevel;
        this.antigens = new ArrayList<>();
        this.virulence = ThreadLocalRandom.current().nextDouble(0.1, 1.0);
        this.neutralized = false;
        generateAntigens();
    }

    private void generateAntigens() {
        int antigenCount = ThreadLocalRandom.current().nextInt(3, 8);
        for (int i = 0; i < antigenCount; i++) {
            antigens.add(name + "_antigen_" + (i + 1));
        }
    }

    @Override
    public String getSignature() {
        return String.join("|", antigens);
    }

    @Override
    public double getBindingAffinity(Recognizable other) {
        if (other instanceof Antibody) {
            return ((Antibody) other).calculateAffinity(this);
        }
        return 0.0;
    }

    public abstract void replicate();
    public abstract void causeDamage();

    public void neutralize() {
        this.neutralized = true;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public PathogenType getType() { return type; }
    public List<String> getAntigens() { return new ArrayList<>(antigens); }
    public ThreatLevel getThreatLevel() { return threatLevel; }
    public double getVirulence() { return virulence; }
    public boolean isNeutralized() { return neutralized; }
}