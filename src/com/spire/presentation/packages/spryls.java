/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcep
 *  com.spire.presentation.packages.sprerz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcep;
import com.spire.presentation.packages.sprerz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spryls
extends recovery.build.EnumBase<spryls> {
    public static final /* enum */ spryls spr_u2020_;
    private static final /* synthetic */ spryls[] spr_u2026_;
    public static final /* enum */ spryls spr_u203C_;
    private int spr_u201D_;
    private String spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    static {
        spr_u203C_ = new spryls(sprcep.spr_u2156__u201C_("GFVC]AS"), 0, sprerz.spr_u2156__u201C_(";{\n~\u0001|\u000f"), 0);
        spr_u2020_ = new spryls(sprcep.spr_u2156__u201C_("[FJQ"), 1, sprerz.spr_u2156__u201C_("F\u001aw\r"), 1);
        spryls[] sprylsArray = new spryls[2];
        sprylsArray[0] = spr_u203C_;
        sprylsArray[1] = spr_u2020_;
        spr_u2026_ = sprylsArray;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static spryls[] values() {
        return (spryls[])spr_u2026_.clone();
    }

    public static spryls valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spryls.class, name);
    }

    private spryls(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }
}

