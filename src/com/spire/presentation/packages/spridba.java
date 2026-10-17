/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprffb
 *  com.spire.presentation.packages.sprgho
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprffb;
import com.spire.presentation.packages.sprgho;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spridba
extends recovery.build.EnumBase<spridba> {
    public static final /* enum */ spridba spr_u2019_;
    public static final /* enum */ spridba spr_u00B6_;
    private int spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ spridba spr_u2020_;
    public static final /* enum */ spridba spr_u2026_;
    public static final /* enum */ spridba spr_u203C_;
    public static final /* enum */ spridba spr_u201D_;
    private static final /* synthetic */ spridba[] spr_u2031_;

    public static spridba[] values() {
        return (spridba[])spr_u2031_.clone();
    }

    public static spridba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spridba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    private spridba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201C_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    static {
        spr_u2026_ = new spridba(sprgho.spr_u2156__u201C_("'['Q"), 0, sprffb.spr_u2156__u201C_("~1^;"), 0);
        spr_u201D_ = new spridba(sprgho.spr_u2156__u201C_("U;F&C"), 1, sprffb.spr_u2156__u201C_("\u001fB,_)"), 1);
        spr_u2020_ = new spridba(sprgho.spr_u2156__u201C_("U;F&C6G=Q(X=\\"), 2, sprffb.spr_u2156__u201C_("\u001fB,_)o\rD;Q2D6"), 2);
        spr_u2019_ = new spridba(sprgho.spr_u2156__u201C_("U;F&C6P U$['P"), 3, sprffb.spr_u2156__u201C_("\u001fB,_)o\u001aY?]1^:"), 3);
        spr_u00B6_ = new spridba(sprgho.spr_u2156__u201C_("(F;[>K&B(X"), 4, sprffb.spr_u2156__u201C_("q,B1G\u0001\u007f(Q2"), 4);
        spr_u203C_ = new spridba(sprgho.spr_u2156__u201C_("(F;[>K&D,Z"), 5, sprffb.spr_u2156__u201C_("q,B1G\u0001\u007f.U0"), 5);
        spridba[] spridbaArray = new spridba[6];
        spridbaArray[0] = spr_u2026_;
        spridbaArray[1] = spr_u201D_;
        spridbaArray[2] = spr_u2020_;
        spridbaArray[3] = spr_u2019_;
        spridbaArray[4] = spr_u00B6_;
        spridbaArray[5] = spr_u203C_;
        spr_u2031_ = spridbaArray;
    }
}

