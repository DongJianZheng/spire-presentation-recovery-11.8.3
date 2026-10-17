/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjvm
 *  com.spire.presentation.packages.sprvan
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprjvm;
import com.spire.presentation.packages.sprvan;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmhr
extends recovery.build.EnumBase<sprmhr> {
    public static final /* enum */ sprmhr spr_u201C_;
    private int spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprmhr spr_u2026_;
    public static final /* enum */ sprmhr spr_u203C_;
    private static final /* synthetic */ sprmhr[] spr_u201D_;
    public static final /* enum */ sprmhr spr_u2031_;

    public static sprmhr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmhr.class, name);
    }

    private sprmhr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2018_ = value;
    }

    static {
        spr_u203C_ = new sprmhr(sprvan.spr_u2156__u201C_("mUl@wFvU"), 0, sprjvm.spr_u2156__u201C_("q\u0012P\u0007K\u0001J\u0012"), 0);
        spr_u2031_ = new sprmhr(sprvan.spr_u2156__u201C_("|DpE"), 1, sprjvm.spr_u2156__u201C_("`\u0003L\u0002"), 1);
        spr_u2026_ = new sprmhr(sprvan.spr_u2156__u201C_("BkShD"), 2, sprjvm.spr_u2156__u201C_("%W\u0014T\u0003"), 2);
        spr_u201C_ = new sprmhr(sprvan.spr_u2156__u201C_("rNpFaBkShD"), 3, sprjvm.spr_u2156__u201C_("n\tL\u0001}%W\u0014T\u0003"), 3);
        sprmhr[] sprmhrArray = new sprmhr[4];
        sprmhrArray[0] = spr_u203C_;
        sprmhrArray[1] = spr_u2031_;
        sprmhrArray[2] = spr_u2026_;
        sprmhrArray[3] = spr_u201C_;
        spr_u201D_ = sprmhrArray;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprmhr[] values() {
        return (sprmhr[])spr_u201D_.clone();
    }
}

