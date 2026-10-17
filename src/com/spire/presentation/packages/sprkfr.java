/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbva
 *  com.spire.presentation.packages.sprpcr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbva;
import com.spire.presentation.packages.sprpcr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprkfr
extends recovery.build.EnumBase<sprkfr> {
    private String spr_u2018_;
    public static final /* enum */ sprkfr spr_u2020_ = new sprkfr(sprpcr.spr_u2156__u201C_("\u0015^#Y"), 0, sprbva.spr_u2156__u201C_("`|V{"), 0);
    private static final /* synthetic */ sprkfr[] spr_u2026_;
    public static final /* enum */ sprkfr spr_u203C_ = new sprkfr("Horizontal", 1, "Horizontal", 1);
    private int spr_u201D_;
    public static final /* enum */ sprkfr spr_u2031_ = new sprkfr("Vertical", 2, "Vertical", 2);

    public static sprkfr[] values() {
        return (sprkfr[])spr_u2026_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static sprkfr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprkfr.class, name);
    }

    private sprkfr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        sprkfr[] sprkfrArray = new sprkfr[3];
        sprkfrArray[0] = spr_u2020_;
        sprkfrArray[1] = spr_u203C_;
        sprkfrArray[2] = spr_u2031_;
        spr_u2026_ = sprkfrArray;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }
}

