/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprqok
 *  com.spire.presentation.packages.sprxyy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprqok;
import com.spire.presentation.packages.sprxyy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprxoaa
extends recovery.build.EnumBase<sprxoaa> {
    public static final /* enum */ sprxoaa spr_u2018_ = new sprxoaa(sprqok.spr_u2156__u201C_("-?<#7\",;&"), 0, sprxyy.spr_u2156__u201C_("~LopDQ_HU"), 0);
    private static final /* synthetic */ sprxoaa[] spr_u2020_;
    public static final /* enum */ sprxoaa spr_u2026_ = new sprxoaa(sprqok.spr_u2156__u201C_("08\" &"), 1, sprxyy.spr_u2156__u201C_("cKQSU"), 1);
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprxoaa spr_u2031_ = new sprxoaa(sprqok.spr_u2156__u201C_("?4><#7\",;&"), 2, sprxyy.spr_u2156__u201C_("lGMopDQ_HU"), 2);

    public static sprxoaa[] values() {
        return (sprxoaa[])spr_u2020_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    static {
        sprxoaa[] sprxoaaArray = new sprxoaa[3];
        sprxoaaArray[0] = spr_u2018_;
        sprxoaaArray[1] = spr_u2026_;
        sprxoaaArray[2] = spr_u2031_;
        spr_u2020_ = sprxoaaArray;
    }

    private sprxoaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprxoaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprxoaa.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }
}

