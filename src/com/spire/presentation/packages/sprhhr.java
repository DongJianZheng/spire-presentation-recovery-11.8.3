/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcwda
 *  com.spire.presentation.packages.sprsrp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcwda;
import com.spire.presentation.packages.sprsrp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhhr
extends recovery.build.EnumBase<sprhhr> {
    public static final /* enum */ sprhhr spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ sprhhr spr_u2020_;
    public static final /* enum */ sprhhr spr_u2026_;
    public static final /* enum */ sprhhr spr_u203C_;
    private int spr_u201D_;
    private static final /* synthetic */ sprhhr[] spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprhhr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhhr.class, name);
    }

    static {
        spr_u203C_ = new sprhhr(sprsrp.spr_u2156__u201C_("\u0002c\u0006s\u001ai\u0010x"), 0, sprcwda.spr_u2156__u201C_("mGIwuM_\\"), 0);
        spr_u2020_ = new sprhhr(sprsrp.spr_u2156__u201C_("x\u0019|\t~\u001fk\u001ex"), 1, sprcwda.spr_u2156__u201C_("|VXfzPOQ\\"), 1);
        spr_u201C_ = new sprhhr(sprsrp.spr_u2156__u201C_("n\u0019x\u0002c\u001bs\u001ai\u0010x"), 2, sprcwda.spr_u2156__u201C_("jV\\MGTwuM_\\"), 2);
        spr_u2026_ = new sprhhr(sprsrp.spr_u2156__u201C_("\u0014c\u0002x\u0019a\t~\u001fk\u001ex"), 3, sprcwda.spr_u2156__u201C_("{GM\\VEfzPOQ\\"), 3);
        sprhhr[] sprhhrArray = new sprhhr[4];
        sprhhrArray[0] = spr_u203C_;
        sprhhrArray[1] = spr_u2020_;
        sprhhrArray[2] = spr_u201C_;
        sprhhrArray[3] = spr_u2026_;
        spr_u2031_ = sprhhrArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    private sprhhr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprhhr[] values() {
        return (sprhhr[])spr_u2031_.clone();
    }
}

