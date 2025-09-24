package org.alphalabs.enums;

/**
 * ThreatLevel Enum - Pathogen Threat Classification System
 *
 * Categorizes pathogens by their danger level to guide immune response intensity.
 * Just like real immune systems that mount proportional responses (mild cold vs severe
 * infection), this enum helps the simulation determine appropriate response strength.
 * Higher threat levels trigger more aggressive immune responses and resource allocation.
 *
 * Key to: Response proportionality, resource allocation, immune system decision making
 */

public enum ThreatLevel {
    LOW("Minimal threat", 1),
    MODERATE("Moderate threat", 2),
    HIGH("High threat", 3),
    CRITICAL("Critical threat", 4);

    private final String description;
    private final int severity;

    ThreatLevel(String description, int severity) {
        this.description = description;
        this.severity = severity;
    }

    public String getDescription() { return description; }
    public int getSeverity() { return severity; }
}
