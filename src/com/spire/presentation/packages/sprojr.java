/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprdtq
 *  com.spire.presentation.packages.sprnhl
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprdtq;
import com.spire.presentation.packages.sprnhl;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprojr
extends recovery.build.EnumBase<sprojr> {
    private int spr_u00A7_;
    public static final /* enum */ sprojr spr_u2046_;
    public static final /* enum */ sprojr spr_u2122_;
    public static final /* enum */ sprojr spr_u2021_;
    public static final /* enum */ sprojr spr_u2022_;
    public static final /* enum */ sprojr spr_u00AE_;
    public static final /* enum */ sprojr spr_u00A9_;
    public static final /* enum */ sprojr spr_u2019_;
    public static final /* enum */ sprojr spr_u00B6_;
    public static final /* enum */ sprojr spr_u201C_;
    public static final /* enum */ sprojr spr_u2018_;
    public static final /* enum */ sprojr spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprojr spr_u203C_;
    private static final /* synthetic */ sprojr[] spr_u201D_;
    public static final /* enum */ sprojr spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public int spr_u2540_() {
        return this.spr_u00A7_;
    }

    public static sprojr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprojr.class, name);
    }

    private sprojr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u00A7_ = value;
    }

    public static sprojr[] values() {
        return (sprojr[])spr_u201D_.clone();
    }

    public static sprojr spr_u2535__u2540_(long value) {
        int a;
        sprojr[] a2 = sprojr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprnhl.spr_u2156__u201C_("\u0017wyp8n<8-p0kyk u;w5w>a\ra)}"));
    }

    static {
        spr_u2021_ = new sprojr(sprdtq.spr_u2156__u201C_("\u0001~\u0001t"), 0, sprnhl.spr_u2156__u201C_("\u0017w7}"), 0);
        spr_u201C_ = new sprojr(sprdtq.spr_u2156__u201C_("\u000e\u007f\ft\u001ce\u0000c"), 1, sprnhl.spr_u2156__u201C_("\u0018v:}*l6j"), 1);
        spr_u00AE_ = new sprojr(sprdtq.spr_u2156__u201C_("\u000e\u007f\ft\u001ce\u0000c\u0010~\u001dn\u001ct\u0003w"), 2, sprnhl.spr_u2156__u201C_("\u0018v:}*l6j\u0006W+G\n}5~"), 2);
        spr_u2018_ = new sprojr(sprdtq.spr_u2156__u201C_("r\u0007x\u0003u"), 3, sprnhl.spr_u2156__u201C_("[1q5|"), 3);
        spr_u2046_ = new sprojr(sprdtq.spr_u2156__u201C_("\u000bt\u001cr\n\u007f\u000bp\u0001e"), 4, sprnhl.spr_u2156__u201C_("\u001d}*{<v=y7l"), 4);
        spr_u00B6_ = new sprojr(sprdtq.spr_u2156__u201C_("\u000bt\u001cr\n\u007f\u000bp\u0001e\u0010~\u001dn\u001ct\u0003w"), 5, sprnhl.spr_u2156__u201C_("\u001d}*{<v=y7l\u0006W+G\n}5~"), 5);
        spr_u2020_ = new sprojr(sprdtq.spr_u2156__u201C_("\t~\u0003}\u0000f"), 6, sprnhl.spr_u2156__u201C_("\u001fw5t6o"), 6);
        spr_u2031_ = new sprojr(sprdtq.spr_u2156__u201C_("\t~\u0003}\u0000f\u0010b\u0006s\u0003x\u0001v"), 7, sprnhl.spr_u2156__u201C_("\u001fw5t6o\u0006K0z5q7\u007f"), 7);
        spr_u2019_ = new sprojr(sprdtq.spr_u2156__u201C_("\u001fp\u001dt\u0001e"), 8, sprnhl.spr_u2156__u201C_("\ty+}7l"), 8);
        spr_u2022_ = new sprojr(sprdtq.spr_u2156__u201C_("a\u001dt\ft\u000bx\u0001v"), 9, sprnhl.spr_u2156__u201C_("H+}:}=q7\u007f"), 9);
        spr_u00A9_ = new sprojr(sprdtq.spr_u2156__u201C_("a\u001dt\ft\u000bx\u0001v\u0010b\u0006s\u0003x\u0001v"), 10, sprnhl.spr_u2156__u201C_("H+}:}=q7\u007f\u0006K0z5q7\u007f"), 10);
        spr_u2122_ = new sprojr(sprdtq.spr_u2156__u201C_("\u001d~\u0000e"), 11, sprnhl.spr_u2156__u201C_("\u000bw6l"), 11);
        spr_u203C_ = new sprojr(sprdtq.spr_u2156__u201C_("\u001ct\u0003w"), 12, sprnhl.spr_u2156__u201C_("\n}5~"), 12);
        sprojr[] sprojrArray = new sprojr[13];
        sprojrArray[0] = spr_u2021_;
        sprojrArray[1] = spr_u201C_;
        sprojrArray[2] = spr_u00AE_;
        sprojrArray[3] = spr_u2018_;
        sprojrArray[4] = spr_u2046_;
        sprojrArray[5] = spr_u00B6_;
        sprojrArray[6] = spr_u2020_;
        sprojrArray[7] = spr_u2031_;
        sprojrArray[8] = spr_u2019_;
        sprojrArray[9] = spr_u2022_;
        sprojrArray[10] = spr_u00A9_;
        sprojrArray[11] = spr_u2122_;
        sprojrArray[12] = spr_u203C_;
        spr_u201D_ = sprojrArray;
    }
}

