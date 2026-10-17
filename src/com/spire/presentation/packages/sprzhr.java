/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprrmo
 *  com.spire.presentation.packages.sprtcaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprrmo;
import com.spire.presentation.packages.sprtcaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprzhr
extends recovery.build.EnumBase<sprzhr> {
    private int spr_u2020_;
    private String spr_u2026_;
    private static final /* synthetic */ sprzhr[] spr_u203C_;
    public static final /* enum */ sprzhr spr_u201D_;
    public static final /* enum */ sprzhr spr_u2031_;

    public static sprzhr[] values() {
        return (sprzhr[])spr_u203C_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public static sprzhr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprzhr.class, name);
    }

    static {
        spr_u2031_ = new sprzhr(sprrmo.spr_u2156__u201C_("Y\u0011O\u0015"), 0, sprtcaa.spr_u2156__u201C_(".{\u0018\u007f"), 0);
        spr_u201D_ = new sprzhr(sprrmo.spr_u2156__u201C_("\u0016^\u0004I\u000e"), 1, sprtcaa.spr_u2156__u201C_("\\\tn\u001ed"), 1);
        sprzhr[] sprzhrArray = new sprzhr[2];
        sprzhrArray[0] = spr_u2031_;
        sprzhrArray[1] = spr_u201D_;
        spr_u203C_ = sprzhrArray;
    }

    private sprzhr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2020_ = value;
    }
}

