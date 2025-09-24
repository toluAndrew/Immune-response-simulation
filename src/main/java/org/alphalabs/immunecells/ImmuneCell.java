package org.alphalabs.immunecells;


import org.alphalabs.components.Cytokine;
import org.alphalabs.interfaces.Activatable;

import java.util.ArrayList;
import java.util.List;
import org.alphalabs.interfaces.*;

/**
 * ImmuneCell Class - Abstract Base for All Immune System Defenders
 *
 * The foundation class for all immune cells, modeling shared characteristics like
 * activation states, aging, and programmed cell death (apoptosis). Immune cells
 * have limited lifespans and must be constantly replaced. This class provides the
 * common lifecycle management for all immune cell types in the system.
 *
 * Key to: Cell lifecycle management, activation coordination, immune cell aging
 */

public abstract class ImmuneCell implements Activatable, Observer {
    private static int nextId = 1;

    protected int id;
    protected String name;
    protected boolean active;
    protected int age;
    protected boolean apoptotic;
    protected List<Cytokine> producedCytokines;

    public ImmuneCell(String name) {
        this.id = nextId++;
        this.name = name;
        this.active = false;
        this.age = 0;
        this.apoptotic = false;
        this.producedCytokines = new ArrayList<>();
    }

    @Override
    public void activate() {
        this.active = true;
        System.out.println("      ⚡ " + name + " " + id + " activated");
    }

    @Override
    public void deactivate() {
        this.active = false;
    }

    @Override
    public boolean isActive() {
        return active && !apoptotic;
    }

    public void age() {
        age++;
        if (age > getLifespan()) {
            apoptotic = true;
        }
    }

    public void releaseCytokine(Cytokine cytokine) {
        producedCytokines.add(cytokine);
        cytokine.release(1.0);
    }

    public abstract int getLifespan();
    public abstract void performFunction();

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean isApoptotic() { return apoptotic; }
}
