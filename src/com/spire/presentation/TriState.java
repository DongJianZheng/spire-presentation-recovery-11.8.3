/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.spridc
 *  com.spire.presentation.packages.sprmpp
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spridc;
import com.spire.presentation.packages.sprmpp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TriState
extends recovery.build.EnumBase<TriState> {
    private static final /* synthetic */ TriState[] spr_u203C_;
    public static final /* enum */ TriState NULL = new TriState(spridc.spr_u2156__u201C_("\u0007\u007f\u0005f"), 0, sprmpp.spr_u2156__u201C_("27\u0010."), -1);
    private String spr_u201D_;
    public static final /* enum */ TriState TRUE;
    private int spr_u2031_;
    public static final /* enum */ TriState FALSE;

    private TriState(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public static TriState getTriStateFromValue(long value) {
        int a;
        TriState[] a2 = TriState.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprmpp.spr_u2156__u201C_("\f\u0013b\u0014#\n'\\6\u0014+\u000fb(0\u0015\u0011\b#\b'"));
    }

    public static TriState valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TriState.class, name);
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public static TriState[] values() {
        return (TriState[])spr_u203C_.clone();
    }

    static {
        FALSE = new TriState(spridc.spr_u2156__u201C_("l\bf\u001ao"), 1, "False", 0);
        TRUE = new TriState(sprmpp.spr_u2156__u201C_("(\u0010)\u0007"), 2, "True", 1);
        TriState[] triStateArray = new TriState[3];
        triStateArray[0] = NULL;
        triStateArray[1] = FALSE;
        triStateArray[2] = TRUE;
        spr_u203C_ = triStateArray;
    }
}

