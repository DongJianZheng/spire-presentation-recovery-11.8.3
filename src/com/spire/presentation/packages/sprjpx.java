/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhhj
 *  com.spire.presentation.packages.sprxko
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhhj;
import com.spire.presentation.packages.sprxko;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjpx
extends recovery.build.EnumBase<sprjpx> {
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprjpx spr_u203C_;
    private static final /* synthetic */ sprjpx[] spr_u201D_;
    public static final /* enum */ sprjpx spr_u2031_;

    private sprjpx(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    static {
        spr_u2031_ = new sprjpx(sprxko.spr_u2156__u201C_("t\u0007"), 0, sprhhj.spr_u2156__u201C_("-\u000f"), 0);
        spr_u203C_ = new sprjpx(sprxko.spr_u2156__u201C_("\u0006h\u001d"), 1, sprhhj.spr_u2156__u201C_(".\u0011\u0015"), 1);
        sprjpx[] sprjpxArray = new sprjpx[2];
        sprjpxArray[0] = spr_u2031_;
        sprjpxArray[1] = spr_u203C_;
        spr_u201D_ = sprjpxArray;
    }

    public static sprjpx[] values() {
        return (sprjpx[])spr_u201D_.clone();
    }

    public static sprjpx valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjpx.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }
}

