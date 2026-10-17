/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spraaea
 *  com.spire.presentation.packages.sprdgk
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spraaea;
import com.spire.presentation.packages.sprdgk;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprnwaa
extends recovery.build.EnumBase<sprnwaa> {
    private static final /* synthetic */ sprnwaa[] spr_u2018_;
    public static final /* enum */ sprnwaa spr_u2020_;
    public static final /* enum */ sprnwaa spr_u2026_;
    private String spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprnwaa spr_u2031_;

    public static sprnwaa[] values() {
        return (sprnwaa[])spr_u2018_.clone();
    }

    private sprnwaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        spr_u2031_ = new sprnwaa(spraaea.spr_u2156__u201C_("\u0004 \u0012:\u0019XtQ"), 0, sprdgk.spr_u2156__u201C_("R]dGO\u0005\"\f"), 0);
        spr_u2020_ = new sprnwaa(spraaea.spr_u2156__u201C_("\u0004 \u0012:\u0019X\u007f["), 1, sprdgk.spr_u2156__u201C_("R]dGO\u0005)\u0006"), 1);
        spr_u2026_ = new sprnwaa(spraaea.spr_u2156__u201C_("\u0004 \u0012:\u0019[s_"), 2, sprdgk.spr_u2156__u201C_("R]dGO\u0006%\u0002"), 2);
        sprnwaa[] sprnwaaArray = new sprnwaa[3];
        sprnwaaArray[0] = spr_u2031_;
        sprnwaaArray[1] = spr_u2020_;
        sprnwaaArray[2] = spr_u2026_;
        spr_u2018_ = sprnwaaArray;
    }

    public static sprnwaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprnwaa.class, name);
    }
}
