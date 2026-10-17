/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprspq
 *  com.spire.presentation.packages.sprvfk
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprspq;
import com.spire.presentation.packages.sprvfk;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmnx
extends recovery.build.EnumBase<sprmnx> {
    private static final /* synthetic */ sprmnx[] spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprmnx spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprmnx spr_u2031_;

    private sprmnx(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprmnx valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmnx.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprmnx[] values() {
        return (sprmnx[])spr_u2020_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    static {
        spr_u2031_ = new sprmnx(sprvfk.spr_u2156__u201C_("MrLoN"), 0, sprspq.spr_u2156__u201C_("|\u000f]\u0012_"), 0);
        spr_u203C_ = new sprmnx(sprvfk.spr_u2156__u201C_("Lc]r_hYj["), 1, sprspq.spr_u2156__u201C_("}\u001eL\u000fN\u0015H\u0017J"), 1);
        sprmnx[] sprmnxArray = new sprmnx[2];
        sprmnxArray[0] = spr_u2031_;
        sprmnxArray[1] = spr_u203C_;
        spr_u2020_ = sprmnxArray;
    }
}

