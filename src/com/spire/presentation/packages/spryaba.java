/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spretz
 *  com.spire.presentation.packages.sprvmp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spretz;
import com.spire.presentation.packages.sprvmp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spryaba
extends recovery.build.EnumBase<spryaba> {
    public static final /* enum */ spryaba spr_u201C_;
    public static final /* enum */ spryaba spr_u2018_;
    public static final /* enum */ spryaba spr_u2020_;
    private String spr_u2026_;
    private int spr_u203C_;
    private static final /* synthetic */ spryaba[] spr_u201D_;
    public static final /* enum */ spryaba spr_u2031_;

    private spryaba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u203C_ = value;
    }

    public static spryaba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spryaba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public static spryaba[] values() {
        return (spryaba[])spr_u201D_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    static {
        spr_u2031_ = new spryaba(spretz.spr_u2156__u201C_("\fa\u001af"), 0, sprvmp.spr_u2156__u201C_("\u0004324"), 0);
        spr_u2018_ = new spryaba(spretz.spr_u2156__u201C_("c\u0007`\u001b}"), 1, sprvmp.spr_u2156__u201C_("\u0011/23/"), 1);
        spr_u2020_ = new spryaba(spretz.spr_u2156__u201C_("\u0000a\u0000k"), 2, sprvmp.spr_u2156__u201C_("\b3(9"), 2);
        spr_u201C_ = new spryaba(spretz.spr_u2156__u201C_("\u001eb\u001b}"), 3, sprvmp.spr_u2156__u201C_("\u001603/"), 3);
        spryaba[] spryabaArray = new spryaba[4];
        spryabaArray[0] = spr_u2031_;
        spryabaArray[1] = spr_u2018_;
        spryabaArray[2] = spr_u2020_;
        spryabaArray[3] = spr_u201C_;
        spr_u201D_ = spryabaArray;
    }
}

