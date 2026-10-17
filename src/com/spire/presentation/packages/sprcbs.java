/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprejk
 *  com.spire.presentation.packages.sprnkp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprejk;
import com.spire.presentation.packages.sprnkp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprcbs
extends recovery.build.EnumBase<sprcbs> {
    private String spr_u2018_;
    public static final /* enum */ sprcbs spr_u2020_;
    public static final /* enum */ sprcbs spr_u2026_;
    private static final /* synthetic */ sprcbs[] spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprcbs spr_u2031_;

    private sprcbs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        spr_u2026_ = new sprcbs(sprnkp.spr_u2156__u201C_("/(%4"), 0, sprejk.spr_u2156__u201C_("Bsho"), 0);
        spr_u2031_ = new sprcbs(sprnkp.spr_u2156__u201C_(")( -<7%7"), 1, sprejk.spr_u2156__u201C_("Dsmvqlhl"), 1);
        spr_u2020_ = new sprcbs(sprnkp.spr_u2156__u201C_("#2)6*(#3"), 2, sprejk.spr_u2156__u201C_("Nidmgsnh"), 2);
        sprcbs[] sprcbsArray = new sprcbs[3];
        sprcbsArray[0] = spr_u2026_;
        sprcbsArray[1] = spr_u2031_;
        sprcbsArray[2] = spr_u2020_;
        spr_u203C_ = sprcbsArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprcbs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprcbs.class, name);
    }

    public static sprcbs[] values() {
        return (sprcbs[])spr_u203C_.clone();
    }
}

