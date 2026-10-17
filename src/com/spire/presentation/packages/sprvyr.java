/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbgaa
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprezh
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbgaa;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprezh;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprvyr
extends recovery.build.EnumBase<sprvyr> {
    public static final /* enum */ sprvyr spr_u00B6_;
    private int spr_u201C_;
    public static final /* enum */ sprvyr spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprvyr spr_u2026_;
    public static final /* enum */ sprvyr spr_u203C_;
    public static final /* enum */ sprvyr spr_u201D_;
    private static final /* synthetic */ sprvyr[] spr_u2031_;

    private sprvyr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201C_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    static {
        spr_u201D_ = new sprvyr(sprezh.spr_u2156__u201C_("F[SAJOSGD"), 0, sprbgaa.spr_u2156__u201C_("\u0018a-{4u-}:"), 0);
        spr_u203C_ = new sprvyr(sprezh.spr_u2156__u201C_("SAW"), 1, "Top", 1);
        spr_u2026_ = new sprvyr(sprbgaa.spr_u2156__u201C_("W\u001cZ\rQ\u000b"), 2, sprezh.spr_u2156__u201C_("Mb`sku"), 2);
        spr_u2018_ = new sprvyr(sprbgaa.spr_u2156__u201C_("V\u0016@\r[\u0014"), 3, "Bottom", 3);
        spr_u00B6_ = new sprvyr(sprezh.spr_u2156__u201C_("LF]BBN@B"), 4, sprbgaa.spr_u2156__u201C_("V8g<x0z<"), 4);
        sprvyr[] sprvyrArray = new sprvyr[5];
        sprvyrArray[0] = spr_u201D_;
        sprvyrArray[1] = spr_u203C_;
        sprvyrArray[2] = spr_u2026_;
        sprvyrArray[3] = spr_u2018_;
        sprvyrArray[4] = spr_u00B6_;
        spr_u2031_ = sprvyrArray;
    }

    public static sprvyr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprvyr.class, name);
    }

    public static sprvyr[] values() {
        return (sprvyr[])spr_u2031_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public static sprvyr spr_u222E__u2545_(long value) {
        int a;
        sprvyr[] a2 = sprvyr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprezh.spr_u2156__u201C_("@h.ooqk'zogt.twjlhbhi~Z~~b"));
    }
}

