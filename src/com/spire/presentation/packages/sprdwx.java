/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfql
 *  com.spire.presentation.packages.sprmcm
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprfql;
import com.spire.presentation.packages.sprmcm;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprdwx
extends recovery.build.EnumBase<sprdwx> {
    public static final /* enum */ sprdwx spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprdwx spr_u2018_;
    public static final /* enum */ sprdwx spr_u2020_;
    private static final /* synthetic */ sprdwx[] spr_u2026_;
    public static final /* enum */ sprdwx spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprdwx spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprdwx[] values() {
        return (sprdwx[])spr_u2026_.clone();
    }

    public static sprdwx valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprdwx.class, name);
    }

    private sprdwx(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u201D_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    static {
        spr_u203C_ = new sprdwx(sprmcm.spr_u2156__u201C_("tS~BgRwAv"), 0, sprfql.spr_u2156__u201C_("us_bfRVaW"), 0);
        spr_u2020_ = new sprdwx(sprmcm.spr_u2156__u201C_("tS~BgCh"), 1, sprfql.spr_u2156__u201C_("us_bfCI"), 1);
        spr_u00B6_ = new sprdwx(sprmcm.spr_u2156__u201C_("DqQpBgRwAv"), 2, sprfql.spr_u2156__u201C_("DPqQbfRVaW"), 2);
        spr_u2031_ = new sprdwx(sprmcm.spr_u2156__u201C_("DqQpBgCh"), 3, sprfql.spr_u2156__u201C_("DPqQbfCI"), 3);
        spr_u2018_ = new sprdwx(sprmcm.spr_u2156__u201C_("U}XlSj"), 4, sprfql.spr_u2156__u201C_("U\\xMsK"), 4);
        sprdwx[] sprdwxArray = new sprdwx[5];
        sprdwxArray[0] = spr_u203C_;
        sprdwxArray[1] = spr_u2020_;
        sprdwxArray[2] = spr_u00B6_;
        sprdwxArray[3] = spr_u2031_;
        sprdwxArray[4] = spr_u2018_;
        spr_u2026_ = sprdwxArray;
    }
}

