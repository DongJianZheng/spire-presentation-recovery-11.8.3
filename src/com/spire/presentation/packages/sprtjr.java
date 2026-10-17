/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprkbb
 *  com.spire.presentation.packages.sprned
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprkbb;
import com.spire.presentation.packages.sprned;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtjr
extends recovery.build.EnumBase<sprtjr> {
    private static final /* synthetic */ sprtjr[] spr_u2020_;
    public static final /* enum */ sprtjr spr_u2026_;
    public static final /* enum */ sprtjr spr_u203C_;
    private String spr_u201D_;
    private int spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    static {
        spr_u203C_ = new sprtjr(sprkbb.spr_u2156__u201C_("l7h=|7"), 0, sprned.spr_u2156__u201C_("\u0003~'t3~"), 0);
        spr_u2026_ = new sprtjr(sprkbb.spr_u2156__u201C_("3h&k "), 1, sprned.spr_u2156__u201C_("Z'o$i"), 1);
        sprtjr[] sprtjrArray = new sprtjr[2];
        sprtjrArray[0] = spr_u203C_;
        sprtjrArray[1] = spr_u2026_;
        spr_u2020_ = sprtjrArray;
    }

    private sprtjr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprtjr[] values() {
        return (sprtjr[])spr_u2020_.clone();
    }

    public static sprtjr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtjr.class, name);
    }
}

