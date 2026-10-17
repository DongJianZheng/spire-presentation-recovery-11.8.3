/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprmye
 *  com.spire.presentation.packages.sprqxe
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprmye;
import com.spire.presentation.packages.sprqxe;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprwir
extends recovery.build.EnumBase<sprwir> {
    private static final /* synthetic */ sprwir[] spr_u201C_;
    public static final /* enum */ sprwir spr_u2018_;
    public static final /* enum */ sprwir spr_u2020_;
    public static final /* enum */ sprwir spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprwir spr_u201D_;
    private int spr_u2031_;

    public static sprwir[] values() {
        return (sprwir[])spr_u201C_.clone();
    }

    public static sprwir spr_u222E__u2540_(long value) {
        int a;
        sprwir[] a2 = sprwir.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprqxe.spr_u2156__u201C_("\u0001\u0004o\u0003.\u001d*K;\u0003&\u0018o\u00186\u0006-\u0004#\u0004(\u0012\u001b\u0012?\u000e"));
    }

    private sprwir(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprwir valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprwir.class, name);
    }

    static {
        spr_u201D_ = new sprwir(sprmye.spr_u2156__u201C_("\u0001\u001f\u0001\u0015"), 0, sprqxe.spr_u2156__u201C_("\u0001\u0004!\u000e"), 0);
        spr_u2026_ = new sprwir(sprmye.spr_u2156__u201C_("\u0003\u0015\t\u0004"), 1, "Left", 1);
        spr_u2018_ = new sprwir(sprqxe.spr_u2156__u201C_("\f.\u0001?\n9"), 2, sprmye.spr_u2156__u201C_("\f5!$*\""), 2);
        spr_u2020_ = new sprwir(sprqxe.spr_u2156__u201C_("9\u0006,\u0007?"), 3, "Right", 3);
        sprwir[] sprwirArray = new sprwir[4];
        sprwirArray[0] = spr_u201D_;
        sprwirArray[1] = spr_u2026_;
        sprwirArray[2] = spr_u2018_;
        sprwirArray[3] = spr_u2020_;
        spr_u201C_ = sprwirArray;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }
}

