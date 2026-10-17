/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbql
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprhkaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbql;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprhkaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprkrs
extends recovery.build.EnumBase<sprkrs> {
    private int spr_u2019_;
    public static final /* enum */ sprkrs spr_u00B6_;
    public static final /* enum */ sprkrs spr_u201C_;
    public static final /* enum */ sprkrs spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprkrs spr_u2026_;
    private static final /* synthetic */ sprkrs[] spr_u203C_;
    public static final /* enum */ sprkrs spr_u201D_;
    public static final /* enum */ sprkrs spr_u2031_;

    static {
        spr_u201C_ = new sprkrs(sprhkaa.spr_u2156__u201C_("7F&A M-K:I \\"), 0, sprbql.spr_u2156__u201C_("sIBNDBid^FDS"), 0);
        spr_u2026_ = new sprkrs(sprhkaa.spr_u2156__u201C_("J+W!M A7["), 1, sprbql.spr_u2156__u201C_("eOxeBDNST"), 1);
        spr_u2031_ = new sprkrs(sprhkaa.spr_u2156__u201C_("J+W1I&M5G Q"), 2, sprbql.spr_u2156__u201C_("eOxuFBBQHD^"), 2);
        spr_u00B6_ = new sprkrs(sprhkaa.spr_u2156__u201C_("J+W!M A7[-M>M?M<\\"), 3, sprbql.spr_u2156__u201C_("eOxeBDNSTibZB[BXS"), 3);
        spr_u201D_ = new sprkrs(sprhkaa.spr_u2156__u201C_("J+W1I&M5G Q-M>M?M<\\"), 4, sprbql.spr_u2156__u201C_("eOxuFBBQHD^ibZB[BXS"), 4);
        spr_u2018_ = new sprkrs(sprhkaa.spr_u2156__u201C_("1]!\\=E-K:I \\-M>M?M<\\"), 5, sprbql.spr_u2156__u201C_("uRESYJid^FDSibZB[BXS"), 5);
        sprkrs[] sprkrsArray = new sprkrs[6];
        sprkrsArray[0] = spr_u201C_;
        sprkrsArray[1] = spr_u2026_;
        sprkrsArray[2] = spr_u2031_;
        sprkrsArray[3] = spr_u00B6_;
        sprkrsArray[4] = spr_u201D_;
        sprkrsArray[5] = spr_u2018_;
        spr_u203C_ = sprkrsArray;
    }

    public int spr_u2540_() {
        return this.spr_u2019_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    private sprkrs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2019_ = value;
    }

    public static sprkrs[] values() {
        return (sprkrs[])spr_u203C_.clone();
    }

    public static sprkrs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprkrs.class, name);
    }

    public static sprkrs spr_u2153__u2556_(long value) {
        int a;
        sprkrs[] a2 = sprkrs.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprhkaa.spr_u2156__u201C_("<gR`\u0013~\u0017(\u0006`\u001b{R{\u000be\u0010g\u001eg\u0015q&q\u0002m"));
    }
}

