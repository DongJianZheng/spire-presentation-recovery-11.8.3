/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhsaa
 *  com.spire.presentation.packages.sprsez
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhsaa;
import com.spire.presentation.packages.sprsez;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprdjba
extends recovery.build.EnumBase<sprdjba> {
    public static final /* enum */ sprdjba spr_u2021_ = new sprdjba(sprhsaa.spr_u2156__u201C_("xTiE|Xn"), 0, sprsez.spr_u2156__u201C_("\u0004\t\u0015\u0018\u0000\u0005\u0012"), -1);
    public static final /* enum */ sprdjba spr_u2022_;
    public static final /* enum */ sprdjba spr_u00AE_;
    private String spr_u00A9_;
    public static final /* enum */ sprdjba spr_u2019_;
    public static final /* enum */ sprdjba spr_u00B6_;
    private int spr_u201C_;
    private static final /* synthetic */ sprdjba[] spr_u2018_;
    public static final /* enum */ sprdjba spr_u2020_;
    public static final /* enum */ sprdjba spr_u2026_;
    public static final /* enum */ sprdjba spr_u203C_;
    public static final /* enum */ sprdjba spr_u201D_;
    public static final /* enum */ sprdjba spr_u2031_;

    private sprdjba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00A9_ = displayName;
        this.spr_u201C_ = value;
    }

    public static sprdjba spr_u2518__u322B__u20E1_(long value) {
        int a;
        sprdjba[] a2 = sprdjba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        return spr_u2021_;
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    static {
        spr_u2020_ = new sprdjba(sprhsaa.spr_u2156__u201C_("PoEu"), 1, sprsez.spr_u2156__u201C_("-\u0013\u0018\t"), 0);
        spr_u201D_ = new sprdjba(sprhsaa.spr_u2156__u201C_("R\u007f_nTh"), 2, sprsez.spr_u2156__u201C_("/\u0003\u0002\u0012\t\u0014"), 1);
        spr_u00B6_ = new sprdjba(sprhsaa.spr_u2156__u201C_("s_iX~TeS{B\u007f"), 3, sprsez.spr_u2156__u201C_("/\u0002\u0015\u0005\u0002\t9.\u0007\u001f\u0003"), 2);
        spr_u2019_ = new sprdjba(sprhsaa.spr_u2156__u201C_("XtBsU\u007fN\u007f_~"), 4, sprsez.spr_u2156__u201C_("%\b\u001f\u000f\b\u00033#\u0002\u0002"), 3);
        spr_u203C_ = new sprdjba(sprhsaa.spr_u2156__u201C_("uDnBsU\u007fN\u007f_~"), 5, sprsez.spr_u2156__u201C_(")\u0019\u0012\u001f\u000f\b\u00033#\u0002\u0002"), 4);
        spr_u2026_ = new sprdjba(sprhsaa.spr_u2156__u201C_("{SuG\u007f"), 6, sprsez.spr_u2156__u201C_("'\u000e\t\u001a\u0003"), 5);
        spr_u2022_ = new sprdjba(sprhsaa.spr_u2156__u201C_("xTv^m"), 7, sprsez.spr_u2156__u201C_("$\t\n\u0003\u0011"), 6);
        spr_u00AE_ = new sprdjba(sprhsaa.spr_u2156__u201C_("]\u007fWn"), 8, "Left", 7);
        spr_u2031_ = new sprdjba(sprsez.spr_u2156__u201C_("4%!$2"), 9, "Right", 8);
        sprdjba[] sprdjbaArray = new sprdjba[10];
        sprdjbaArray[0] = spr_u2021_;
        sprdjbaArray[1] = spr_u2020_;
        sprdjbaArray[2] = spr_u201D_;
        sprdjbaArray[3] = spr_u00B6_;
        sprdjbaArray[4] = spr_u2019_;
        sprdjbaArray[5] = spr_u203C_;
        sprdjbaArray[6] = spr_u2026_;
        sprdjbaArray[7] = spr_u2022_;
        sprdjbaArray[8] = spr_u00AE_;
        sprdjbaArray[9] = spr_u2031_;
        spr_u2018_ = sprdjbaArray;
    }

    public static sprdjba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprdjba.class, name);
    }

    public static sprdjba[] values() {
        return (sprdjba[])spr_u2018_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00A9_;
    }
}

