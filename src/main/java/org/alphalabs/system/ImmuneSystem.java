package org.alphalabs.system;

import org.alphalabs.components.Antibody;
import org.alphalabs.enums.PathogenType;
import org.alphalabs.immunecells.*;
import org.alphalabs.memory.ImmunologicalMemory;
import org.alphalabs.pathogens.Pathogen;
import org.alphalabs.strategies.CellularResponse;
import org.alphalabs.strategies.HumoralResponse;
import org.alphalabs.strategies.ResponseStrategy;

import java.util.ArrayList;
import java.util.List;
import org.alphalabs.interfaces.*;

/**
 * ImmuneSystem Class - Master Coordinator and System Architecture
 *
 * The main orchestrator that brings together all immune system components into a
 * cohesive defense network. Models the complex interactions between different cell
 * types, manages the overall immune response lifecycle, and demonstrates how
 * distributed biological systems achieve coordinated behavior without central control.
 * This is where the "magic" of immune system integration happens.
 *
 * Key to: System integration, response orchestration, biological complexity modeling
 */

public class ImmuneSystem implements Observable {
    private List<ImmuneCell> immuneCells;
    private List<Antibody> circulatingAntibodies;
    private ImmunologicalMemory memory;
    private List<Observer> observers;
    private ResponseStrategy humoralStrategy;
    private ResponseStrategy cellularStrategy;
    private boolean systemActivated;

    public ImmuneSystem() {
        this.immuneCells = new ArrayList<>();
        this.circulatingAntibodies = new ArrayList<>();
        this.memory = new ImmunologicalMemory();
        this.observers = new ArrayList<>();
        this.humoralStrategy = new HumoralResponse();
        this.cellularStrategy = new CellularResponse();
        this.systemActivated = false;

        initializeImmuneCells();
    }

    private void initializeImmuneCells() {
        // Create initial immune cell population
        for (int i = 0; i < 20; i++) {
            immuneCells.add(new BCell());
        }
        for (int i = 0; i < 15; i++) {
            immuneCells.add(new HelperTCell());
        }
        for (int i = 0; i < 10; i++) {
            immuneCells.add(new CytotoxicTCell());
        }
        for (int i = 0; i < 8; i++) {
            immuneCells.add(new Macrophage());
        }

        System.out.println("🛡️ Immune system initialized:");
        System.out.println("   📊 Total immune cells: " + immuneCells.size());
        System.out.println("   🏭 B-cells: " + immuneCells.stream().mapToLong(c -> c instanceof BCell ? 1 : 0).sum());
        System.out.println("   🎖️ T-cells: " + immuneCells.stream().mapToLong(c -> c instanceof TCell ? 1 : 0).sum());
        System.out.println("   🍽️ Macrophages: " + immuneCells.stream().mapToLong(c -> c instanceof Macrophage ? 1 : 0).sum());
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void notifyObservers(Object data) {
        for (Observer observer : observers) {
            observer.update(data);
        }
    }

    public void encounterPathogen(Pathogen pathogen) {
        System.out.println("\n🚨 PATHOGEN DETECTED: " + pathogen.getName());
        System.out.println("   Type: " + pathogen.getType().getDescription() + " " + pathogen.getType().getEmoji());
        System.out.println("   Threat Level: " + pathogen.getThreatLevel().getDescription());
        System.out.println("   Antigens: " + pathogen.getAntigens().size() + " surface proteins detected");

        systemActivated = true;

        // Check for existing memory
        boolean hasMemory = memory.hasMemory(pathogen);
        if (hasMemory) {
            executeSecondaryResponse(pathogen);
        } else {
            executePrimaryResponse(pathogen);
        }

        // Notify all immune cells
        notifyObservers(pathogen);

        // Execute appropriate response strategy
        if (pathogen.getType() == PathogenType.VIRUS) {
            cellularStrategy.executeResponse(pathogen, immuneCells);
        }
        humoralStrategy.executeResponse(pathogen, immuneCells);

        // Simulate the immune battle
        simulateImmuneResponse(pathogen);

        // Store memory if successful
        if (pathogen.isNeutralized()) {
            storeImmunologicalMemory(pathogen);
        }
    }

    private void executePrimaryResponse(Pathogen pathogen) {
        System.out.println("⚡ PRIMARY IMMUNE RESPONSE INITIATED");
        System.out.println("   🔍 Pattern recognition in progress...");
        System.out.println("   🏭 Antibody production beginning...");
        System.out.println("   ⏰ Response time: 5-7 days");
    }

    private void executeSecondaryResponse(Pathogen pathogen) {
        System.out.println("⚡ SECONDARY IMMUNE RESPONSE ACTIVATED");
        System.out.println("   💾 Pathogen recognized from memory!");
        System.out.println("   ⚡ Rapid antibody production initiated");
        System.out.println("   ⏰ Response time: 1-2 days (10x faster!)");

        // Recall memory cells for faster response
        List<BCell> memoryBCells = memory.recallBCellMemory(pathogen);
        for (BCell memoryCell : memoryBCells) {
            memoryCell.activate();
            List<Antibody> rapidAntibodies = memoryCell.produceAntibodies(5);
            circulatingAntibodies.addAll(rapidAntibodies);
        }
    }

    private void simulateImmuneResponse(Pathogen pathogen) {
        System.out.println("\n🎯 IMMUNE BATTLE COMMENCED");

        int responseDay = 1;
        int maxDays = 10;

        while (!pathogen.isNeutralized() && responseDay <= maxDays) {
            System.out.println("   📅 Day " + responseDay + ":");

            // Pathogen attempts to replicate and cause damage
            pathogen.replicate();
            pathogen.causeDamage();

            // Immune cells perform their functions
            for (ImmuneCell cell : immuneCells) {
                if (cell.isActive()) {
                    cell.performFunction();
                }
                cell.age();
            }

            // Antibodies attempt to neutralize pathogen
            for (Antibody antibody : circulatingAntibodies) {
                if (!antibody.isBound() && antibody.attemptBinding(pathogen)) {
                    break; // Pathogen neutralized
                }
            }

            // Generate new antibodies from active B-cells
            for (ImmuneCell cell : immuneCells) {
                if (cell instanceof BCell && cell.isActive()) {
                    BCell bCell = (BCell) cell;
                    List<Antibody> newAntibodies = bCell.produceAntibodies(2);
                    circulatingAntibodies.addAll(newAntibodies);
                }
            }

            responseDay++;

            // Simulate time passage
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                break;
            }
        }

        if (pathogen.isNeutralized()) {
            System.out.println("   ✅ PATHOGEN NEUTRALIZED - Day " + (responseDay - 1));
            System.out.println("   🏆 Immune system victory!");
        } else {
            System.out.println("   ⚠️ PATHOGEN PERSISTENT - Medical intervention may be required");
        }
    }

