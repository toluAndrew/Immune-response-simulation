package org.alphalabs;

import org.alphalabs.pathogens.PathogenFactory;
import org.alphalabs.pathogens.Virus;
import org.alphalabs.simulation.InfectionScenario;
import org.alphalabs.simulation.VaccinationSimulator;
import org.alphalabs.system.Host;
import org.alphalabs.system.ImmuneSystem;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("🛡️ Immune System Response Simulation - Biological Security Architecture");
        System.out.println("═══════════════════════════════════════════════════════════════════════");
        System.out.println("🎯 Modeling the immune system as sophisticated pattern recognition software");
        System.out.println("🧠 Demonstrating biological machine learning and adaptive security systems");
        System.out.println();

        // Create a host organism
        Host human = new Host("Homo sapiens");


        System.out.println("🧬 Host organism created: " + human.getSpecies());
        human.getImmuneSystem().printSystemStatus();

        // Scenario 1: Primary infection
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SCENARIO 1: PRIMARY INFECTION");
        System.out.println("=".repeat(60));

        InfectionScenario primaryInfection = new InfectionScenario("First Flu Exposure", human);
        Virus influenza = PathogenFactory.createVirus("Influenza A (H1N1)");
        primaryInfection.addPathogen(influenza);
        primaryInfection.runScenario();

        // Scenario 2: Vaccination program
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SCENARIO 2: VACCINATION PROGRAM");
        System.out.println("=".repeat(60));

        VaccinationSimulator.simulateVaccinationProgram(human);

        // Scenario 3: Secondary infection (memory response)
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SCENARIO 3: SECONDARY INFECTION (MEMORY RESPONSE)");
        System.out.println("=".repeat(60));

        InfectionScenario secondaryInfection = new InfectionScenario("Flu Re-exposure", human);
        Virus sameInfluenza = PathogenFactory.createVirus("Influenza A (H1N1)");
        secondaryInfection.addPathogen(sameInfluenza);
        secondaryInfection.runScenario();

        // Scenario 4: Multiple pathogen challenge
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SCENARIO 4: MULTIPLE PATHOGEN CHALLENGE");
        System.out.println("=".repeat(60));

        InfectionScenario multipleChallenge = new InfectionScenario("Bacterial + Viral Co-infection", human);
        multipleChallenge.addPathogen(PathogenFactory.createBacteria("Streptococcus pneumoniae"));
        multipleChallenge.addPathogen(PathogenFactory.createVirus("Rhinovirus"));
        multipleChallenge.runScenario();

        // Scenario 5: Vaccine efficacy test
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SCENARIO 5: VACCINE EFFICACY TEST");
        System.out.println("=".repeat(60));

        VaccinationSimulator.testVaccineEfficacy(human, "SARS-CoV-2");

        // Final system analysis
        System.out.println("\n" + "=".repeat(60));
        System.out.println("FINAL SYSTEM ANALYSIS");
        System.out.println("=".repeat(60));

        human.getImmuneSystem().printSystemStatus();

        System.out.println("\n🎯 SIMULATION COMPLETE - Key Demonstrations:");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("🏭 Factory Pattern: B-cells producing specific antibodies");
        System.out.println("👁️ Observer Pattern: Immune cells responding to pathogen alerts");
        System.out.println("🎯 Strategy Pattern: Different response mechanisms (humoral vs cellular)");
        System.out.println("📋 Template Method: Standardized immune response procedures");
        System.out.println("🧠 Machine Learning: Adaptive improvement through immunological memory");
        System.out.println("🔍 Pattern Recognition: Sophisticated antigen-antibody matching");
        System.out.println("📊 Distributed Computing: Coordinated response without central control");
        System.out.println("🛡️ Security Architecture: Multi-layered defense with threat assessment");
        System.out.println("💾 Information Storage: Long-term memory with rapid recall capabilities");
        System.out.println("⚡ Optimization Algorithms: Continuous improvement of response efficiency");

        System.out.println("\n💭 Philosophical Implications:");
        System.out.println("   The immune system demonstrates sophisticated information processing");
        System.out.println("   that rivals any artificial intelligence system. Its ability to learn,");
        System.out.println("   remember, and adapt suggests purposeful engineering principles");
        System.out.println("   embedded in biological architecture. The mathematical precision of");
        System.out.println("   molecular recognition, the elegant coordination of distributed");
        System.out.println("   responses, and the optimization algorithms that continuously");
        System.out.println("   improve performance point to intelligent design in nature's");
        System.out.println("   most sophisticated security system.");

        System.out.println("\n🔬 This simulation showcases:");
        System.out.println("   • Advanced object-oriented programming with complex inheritance");
        System.out.println("   • Implementation of multiple design patterns in biological context");
        System.out.println("   • Sophisticated event-driven architecture and observer patterns");
        System.out.println("   • Machine learning concepts through biological memory formation");
        System.out.println("   • Distributed systems coordination without centralized control");
        System.out.println("   • Pattern recognition algorithms and binding affinity calculations");
        System.out.println("   • Strategic thinking about biological information processing");
        System.out.println("   • Integration of scientific accuracy with computational modeling");
        System.out.println("   • Professional documentation and clean code architecture");
        System.out.println("   • Philosophical exploration of intelligence in natural systems");
    }
}