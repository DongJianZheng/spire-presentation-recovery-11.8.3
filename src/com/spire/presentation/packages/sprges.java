/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprksa
 *  com.spire.presentation.packages.sprkyz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprksa;
import com.spire.presentation.packages.sprkyz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprges
extends recovery.build.EnumBase<sprges> {
    public static final /* enum */ sprges spr_u201C_;
    public static final /* enum */ sprges spr_u2018_;
    private static final /* synthetic */ sprges[] spr_u2020_;
    public static final /* enum */ sprges spr_u2026_;
    public static final /* enum */ sprges spr_u203C_;
    private int spr_u201D_;
    private String spr_u2031_;

    public static sprges spr_u00B6__u2557_(long value) {
        int a;
        sprges[] a2 = sprges.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprksa.spr_u2156__u201C_("+EEB\u0004\\\u0000\n\u0011B\fYEY\u001cG\u0007E\tE\u0002S1S\u0015O"));
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprges valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprges.class, name);
    }

    public static sprges[] values() {
        return (sprges[])spr_u2020_.clone();
    }

    private sprges(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    static {
        spr_u2018_ = new sprges(sprkyz.spr_u2156__u201C_("\u0004\u000e\u0006\n\u0015\u0007\u0014"), 0, "Default", -1);
        spr_u203C_ = new sprges(sprksa.spr_u2156__u201C_("y(k)f"), 1, sprkyz.spr_u2156__u201C_("\u0013&!',"), 0);
        spr_u2026_ = new sprges(sprksa.spr_u2156__u201C_("(o!c0g"), 2, sprkyz.spr_u2156__u201C_("\u0006%/)>-"), 1);
        spr_u201C_ = new sprges(sprksa.spr_u2156__u201C_("f$x\"o"), 3, sprkyz.spr_u2156__u201C_("\f*2,%"), 2);
        sprges[] sprgesArray = new sprges[4];
        sprgesArray[0] = spr_u2018_;
        sprgesArray[1] = spr_u203C_;
        sprgesArray[2] = spr_u2026_;
        sprgesArray[3] = spr_u201C_;
        spr_u2020_ = sprgesArray;
    }
}

