/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprrze
 *  com.spire.presentation.packages.sprusc
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprrze;
import com.spire.presentation.packages.sprusc;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhkq
extends recovery.build.EnumBase<sprhkq> {
    public static final /* enum */ sprhkq spr_u201C_;
    public static final /* enum */ sprhkq spr_u2018_;
    private int spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprhkq spr_u203C_;
    public static final /* enum */ sprhkq spr_u201D_;
    private static final /* synthetic */ sprhkq[] spr_u2031_;

    public static sprhkq[] values() {
        return (sprhkq[])spr_u2031_.clone();
    }

    public static sprhkq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhkq.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    private sprhkq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2020_ = value;
    }

    static {
        spr_u201D_ = new sprhkq(sprrze.spr_u2156__u201C_("zXDX@AAi|BNBJ"), 0, sprusc.spr_u2156__u201C_(":c\u0004c\u0000z\u0001R<y\u000ey\n"), 0);
        spr_u201C_ = new sprhkq(sprrze.spr_u2156__u201C_("nELSARFXHi|BNBJ"), 1, sprusc.spr_u2156__u201C_(".~\fh\u0001i\u0006c\bR<y\u000ey\n"), 1);
        spr_u203C_ = new sprhkq(sprrze.spr_u2156__u201C_("rJELSARFXHi|BNBJ"), 2, sprusc.spr_u2156__u201C_("I\n~\fh\u0001i\u0006c\bR<y\u000ey\n"), 2);
        spr_u2018_ = new sprhkq(sprrze.spr_u2156__u201C_("pCW[i|BNBJ"), 3, sprusc.spr_u2156__u201C_("K\u0003l\u001bR<y\u000ey\n"), 3);
        sprhkq[] sprhkqArray = new sprhkq[4];
        sprhkqArray[0] = spr_u201D_;
        sprhkqArray[1] = spr_u201C_;
        sprhkqArray[2] = spr_u203C_;
        sprhkqArray[3] = spr_u2018_;
        spr_u2031_ = sprhkqArray;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }
}

