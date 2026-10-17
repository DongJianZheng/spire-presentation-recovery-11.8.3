/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcep
 *  com.spire.presentation.packages.sprdsk
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcep;
import com.spire.presentation.packages.sprdsk;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprrnx
extends recovery.build.EnumBase<sprrnx> {
    public static final /* enum */ sprrnx spr_u2019_;
    private String spr_u00B6_;
    public static final /* enum */ sprrnx spr_u201C_;
    public static final /* enum */ sprrnx spr_u2018_;
    public static final /* enum */ sprrnx spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprrnx spr_u203C_;
    public static final /* enum */ sprrnx spr_u201D_;
    private static final /* synthetic */ sprrnx[] spr_u2031_;

    public static sprrnx valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprrnx.class, name);
    }

    private sprrnx(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprrnx[] values() {
        return (sprrnx[])spr_u2031_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    static {
        spr_u201D_ = new sprrnx(sprdsk.spr_u2156__u201C_("\r*\r "), 0, sprcep.spr_u2156__u201C_("A{aq"), 0);
        spr_u2018_ = new sprrnx(sprdsk.spr_u2156__u201C_("'\u0006\"\n+"), 1, sprcep.spr_u2156__u201C_("Vjsfz"), 1);
        spr_u203C_ = new sprrnx(sprdsk.spr_u2156__u201C_(" \r!"), 2, "End", 2);
        spr_u2019_ = new sprrnx(sprcep.spr_u2156__u201C_("AQW@"), 3, sprdsk.spr_u2156__u201C_("\r\u0000;\u0011"), 3);
        spr_u201C_ = new sprrnx(sprcep.spr_u2156__u201C_("_FJBF[ZG"), 4, sprdsk.spr_u2156__u201C_("\u0013\u0017&\u0013*\n6\u0016"), 4);
        spr_u2020_ = new sprrnx(sprcep.spr_u2156__u201C_("JZKK\\MAW"), 5, sprdsk.spr_u2156__u201C_("\u0006\u000b':\u0010\u001c-\u0006"), 5);
        sprrnx[] sprrnxArray = new sprrnx[6];
        sprrnxArray[0] = spr_u201D_;
        sprrnxArray[1] = spr_u2018_;
        sprrnxArray[2] = spr_u203C_;
        sprrnxArray[3] = spr_u2019_;
        sprrnxArray[4] = spr_u201C_;
        sprrnxArray[5] = spr_u2020_;
        spr_u2031_ = sprrnxArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }
}

