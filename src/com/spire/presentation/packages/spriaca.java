/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprdwy
 *  com.spire.presentation.packages.sprrhf
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprdwy;
import com.spire.presentation.packages.sprrhf;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spriaca
extends recovery.build.EnumBase<spriaca> {
    private String spr_u2020_;
    private int spr_u2026_;
    private static final /* synthetic */ spriaca[] spr_u203C_;
    public static final /* enum */ spriaca spr_u201D_ = new spriaca(sprdwy.spr_u2156__u201C_(" \u00180"), 0, sprrhf.spr_u2156__u201C_("\u00115!"), 0);
    public static final /* enum */ spriaca spr_u2031_ = new spriaca(sprdwy.spr_u2156__u201C_("\u001a-\u00157\u0014,"), 1, sprrhf.spr_u2156__u201C_("\u0017<8&9="), 1);

    static {
        spriaca[] spriacaArray = new spriaca[2];
        spriacaArray[0] = spr_u201D_;
        spriacaArray[1] = spr_u2031_;
        spr_u203C_ = spriacaArray;
    }

    public static spriaca spr_u251A__u3028_(int value) {
        int a;
        spriaca[] a2 = spriaca.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprdwy.spr_u2156__u201C_("\u0017\ry\n8\u0014<B-\n0\u0011y\u0011 \u000f;\r5\r>\u001b\r\u001b)\u0007"));
    }

    public static spriaca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spriaca.class, name);
    }

    private spriaca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static spriaca[] values() {
        return (spriaca[])spr_u203C_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }
}

