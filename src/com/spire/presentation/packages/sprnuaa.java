/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprrnm
 *  com.spire.presentation.packages.sprtwn
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprrnm;
import com.spire.presentation.packages.sprtwn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprnuaa
extends recovery.build.EnumBase<sprnuaa> {
    private int spr_u2018_;
    private static final /* synthetic */ sprnuaa[] spr_u2020_;
    public static final /* enum */ sprnuaa spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprnuaa spr_u201D_;
    public static final /* enum */ sprnuaa spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprnuaa[] values() {
        return (sprnuaa[])spr_u2020_.clone();
    }

    static {
        spr_u201D_ = new sprnuaa(sprtwn.spr_u2156__u201C_("\u0016P\u0007Y\u0011S\u0014"), 0, sprrnm.spr_u2156__u201C_("VvG_qut"), 0);
        spr_u2026_ = new sprnuaa(sprtwn.spr_u2156__u201C_("\u000bW\u0019O\u001d"), 1, sprrnm.spr_u2156__u201C_("Kqyi}"), 1);
        spr_u2031_ = new sprnuaa(sprtwn.spr_u2156__u201C_("P\u000fQ\u0007Y\u0011S\u0014"), 2, sprrnm.spr_u2156__u201C_("VowG_qut"), 2);
        sprnuaa[] sprnuaaArray = new sprnuaa[3];
        sprnuaaArray[0] = spr_u201D_;
        sprnuaaArray[1] = spr_u2026_;
        sprnuaaArray[2] = spr_u2031_;
        spr_u2020_ = sprnuaaArray;
    }

    public static sprnuaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprnuaa.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    private sprnuaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2018_ = value;
    }
}

