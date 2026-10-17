/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprato
 *  com.spire.presentation.packages.spruns
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprato;
import com.spire.presentation.packages.spruns;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprbhr
extends recovery.build.EnumBase<sprbhr> {
    private String spr_u2018_;
    public static final /* enum */ sprbhr spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprbhr spr_u203C_;
    private static final /* synthetic */ sprbhr[] spr_u201D_;
    public static final /* enum */ sprbhr spr_u2031_;

    public static sprbhr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprbhr.class, name);
    }

    public static sprbhr[] values() {
        return (sprbhr[])spr_u201D_.clone();
    }

    private sprbhr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2026_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    static {
        spr_u203C_ = new sprbhr(sprato.spr_u2156__u201C_("T\u000fT\u0005"), 0, spruns.spr_u2156__u201C_("- \r*"), 0);
        spr_u2020_ = new sprbhr(sprato.spr_u2156__u201C_("O\u0010E\u0012S\u0007R\u0014"), 1, spruns.spr_u2156__u201C_("6?<\u001d\n(\u000b;"), 1);
        spr_u2031_ = new sprbhr(sprato.spr_u2156__u201C_("\u0007H\u0001L\tN\u0019"), 2, spruns.spr_u2156__u201C_("\b\u0011.\u0015&\u00176"), 2);
        sprbhr[] sprbhrArray = new sprbhr[3];
        sprbhrArray[0] = spr_u203C_;
        sprbhrArray[1] = spr_u2020_;
        sprbhrArray[2] = spr_u2031_;
        spr_u201D_ = sprbhrArray;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }
}

