/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprisda
 *  com.spire.presentation.packages.sprtiha
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprisda;
import com.spire.presentation.packages.sprtiha;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprwvaa
extends recovery.build.EnumBase<sprwvaa> {
    public static final /* enum */ sprwvaa spr_u2020_ = new sprwvaa(sprisda.spr_u2156__u201C_("\r6\u0000-\u00077\u001b<"), 0, sprtiha.spr_u2156__u201C_("wiZr]hAc"), 0);
    private String spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprwvaa spr_u201D_ = new sprwvaa(sprisda.spr_u2156__u201C_("8\f6\u001c-"), 1, sprtiha.spr_u2156__u201C_("GViFr"), 1);
    private static final /* synthetic */ sprwvaa[] spr_u2031_;

    public static sprwvaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprwvaa.class, name);
    }

    static {
        sprwvaa[] sprwvaaArray = new sprwvaa[2];
        sprwvaaArray[0] = spr_u2020_;
        sprwvaaArray[1] = spr_u201D_;
        spr_u2031_ = sprwvaaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    private sprwvaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u203C_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static sprwvaa[] values() {
        return (sprwvaa[])spr_u2031_.clone();
    }
}

