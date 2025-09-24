package org.alphalabs.enums;

/**
 * PathogenType Enum - Biological Threat Categories
 *
 * Defines the major categories of pathogens the immune system encounters. Each type
 * requires different response strategies - viruses need cellular immunity (T-cells),
 * bacteria need humoral immunity (antibodies), etc. This enum drives the immune
 * system's strategy selection and helps model real-world pathogen diversity.
 *
 * Key to: Strategy selection, response type determination, biological realism
 */

public enum PathogenType {
    VIRUS("🦠", "RNA/DNA in protein coat", "Intracellular replication"),
    BACTERIA("🔬", "Single-celled prokaryote", "Extracellular multiplication"),
    FUNGUS("🍄", "Eukaryotic organism", "Opportunistic infection"),
    PARASITE("🐛", "Complex organism", "Host exploitation");

    private final String emoji;
    private final String description;
    private final String behavior;

    PathogenType(String emoji, String description, String behavior) {
        this.emoji = emoji;
        this.description = description;
        this.behavior = behavior;
    }

    public String getEmoji() { return emoji; }
    public String getDescription() { return description; }
    public String getBehavior() { return behavior; }
}
