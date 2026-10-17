/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprgraa
 *  com.spire.presentation.packages.spryno
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprgraa;
import com.spire.presentation.packages.spryno;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprevaa
extends recovery.build.EnumBase<sprevaa> {
    public static final /* enum */ sprevaa spr_u2020_;
    private static final /* synthetic */ sprevaa[] spr_u2026_;
    private String spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprevaa spr_u2031_;

    static {
        spr_u2031_ = new sprevaa(sprgraa.spr_u2156__u201C_("RxHpDkM}O\u007f"), 0, spryno.spr_u2156__u201C_("@*z\"v\u0019_/}-"), 1);
        spr_u2020_ = new sprevaa(sprgraa.spr_u2156__u201C_("TfMkM}O\u007f"), 1, spryno.spr_u2156__u201C_("F\u0014_\u0019_/}-"), 2);
        sprevaa[] sprevaaArray = new sprevaa[2];
        sprevaaArray[0] = spr_u2031_;
        sprevaaArray[1] = spr_u2020_;
        spr_u2026_ = sprevaaArray;
    }

    private sprevaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprevaa[] values() {
        return (sprevaa[])spr_u2026_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprevaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprevaa.class, name);
    }
}

