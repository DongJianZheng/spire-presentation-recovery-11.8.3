/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprpzy
 *  com.spire.presentation.packages.sprvfo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprpzy;
import com.spire.presentation.packages.sprvfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprkwz
extends recovery.build.EnumBase<sprkwz> {
    private int spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprkwz spr_u203C_;
    private static final /* synthetic */ sprkwz[] spr_u201D_;
    public static final /* enum */ sprkwz spr_u2031_;

    static {
        spr_u2031_ = new sprkwz(sprpzy.spr_u2156__u201C_("d\tp"), 0, sprvfo.spr_u2156__u201C_("a)U"), 0);
        spr_u203C_ = new sprkwz(sprpzy.spr_u2156__u201C_("\u001d~\u000bz\u001eg"), 1, sprvfo.spr_u2156__u201C_("\u001d[+_>B"), 1);
        sprkwz[] sprkwzArray = new sprkwz[2];
        sprkwzArray[0] = spr_u2031_;
        sprkwzArray[1] = spr_u203C_;
        spr_u201D_ = sprkwzArray;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public static sprkwz valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprkwz.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    private sprkwz(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2020_ = value;
    }

    public static sprkwz[] values() {
        return (sprkwz[])spr_u201D_.clone();
    }
}

