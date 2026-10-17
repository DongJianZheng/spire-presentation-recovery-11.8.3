/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprpcka
 *  com.spire.presentation.packages.sprsjo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprpcka;
import com.spire.presentation.packages.sprsjo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprxrr
extends recovery.build.EnumBase<sprxrr> {
    public static final /* enum */ sprxrr spr_u2019_ = new sprxrr(sprpcka.spr_u2156__u201C_("xg{d~ubbrmrs"), 0, sprsjo.spr_u2156__u201C_("\tk*h/y\u0013N#a#\u007f"), 0);
    public static final /* enum */ sprxrr spr_u00B6_;
    public static final /* enum */ sprxrr spr_u201C_;
    public static final /* enum */ sprxrr spr_u2018_;
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprxrr spr_u203C_;
    public static final /* enum */ sprxrr spr_u201D_;
    private static final /* synthetic */ sprxrr[] spr_u2031_;

    static {
        spr_u2018_ = new sprxrr(sprpcka.spr_u2156__u201C_("{hqmbbrmrs"), 1, sprsjo.spr_u2156__u201C_("\nd a\u0013N#a#\u007f"), 1);
        spr_u201C_ = new sprxrr(sprpcka.spr_u2156__u201C_("qhsdbbrmrs"), 2, sprsjo.spr_u2156__u201C_("\u0000d\"h\u0013N#a#\u007f"), 2);
        spr_u00B6_ = new sprxrr(sprpcka.spr_u2156__u201C_("uxyi~xg{d~ubbrmrs"), 3, sprsjo.spr_u2156__u201C_("Y)u8R\tk*h/y\u0013N#a#\u007f"), 3);
        spr_u203C_ = new sprxrr(sprpcka.spr_u2156__u201C_("uxyi~{hqmbbrmrs"), 4, sprsjo.spr_u2156__u201C_("Y)u8R\nd a\u0013N#a#\u007f"), 4);
        spr_u201D_ = new sprxrr(sprpcka.spr_u2156__u201C_("uxyi~qhsdbbrmrs"), 5, sprsjo.spr_u2156__u201C_("Y)u8R\u0000d\"h\u0013N#a#\u007f"), 5);
        sprxrr[] sprxrrArray = new sprxrr[6];
        sprxrrArray[0] = spr_u2019_;
        sprxrrArray[1] = spr_u2018_;
        sprxrrArray[2] = spr_u201C_;
        sprxrrArray[3] = spr_u00B6_;
        sprxrrArray[4] = spr_u203C_;
        sprxrrArray[5] = spr_u201D_;
        spr_u2031_ = sprxrrArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    private sprxrr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static sprxrr[] values() {
        return (sprxrr[])spr_u2031_.clone();
    }

    public static sprxrr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprxrr.class, name);
    }
}

