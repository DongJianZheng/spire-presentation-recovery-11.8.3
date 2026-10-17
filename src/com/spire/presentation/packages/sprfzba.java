/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprqbz
 *  com.spire.presentation.packages.sprtar
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprqbz;
import com.spire.presentation.packages.sprtar;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprfzba
extends recovery.build.EnumBase<sprfzba> {
    private static final /* synthetic */ sprfzba[] spr_u2020_;
    public static final /* enum */ sprfzba spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprfzba spr_u201D_;
    private String spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static sprfzba[] values() {
        return (sprfzba[])spr_u2020_.clone();
    }

    public static sprfzba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprfzba.class, name);
    }

    static {
        spr_u201D_ = new sprfzba(sprtar.spr_u2156__u201C_("@u[e]"), 0, sprqbz.spr_u2156__u201C_("/\u0000\u0014\u0010\u0012"), 0);
        spr_u2026_ = new sprfzba(sprtar.spr_u2156__u201C_("FnAe]"), 1, sprqbz.spr_u2156__u201C_(")\u001b\u000e\u0010\u0012"), 1);
        sprfzba[] sprfzbaArray = new sprfzba[2];
        sprfzbaArray[0] = spr_u201D_;
        sprfzbaArray[1] = spr_u2026_;
        spr_u2020_ = sprfzbaArray;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    private sprfzba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }
}

