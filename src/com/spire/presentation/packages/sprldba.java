/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhsaa
 *  com.spire.presentation.packages.sprznj
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhsaa;
import com.spire.presentation.packages.sprznj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprldba
extends recovery.build.EnumBase<sprldba> {
    private String spr_u2018_;
    public static final /* enum */ sprldba spr_u2020_;
    public static final /* enum */ sprldba spr_u2026_;
    public static final /* enum */ sprldba spr_u203C_;
    private int spr_u201D_;
    private static final /* synthetic */ sprldba[] spr_u2031_;

    public static sprldba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprldba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    private sprldba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprldba[] values() {
        return (sprldba[])spr_u2031_.clone();
    }

    static {
        spr_u2026_ = new sprldba(sprhsaa.spr_u2156__u201C_("_uCwPv"), 0, "Normal", 0);
        spr_u203C_ = new sprldba(sprznj.spr_u2156__u201C_("]@ZBK^]I"), 1, sprhsaa.spr_u2156__u201C_("TWsUbIt^"), 1);
        spr_u2020_ = new sprldba(sprznj.spr_u2156__u201C_("KEYIWZ]I"), 2, sprhsaa.spr_u2156__u201C_("BRp^~Mt^"), 2);
        sprldba[] sprldbaArray = new sprldba[3];
        sprldbaArray[0] = spr_u2026_;
        sprldbaArray[1] = spr_u203C_;
        sprldbaArray[2] = spr_u2020_;
        spr_u2031_ = sprldbaArray;
    }
}

