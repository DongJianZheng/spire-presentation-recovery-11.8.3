/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprpdo
 *  com.spire.presentation.packages.sprtcaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprpdo;
import com.spire.presentation.packages.sprtcaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprrpx
extends recovery.build.EnumBase<sprrpx> {
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprrpx spr_u203C_ = new sprrpx(sprpdo.spr_u2156__u201C_("\u000f^\u0005O"), 0, "Left", 0);
    public static final /* enum */ sprrpx spr_u201D_ = new sprrpx(sprtcaa.spr_u2156__u201C_("]4H5["), 1, "Right", 1);
    private static final /* synthetic */ sprrpx[] spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    private sprrpx(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprrpx valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprrpx.class, name);
    }

    public static sprrpx[] values() {
        return (sprrpx[])spr_u2031_.clone();
    }

    static {
        sprrpx[] sprrpxArray = new sprrpx[2];
        sprrpxArray[0] = spr_u203C_;
        sprrpxArray[1] = spr_u201D_;
        spr_u2031_ = sprrpxArray;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static sprrpx spr_u232C__u2584_(long value) {
        int a;
        sprrpx[] a2 = sprrpx.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprpdo.spr_u2156__u201C_("\rtcs\"m&;7s*hch:v!t/t$b\u0017b3~"));
    }
}

