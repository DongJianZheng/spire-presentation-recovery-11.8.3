/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spreip
 *  com.spire.presentation.packages.sprpcba
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spreip;
import com.spire.presentation.packages.sprpcba;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprykba
extends recovery.build.EnumBase<sprykba> {
    public static final /* enum */ sprykba spr_u00B6_ = new sprykba("X", 0, "X", 0);
    private String spr_u201C_;
    private static final /* synthetic */ sprykba[] spr_u2018_;
    public static final /* enum */ sprykba spr_u2020_;
    public static final /* enum */ sprykba spr_u2026_;
    public static final /* enum */ sprykba spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprykba spr_u2031_;

    static {
        spr_u203C_ = new sprykba(spreip.spr_u2156__u201C_("x"), 1, sprpcba.spr_u2156__u201C_("S"), 1);
        spr_u2020_ = new sprykba(spreip.spr_u2156__u201C_("L\u0013"), 2, sprpcba.spr_u2156__u201C_("\u001a8"), 2);
        spr_u2026_ = new sprykba(spreip.spr_u2156__u201C_("M\u0013"), 3, sprpcba.spr_u2156__u201C_("\u001b8"), 3);
        spr_u2031_ = new sprykba(spreip.spr_u2156__u201C_("{"), 4, sprpcba.spr_u2156__u201C_("P"), 4);
        sprykba[] sprykbaArray = new sprykba[5];
        sprykbaArray[0] = spr_u00B6_;
        sprykbaArray[1] = spr_u203C_;
        sprykbaArray[2] = spr_u2020_;
        sprykbaArray[3] = spr_u2026_;
        sprykbaArray[4] = spr_u2031_;
        spr_u2018_ = sprykbaArray;
    }

    public static sprykba[] values() {
        return (sprykba[])spr_u2018_.clone();
    }

    public static sprykba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprykba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    private sprykba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u201D_ = value;
    }
}

