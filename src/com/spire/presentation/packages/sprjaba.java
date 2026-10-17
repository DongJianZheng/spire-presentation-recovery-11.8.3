/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprboj
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprmpd
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprboj;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprmpd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjaba
extends recovery.build.EnumBase<sprjaba> {
    public static final /* enum */ sprjaba spr_u2018_;
    public static final /* enum */ sprjaba spr_u2020_;
    public static final /* enum */ sprjaba spr_u2026_;
    private String spr_u203C_;
    private int spr_u201D_;
    private static final /* synthetic */ sprjaba[] spr_u2031_;

    public static sprjaba[] values() {
        return (sprjaba[])spr_u2031_.clone();
    }

    public static sprjaba spr_u2120__u322C__u20DD_(long value) {
        int a;
        sprjaba[] a2 = sprjaba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprmpd.spr_u2156__u201C_("j@\u0004GEYA\u000fPGM\\\u0004\\P]MACnHFCAIJJ["));
    }

    static {
        spr_u2020_ = new sprjaba(sprboj.spr_u2156__u201C_("{^zKaM`^"), 0, sprmpd.spr_u2156__u201C_("w[VNMHL["), 0);
        spr_u2018_ = new sprjaba(sprboj.spr_u2156__u201C_("OdHg]"), 1, sprmpd.spr_u2156__u201C_("jHMKX"), 1);
        spr_u2026_ = new sprjaba(sprboj.spr_u2156__u201C_("I}X~O"), 2, sprmpd.spr_u2156__u201C_("lQ]RJ"), 2);
        sprjaba[] sprjabaArray = new sprjaba[3];
        sprjabaArray[0] = spr_u2020_;
        sprjabaArray[1] = spr_u2018_;
        sprjabaArray[2] = spr_u2026_;
        spr_u2031_ = sprjabaArray;
    }

    private sprjaba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprjaba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjaba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }
}

