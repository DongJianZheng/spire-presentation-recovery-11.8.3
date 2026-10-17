/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbao
 *  com.spire.presentation.packages.sprzok
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbao;
import com.spire.presentation.packages.sprzok;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spruxaa
extends recovery.build.EnumBase<spruxaa> {
    private static final /* synthetic */ spruxaa[] spr_u201C_;
    public static final /* enum */ spruxaa spr_u2018_;
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ spruxaa spr_u203C_;
    public static final /* enum */ spruxaa spr_u201D_;
    public static final /* enum */ spruxaa spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    private spruxaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public static spruxaa[] values() {
        return (spruxaa[])spr_u201C_.clone();
    }

    public static spruxaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spruxaa.class, name);
    }

    static {
        spr_u2031_ = new spruxaa(sprbao.spr_u2156__u201C_("R%O9"), 0, sprzok.spr_u2156__u201C_("Ay|e"), 128);
        spr_u203C_ = new spruxaa(sprbao.spr_u2156__u201C_("-O?"), 1, sprzok.spr_u2156__u201C_("Q|c"), 260);
        spr_u2018_ = new spruxaa(sprbao.spr_u2156__u201C_("V4D\"H<K8"), 2, sprzok.spr_u2156__u201C_("Ehw^[`xd"), 261);
        spr_u201D_ = new spruxaa(sprbao.spr_u2156__u201C_("-O?Y;J<A."), 3, sprzok.spr_u2156__u201C_("Q|cJGy`rr"), 262);
        spruxaa[] spruxaaArray = new spruxaa[4];
        spruxaaArray[0] = spr_u2031_;
        spruxaaArray[1] = spr_u203C_;
        spruxaaArray[2] = spr_u2018_;
        spruxaaArray[3] = spr_u201D_;
        spr_u201C_ = spruxaaArray;
    }
}

