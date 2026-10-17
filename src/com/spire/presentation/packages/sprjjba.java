/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprquo
 *  com.spire.presentation.packages.sprrob
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprquo;
import com.spire.presentation.packages.sprrob;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjjba
extends recovery.build.EnumBase<sprjjba> {
    private int spr_u2018_;
    private static final /* synthetic */ sprjjba[] spr_u2020_;
    public static final /* enum */ sprjjba spr_u2026_ = new sprjjba(sprquo.spr_u2156__u201C_("aaxhfjj"), 0, sprrob.spr_u2156__u201C_("\u0004J=C#A/"), 0);
    public static final /* enum */ sprjjba spr_u203C_;
    public static final /* enum */ sprjjba spr_u201D_;
    private String spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static sprjjba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjjba.class, name);
    }

    static {
        spr_u201D_ = new sprjjba(sprquo.spr_u2156__u201C_("|tngj"), 1, "Space", 1);
        spr_u203C_ = new sprjjba(sprrob.spr_u2156__u201C_("x\u0005}\u000e"), 2, sprquo.spr_u2156__u201C_("s@VK"), 2);
        sprjjba[] sprjjbaArray = new sprjjba[3];
        sprjjbaArray[0] = spr_u2026_;
        sprjjbaArray[1] = spr_u201D_;
        sprjjbaArray[2] = spr_u203C_;
        spr_u2020_ = sprjjbaArray;
    }

    private sprjjba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprjjba[] values() {
        return (sprjjba[])spr_u2020_.clone();
    }
}

