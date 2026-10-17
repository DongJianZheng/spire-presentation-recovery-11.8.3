/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbco
 *  com.spire.presentation.packages.sprpoy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbco;
import com.spire.presentation.packages.sprpoy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprukr
extends recovery.build.EnumBase<sprukr> {
    private String spr_u2021_;
    public static final /* enum */ sprukr spr_u2022_;
    public static final /* enum */ sprukr spr_u00AE_;
    public static final /* enum */ sprukr spr_u00A9_;
    public static final /* enum */ sprukr spr_u2019_;
    public static final /* enum */ sprukr spr_u00B6_;
    public static final /* enum */ sprukr spr_u201C_;
    private static final /* synthetic */ sprukr[] spr_u2018_;
    public static final /* enum */ sprukr spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprukr spr_u203C_;
    public static final /* enum */ sprukr spr_u201D_;
    public static final /* enum */ sprukr spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2021_;
    }

    public static sprukr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprukr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static sprukr[] values() {
        return (sprukr[])spr_u2018_.clone();
    }

    private sprukr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2021_ = displayName;
        this.spr_u2026_ = value;
    }

    static {
        spr_u00A9_ = new sprukr(sprpoy.spr_u2156__u201C_("S]^"), 0, sprbco.spr_u2156__u201C_("\u0012\\?"), 0);
        spr_u00AE_ = new sprukr(sprpoy.spr_u2156__u201C_("SBAXAES_F"), 1, sprbco.spr_u2156__u201C_("\u0012C Y D2^'"), 1);
        spr_u201C_ = new sprukr(sprpoy.spr_u2156__u201C_("U]RG\\W_F"), 2, sprbco.spr_u2156__u201C_("t<S&]6^'"), 2);
        spr_u203C_ = new sprukr(sprpoy.spr_u2156__u201C_("_]UW"), 3, sprbco.spr_u2156__u201C_("~<T6"), 3);
        spr_u00B6_ = new sprukr(sprpoy.spr_u2156__u201C_("\\^\\NSBAXAES_F"), 4, sprbco.spr_u2156__u201C_("\u001d_=o\u0012C Y D2^'"), 4);
        spr_u2020_ = new sprukr(sprpoy.spr_u2156__u201C_("_]_M_]C_P^"), 5, sprbco.spr_u2156__u201C_("~<^\f~<B>Q?"), 5);
        spr_u201D_ = new sprukr(sprpoy.spr_u2156__u201C_("_]C_P^"), 6, "Normal", 6);
        spr_u2019_ = new sprukr(sprbco.spr_u2156__u201C_("\u0003q\u0001u\u001dd\fd\u0001q\u001dc\u001ad\u001a\u007f\u001d"), 7, sprpoy.spr_u2156__u201C_("Bp`t|eME`p|b{e{~|"), 7);
        spr_u2031_ = new sprukr(sprbco.spr_u2156__u201C_("`\u0001u\u0000u\u001dd\u0012d\u001a\u007f\u001d"), 8, sprpoy.spr_u2156__u201C_("A`tat|ese{~|"), 8);
        spr_u2022_ = new sprukr(sprbco.spr_u2156__u201C_("c\u001ar\u001fy\u001dw\fd\u0001q\u001dc\u001ad\u001a\u007f\u001d"), 9, sprpoy.spr_u2156__u201C_("B{s~x|vME`p|b{e{~|"), 9);
        sprukr[] sprukrArray = new sprukr[10];
        sprukrArray[0] = spr_u00A9_;
        sprukrArray[1] = spr_u00AE_;
        sprukrArray[2] = spr_u201C_;
        sprukrArray[3] = spr_u203C_;
        sprukrArray[4] = spr_u00B6_;
        sprukrArray[5] = spr_u2020_;
        sprukrArray[6] = spr_u201D_;
        sprukrArray[7] = spr_u2019_;
        sprukrArray[8] = spr_u2031_;
        sprukrArray[9] = spr_u2022_;
        spr_u2018_ = sprukrArray;
    }
}

