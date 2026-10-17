/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprawba
 *  com.spire.presentation.packages.sprcmp
 *  com.spire.presentation.packages.sprdmia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprawba;
import com.spire.presentation.packages.sprcmp;
import com.spire.presentation.packages.sprdmia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spryoaa
extends recovery.build.EnumBase<spryoaa> {
    public static final /* enum */ spryoaa spr_u201C_;
    private static final /* synthetic */ spryoaa[] spr_u2018_;
    public static final /* enum */ spryoaa spr_u2020_;
    private String spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ spryoaa spr_u201D_;
    public static final /* enum */ spryoaa spr_u2031_;

    private spryoaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u203C_ = value;
    }

    public static spryoaa[] values() {
        return (spryoaa[])spr_u2018_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    static {
        spr_u2031_ = new spryoaa(sprcmp.spr_u2156__u201C_("H\u0019R\u001eO\u0018A"), 0, sprawba.spr_u2156__u201C_("/\u001e\u0015\u0019\b\u001f\u0006"), 0);
        spr_u2020_ = new spryoaa(sprcmp.spr_u2156__u201C_("B\u001fK"), 1, sprawba.spr_u2156__u201C_("%\u0018\f"), 1);
        spr_u201D_ = new spryoaa(sprcmp.spr_u2156__u201C_("N\u001fB\u0013Y\u0019H\tE\u001aO\u0015M"), 2, sprawba.spr_u2156__u201C_(")\u0018\u0005\u0014>>\u000f.\"\u001d\b\u0012\n"), 2);
        spr_u201C_ = new spryoaa(sprcmp.spr_u2156__u201C_("\u001eO\u0012C"), 3, sprawba.spr_u2156__u201C_("9\b\u0015\u0004"), 3);
        spryoaa[] spryoaaArray = new spryoaa[4];
        spryoaaArray[0] = spr_u2031_;
        spryoaaArray[1] = spr_u2020_;
        spryoaaArray[2] = spr_u201D_;
        spryoaaArray[3] = spr_u201C_;
        spr_u2018_ = spryoaaArray;
    }

    public static spryoaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spryoaa.class, name);
    }

    public static spryoaa spr_u2505__u3180_(long value) {
        int a;
        spryoaa[] a2 = spryoaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprcmp.spr_u2156__u201C_("\u0018ivn7p3&\"n?uvu\"t?h1G:o1h;c8r"));
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }
}

