/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spraxo
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprvtb
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.spraxo;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprvtb;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class DisplayBlanksAsType
extends recovery.build.EnumBase<DisplayBlanksAsType> {
    private static final /* synthetic */ DisplayBlanksAsType[] spr_u203C_;
    public static final /* enum */ DisplayBlanksAsType ZERO;
    public static final /* enum */ DisplayBlanksAsType GAP;
    private int spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ DisplayBlanksAsType SPAN;

    public static DisplayBlanksAsType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(DisplayBlanksAsType.class, name);
    }

    private DisplayBlanksAsType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static DisplayBlanksAsType getDisplayBlanksAsTypeFromValue(long value) {
        int a;
        DisplayBlanksAsType[] a2 = DisplayBlanksAsType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprvtb.spr_u2156__u201C_("t&\u001a![?_iN!S:\u001a:N;S']\bV ]'W,T="));
    }

    static {
        GAP = new DisplayBlanksAsType(spraxo.spr_u2156__u201C_("\u0012^\u0005"), 0, sprvtb.spr_u2156__u201C_("\u000e[9"), 0);
        SPAN = new DisplayBlanksAsType(spraxo.spr_u2156__u201C_("L\u0005^\u001b"), 1, sprvtb.spr_u2156__u201C_("i9['"), 1);
        ZERO = new DisplayBlanksAsType(spraxo.spr_u2156__u201C_("E\u0010M\u001a"), 2, sprvtb.spr_u2156__u201C_("`,H&"), 2);
        DisplayBlanksAsType[] displayBlanksAsTypeArray = new DisplayBlanksAsType[3];
        displayBlanksAsTypeArray[0] = GAP;
        displayBlanksAsTypeArray[1] = SPAN;
        displayBlanksAsTypeArray[2] = ZERO;
        spr_u203C_ = displayBlanksAsTypeArray;
    }

    public static DisplayBlanksAsType[] values() {
        return (DisplayBlanksAsType[])spr_u203C_.clone();
    }
}

