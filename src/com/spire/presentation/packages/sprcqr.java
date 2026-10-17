/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfto
 *  com.spire.presentation.packages.sprhcaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprfto;
import com.spire.presentation.packages.sprhcaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprcqr
extends recovery.build.EnumBase<sprcqr> {
    private String spr_u2020_;
    public static final /* enum */ sprcqr spr_u2026_ = new sprcqr(sprhcaa.spr_u2156__u201C_("u\u0017w\u0013k\u0002"), 0, sprfto.spr_u2156__u201C_("T0v4j%"), 0);
    private int spr_u203C_;
    public static final /* enum */ sprcqr spr_u201D_ = new sprcqr(sprhcaa.spr_u2156__u201C_("\u0005l\u0014i\u001fk\u0011"), 1, sprfto.spr_u2156__u201C_("\u0002m3h8j6"), 1);
    private static final /* synthetic */ sprcqr[] spr_u2031_;

    public static sprcqr[] values() {
        return (sprcqr[])spr_u2031_.clone();
    }

    private sprcqr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprcqr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprcqr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    static {
        sprcqr[] sprcqrArray = new sprcqr[2];
        sprcqrArray[0] = spr_u2026_;
        sprcqrArray[1] = spr_u201D_;
        spr_u2031_ = sprcqrArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }
}

