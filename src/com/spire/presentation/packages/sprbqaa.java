/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfap
 *  com.spire.presentation.packages.sprmbea
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprfap;
import com.spire.presentation.packages.sprmbea;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprbqaa
extends recovery.build.EnumBase<sprbqaa> {
    private int spr_u2020_;
    public static final /* enum */ sprbqaa spr_u2026_;
    private static final /* synthetic */ sprbqaa[] spr_u203C_;
    public static final /* enum */ sprbqaa spr_u201D_;
    private String spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    static {
        spr_u201D_ = new sprbqaa(sprfap.spr_u2156__u201C_("~uzz"), 0, sprmbea.spr_u2156__u201C_("nJJE"), 0);
        spr_u2026_ = new sprbqaa(sprfap.spr_u2156__u201C_("{qrpvf"), 1, sprmbea.spr_u2156__u201C_("kNBOFY"), 1);
        sprbqaa[] sprbqaaArray = new sprbqaa[2];
        sprbqaaArray[0] = spr_u201D_;
        sprbqaaArray[1] = spr_u2026_;
        spr_u203C_ = sprbqaaArray;
    }

    public static sprbqaa[] values() {
        return (sprbqaa[])spr_u203C_.clone();
    }

    private sprbqaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2020_ = value;
    }

    public static sprbqaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprbqaa.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }
}

