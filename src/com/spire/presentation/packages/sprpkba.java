/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprukz
 *  com.spire.presentation.packages.sprvzs
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprukz;
import com.spire.presentation.packages.sprvzs;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprpkba
extends recovery.build.EnumBase<sprpkba> {
    private String spr_u201C_;
    public static final /* enum */ sprpkba spr_u2018_;
    public static final /* enum */ sprpkba spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprpkba spr_u203C_;
    public static final /* enum */ sprpkba spr_u201D_;
    private static final /* synthetic */ sprpkba[] spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    static {
        spr_u2020_ = new sprpkba(sprvzs.spr_u2156__u201C_("\u001b'\u001b-"), 0, sprukz.spr_u2156__u201C_("\u001aB:H"), 0);
        spr_u201D_ = new sprpkba(sprvzs.spr_u2156__u201C_("\u00069\u0000)\u0007-"), 1, sprukz.spr_u2156__u201C_("\u0007\\!L&H"), 1);
        spr_u2018_ = new sprpkba(sprvzs.spr_u2156__u201C_(":\u001a=\u001b,"), 2, sprukz.spr_u2156__u201C_("\u007f;X:I"), 2);
        spr_u203C_ = new sprpkba(sprvzs.spr_u2156__u201C_("\u0013$\u0014<"), 3, sprukz.spr_u2156__u201C_("\u0012A5Y"), 3);
        sprpkba[] sprpkbaArray = new sprpkba[4];
        sprpkbaArray[0] = spr_u2020_;
        sprpkbaArray[1] = spr_u201D_;
        sprpkbaArray[2] = spr_u2018_;
        sprpkbaArray[3] = spr_u203C_;
        spr_u2031_ = sprpkbaArray;
    }

    private sprpkba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprpkba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprpkba.class, name);
    }

    public static sprpkba[] values() {
        return (sprpkba[])spr_u2031_.clone();
    }
}

