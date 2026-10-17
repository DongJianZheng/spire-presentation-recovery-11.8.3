/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdin
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprgny
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdin;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprgny;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
final class sprtlr
extends recovery.build.EnumBase<sprtlr> {
    public static final /* enum */ sprtlr spr_u00B6_;
    public static final /* enum */ sprtlr spr_u201C_;
    private String spr_u2018_;
    private static final /* synthetic */ sprtlr[] spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprtlr spr_u203C_;
    public static final /* enum */ sprtlr spr_u201D_;
    public static final /* enum */ sprtlr spr_u2031_;

    public static sprtlr[] values() {
        return (sprtlr[])spr_u2020_.clone();
    }

    public static sprtlr spr_u2531__u253E_(long value) {
        int a;
        sprtlr[] a2 = sprtlr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprgny.spr_u2156__u201C_("B\u0000,\u0007m\u0019iOx\u0007e\u001c,\u001cu\u0002n\u0000`\u0000k\u0016X\u0016|\n"));
    }

    static {
        spr_u2031_ = new sprtlr(sprdin.spr_u2156__u201C_("}\u0012g\u0015p\u0019"), 0, sprgny.spr_u2156__u201C_("E\u0001\u007f\u0006h\n"), 0);
        spr_u201C_ = new sprtlr(sprdin.spr_u2156__u201C_("x\u0019r\b"), 1, "Left", 1);
        spr_u203C_ = new sprtlr(sprgny.spr_u2156__u201C_("=E(D;"), 2, "Right", 16);
        spr_u201D_ = new sprtlr(sprdin.spr_u2156__u201C_("v\u0013`\b{\u0011"), 3, "Bottom", 256);
        spr_u00B6_ = new sprtlr(sprgny.spr_u2156__u201C_(";C?"), 4, "Top", 4096);
        sprtlr[] sprtlrArray = new sprtlr[5];
        sprtlrArray[0] = spr_u2031_;
        sprtlrArray[1] = spr_u201C_;
        sprtlrArray[2] = spr_u203C_;
        sprtlrArray[3] = spr_u201D_;
        sprtlrArray[4] = spr_u00B6_;
        spr_u2020_ = sprtlrArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    private sprtlr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprtlr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtlr.class, name);
    }
}
