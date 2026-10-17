/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbgaa
 *  com.spire.presentation.packages.sprcty
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbgaa;
import com.spire.presentation.packages.sprcty;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprefba
extends recovery.build.EnumBase<sprefba> {
    public static final /* enum */ sprefba spr_u2019_;
    private int spr_u00B6_;
    private static final /* synthetic */ sprefba[] spr_u201C_;
    public static final /* enum */ sprefba spr_u2018_;
    public static final /* enum */ sprefba spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprefba spr_u203C_;
    public static final /* enum */ sprefba spr_u201D_;
    public static final /* enum */ sprefba spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    private sprefba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u00B6_ = value;
    }

    public static sprefba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprefba.class, name);
    }

    static {
        spr_u2031_ = new sprefba(sprbgaa.spr_u2156__u201C_("\u001cL\t[\u0017Q\u0017@\u0010U\u0015"), 0, sprcty.spr_u2156__u201C_("\u001e<++5!502%7"), 0);
        spr_u2019_ = new sprefba(sprbgaa.spr_u2156__u201C_("X\u0010Z\u001cU\u000b"), 1, sprcty.spr_u2156__u201C_("\b2*>%)"), 1);
        spr_u2018_ = new sprefba(sprbgaa.spr_u2156__u201C_("\u0015[\u001eU\u000b]\r\\\u0014]\u001a"), 2, sprcty.spr_u2156__u201C_("\u0017+<%)-/,6-8"), 2);
        spr_u203C_ = new sprefba(sprbgaa.spr_u2156__u201C_("Y\u0016B\u0010Z\u001eK\u0018B\u001cF\u0018S\u001c"), 3, sprcty.spr_u2156__u201C_("\t422*<\u001b\u001a2>6:#>"), 3);
        spr_u201D_ = new sprefba(sprbgaa.spr_u2156__u201C_("D\u0016X\u0000Z\u0016Y\u0010U\u0015"), 4, sprcty.spr_u2156__u201C_("\u00144(\"*4)2%7"), 4);
        spr_u2020_ = new sprefba(sprbgaa.spr_u2156__u201C_("\t[\u000eQ\u000b"), 5, sprcty.spr_u2156__u201C_("\u000b+,!)"), 5);
        sprefba[] sprefbaArray = new sprefba[6];
        sprefbaArray[0] = spr_u2031_;
        sprefbaArray[1] = spr_u2019_;
        sprefbaArray[2] = spr_u2018_;
        sprefbaArray[3] = spr_u203C_;
        sprefbaArray[4] = spr_u201D_;
        sprefbaArray[5] = spr_u2020_;
        spr_u201C_ = sprefbaArray;
    }

    public int spr_u2540_() {
        return this.spr_u00B6_;
    }

    public static sprefba[] values() {
        return (sprefba[])spr_u201C_.clone();
    }
}

