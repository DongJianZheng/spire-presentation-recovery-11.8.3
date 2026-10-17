/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprlps
 *  com.spire.presentation.packages.sprofg
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprlps;
import com.spire.presentation.packages.sprofg;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprssaa
extends recovery.build.EnumBase<sprssaa> {
    public static final /* enum */ sprssaa spr_u201C_;
    private static final /* synthetic */ sprssaa[] spr_u2018_;
    public static final /* enum */ sprssaa spr_u2020_;
    private String spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprssaa spr_u201D_;
    public static final /* enum */ sprssaa spr_u2031_;

    public static sprssaa spr_u257E__u3180_(int value) {
        int a;
        sprssaa[] a2 = sprssaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprofg.spr_u2156__u201C_("]\u00073\u0000r\u001evHg\u0000z\u001b3\u001bg\u001az\u0006t)\u007f\u0001t\u0006~\r}\u001c"));
    }

    private sprssaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        spr_u2020_ = new sprssaa(sprlps.spr_u2156__u201C_("~utd"), 0, "Left", 0);
        spr_u2031_ = new sprssaa(sprofg.spr_u2156__u201C_("P-]<V:"), 1, sprlps.spr_u2156__u201C_("qU\\DWB"), 1);
        spr_u201C_ = new sprssaa(sprofg.spr_u2156__u201C_(":Z/[<"), 2, "Right", 2);
        spr_u201D_ = new sprssaa(sprlps.spr_u2156__u201C_("tws{}s|"), 3, sprofg.spr_u2156__u201C_(",v\u000bz\u0005r\u0004"), 3);
        sprssaa[] sprssaaArray = new sprssaa[4];
        sprssaaArray[0] = spr_u2020_;
        sprssaaArray[1] = spr_u2031_;
        sprssaaArray[2] = spr_u201C_;
        sprssaaArray[3] = spr_u201D_;
        spr_u2018_ = sprssaaArray;
    }

    public static sprssaa[] values() {
        return (sprssaa[])spr_u2018_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static sprssaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprssaa.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }
}

