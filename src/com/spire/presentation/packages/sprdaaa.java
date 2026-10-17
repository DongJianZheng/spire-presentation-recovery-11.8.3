/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdgk
 *  com.spire.presentation.packages.sprwsia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdgk;
import com.spire.presentation.packages.sprwsia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprdaaa
extends recovery.build.EnumBase<sprdaaa> {
    private static final /* synthetic */ sprdaaa[] spr_u2018_;
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprdaaa spr_u203C_;
    public static final /* enum */ sprdaaa spr_u201D_;
    public static final /* enum */ sprdaaa spr_u2031_;

    private sprdaaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprdaaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprdaaa.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprdaaa[] values() {
        return (sprdaaa[])spr_u2018_.clone();
    }

    static {
        spr_u201D_ = new sprdaaa(sprwsia.spr_u2156__u201C_("^\u000f\\\r"), 0, sprdgk.spr_u2156__u201C_("\\]~_"), 0);
        spr_u203C_ = new sprdaaa(sprwsia.spr_u2156__u201C_("\u0003_\u0004W\u0002"), 1, sprdgk.spr_u2156__u201C_("q}VuP"), 1);
        spr_u2031_ = new sprdaaa(sprwsia.spr_u2156__u201C_("[\u0001\\\t@\u0003"), 2, sprdgk.spr_u2156__u201C_("YS~[bQ"), 2);
        sprdaaa[] sprdaaaArray = new sprdaaa[3];
        sprdaaaArray[0] = spr_u201D_;
        sprdaaaArray[1] = spr_u203C_;
        sprdaaaArray[2] = spr_u2031_;
        spr_u2018_ = sprdaaaArray;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }
}

