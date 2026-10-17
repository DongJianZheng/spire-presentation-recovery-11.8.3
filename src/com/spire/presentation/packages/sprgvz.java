/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprqxn
 *  com.spire.presentation.packages.sprvxja
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprqxn;
import com.spire.presentation.packages.sprvxja;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprgvz
extends recovery.build.EnumBase<sprgvz> {
    public static final /* enum */ sprgvz spr_u2019_;
    private String spr_u00B6_;
    public static final /* enum */ sprgvz spr_u201C_;
    public static final /* enum */ sprgvz spr_u2018_;
    public static final /* enum */ sprgvz spr_u2020_;
    public static final /* enum */ sprgvz spr_u2026_;
    public static final /* enum */ sprgvz spr_u203C_;
    private static final /* synthetic */ sprgvz[] spr_u201D_;
    private int spr_u2031_;

    static {
        spr_u2020_ = new sprgvz(sprvxja.spr_u2156__u201C_("JTHP[]Z"), 0, "Default", 0);
        spr_u203C_ = new sprgvz(sprqxn.spr_u2156__u201C_("\bt\b~"), 1, sprvxja.spr_u2156__u201C_("_a\u007fk"), 1);
        spr_u2018_ = new sprgvz(sprqxn.spr_u2156__u201C_("x\u0005r\u0012o\u0019\b"), 2, sprvxja.spr_u2156__u201C_("MRGEZN="), 2);
        spr_u2026_ = new sprgvz(sprqxn.spr_u2156__u201C_("x\u0005r\u0012o\u0019\u000f"), 3, sprvxja.spr_u2156__u201C_("MRGEZN:"), 3);
        spr_u2019_ = new sprgvz(sprqxn.spr_u2156__u201C_("w\u001cl"), 4, sprvxja.spr_u2156__u201C_("BKY"), 4);
        spr_u201C_ = new sprgvz(sprqxn.spr_u2156__u201C_("i\n~"), 5, sprvxja.spr_u2156__u201C_("\\]K"), 5);
        sprgvz[] sprgvzArray = new sprgvz[6];
        sprgvzArray[0] = spr_u2020_;
        sprgvzArray[1] = spr_u203C_;
        sprgvzArray[2] = spr_u2018_;
        sprgvzArray[3] = spr_u2026_;
        sprgvzArray[4] = spr_u2019_;
        sprgvzArray[5] = spr_u201C_;
        spr_u201D_ = sprgvzArray;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public static sprgvz[] values() {
        return (sprgvz[])spr_u201D_.clone();
    }

    private sprgvz(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprgvz valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprgvz.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }
}

