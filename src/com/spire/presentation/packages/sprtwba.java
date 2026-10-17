/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbfc
 *  com.spire.presentation.packages.sprljn
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbfc;
import com.spire.presentation.packages.sprljn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtwba
extends recovery.build.EnumBase<sprtwba> {
    public static final /* enum */ sprtwba spr_u201C_;
    private static final /* synthetic */ sprtwba[] spr_u2018_;
    public static final /* enum */ sprtwba spr_u2020_;
    public static final /* enum */ sprtwba spr_u2026_;
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprtwba spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    private sprtwba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprtwba[] values() {
        return (sprtwba[])spr_u2018_.clone();
    }

    static {
        spr_u2031_ = new sprtwba(sprbfc.spr_u2156__u201C_("DTWI["), 0, sprljn.spr_u2156__u201C_("'y4d8"), 0);
        spr_u201C_ = new sprtwba(sprbfc.spr_u2156__u201C_("UVTTUG"), 1, sprljn.spr_u2156__u201C_("x5y7x$"), 1);
        spr_u2026_ = new sprtwba(sprbfc.spr_u2156__u201C_("QV[G"), 2, sprljn.spr_u2156__u201C_("|5v$"), 2);
        spr_u2020_ = new sprtwba(sprbfc.spr_u2156__u201C_("GRC"), 3, sprljn.spr_u2156__u201C_("$\u007f "), 3);
        sprtwba[] sprtwbaArray = new sprtwba[4];
        sprtwbaArray[0] = spr_u2031_;
        sprtwbaArray[1] = spr_u201C_;
        sprtwbaArray[2] = spr_u2026_;
        sprtwbaArray[3] = spr_u2020_;
        spr_u2018_ = sprtwbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprtwba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtwba.class, name);
    }
}

