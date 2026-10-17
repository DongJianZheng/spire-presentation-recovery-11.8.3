/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprndda
 *  com.spire.presentation.packages.spryky
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprndda;
import com.spire.presentation.packages.spryky;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprgdba
extends recovery.build.EnumBase<sprgdba> {
    public static final /* enum */ sprgdba spr_u201C_ = new sprgdba(spryky.spr_u2156__u201C_("9\u0017:\u00008\u0017\"b"), 0, sprndda.spr_u2156__u201C_("frEeGr}'"), 0);
    public static final /* enum */ sprgdba spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprgdba spr_u2026_;
    private static final /* synthetic */ sprgdba[] spr_u203C_;
    public static final /* enum */ sprgdba spr_u201D_;
    private int spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    private sprgdba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2031_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprgdba[] values() {
        return (sprgdba[])spr_u203C_.clone();
    }

    public static sprgdba spr_u25D1__u322E__u20DE_(long value) {
        int a;
        sprgdba[] a2 = sprgdba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprndda.spr_u2156__u201C_("lx\u0002\u007fCaG7V\u007fKd\u0002dVeKyEVN~EyOrLc"));
    }

    static {
        spr_u2026_ = new sprgdba(spryky.spr_u2156__u201C_("\u00168\u0015/\u00178\rDb"), 1, sprndda.spr_u2156__u201C_("SGpPrGH\u001b'"), 90);
        spr_u2018_ = new sprgdba(spryky.spr_u2156__u201C_("9\u0017:\u00008\u0017\"cEb"), 2, sprndda.spr_u2156__u201C_("frEeGr}&\u001a'"), 180);
        spr_u201D_ = new sprgdba(spryky.spr_u2156__u201C_("9\u0017:\u00008\u0017\"`Jb"), 3, sprndda.spr_u2156__u201C_("frEeGr}%\u0015'"), 270);
        sprgdba[] sprgdbaArray = new sprgdba[4];
        sprgdbaArray[0] = spr_u201C_;
        sprgdbaArray[1] = spr_u2026_;
        sprgdbaArray[2] = spr_u2018_;
        sprgdbaArray[3] = spr_u201D_;
        spr_u203C_ = sprgdbaArray;
    }

    public static sprgdba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprgdba.class, name);
    }
}

