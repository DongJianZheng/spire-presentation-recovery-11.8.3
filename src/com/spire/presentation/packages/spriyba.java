/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhln
 *  com.spire.presentation.packages.sprseea
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhln;
import com.spire.presentation.packages.sprseea;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spriyba
extends recovery.build.EnumBase<spriyba> {
    public static final /* enum */ spriyba spr_u2018_;
    private String spr_u2020_;
    private static final /* synthetic */ spriyba[] spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ spriyba spr_u201D_;
    public static final /* enum */ spriyba spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    static {
        spr_u2031_ = new spriyba(sprseea.spr_u2156__u201C_(" $2<6"), 0, sprhln.spr_u2156__u201C_("Tafyb"), 0);
        spr_u201D_ = new spriyba(sprseea.spr_u2156__u201C_("?;-7#$"), 1, sprhln.spr_u2156__u201C_("Zohcfp"), 1);
        spr_u2018_ = new spriyba(sprseea.spr_u2156__u201C_("64'>&?:#="), 2, sprhln.spr_u2156__u201C_("Bqs{rznfi"), 2);
        spriyba[] spriybaArray = new spriyba[3];
        spriybaArray[0] = spr_u2031_;
        spriybaArray[1] = spr_u201D_;
        spriybaArray[2] = spr_u2018_;
        spr_u2026_ = spriybaArray;
    }

    public static spriyba[] values() {
        return (spriyba[])spr_u2026_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    private spriyba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u203C_ = value;
    }

    public static spriyba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spriyba.class, name);
    }
}

