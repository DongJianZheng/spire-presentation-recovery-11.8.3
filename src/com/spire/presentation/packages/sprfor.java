/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprgep
 *  com.spire.presentation.packages.sprwdj
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprgep;
import com.spire.presentation.packages.sprwdj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprfor
extends recovery.build.EnumBase<sprfor> {
    private static final /* synthetic */ sprfor[] spr_u00B6_;
    private String spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprfor spr_u2020_;
    public static final /* enum */ sprfor spr_u2026_;
    public static final /* enum */ sprfor spr_u203C_;
    public static final /* enum */ sprfor spr_u201D_;
    public static final /* enum */ sprfor spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public static sprfor valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprfor.class, name);
    }

    public static sprfor[] values() {
        return (sprfor[])spr_u00B6_.clone();
    }

    static {
        spr_u2026_ = new sprfor(sprgep.spr_u2156__u201C_("V#V)"), 0, sprwdj.spr_u2156__u201C_("\u0010<06"), 0);
        spr_u2020_ = new sprfor(sprgep.spr_u2156__u201C_("8W<"), 1, "Top", 1);
        spr_u2031_ = new sprfor(sprwdj.spr_u2156__u201C_("\u001c\u001c\n\u0007\u0011\u001e"), 2, "Bottom", 2);
        spr_u203C_ = new sprfor(sprgep.spr_u2156__u201C_("T)^8"), 3, "Left", 3);
        spr_u201D_ = new sprfor(sprwdj.spr_u2156__u201C_("\u0001\u0017\u0014\u0016\u0007"), 4, "Right", 4);
        sprfor[] sprforArray = new sprfor[5];
        sprforArray[0] = spr_u2026_;
        sprforArray[1] = spr_u2020_;
        sprforArray[2] = spr_u2031_;
        sprforArray[3] = spr_u203C_;
        sprforArray[4] = spr_u201D_;
        spr_u00B6_ = sprforArray;
    }

    private sprfor(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2018_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }
}

