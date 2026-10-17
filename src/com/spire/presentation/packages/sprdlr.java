/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnro
 *  com.spire.presentation.packages.spruwf
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprnro;
import com.spire.presentation.packages.spruwf;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprdlr
extends recovery.build.EnumBase<sprdlr> {
    private int spr_u2019_;
    public static final /* enum */ sprdlr spr_u00B6_;
    public static final /* enum */ sprdlr spr_u201C_;
    private static final /* synthetic */ sprdlr[] spr_u2018_;
    public static final /* enum */ sprdlr spr_u2020_;
    public static final /* enum */ sprdlr spr_u2026_;
    public static final /* enum */ sprdlr spr_u203C_;
    public static final /* enum */ sprdlr spr_u201D_;
    private String spr_u2031_;

    private sprdlr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2019_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static sprdlr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprdlr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2019_;
    }

    static {
        spr_u2026_ = new sprdlr(sprnro.spr_u2156__u201C_("?g;"), 0, "Top", 0);
        spr_u201C_ = new sprdlr(spruwf.spr_u2156__u201C_("m\u0003{\u0018`\u0001"), 1, "Bottom", 1);
        spr_u2020_ = new sprdlr(sprnro.spr_u2156__u201C_("d.n?"), 2, "Left", 2);
        spr_u201D_ = new sprdlr(spruwf.spr_u2156__u201C_("\u001ef\u000bg\u0018"), 3, "Right", 3);
        spr_u00B6_ = new sprdlr(sprnro.spr_u2156__u201C_("(m%|.z4k#a'l9m%"), 4, spruwf.spr_u2156__u201C_("\u000fJ\"[)]\u0013l$F K>J\""), 4);
        spr_u203C_ = new sprdlr(sprnro.spr_u2156__u201C_("k.f?m9w/m8k.f/i%|8"), 5, spruwf.spr_u2156__u201C_("l)A8J>p\bJ?L)A(N\"[?"), 5);
        sprdlr[] sprdlrArray = new sprdlr[6];
        sprdlrArray[0] = spr_u2026_;
        sprdlrArray[1] = spr_u201C_;
        sprdlrArray[2] = spr_u2020_;
        sprdlrArray[3] = spr_u201D_;
        sprdlrArray[4] = spr_u00B6_;
        sprdlrArray[5] = spr_u203C_;
        spr_u2018_ = sprdlrArray;
    }

    public static sprdlr[] values() {
        return (sprdlr[])spr_u2018_.clone();
    }
}

