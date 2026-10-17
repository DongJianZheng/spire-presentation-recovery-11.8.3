/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcvo
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.spreds
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcvo;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spreds;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprxpr
extends recovery.build.EnumBase<sprxpr> {
    public static final /* enum */ sprxpr spr_u2021_ = new sprxpr(spreds.spr_u2156__u201C_("\u007f>a>e'd"), 0, sprcvo.spr_u2156__u201C_("D_z_~F\u007f"), 0);
    public static final /* enum */ sprxpr spr_u2022_;
    private int spr_u00AE_;
    public static final /* enum */ sprxpr spr_u00A9_;
    public static final /* enum */ sprxpr spr_u2019_;
    public static final /* enum */ sprxpr spr_u00B6_;
    public static final /* enum */ sprxpr spr_u201C_;
    public static final /* enum */ sprxpr spr_u2018_;
    public static final /* enum */ sprxpr spr_u2020_;
    private static final /* synthetic */ sprxpr[] spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprxpr spr_u201D_;
    public static final /* enum */ sprxpr spr_u2031_;

    public static sprxpr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprxpr.class, name);
    }

    static {
        spr_u2031_ = new sprxpr(spreds.spr_u2156__u201C_("k>c=k$c?d/f5|5f"), 1, sprcvo.spr_u2156__u201C_("P_x\\pEx^\u007fn]TgT}"), 1);
        spr_u2020_ = new sprxpr(spreds.spr_u2156__u201C_("k>c=k$o/e>o"), 2, sprcvo.spr_u2156__u201C_("P_x\\pEtn^_t"), 2);
        spr_u2018_ = new sprxpr(spreds.spr_u2156__u201C_("h%f<o$y/o>k2f5n"), 3, sprcvo.spr_u2156__u201C_("SD}]tEbnT_pS}Tu"), 3);
        spr_u2019_ = new sprxpr(spreds.spr_u2156__u201C_("i8c<n/g1r"), 4, sprcvo.spr_u2156__u201C_("RYx]un\\Pi"), 4);
        spr_u201C_ = new sprxpr(spreds.spr_u2156__u201C_("3b9f4u x5l5x5d3o"), 5, sprcvo.spr_u2156__u201C_("ryX}UNacTwTcT\u007fRt"), 5);
        spr_u2022_ = new sprxpr(spreds.spr_u2156__u201C_("n9x5i$c?d"), 6, sprcvo.spr_u2156__u201C_("UXcTrEx^\u007f"), 6);
        spr_u00A9_ = new sprxpr(spreds.spr_u2156__u201C_("8c5x1x3b)u2x1d3b"), 7, sprcvo.spr_u2156__u201C_("yxTcPcRyHNscP\u007fRy"), 7);
        spr_u00B6_ = new sprxpr(spreds.spr_u2156__u201C_("?x7k>c*k$c?d1f/i8k\"~/k<m?x9~8g"), 8, sprcvo.spr_u2156__u201C_("~cVp_xKpEx^\u007fP}nRYpCenP]v^cXeY|"), 8);
        spr_u201D_ = new sprxpr(spreds.spr_u2156__u201C_("\"o#c*o/b1d4f5y"), 9, sprcvo.spr_u2156__u201C_("ctBxKtnYP\u007fU}Tb"), 9);
        sprxpr[] sprxprArray = new sprxpr[10];
        sprxprArray[0] = spr_u2021_;
        sprxprArray[1] = spr_u2031_;
        sprxprArray[2] = spr_u2020_;
        sprxprArray[3] = spr_u2018_;
        sprxprArray[4] = spr_u2019_;
        sprxprArray[5] = spr_u201C_;
        sprxprArray[6] = spr_u2022_;
        sprxprArray[7] = spr_u00A9_;
        sprxprArray[8] = spr_u00B6_;
        sprxprArray[9] = spr_u201D_;
        spr_u2026_ = sprxprArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprxpr[] values() {
        return (sprxpr[])spr_u2026_.clone();
    }

    public static sprxpr spr_u2020__u253F_(long value) {
        int a;
        sprxpr[] a2 = sprxpr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spreds.spr_u2156__u201C_(">EPB\u0011\\\u0015\n\u0004B\u0019YPY\tG\u0012E\u001cE\u0017S$S\u0000O"));
    }

    public int spr_u2540_() {
        return this.spr_u00AE_;
    }

    private sprxpr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u00AE_ = value;
    }
}

