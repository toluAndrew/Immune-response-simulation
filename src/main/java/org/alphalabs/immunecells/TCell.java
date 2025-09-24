package org.alphalabs.immunecells;

/**
 * TCell Class - Abstract Base for Cellular Immune Response
 *
 * The foundation for T-cells, which provide cellular immunity by directly interacting
 * with other cells. Unlike B-cells that produce antibodies, T-cells work through
 * direct cell-to-cell contact. This abstract class provides common T-cell
 * characteristics while allowing for specialized subtype implementations.
 *
 * Key to: Cellular immunity foundation, direct cell interaction, T-cell specialization
 */

public abstract class TCell extends ImmuneCell {
    protected String tcellType;

    public TCell(String tcellType) {
        super("T-Cell");
        this.tcellType = tcellType;
    }

    @Override
    public int getLifespan() {
        return 100;
    }

    public String getTCellType() { return tcellType; }
}
