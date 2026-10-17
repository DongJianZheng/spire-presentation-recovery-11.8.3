/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdkea
 *  com.spire.presentation.packages.sprmmia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdkea;
import com.spire.presentation.packages.sprmmia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spriiba
extends recovery.build.EnumBase<spriiba> {
    public static final /* enum */ spriiba spr_u201C_;
    private String spr_u2018_;
    private static final /* synthetic */ spriiba[] spr_u2020_;
    public static final /* enum */ spriiba spr_u2026_;
    public static final /* enum */ spriiba spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ spriiba spr_u2031_;

    static {
        spr_u2026_ = new spriiba(sprmmia.spr_u2156__u201C_("FlDhWeVvR`VjJ"), 0, sprdkea.spr_u2156__u201C_("LTNP]]\\NXX\\R@"), 0);
        spr_u203C_ = new spriiba(sprmmia.spr_u2156__u201C_("D`ZlFvR`VjJ"), 1, sprdkea.spr_u2156__u201C_("NXPTLNXX\\R@"), 1);
        spr_u2031_ = new spriiba(sprmmia.spr_u2156__u201C_("\u007fC{Kh@eGvR`VjJ"), 2, sprdkea.spr_u2156__u201C_("GICAPJ]MNXX\\R@"), 2);
        spr_u201C_ = new spriiba(sprmmia.spr_u2156__u201C_("OfLf]oMgV"), 3, sprdkea.spr_u2156__u201C_("E^F^WWG_\\"), 8);
        spriiba[] spriibaArray = new spriiba[4];
        spriibaArray[0] = spr_u2026_;
        spriibaArray[1] = spr_u203C_;
        spriibaArray[2] = spr_u2031_;
        spriibaArray[3] = spr_u201C_;
        spr_u2020_ = spriibaArray;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static spriiba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spriiba.class, name);
    }

    public static spriiba[] values() {
        return (spriiba[])spr_u2020_.clone();
    }

    private spriiba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201D_ = value;
    }
}

