/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprged
 *  com.spire.presentation.packages.sprppr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprged;
import com.spire.presentation.packages.sprppr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjdba
extends recovery.build.EnumBase<sprjdba> {
    public static final /* enum */ sprjdba spr_u201C_;
    private static final /* synthetic */ sprjdba[] spr_u2018_;
    public static final /* enum */ sprjdba spr_u2020_;
    public static final /* enum */ sprjdba spr_u2026_;
    private String spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprjdba spr_u2031_;

    static {
        spr_u2020_ = new sprjdba(sprged.spr_u2156__u201C_("HTH^"), 0, sprppr.spr_u2156__u201C_(")\u0018\t\u0012"), 0);
        spr_u201C_ = new sprjdba(sprged.spr_u2156__u201C_("IINH_"), 1, sprppr.spr_u2156__u201C_("%\b\u0002\t\u0013"), 1);
        spr_u2031_ = new sprjdba(sprged.spr_u2156__u201C_("YCMCW"), 2, sprppr.spr_u2156__u201C_("5\u0002\u0001\u0002\u001b"), 2);
        spr_u2026_ = new sprjdba(sprged.spr_u2156__u201C_("VOOCI"), 3, sprppr.spr_u2156__u201C_(":\u000e\u0003\u0002\u0005"), 3);
        sprjdba[] sprjdbaArray = new sprjdba[4];
        sprjdbaArray[0] = spr_u2020_;
        sprjdbaArray[1] = spr_u201C_;
        sprjdbaArray[2] = spr_u2031_;
        sprjdbaArray[3] = spr_u2026_;
        spr_u2018_ = sprjdbaArray;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    private sprjdba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprjdba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjdba.class, name);
    }

    public static sprjdba[] values() {
        return (sprjdba[])spr_u2018_.clone();
    }
}

