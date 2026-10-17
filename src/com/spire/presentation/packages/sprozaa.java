/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjjaa
 *  com.spire.presentation.packages.spruip
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprjjaa;
import com.spire.presentation.packages.spruip;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprozaa
extends recovery.build.EnumBase<sprozaa> {
    public static final /* enum */ sprozaa spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprozaa spr_u2026_;
    private static final /* synthetic */ sprozaa[] spr_u203C_;
    public static final /* enum */ sprozaa spr_u201D_;
    private int spr_u2031_;

    public static sprozaa[] values() {
        return (sprozaa[])spr_u203C_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    static {
        spr_u201D_ = new sprozaa(sprjjaa.spr_u2156__u201C_("9+$9"), 0, spruip.spr_u2156__u201C_("zdGv"), 1);
        spr_u2026_ = new sprozaa(sprjjaa.spr_u2156__u201C_("0%3>59"), 1, spruip.spr_u2156__u201C_("sjPqVv"), 2);
        spr_u2018_ = new sprozaa(sprjjaa.spr_u2156__u201C_("38+/9"), 2, spruip.spr_u2156__u201C_("\\[dLv"), 3);
        sprozaa[] sprozaaArray = new sprozaa[3];
        sprozaaArray[0] = spr_u201D_;
        sprozaaArray[1] = spr_u2026_;
        sprozaaArray[2] = spr_u2018_;
        spr_u203C_ = sprozaaArray;
    }

    public static sprozaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprozaa.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    private sprozaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2031_ = value;
    }
}

