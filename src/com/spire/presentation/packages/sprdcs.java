/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdfp
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprgjy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdfp;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprgjy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprdcs
extends recovery.build.EnumBase<sprdcs> {
    public static final /* enum */ sprdcs spr_u00AE_;
    public static final /* enum */ sprdcs spr_u00A9_;
    public static final /* enum */ sprdcs spr_u2019_;
    public static final /* enum */ sprdcs spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprdcs spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sprdcs spr_u2026_;
    public static final /* enum */ sprdcs spr_u203C_;
    public static final /* enum */ sprdcs spr_u201D_;
    private static final /* synthetic */ sprdcs[] spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public static sprdcs spr_u2156__u2544_(long value) {
        int a;
        sprdcs[] a2 = sprdcs.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprgjy.spr_u2156__u201C_("\u000buer$l :1r,iei<w'u)u\"c\u0011c5\u007f"));
    }

    public static sprdcs[] values() {
        return (sprdcs[])spr_u2031_.clone();
    }

    static {
        spr_u203C_ = new sprdcs(sprdfp.spr_u2156__u201C_("g|cl\u007fvug"), 0, sprgjy.spr_u2156__u201C_("\u0011u5E\t\u007f#n"), 0);
        spr_u201D_ = new sprdcs(sprdfp.spr_u2156__u201C_("g|c"), 1, "Top", 1);
        spr_u00AE_ = new sprdcs(sprgjy.spr_u2156__u201C_("N\nJ\u001aH\f]\rN"), 2, sprdfp.spr_u2156__u201C_("g\\ClaZT[G"), 2);
        spr_u00B6_ = new sprdcs(sprgjy.spr_u2156__u201C_("H\f]\rN"), 3, "Right", 3);
        spr_u2019_ = new sprdcs(sprdfp.spr_u2156__u201C_("q|gg|~lazt{g"), 4, sprgjy.spr_u2156__u201C_("\u0007u1n*w\u001aH,}-n"), 4);
        spr_u2018_ = new sprdcs(sprdfp.spr_u2156__u201C_("q|gg|~"), 5, "Bottom", 5);
        spr_u2026_ = new sprdcs(sprgjy.spr_u2156__u201C_("X\nN\u0011U\bE\t_\u0003N"), 6, sprdfp.spr_u2156__u201C_("q\\GG\\^l\u007fVUG"), 6);
        spr_u00A9_ = new sprdcs(sprgjy.spr_u2156__u201C_("\t_\u0003N"), 7, "Left", 7);
        sprdcs[] sprdcsArray = new sprdcs[8];
        sprdcsArray[0] = spr_u203C_;
        sprdcsArray[1] = spr_u201D_;
        sprdcsArray[2] = spr_u00AE_;
        sprdcsArray[3] = spr_u00B6_;
        sprdcsArray[4] = spr_u2019_;
        sprdcsArray[5] = spr_u2018_;
        sprdcsArray[6] = spr_u2026_;
        sprdcsArray[7] = spr_u00A9_;
        spr_u2031_ = sprdcsArray;
    }

    public static sprdcs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprdcs.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    private sprdcs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2020_ = value;
    }
}

