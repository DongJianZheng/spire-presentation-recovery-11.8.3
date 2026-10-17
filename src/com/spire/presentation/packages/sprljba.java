/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdtd
 *  com.spire.presentation.packages.sprhln
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdtd;
import com.spire.presentation.packages.sprhln;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprljba
extends recovery.build.EnumBase<sprljba> {
    private static final /* synthetic */ sprljba[] spr_u201C_;
    public static final /* enum */ sprljba spr_u2018_;
    public static final /* enum */ sprljba spr_u2020_;
    public static final /* enum */ sprljba spr_u2026_;
    public static final /* enum */ sprljba spr_u203C_;
    private String spr_u201D_;
    private int spr_u2031_;

    public static sprljba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprljba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprljba[] values() {
        return (sprljba[])spr_u201C_.clone();
    }

    static {
        spr_u2026_ = new sprljba(sprhln.spr_u2156__u201C_("OULBVT@C"), 0, sprdtd.spr_u2156__u201C_("NyMnWxAo"), -1);
        spr_u203C_ = new sprljba(sprhln.spr_u2156__u201C_("LIMXFAVDAF@IVT@C"), 1, sprdtd.spr_u2156__u201C_("MeLtGmWh@jAeWxAo"), -2);
        spr_u2018_ = new sprljba(sprhln.spr_u2156__u201C_("THSVT@C"), 2, sprdtd.spr_u2156__u201C_("xI\u007fWxAo"), -3);
        spr_u2020_ = new sprljba(sprhln.spr_u2156__u201C_("DTHSVT@C"), 3, sprdtd.spr_u2156__u201C_("ExI\u007fWxAo"), -4);
        sprljba[] sprljbaArray = new sprljba[4];
        sprljbaArray[0] = spr_u2026_;
        sprljbaArray[1] = spr_u203C_;
        sprljbaArray[2] = spr_u2018_;
        sprljbaArray[3] = spr_u2020_;
        spr_u201C_ = sprljbaArray;
    }

    private sprljba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }
}

