/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprovja
 *  com.spire.presentation.packages.sprqzz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprqzz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprikba
extends recovery.build.EnumBase<sprikba> {
    private int spr_u201C_;
    public static final /* enum */ sprikba spr_u2018_ = new sprikba(sprqzz.spr_u2156__u201C_(",\u000b \n<"), 0, sprovja.spr_u2156__u201C_("a=M<Q"), 0);
    private String spr_u2020_;
    public static final /* enum */ sprikba spr_u2026_ = new sprikba(sprqzz.spr_u2156__u201C_("\u0010!\n&\u001d*"), 1, sprovja.spr_u2156__u201C_("\u0006L<K+G"), 1);
    public static final /* enum */ sprikba spr_u203C_;
    public static final /* enum */ sprikba spr_u201D_;
    private static final /* synthetic */ sprikba[] spr_u2031_;

    static {
        spr_u201D_ = new sprikba(sprqzz.spr_u2156__u201C_("\u0017 \u0017*"), 2, sprovja.spr_u2156__u201C_("\u0001M!G"), 2);
        spr_u203C_ = new sprikba(sprqzz.spr_u2156__u201C_(" \f;\n&\u001d*"), 3, sprovja.spr_u2156__u201C_("m:V<K+G"), 3);
        sprikba[] sprikbaArray = new sprikba[4];
        sprikbaArray[0] = spr_u2018_;
        sprikbaArray[1] = spr_u2026_;
        sprikbaArray[2] = spr_u201D_;
        sprikbaArray[3] = spr_u203C_;
        spr_u2031_ = sprikbaArray;
    }

    public static sprikba[] values() {
        return (sprikba[])spr_u2031_.clone();
    }

    private sprikba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201C_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public static sprikba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprikba.class, name);
    }
}

