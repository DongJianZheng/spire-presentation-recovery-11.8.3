/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprlik
 *  com.spire.presentation.packages.sprvnd
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprlik;
import com.spire.presentation.packages.sprvnd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprqpr
extends recovery.build.EnumBase<sprqpr> {
    private static final /* synthetic */ sprqpr[] spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprqpr spr_u203C_ = new sprqpr(sprlik.spr_u2156__u201C_("\u00195\u000f.\u00147"), 0, "Bottom", 0);
    public static final /* enum */ sprqpr spr_u201D_ = new sprqpr(sprvnd.spr_u2156__u201C_("i%m"), 1, "Top", 1);
    private String spr_u2031_;

    private sprqpr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprqpr[] values() {
        return (sprqpr[])spr_u2020_.clone();
    }

    static {
        sprqpr[] sprqprArray = new sprqpr[2];
        sprqprArray[0] = spr_u203C_;
        sprqprArray[1] = spr_u201D_;
        spr_u2020_ = sprqprArray;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static sprqpr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprqpr.class, name);
    }
}

