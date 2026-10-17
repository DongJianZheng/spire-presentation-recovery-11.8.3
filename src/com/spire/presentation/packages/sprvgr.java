/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdxn
 *  com.spire.presentation.packages.sprppba
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdxn;
import com.spire.presentation.packages.sprppba;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprvgr
extends recovery.build.EnumBase<sprvgr> {
    public static final /* enum */ sprvgr spr_u201C_ = new sprvgr(sprppba.spr_u2156__u201C_("D\u0001F\u0005Z\u0014K\u000fR"), 0, sprdxn.spr_u2156__u201C_("\u0019A;E'T\u0016o/"), 0);
    public static final /* enum */ sprvgr spr_u2018_ = new sprvgr(sprppba.spr_u2156__u201C_("D\u0012Q\u0013Q\u000e@\u0001@\t[\u000eK\u000fR"), 1, sprdxn.spr_u2156__u201C_("\u0019R,S,N=A=I&N\u0016o/"), 1);
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprvgr spr_u203C_;
    private static final /* synthetic */ sprvgr[] spr_u201D_;
    public static final /* enum */ sprvgr spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    static {
        spr_u2031_ = new sprvgr(sprppba.spr_u2156__u201C_("\u0010F\u0005G\u0005Z\u0014U\u0014]\u000fZ\u001fD\u0001F\u0005Z\u0014K\u000fR"), 2, sprdxn.spr_u2156__u201C_("p;E:E'T(T O'\u007f\u0019A;E'T\u0016o/"), 2);
        spr_u203C_ = new sprvgr(sprppba.spr_u2156__u201C_("\u0015Z\u000bZ\u000fC\u000eK\u0012Q\fU\u0014]\u000fZ\u0013\\\tD"), 3, sprdxn.spr_u2156__u201C_("u'K'O>N\u0016r,L(T O'S!I9"), 3);
        sprvgr[] sprvgrArray = new sprvgr[4];
        sprvgrArray[0] = spr_u201C_;
        sprvgrArray[1] = spr_u2018_;
        sprvgrArray[2] = spr_u2031_;
        sprvgrArray[3] = spr_u203C_;
        spr_u201D_ = sprvgrArray;
    }

    public static sprvgr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprvgr.class, name);
    }

    private sprvgr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprvgr[] values() {
        return (sprvgr[])spr_u201D_.clone();
    }
}

