/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdnaa
 *  com.spire.presentation.packages.sprirp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdnaa;
import com.spire.presentation.packages.sprirp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprcrs
extends recovery.build.EnumBase<sprcrs> {
    public static final /* enum */ sprcrs spr_u201C_;
    public static final /* enum */ sprcrs spr_u2018_;
    public static final /* enum */ sprcrs spr_u2020_;
    private int spr_u2026_;
    private static final /* synthetic */ sprcrs[] spr_u203C_;
    public static final /* enum */ sprcrs spr_u201D_;
    private String spr_u2031_;

    public static sprcrs[] values() {
        return (sprcrs[])spr_u203C_.clone();
    }

    private sprcrs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2026_ = value;
    }

    static {
        spr_u2018_ = new sprcrs(sprirp.spr_u2156__u201C_("0\u0005:\u000f \r,\u0005 \u000f"), 0, sprdnaa.spr_u2156__u201C_("\u001as\u0010Y*{&s*y"), -1);
        spr_u2020_ = new sprcrs(sprirp.spr_u2156__u201C_("&\u000e+\u001f \u0019"), 1, sprdnaa.spr_u2156__u201C_("\fx!i*o"), 0);
        spr_u201D_ = new sprcrs(sprirp.spr_u2156__u201C_(")\u000e#\u001f"), 2, "Left", 1);
        spr_u201C_ = new sprcrs(sprdnaa.spr_u2156__u201C_("O\u0006Z\u0007I"), 3, "Right", 2);
        sprcrs[] sprcrsArray = new sprcrs[4];
        sprcrsArray[0] = spr_u2018_;
        sprcrsArray[1] = spr_u2020_;
        sprcrsArray[2] = spr_u201D_;
        sprcrsArray[3] = spr_u201C_;
        spr_u203C_ = sprcrsArray;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static sprcrs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprcrs.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }
}

