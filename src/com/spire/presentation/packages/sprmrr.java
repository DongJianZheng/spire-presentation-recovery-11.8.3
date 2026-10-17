/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spraxz
 *  com.spire.presentation.packages.sprdin
 *  com.spire.presentation.packages.sprdmia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spraxz;
import com.spire.presentation.packages.sprdin;
import com.spire.presentation.packages.sprdmia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmrr
extends recovery.build.EnumBase<sprmrr> {
    public static final /* enum */ sprmrr spr_u00B6_;
    public static final /* enum */ sprmrr spr_u201C_;
    public static final /* enum */ sprmrr spr_u2018_;
    public static final /* enum */ sprmrr spr_u2020_;
    private static final /* synthetic */ sprmrr[] spr_u2026_;
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprmrr spr_u2031_;

    public static sprmrr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmrr.class, name);
    }

    public static sprmrr spr_u3027__u253F_(long value) {
        int a;
        sprmrr[] a2 = sprmrr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprdin.spr_u2156__u201C_("z3\u00144U*Q|@4]/\u0014/M1V3X3S%`%D9"));
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    static {
        spr_u201C_ = new sprmrr(spraxz.spr_u2156__u201C_("\u001fx\u0019~\u001ew\u0010"), 0, sprdin.spr_u2156__u201C_("\u0014U2S5Z;"), 0);
        spr_u2031_ = new sprmrr(spraxz.spr_u2156__u201C_("\u001ew\u001em\u001ex\u001b"), 1, sprdin.spr_u2156__u201C_("\u0015Z5@5U0"), 1);
        spr_u2018_ = new sprmrr(spraxz.spr_u2156__u201C_("u\u0012\u007f\u0003"), 2, "Left", 2);
        spr_u00B6_ = new sprmrr(sprdin.spr_u2156__u201C_("\u000e}\u001b|\b"), 3, "Right", 3);
        spr_u2020_ = new sprmrr(spraxz.spr_u2156__u201C_("j\u0003x\u0019}\u0016k\u0013"), 4, sprdin.spr_u2156__u201C_("g(U2P=F8"), 4);
        sprmrr[] sprmrrArray = new sprmrr[5];
        sprmrrArray[0] = spr_u201C_;
        sprmrrArray[1] = spr_u2031_;
        sprmrrArray[2] = spr_u2018_;
        sprmrrArray[3] = spr_u00B6_;
        sprmrrArray[4] = spr_u2020_;
        spr_u2026_ = sprmrrArray;
    }

    private sprmrr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprmrr[] values() {
        return (sprmrr[])spr_u2026_.clone();
    }
}

