/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjoca
 *  com.spire.presentation.packages.sprubs
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprjoca;
import com.spire.presentation.packages.sprubs;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprvtx
extends recovery.build.EnumBase<sprvtx> {
    public static final /* enum */ sprvtx spr_u2018_;
    public static final /* enum */ sprvtx spr_u2020_;
    public static final /* enum */ sprvtx spr_u2026_;
    private static final /* synthetic */ sprvtx[] spr_u203C_;
    private int spr_u201D_;
    private String spr_u2031_;

    static {
        spr_u2026_ = new sprvtx(sprjoca.spr_u2156__u201C_("M\u001dH\u0019I\u001a_\u0017N"), 0, sprubs.spr_u2156__u201C_("{\u001d^\u0019_\u001aI\u0017X"), 0);
        spr_u2020_ = new sprvtx(sprjoca.spr_u2156__u201C_("I\u0006H\u001bT\u0015E\u001eS\u0006_\u0000[\u001eI"), 1, sprubs.spr_u2156__u201C_("\u007f\u0006^\u001bB\u0015s>E\u0006I\u0000M\u001e_"), 1);
        spr_u2018_ = new sprvtx(sprjoca.spr_u2156__u201C_("^\u001dO\u0010V\u0017E\u001eS\u0006_\u0000[\u001eI"), 2, sprubs.spr_u2156__u201C_("h\u001dY\u0010@\u0017s>E\u0006I\u0000M\u001e_"), 2);
        sprvtx[] sprvtxArray = new sprvtx[3];
        sprvtxArray[0] = spr_u2026_;
        sprvtxArray[1] = spr_u2020_;
        sprvtxArray[2] = spr_u2018_;
        spr_u203C_ = sprvtxArray;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprvtx[] values() {
        return (sprvtx[])spr_u203C_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static sprvtx valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprvtx.class, name);
    }

    private sprvtx(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }
}

