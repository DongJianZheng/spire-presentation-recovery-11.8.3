/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnmy
 *  com.spire.presentation.packages.sproqj
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprnmy;
import com.spire.presentation.packages.sproqj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprclr
extends recovery.build.EnumBase<sprclr> {
    private int spr_u2019_;
    public static final /* enum */ sprclr spr_u00B6_;
    public static final /* enum */ sprclr spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ sprclr spr_u2020_;
    private static final /* synthetic */ sprclr[] spr_u2026_;
    public static final /* enum */ sprclr spr_u203C_;
    public static final /* enum */ sprclr spr_u201D_;
    public static final /* enum */ sprclr spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    static {
        spr_u201C_ = new sprclr(sprnmy.spr_u2156__u201C_("`<r&r;`!u0d#d\"d!u"), 0, sproqj.spr_u2156__u201C_("d7V-V0D*Q\u001b`(@)@*Q"), 0);
        spr_u2031_ = new sprclr(sprnmy.spr_u2156__u201C_("+n,t\"d!u"), 1, sproqj.spr_u2156__u201C_("\u0000J'P)@*Q"), 1);
        spr_u2020_ = new sprclr(sprnmy.spr_u2156__u201C_("!n+d"), 2, sproqj.spr_u2156__u201C_("\nJ @"), 2);
        spr_u00B6_ = new sprclr(sprnmy.spr_u2156__u201C_("q.s*o;~;s.o<h;h o"), 3, sproqj.spr_u2156__u201C_("u%W!K0z\u0010W%K7L0L+K"), 3);
        spr_u203C_ = new sprclr(sprnmy.spr_u2156__u201C_("?s*r*o;`;h o"), 4, sproqj.spr_u2156__u201C_("\u0014W!V!K0D0L+K"), 4);
        spr_u201D_ = new sprclr(sprnmy.spr_u2156__u201C_("<h-m&o(~;s.o<h;h o"), 5, sproqj.spr_u2156__u201C_("\u0017L&I-K#z\u0010W%K7L0L+K"), 5);
        sprclr[] sprclrArray = new sprclr[6];
        sprclrArray[0] = spr_u201C_;
        sprclrArray[1] = spr_u2031_;
        sprclrArray[2] = spr_u2020_;
        sprclrArray[3] = spr_u00B6_;
        sprclrArray[4] = spr_u203C_;
        sprclrArray[5] = spr_u201D_;
        spr_u2026_ = sprclrArray;
    }

    public int spr_u2540_() {
        return this.spr_u2019_;
    }

    private sprclr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2019_ = value;
    }

    public static sprclr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprclr.class, name);
    }

    public static sprclr[] values() {
        return (sprclr[])spr_u2026_.clone();
    }
}

