/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spreqy
 *  com.spire.presentation.packages.sprfxia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spreqy;
import com.spire.presentation.packages.sprfxia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjiba
extends recovery.build.EnumBase<sprjiba> {
    public static final /* enum */ sprjiba spr_u2018_;
    public static final /* enum */ sprjiba spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprjiba spr_u203C_;
    private int spr_u201D_;
    private static final /* synthetic */ sprjiba[] spr_u2031_;

    public static sprjiba[] values() {
        return (sprjiba[])spr_u2031_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprjiba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjiba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    private sprjiba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        spr_u203C_ = new sprjiba(sprfxia.spr_u2156__u201C_("\u00179\u0016(\u0010.\f"), 0, spreqy.spr_u2156__u201C_("\u007fN^_XYD"), 0);
        spr_u2018_ = new sprjiba(sprfxia.spr_u2156__u201C_("\u00179\u0005.\u000f"), 1, spreqy.spr_u2156__u201C_("\u007fNMYG"), 1);
        spr_u2020_ = new sprjiba(sprfxia.spr_u2156__u201C_("\u00179\u0005.\u000f2\u0005#\u00002\u0017.\u0005!\u0001"), 2, spreqy.spr_u2156__u201C_("\u007fNMYGemTHe\u007fYMVI"), 2);
        sprjiba[] sprjibaArray = new sprjiba[3];
        sprjibaArray[0] = spr_u203C_;
        sprjibaArray[1] = spr_u2018_;
        sprjibaArray[2] = spr_u2020_;
        spr_u2031_ = sprjibaArray;
    }
}

