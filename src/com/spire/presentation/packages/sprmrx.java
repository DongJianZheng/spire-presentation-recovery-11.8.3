/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spretz
 *  com.spire.presentation.packages.sprwyy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spretz;
import com.spire.presentation.packages.sprwyy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmrx
extends recovery.build.EnumBase<sprmrx> {
    public static final /* enum */ sprmrx spr_u2020_;
    public static final /* enum */ sprmrx spr_u2026_;
    private String spr_u203C_;
    private int spr_u201D_;
    private static final /* synthetic */ sprmrx[] spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    private sprmrx(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprmrx[] values() {
        return (sprmrx[])spr_u2031_.clone();
    }

    public static sprmrx valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmrx.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    static {
        spr_u2026_ = new sprmrx(sprwyy.spr_u2156__u201C_("gGbCl@g"), 0, spretz.spr_u2156__u201C_("j'O#A J"), 0);
        spr_u2020_ = new sprmrx(sprwyy.spr_u2156__u201C_("kK{OdAm"), 1, spretz.spr_u2156__u201C_("f+V/I!@"), 1);
        sprmrx[] sprmrxArray = new sprmrx[2];
        sprmrxArray[0] = spr_u2026_;
        sprmrxArray[1] = spr_u2020_;
        spr_u2031_ = sprmrxArray;
    }
}

