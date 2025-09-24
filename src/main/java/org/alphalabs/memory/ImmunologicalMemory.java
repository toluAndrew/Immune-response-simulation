package org.alphalabs.memory;

import org.alphalabs.immunecells.BCell;
import org.alphalabs.immunecells.TCell;
import org.alphalabs.pathogens.Pathogen;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ImmunologicalMemory Class - Immune System Learning and Recall
 *
 * Models the immune system's ability to remember past encounters and respond faster
 * to repeat infections. This is the biological basis of immunity and vaccination -
 * memory cells can rapidly expand and produce antibodies when they encounter
 * previously seen pathogens, providing lifelong protection against many diseases.
 *
 * Key to: Adaptive immunity, vaccination simulation, rapid secondary responses, learning
 */

public class ImmunologicalMemory {
    private Map<String, List<BCell>> memoryBCells;
    private Map<String, List<TCell>> memoryTCells;
    private Map<String, Integer> encounterHistory;

    public ImmunologicalMemory() {
        this.memoryBCells = new HashMap<>();
        this.memoryTCells = new HashMap<>();
        this.encounterHistory = new HashMap<>();
    }

    public void storeMemory(Pathogen pathogen, List<BCell> bCells, List<TCell> tCells) {
        String signature = pathogen.getSignature();

        // Store memory B-cells
        List<BCell> memoryCells = bCells.stream()
                .filter(BCell::isMemoryCell)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        memoryBCells.put(signature, memoryCells);

        // Store memory T-cells (simplified)
        memoryTCells.put(signature, new ArrayList<>(tCells));

        // Update encounter history
        encounterHistory.put(signature, encounterHistory.getOrDefault(signature, 0) + 1);

        System.out.println("   💾 Memory stored for " + pathogen.getName());
        System.out.println("      📚 Memory B-cells: " + memoryCells.size());
        System.out.println("      📖 Encounter count: " + encounterHistory.get(signature));
    }

    public boolean hasMemory(Pathogen pathogen) {
        return memoryBCells.containsKey(pathogen.getSignature());
    }

    public List<BCell> recallBCellMemory(Pathogen pathogen) {
        return memoryBCells.getOrDefault(pathogen.getSignature(), new ArrayList<>());
    }

    public int getEncounterCount(Pathogen pathogen) {
        return encounterHistory.getOrDefault(pathogen.getSignature(), 0);
    }
}
