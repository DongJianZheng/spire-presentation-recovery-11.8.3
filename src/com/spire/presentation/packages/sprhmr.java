/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprgpa
 *  com.spire.presentation.packages.sprksb
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprgpa;
import com.spire.presentation.packages.sprksb;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhmr
extends recovery.build.EnumBase<sprhmr> {
    public static final /* enum */ sprhmr spr_u2122_;
    private String spr_u2021_;
    public static final /* enum */ sprhmr spr_u2022_;
    public static final /* enum */ sprhmr spr_u00AE_;
    public static final /* enum */ sprhmr spr_u00A9_;
    public static final /* enum */ sprhmr spr_u2019_;
    private int spr_u00B6_;
    public static final /* enum */ sprhmr spr_u201C_;
    private static final /* synthetic */ sprhmr[] spr_u2018_;
    public static final /* enum */ sprhmr spr_u2020_;
    public static final /* enum */ sprhmr spr_u2026_;
    public static final /* enum */ sprhmr spr_u203C_;
    public static final /* enum */ sprhmr spr_u201D_;
    public static final /* enum */ sprhmr spr_u2031_;

    private sprhmr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2021_ = displayName;
        this.spr_u00B6_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u00B6_;
    }

    public static sprhmr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhmr.class, name);
    }

    public static sprhmr spr_u2538__u2541_(long value) {
        int a;
        sprhmr[] a2 = sprhmr.values();
        int n = a = 0;
        while (n < a2.length) {
            if ((long)a2[a].spr_u00B6_ == value) {
                return a2[a];
            }
            n = ++a;
        }
        return spr_u2026_;
    }

    public static sprhmr[] values() {
        return (sprhmr[])spr_u2018_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2021_;
    }

    static {
        spr_u2026_ = new sprhmr(sprgpa.spr_u2156__u201C_("b\nw\u0010"), 0, sprksb.spr_u2156__u201C_("=-\b7"), 0);
        spr_u2031_ = new sprhmr(sprgpa.spr_u2156__u201C_("\u001dl\u000bw\u0010n\u0000`\u001am\u000bf\r"), 1, sprksb.spr_u2156__u201C_("\u001a\u0013,\b7\u0011\u0007?=\u0012,\u0019*"), 1);
        spr_u2019_ = new sprhmr(sprgpa.spr_u2156__u201C_("\u001dl\u000bw\u0010n\u0000o\u001ae\u000b"), 2, sprksb.spr_u2156__u201C_("\u001a\u0013,\b7\u0011\u00070=\u001a,"), 2);
        spr_u201D_ = new sprhmr(sprgpa.spr_u2156__u201C_("a\u0010w\u000bl\u0012|\rj\u0018k\u000b"), 3, sprksb.spr_u2156__u201C_(">7\b,\u00135#\n\u0015?\u0014,"), 3);
        spr_u2020_ = new sprhmr(sprgpa.spr_u2156__u201C_("`\u001am\u000bf\r"), 4, sprksb.spr_u2156__u201C_("?=\u0012,\u0019*"), 4);
        spr_u201C_ = new sprhmr(sprgpa.spr_u2156__u201C_("\u0012j\u001bg\u0013f\u0000o\u001ae\u000b"), 5, sprksb.spr_u2156__u201C_("\u0015\u0015<\u00184\u0019\u00070=\u001a,"), 5);
        spr_u00A9_ = new sprhmr(sprgpa.spr_u2156__u201C_("n\u0016g\u001bo\u001a|\rj\u0018k\u000b"), 6, sprksb.spr_u2156__u201C_("11\u0018<\u0010=#\n\u0015?\u0014,"), 6);
        spr_u2122_ = new sprhmr(sprgpa.spr_u2156__u201C_("w\u0010s\u0000`\u001am\u000bf\r"), 7, sprksb.spr_u2156__u201C_("(7\f\u0007?=\u0012,\u0019*"), 7);
        spr_u203C_ = new sprhmr(sprgpa.spr_u2156__u201C_("w\u0010s\u0000o\u001ae\u000b"), 8, sprksb.spr_u2156__u201C_("(7\f\u00070=\u001a,"), 8);
        spr_u2022_ = new sprhmr(sprgpa.spr_u2156__u201C_("\u000bl\u000f|\rj\u0018k\u000b"), 9, sprksb.spr_u2156__u201C_("\f\u0013(#\n\u0015?\u0014,"), 9);
        spr_u00AE_ = new sprhmr(sprgpa.spr_u2156__u201C_("q\u001eg\u0016b\u0013"), 10, sprksb.spr_u2156__u201C_(".9\u00181\u001d4"), 10);
        sprhmr[] sprhmrArray = new sprhmr[11];
        sprhmrArray[0] = spr_u2026_;
        sprhmrArray[1] = spr_u2031_;
        sprhmrArray[2] = spr_u2019_;
        sprhmrArray[3] = spr_u201D_;
        sprhmrArray[4] = spr_u2020_;
        sprhmrArray[5] = spr_u201C_;
        sprhmrArray[6] = spr_u00A9_;
        sprhmrArray[7] = spr_u2122_;
        sprhmrArray[8] = spr_u203C_;
        sprhmrArray[9] = spr_u2022_;
        sprhmrArray[10] = spr_u00AE_;
        spr_u2018_ = sprhmrArray;
    }
}

