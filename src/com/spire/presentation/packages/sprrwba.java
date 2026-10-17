/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjpm
 *  com.spire.presentation.packages.sprreaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjpm;
import com.spire.presentation.packages.sprreaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprrwba
extends recovery.build.EnumBase<sprrwba> {
    private static final /* synthetic */ sprrwba[] spr_u2020_;
    public static final /* enum */ sprrwba spr_u2026_;
    public static final /* enum */ sprrwba spr_u203C_;
    private int spr_u201D_;
    private String spr_u2031_;

    static {
        spr_u203C_ = new sprrwba(sprjpm.spr_u2156__u201C_("\u0016X\u0003P\u0016L\u0016F\u000fV\u0004T\u0012W\u0012T\u000eT"), 0, sprreaa.spr_u2156__u201C_("\"\u0007\u0017\u000f\u0002\u0013\u00029;\t0+\u0006\b\u0006\u000b\u001a\u000b"), 0);
        spr_u2026_ = new sprrwba(sprjpm.spr_u2156__u201C_("\u0016P\u0015P\u0016L\u0016F\u000fV\u0004T\u001aA\u0012T\u000eT"), 1, sprreaa.spr_u2156__u201C_("\"\u000f\u0001\u000f\u0002\u0013\u00029;\t0+\u000e\u001e\u0006\u000b\u001a\u000b"), 1);
        sprrwba[] sprrwbaArray = new sprrwba[2];
        sprrwbaArray[0] = spr_u203C_;
        sprrwbaArray[1] = spr_u2026_;
        spr_u2020_ = sprrwbaArray;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    private sprrwba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprrwba spr_u258C__u3027_(int value) {
        int a;
        sprrwba[] a2 = sprrwba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprjpm.spr_u2156__u201C_("\u0015v{q:o>9/q2j{j\"t9v7v<`\u000f`+|"));
    }

    public static sprrwba[] values() {
        return (sprrwba[])spr_u2020_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static sprrwba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprrwba.class, name);
    }
}

