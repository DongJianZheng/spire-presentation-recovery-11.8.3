/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprucaa
 *  com.spire.presentation.packages.sprvro
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprucaa;
import com.spire.presentation.packages.sprvro;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprgfr
extends recovery.build.EnumBase<sprgfr> {
    public static final /* enum */ sprgfr spr_u00A9_;
    public static final /* enum */ sprgfr spr_u2019_;
    private String spr_u00B6_;
    public static final /* enum */ sprgfr spr_u201C_;
    public static final /* enum */ sprgfr spr_u2018_;
    public static final /* enum */ sprgfr spr_u2020_;
    public static final /* enum */ sprgfr spr_u2026_;
    public static final /* enum */ sprgfr spr_u203C_;
    private int spr_u201D_;
    private static final /* synthetic */ sprgfr[] spr_u2031_;

    public static sprgfr[] values() {
        return (sprgfr[])spr_u2031_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }

    private sprgfr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u201D_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    static {
        spr_u2018_ = new sprgfr(sprucaa.spr_u2156__u201C_("+{+q"), 0, sprvro.spr_u2156__u201C_("\f\",("), -1);
        spr_u203C_ = new sprgfr(sprucaa.spr_u2156__u201C_("f\"v"), 1, sprvro.spr_u2156__u201C_("\u001f\u0005\u000f"), 0);
        spr_u2019_ = new sprgfr(sprucaa.spr_u2156__u201C_("7s'k5q7w z1u\"q"), 2, sprvro.spr_u2156__u201C_("\u0010\n\u0000\u0012\u0012(0.'#6,%("), 1);
        spr_u201C_ = new sprgfr(sprucaa.spr_u2156__u201C_("|6x"), 3, sprvro.spr_u2156__u201C_("\u0005\u0011\u0001"), 2);
        spr_u2020_ = new sprgfr(sprucaa.spr_u2156__u201C_("6w-q(q"), 4, sprvro.spr_u2156__u201C_("\u0011.*(/("), 3);
        spr_u2026_ = new sprgfr(sprucaa.spr_u2156__u201C_("6m6` y"), 5, sprvro.spr_u2156__u201C_("\u0011419' "), 4);
        spr_u00A9_ = new sprgfr(sprucaa.spr_u2156__u201C_("\u007f+{2z:w*x*f"), 6, sprvro.spr_u2156__u201C_("\u0006,\"5#\u001d\u000e-!-?"), 5);
        sprgfr[] sprgfrArray = new sprgfr[7];
        sprgfrArray[0] = spr_u2018_;
        sprgfrArray[1] = spr_u203C_;
        sprgfrArray[2] = spr_u2019_;
        sprgfrArray[3] = spr_u201C_;
        sprgfrArray[4] = spr_u2020_;
        sprgfrArray[5] = spr_u2026_;
        sprgfrArray[6] = spr_u00A9_;
        spr_u2031_ = sprgfrArray;
    }

    public static sprgfr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprgfr.class, name);
    }
}

