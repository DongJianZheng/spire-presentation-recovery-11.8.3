/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbgo
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprsdz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbgo;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprsdz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprxdba
extends recovery.build.EnumBase<sprxdba> {
    public static final /* enum */ sprxdba spr_u2021_;
    private String spr_u2022_;
    public static final /* enum */ sprxdba spr_u00AE_;
    public static final /* enum */ sprxdba spr_u00A9_;
    public static final /* enum */ sprxdba spr_u2019_;
    public static final /* enum */ sprxdba spr_u00B6_;
    public static final /* enum */ sprxdba spr_u201C_;
    public static final /* enum */ sprxdba spr_u2018_;
    public static final /* enum */ sprxdba spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprxdba spr_u203C_;
    private static final /* synthetic */ sprxdba[] spr_u201D_;
    public static final /* enum */ sprxdba spr_u2031_;

    static {
        spr_u00A9_ = new sprxdba(sprsdz.spr_u2156__u201C_("\"R2S.J"), 0, sprbgo.spr_u2156__u201C_("\u001eL.M2T"), 0);
        spr_u2021_ = new sprxdba(sprsdz.spr_u2156__u201C_("5H1X-B'S"), 1, sprbgo.spr_u2156__u201C_("\tV-f\u0011\\;M"), 1);
        spr_u2031_ = new sprxdba(sprsdz.spr_u2156__u201C_("S.W"), 2, "Top", 2);
        spr_u2020_ = new sprxdba(sprbgo.spr_u2156__u201C_("m\u0012i\u0002k\u0014~\u0015m"), 3, sprsdz.spr_u2156__u201C_("S\u000ew>U\b`\ts"), 3);
        spr_u00B6_ = new sprxdba(sprbgo.spr_u2156__u201C_("k\u0014~\u0015m"), 4, "Right", 4);
        spr_u2019_ = new sprxdba(sprsdz.spr_u2156__u201C_("#H5S.J>U(@)S"), 5, sprbgo.spr_u2156__u201C_("\u001fV)M2T\u0002k4^5M"), 5);
        spr_u2018_ = new sprxdba(sprsdz.spr_u2156__u201C_("#H5S.J"), 6, "Bottom", 6);
        spr_u00AE_ = new sprxdba(sprbgo.spr_u2156__u201C_("{\u0012m\tv\u0010f\u0011|\u001bm"), 7, sprsdz.spr_u2156__u201C_("E\u000es\u0015h\fX-b\u0007s"), 7);
        spr_u201C_ = new sprxdba(sprbgo.spr_u2156__u201C_("\u0011|\u001bm"), 8, "Left", 8);
        spr_u203C_ = new sprxdba(sprsdz.spr_u2156__u201C_("/H/B"), 9, sprbgo.spr_u2156__u201C_("\u0013V3\\"), 9);
        sprxdba[] sprxdbaArray = new sprxdba[10];
        sprxdbaArray[0] = spr_u00A9_;
        sprxdbaArray[1] = spr_u2021_;
        sprxdbaArray[2] = spr_u2031_;
        sprxdbaArray[3] = spr_u2020_;
        sprxdbaArray[4] = spr_u00B6_;
        sprxdbaArray[5] = spr_u2019_;
        sprxdbaArray[6] = spr_u2018_;
        sprxdbaArray[7] = spr_u00AE_;
        sprxdbaArray[8] = spr_u201C_;
        sprxdbaArray[9] = spr_u203C_;
        spr_u201D_ = sprxdbaArray;
    }

    private sprxdba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2022_ = displayName;
        this.spr_u2026_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2022_;
    }

    public static sprxdba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprxdba.class, name);
    }

    public static sprxdba[] values() {
        return (sprxdba[])spr_u201D_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static sprxdba spr_u322E__u20DE__u322D__u20DF_(long value) {
        int a;
        sprxdba[] a2 = sprxdba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprsdz.spr_u2156__u201C_("/hAo\u0000q\u0004'\u0015o\btAt\u0015u\bi\u0006F\rn\u0006i\fb\u000fs"));
    }
}

