/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbvca
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprvoy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbvca;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprvoy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprbpba
extends recovery.build.EnumBase<sprbpba> {
    private int spr_u2018_;
    public static final /* enum */ sprbpba spr_u2020_;
    private static final /* synthetic */ sprbpba[] spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprbpba spr_u201D_;
    public static final /* enum */ sprbpba spr_u2031_;

    public static sprbpba spr_u2121__u3020_(long value) {
        int a;
        sprbpba[] a2 = sprbpba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprvoy.spr_u2156__u201C_("\u00142z5;+?}.53.z../33=\u001c64=3784)"));
    }

    private sprbpba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2018_ = value;
    }

    static {
        spr_u201D_ = new sprbpba(sprbvca.spr_u2156__u201C_("v\b|\ru\u0005"), 0, sprvoy.spr_u2156__u201C_("\u001c461?9"), 0);
        spr_u2031_ = new sprbpba(sprbvca.spr_u2156__u201C_("}\u0000b\nu\u0013"), 1, sprvoy.spr_u2156__u201C_("\u0017<(6?/"), 1);
        spr_u2020_ = new sprbpba(sprbvca.spr_u2156__u201C_("c\u0015q\u000ft\u0000b\u0005"), 2, sprvoy.spr_u2156__u201C_("\t);3><(9"), 2);
        sprbpba[] sprbpbaArray = new sprbpba[3];
        sprbpbaArray[0] = spr_u201D_;
        sprbpbaArray[1] = spr_u2031_;
        sprbpbaArray[2] = spr_u2020_;
        spr_u2026_ = sprbpbaArray;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprbpba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprbpba.class, name);
    }

    public static sprbpba[] values() {
        return (sprbpba[])spr_u2026_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }
}

