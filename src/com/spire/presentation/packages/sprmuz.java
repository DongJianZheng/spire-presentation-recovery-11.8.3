/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfpf
 *  com.spire.presentation.packages.sprver
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprfpf;
import com.spire.presentation.packages.sprver;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmuz
extends recovery.build.EnumBase<sprmuz> {
    private static final /* synthetic */ sprmuz[] spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprmuz spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprmuz spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static sprmuz valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmuz.class, name);
    }

    private sprmuz(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2026_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    static {
        spr_u2031_ = new sprmuz(sprfpf.spr_u2156__u201C_("S\u0006E\u001d2w"), 0, sprver.spr_u2156__u201C_("t4B\u000f\u0015e"), 0);
        spr_u203C_ = new sprmuz(sprfpf.spr_u2156__u201C_("\u0012G\u0004\\\u0003\\s\\\u0000"), 1, sprver.spr_u2156__u201C_("\u0000@6{\u0011{a{2"), 1);
        sprmuz[] sprmuzArray = new sprmuz[2];
        sprmuzArray[0] = spr_u2031_;
        sprmuzArray[1] = spr_u203C_;
        spr_u2020_ = sprmuzArray;
    }

    public static sprmuz[] values() {
        return (sprmuz[])spr_u2020_.clone();
    }
}

