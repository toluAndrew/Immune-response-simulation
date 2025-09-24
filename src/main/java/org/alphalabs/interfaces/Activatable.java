package org.alphalabs.interfaces;

/**
 * Activatable Interface - Cellular Activation Contract
 *
 * Defines the activation lifecycle for immune system components that can switch between
 * dormant and active states. Most immune cells are normally inactive until triggered by
 * threats, then become highly active to mount immune responses. This interface ensures
 * consistent activation behavior across different cell types.
 *
 * Key to: Immune cell lifecycle management, energy conservation, coordinated responses
 */

public interface Activatable {
    void activate();
    void deactivate();
    boolean isActive();
}
