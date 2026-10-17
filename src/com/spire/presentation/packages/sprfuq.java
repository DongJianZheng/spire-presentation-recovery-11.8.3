/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhml
 *  com.spire.presentation.packages.sprmdj
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhml;
import com.spire.presentation.packages.sprmdj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprfuq
extends recovery.build.EnumBase<sprfuq> {
    private int spr_u201C_;
    public static final /* enum */ sprfuq spr_u2018_;
    public static final /* enum */ sprfuq spr_u2020_;
    private static final /* synthetic */ sprfuq[] spr_u2026_;
    public static final /* enum */ sprfuq spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprfuq spr_u2031_;

    static {
        spr_u2020_ = new sprfuq(sprmdj.spr_u2156__u201C_("5\u0002\u0004\t\u0006\u0005\u000e\t\u0004"), 0, sprhml.spr_u2156__u201C_("'\u0006\u0016\r\u0014\u0001\u001c\r\u0016"), 0);
        spr_u203C_ = new sprfuq(sprmdj.spr_u2156__u201C_("!\u0019\u0014\u0003?*\t\u0000\f3)\u0002\u0013\u0018\u0012\u0019\u0003\u0018\t\u0003\u000e"), 1, sprhml.spr_u2156__u201C_("3\u001d\u0006\u0007-.\u001b\u0004\u001e7;\u0006\u0001\u001c\u0000\u001d\u0011\u001c\u001b\u0007\u001c"), 1);
        spr_u2031_ = new sprfuq(sprmdj.spr_u2156__u201C_("%\u0002\u0003\u0003\u0004\u0005\u000e\u000b?%\u0014\t\r"), 2, sprhml.spr_u2156__u201C_("7\u0006\u0011\u0007\u0016\u0001\u001c\u000f-!\u0006\r\u001f"), 2);
        spr_u2018_ = new sprfuq(sprmdj.spr_u2156__u201C_("0??<\u0012\u0003\u0003\t\u0004\u0019\u0012\t?%\u0014\t\r"), 3, sprhml.spr_u2156__u201C_("\";-8\u0000\u0007\u0011\r\u0016\u001d\u0000\r-!\u0006\r\u001f"), 3);
        sprfuq[] sprfuqArray = new sprfuq[4];
        sprfuqArray[0] = spr_u2020_;
        sprfuqArray[1] = spr_u203C_;
        sprfuqArray[2] = spr_u2031_;
        sprfuqArray[3] = spr_u2018_;
        spr_u2026_ = sprfuqArray;
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public static sprfuq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprfuq.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprfuq[] values() {
        return (sprfuq[])spr_u2026_.clone();
    }

    private sprfuq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u201C_ = value;
    }
}

