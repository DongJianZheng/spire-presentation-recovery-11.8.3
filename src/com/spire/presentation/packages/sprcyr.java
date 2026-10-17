/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprgnz
 *  com.spire.presentation.packages.sprosda
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprgnz;
import com.spire.presentation.packages.sprosda;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprcyr
extends recovery.build.EnumBase<sprcyr> {
    public static final /* enum */ sprcyr spr_u201C_;
    public static final /* enum */ sprcyr spr_u2018_;
    private int spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprcyr spr_u203C_;
    private static final /* synthetic */ sprcyr[] spr_u201D_;
    public static final /* enum */ sprcyr spr_u2031_;

    public static sprcyr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprcyr.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public static sprcyr[] values() {
        return (sprcyr[])spr_u201D_.clone();
    }

    static {
        spr_u2031_ = new sprcyr(sprgnz.spr_u2156__u201C_("69<("), 0, "Left", 0);
        spr_u2018_ = new sprcyr(sprosda.spr_u2156__u201C_("nB{Ch"), 1, "Right", 1);
        spr_u201C_ = new sprcyr(sprgnz.spr_u2156__u201C_("994(?."), 2, sprosda.spr_u2156__u201C_("HYeHnN"), 2);
        spr_u203C_ = new sprcyr(sprgnz.spr_u2156__u201C_("8??31;0"), 3, sprosda.spr_u2156__u201C_("xn_bQjP"), 3);
        sprcyr[] sprcyrArray = new sprcyr[4];
        sprcyrArray[0] = spr_u2031_;
        sprcyrArray[1] = spr_u2018_;
        sprcyrArray[2] = spr_u201C_;
        sprcyrArray[3] = spr_u203C_;
        spr_u201D_ = sprcyrArray;
    }

    private sprcyr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2020_ = value;
    }
}

