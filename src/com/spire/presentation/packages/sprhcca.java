/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprazaa
 *  com.spire.presentation.packages.sprcoca
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprazaa;
import com.spire.presentation.packages.sprcoca;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhcca
extends recovery.build.EnumBase<sprhcca> {
    public static final /* enum */ sprhcca spr_u00B6_ = new sprhcca(sprazaa.spr_u2156__u201C_("\u0016\u0016\u0014\u0012\u0007\u001f\u0006"), 0, "Default", 0);
    public static final /* enum */ sprhcca spr_u201C_;
    public static final /* enum */ sprhcca spr_u2018_;
    private static final /* synthetic */ sprhcca[] spr_u2020_;
    public static final /* enum */ sprhcca spr_u2026_;
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprhcca spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    private sprhcca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        spr_u2031_ = new sprhcca(sprcoca.spr_u2156__u201C_("{6u\"\u007f"), 1, sprazaa.spr_u2156__u201C_("\u00131=%7"), 1);
        spr_u2018_ = new sprhcca(sprcoca.spr_u2156__u201C_("{2n1h"), 2, sprazaa.spr_u2156__u201C_("\u00135&6 "), 2);
        spr_u2026_ = new sprhcca(sprcoca.spr_u2156__u201C_("6\u007f2u&\u007f"), 3, sprazaa.spr_u2156__u201C_("\u001175=!7"), 3);
        spr_u201C_ = new sprhcca(sprcoca.spr_u2156__u201C_("x1v;m"), 4, sprazaa.spr_u2156__u201C_("\u00106><%"), 4);
        sprhcca[] sprhccaArray = new sprhcca[5];
        sprhccaArray[0] = spr_u00B6_;
        sprhccaArray[1] = spr_u2031_;
        sprhccaArray[2] = spr_u2018_;
        sprhccaArray[3] = spr_u2026_;
        sprhccaArray[4] = spr_u201C_;
        spr_u2020_ = sprhccaArray;
    }

    public static sprhcca[] values() {
        return (sprhcca[])spr_u2020_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprhcca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhcca.class, name);
    }
}

