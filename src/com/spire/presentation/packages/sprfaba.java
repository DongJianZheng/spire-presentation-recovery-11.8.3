/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprato
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprtsn
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprato;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprtsn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprfaba
extends recovery.build.EnumBase<sprfaba> {
    public static final /* enum */ sprfaba spr_u2021_;
    public static final /* enum */ sprfaba spr_u2022_;
    public static final /* enum */ sprfaba spr_u00AE_;
    public static final /* enum */ sprfaba spr_u00A9_;
    private String spr_u2019_;
    public static final /* enum */ sprfaba spr_u00B6_;
    public static final /* enum */ sprfaba spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprfaba spr_u2020_;
    public static final /* enum */ sprfaba spr_u2026_;
    private static final /* synthetic */ sprfaba[] spr_u203C_;
    public static final /* enum */ sprfaba spr_u201D_;
    public static final /* enum */ sprfaba spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2019_;
    }

    private sprfaba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2019_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprfaba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprfaba.class, name);
    }

    public static sprfaba spr_u2590__u322E__u20DE_(long value) {
        int a;
        sprfaba[] a2 = sprfaba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprato.spr_u2156__u201C_("T/:({6\u007f`n(s3:3n2s.}\u0001v)}.w%t4"));
    }

    static {
        spr_u2031_ = new sprfaba(sprtsn.spr_u2156__u201C_("tOdNxW"), 0, sprato.spr_u2156__u201C_("Y5i4u-"), 0);
        spr_u2022_ = new sprfaba(sprtsn.spr_u2156__u201C_("cUgE{_qN"), 1, sprato.spr_u2156__u201C_("N/j\u001fV%|4"), 1);
        spr_u00B6_ = new sprfaba(sprtsn.spr_u2156__u201C_("NxJ"), 2, "Top", 2);
        spr_u2020_ = new sprfaba(sprato.spr_u2156__u201C_("\u0014U\u0010E\u0012S\u0007R\u0014"), 3, sprtsn.spr_u2156__u201C_("NXjhH^}_n"), 3);
        spr_u2026_ = new sprfaba(sprato.spr_u2156__u201C_("\u0012S\u0007R\u0014"), 4, "Right", 4);
        spr_u00AE_ = new sprfaba(sprtsn.spr_u2156__u201C_("uUcNxWhH~]\u007fN"), 5, sprato.spr_u2156__u201C_("X/n4u-E\u0012s'r4"), 5);
        spr_u201C_ = new sprfaba(sprtsn.spr_u2156__u201C_("uUcNxW"), 6, "Bottom", 6);
        spr_u2021_ = new sprfaba(sprato.spr_u2156__u201C_("\u0002U\u0014N\u000fW\u001fV\u0005\\\u0014"), 7, sprtsn.spr_u2156__u201C_("XXnCuZE{\u007fQn"), 7);
        spr_u201D_ = new sprfaba(sprato.spr_u2156__u201C_("V\u0005\\\u0014"), 8, "Left", 8);
        spr_u00A9_ = new sprfaba(sprtsn.spr_u2156__u201C_("yUy_"), 9, sprato.spr_u2156__u201C_("T/t%"), 9);
        sprfaba[] sprfabaArray = new sprfaba[10];
        sprfabaArray[0] = spr_u2031_;
        sprfabaArray[1] = spr_u2022_;
        sprfabaArray[2] = spr_u00B6_;
        sprfabaArray[3] = spr_u2020_;
        sprfabaArray[4] = spr_u2026_;
        sprfabaArray[5] = spr_u00AE_;
        sprfabaArray[6] = spr_u201C_;
        sprfabaArray[7] = spr_u2021_;
        sprfabaArray[8] = spr_u201D_;
        sprfabaArray[9] = spr_u00A9_;
        spr_u203C_ = sprfabaArray;
    }

    public static sprfaba[] values() {
        return (sprfaba[])spr_u203C_.clone();
    }
}