    private void storeImmunologicalMemory(Pathogen pathogen) {
        List<BCell> bCells = immuneCells.stream()
                .filter(c -> c instanceof BCell)
                .map(c -> (BCell) c)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);

        List<TCell> tCells = immuneCells.stream()
                .filter(c -> c instanceof TCell)
                .map(c -> (TCell) c)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);

        memory.storeMemory(pathogen, bCells, tCells);
    }

    public void printSystemStatus() {
        System.out.println("\n📊 IMMUNE SYSTEM STATUS");
        System.out.println("   System Activated: " + (systemActivated ? "Yes" : "Standby"));

        long activeCells = immuneCells.stream().filter(ImmuneCell::isActive).count();
        long totalCells = immuneCells.size();
        System.out.println("   Active Cells: " + activeCells + "/" + totalCells);

        System.out.println("   Circulating Antibodies: " + circulatingAntibodies.size());

        long boundAntibodies = circulatingAntibodies.stream().filter(Antibody::isBound).count();
        System.out.println("   Bound Antibodies: " + boundAntibodies);

        // Cell type breakdown
        System.out.println("   📋 Cell Status:");
        System.out.println("      🏭 Active B-cells: " + immuneCells.stream().filter(c -> c instanceof BCell && c.isActive()).count());
        System.out.println("      🎖️ Active T-cells: " + immuneCells.stream().filter(c -> c instanceof TCell && c.isActive()).count());
        System.out.println("      🍽️ Active Macrophages: " + immuneCells.stream().filter(c -> c instanceof Macrophage && c.isActive()).count());
    }

    // Getters
    public List<ImmuneCell> getImmuneCells() { return new ArrayList<>(immuneCells); }
    public List<Antibody> getCirculatingAntibodies() { return new ArrayList<>(circulatingAntibodies); }
    public ImmunologicalMemory getMemory() { return memory; }
}