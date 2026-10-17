/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbjo
 *  com.spire.presentation.packages.sprbki
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbjo;
import com.spire.presentation.packages.sprbki;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjkq
extends recovery.build.EnumBase<sprjkq> {
    public static final /* enum */ sprjkq spr_u2022_;
    public static final /* enum */ sprjkq spr_u00AE_;
    public static final /* enum */ sprjkq spr_u00A9_;
    public static final /* enum */ sprjkq spr_u2019_;
    private static final /* synthetic */ sprjkq[] spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprjkq spr_u2018_;
    public static final /* enum */ sprjkq spr_u2020_;
    public static final /* enum */ sprjkq spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprjkq spr_u201D_;
    public static final /* enum */ sprjkq spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static sprjkq[] values() {
        return (sprjkq[])spr_u00B6_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    private sprjkq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        spr_u2026_ = new sprjkq(sprbjo.spr_u2156__u201C_("lfM{Qu"), 0, sprbki.spr_u2156__u201C_("P2q/m!"), 0);
        spr_u2020_ = new sprjkq(sprbjo.spr_u2156__u201C_("[QfZuZ`"), 1, sprbki.spr_u2156__u201C_("\u000fm2f!f4"), 1);
        spr_u00A9_ = new sprjkq(sprbjo.spr_u2156__u201C_("qgRpZ`"), 2, sprbki.spr_u2156__u201C_("M3n$f4"), 2);
        spr_u201D_ = new sprjkq(sprbjo.spr_u2156__u201C_("{{\\fV}QsMk"), 3, sprbki.spr_u2156__u201C_("G/`2j)m'q?"), 3);
        spr_u00AE_ = new sprjkq(sprbjo.spr_u2156__u201C_("SM`^k"), 4, sprbki.spr_u2156__u201C_("\u0007q4b?"), 4);
        spr_u2022_ = new sprjkq(sprbjo.spr_u2156__u201C_("v|S{Qw`SM`^k"), 5, sprbki.spr_u2156__u201C_("J(o/m#\\\u0007q4b?"), 5);
        spr_u2019_ = new sprjkq(sprbjo.spr_u2156__u201C_("rsK`Vj"), 6, sprbki.spr_u2156__u201C_("N'w4j>"), 6);
        spr_u2018_ = new sprjkq(sprbjo.spr_u2156__u201C_("PFfZa"), 7, sprbki.spr_u2156__u201C_("\u0004z2f5"), 7);
        spr_u2031_ = new sprjkq(sprbjo.spr_u2156__u201C_("oA`BM}X`^\u007f`PFfZa"), 8, sprbki.spr_u2156__u201C_("S\u0015\\\u0016q)d4b+\\\u0004z2f5"), 8);
        sprjkq[] sprjkqArray = new sprjkq[9];
        sprjkqArray[0] = spr_u2026_;
        sprjkqArray[1] = spr_u2020_;
        sprjkqArray[2] = spr_u00A9_;
        sprjkqArray[3] = spr_u201D_;
        sprjkqArray[4] = spr_u00AE_;
        sprjkqArray[5] = spr_u2022_;
        sprjkqArray[6] = spr_u2019_;
        sprjkqArray[7] = spr_u2018_;
        sprjkqArray[8] = spr_u2031_;
        spr_u00B6_ = sprjkqArray;
    }

    public static sprjkq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjkq.class, name);
    }
}

