/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprupn
 *  com.spire.presentation.packages.spryxha
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprupn;
import com.spire.presentation.packages.spryxha;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprdcba
extends recovery.build.EnumBase<sprdcba> {
    public static final /* enum */ sprdcba spr_u00B6_;
    private String spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprdcba spr_u2020_;
    private static final /* synthetic */ sprdcba[] spr_u2026_;
    public static final /* enum */ sprdcba spr_u203C_;
    public static final /* enum */ sprdcba spr_u201D_;
    public static final /* enum */ sprdcba spr_u2031_;

    public static sprdcba[] values() {
        return (sprdcba[])spr_u2026_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    private sprdcba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprdcba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprdcba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    static {
        spr_u201D_ = new sprdcba(sprupn.spr_u2156__u201C_("'`:n8l"), 0, spryxha.spr_u2156__u201C_("\u0019U$[&Y"), 0);
        spr_u2031_ = new sprdcba(sprupn.spr_u2156__u201C_(" a=j?v6l ~1l:v a=g"), 1, spryxha.spr_u2156__u201C_("\u001eT#_!c\bY>K/Y$c\u001eT#R"), 1);
        spr_u2020_ = new sprdcba(sprupn.spr_u2156__u201C_(" a=g+}<`7b"), 2, spryxha.spr_u2156__u201C_("\u001eT#R\u0015h\"U)W"), 2);
        spr_u203C_ = new sprdcba(sprupn.spr_u2156__u201C_(" a=j?v a=g"), 3, spryxha.spr_u2156__u201C_("\u001eT#_!c\u001eT#R"), 3);
        spr_u00B6_ = new sprdcba(sprupn.spr_u2156__u201C_("}<`:v a=g"), 4, spryxha.spr_u2156__u201C_("h\"U$c\u001eT#R"), 4);
        sprdcba[] sprdcbaArray = new sprdcba[5];
        sprdcbaArray[0] = spr_u201D_;
        sprdcbaArray[1] = spr_u2031_;
        sprdcbaArray[2] = spr_u2020_;
        sprdcbaArray[3] = spr_u203C_;
        sprdcbaArray[4] = spr_u00B6_;
        spr_u2026_ = sprdcbaArray;
    }
}

