/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjqc
 *  com.spire.presentation.packages.sprppr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjqc;
import com.spire.presentation.packages.sprppr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprbor
extends recovery.build.EnumBase<sprbor> {
    private String spr_u2019_;
    public static final /* enum */ sprbor spr_u00B6_;
    private static final /* synthetic */ sprbor[] spr_u201C_;
    public static final /* enum */ sprbor spr_u2018_;
    public static final /* enum */ sprbor spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprbor spr_u203C_;
    public static final /* enum */ sprbor spr_u201D_;
    public static final /* enum */ sprbor spr_u2031_;

    public static sprbor spr_u3180__u253F_(long value) {
        int a;
        sprbor[] a2 = sprbor.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprppr.spr_u2156__u201C_(")\u0018G\u001f\u0006\u0001\u0002W\u0013\u001f\u000e\u0004G\u0004\u001e\u001a\u0005\u0018\u000b\u0018\u0000\u000e3\u000e\u0017\u0012"));
    }

    public static sprbor valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprbor.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2019_;
    }

    public static sprbor[] values() {
        return (sprbor[])spr_u201C_.clone();
    }

    private sprbor(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2019_ = displayName;
        this.spr_u2026_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    static {
        spr_u201D_ = new sprbor(sprjqc.spr_u2156__u201C_("b<r,k"), 0, sprppr.spr_u2156__u201C_("2\u0016\u0002\u0006\u001b"), 0);
        spr_u203C_ = new sprbor(sprjqc.spr_u2156__u201C_("*u(f9b?x9o,i"), 1, sprppr.spr_u2156__u201C_(" \u0005\u0002\u0016\u0013\u0012\u0015(3\u001f\u0006\u0019"), 1);
        spr_u2020_ = new sprbor(sprjqc.spr_u2156__u201C_("*u(f9b?x9o,i2h?x(v8f!x9h"), 2, sprppr.spr_u2156__u201C_(" \u0005\u0002\u0016\u0013\u0012\u0015(3\u001f\u0006\u001988\u0015(\"\u0006\u0012\u0016\u000b(3\u0018"), 2);
        spr_u00B6_ = new sprbor(sprjqc.spr_u2156__u201C_("k(t>x9o,i"), 3, sprppr.spr_u2156__u201C_(";\u0002\u0004\u0014(3\u001f\u0006\u0019"), 3);
        spr_u2031_ = new sprbor(sprjqc.spr_u2156__u201C_("k(t>x9o,i2h?x(v8f!x9h"), 4, sprppr.spr_u2156__u201C_(";\u0002\u0004\u0014(3\u001f\u0006\u001988\u0015(\"\u0006\u0012\u0016\u000b(3\u0018"), 4);
        spr_u2018_ = new sprbor(sprjqc.spr_u2156__u201C_("#h9x(v8f!x9h"), 5, sprppr.spr_u2156__u201C_(")\u0018\u0013(\"\u0006\u0012\u0016\u000b(3\u0018"), 5);
        sprbor[] sprborArray = new sprbor[6];
        sprborArray[0] = spr_u201D_;
        sprborArray[1] = spr_u203C_;
        sprborArray[2] = spr_u2020_;
        sprborArray[3] = spr_u00B6_;
        sprborArray[4] = spr_u2031_;
        sprborArray[5] = spr_u2018_;
        spr_u201C_ = sprborArray;
    }
}

