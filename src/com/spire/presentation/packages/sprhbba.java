/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprrkf
 *  com.spire.presentation.packages.sprvrb
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprrkf;
import com.spire.presentation.packages.sprvrb;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhbba
extends recovery.build.EnumBase<sprhbba> {
    public static final /* enum */ sprhbba spr_u2020_ = new sprhbba(sprrkf.spr_u2156__u201C_("#}3p z/x"), 0, sprvrb.spr_u2156__u201C_("Lq\\\\ov`t"), 0);
    private String spr_u2026_;
    public static final /* enum */ sprhbba spr_u203C_ = new sprhbba(sprrkf.spr_u2156__u201C_("|\"l8z!v"), 1, sprvrb.spr_u2156__u201C_("Pm@Wvnz"), 1);
    private int spr_u201D_;
    private static final /* synthetic */ sprhbba[] spr_u2031_;

    public static sprhbba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhbba.class, name);
    }

    static {
        sprhbba[] sprhbbaArray = new sprhbba[2];
        sprhbbaArray[0] = spr_u2020_;
        sprhbbaArray[1] = spr_u203C_;
        spr_u2031_ = sprhbbaArray;
    }

    private sprhbba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u201D_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprhbba[] values() {
        return (sprhbba[])spr_u2031_.clone();
    }
}

