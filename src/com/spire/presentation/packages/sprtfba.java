/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprevc
 *  com.spire.presentation.packages.sprnsc
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprevc;
import com.spire.presentation.packages.sprnsc;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtfba
extends recovery.build.EnumBase<sprtfba> {
    public static final /* enum */ sprtfba spr_u2046_;
    public static final /* enum */ sprtfba spr_u2122_;
    private int spr_u2021_;
    public static final /* enum */ sprtfba spr_u2022_;
    public static final /* enum */ sprtfba spr_u00AE_;
    public static final /* enum */ sprtfba spr_u00A9_;
    public static final /* enum */ sprtfba spr_u2019_;
    private static final /* synthetic */ sprtfba[] spr_u00B6_;
    public static final /* enum */ sprtfba spr_u201C_;
    public static final /* enum */ sprtfba spr_u2018_;
    public static final /* enum */ sprtfba spr_u2020_;
    public static final /* enum */ sprtfba spr_u2026_;
    public static final /* enum */ sprtfba spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprtfba spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2021_;
    }

    static {
        spr_u2122_ = new sprtfba(sprnsc.spr_u2156__u201C_("$\t1\u0013(\u001d1\u0015&"), 0, sprevc.spr_u2156__u201C_("+}\u001eg\u0007i\u001ea\t"), 0);
        spr_u2046_ = new sprtfba(sprnsc.spr_u2156__u201C_("\u001f,\u000e&\u0010 "), 1, sprevc.spr_u2156__u201C_("K\u0003z\td\u000f"), 7);
        spr_u2022_ = new sprtfba(sprnsc.spr_u2156__u201C_("\u0018$\u000f-"), 2, sprevc.spr_u2156__u201C_("L\u000b{\u0002"), 10);
        spr_u00AE_ = new sprtfba(sprnsc.spr_u2156__u201C_("!\u0015$\u0011*\u0012!"), 3, sprevc.spr_u2156__u201C_(".a\u000be\u0005f\u000e"), 2);
        spr_u2018_ = new sprtfba(sprnsc.spr_u2156__u201C_("!\u00131"), 4, sprevc.spr_u2156__u201C_(".g\u001e"), 9);
        spr_u203C_ = new sprtfba(sprnsc.spr_u2156__u201C_("\u0012*\u0012 "), 5, sprevc.spr_u2156__u201C_("F\u0005f\u000f"), 1);
        spr_u2031_ = new sprtfba(sprnsc.spr_u2156__u201C_("6\r0\u001d7\u0019:\f)\t6"), 6, sprevc.spr_u2156__u201C_("9y\u001fi\u0018m5X\u0006}\u0019"), 8);
        spr_u2020_ = new sprtfba(sprnsc.spr_u2156__u201C_("\u000f4\t$\u000e "), 7, sprevc.spr_u2156__u201C_("[\u001b}\u000bz\u000f"), 3);
        spr_u2026_ = new sprtfba(sprnsc.spr_u2156__u201C_("6\r0\u001d7\u0019:\u000f1\u001d7"), 8, sprevc.spr_u2156__u201C_("9y\u001fi\u0018m5[\u001ei\u0018"), 6);
        spr_u2019_ = new sprtfba(sprnsc.spr_u2156__u201C_("\b7\u0015$\u0012\"\u0010 "), 9, sprevc.spr_u2156__u201C_("\\\u0018a\u000bf\rd\u000f"), 4);
        spr_u201C_ = new sprtfba(sprnsc.spr_u2156__u201C_("\u000f4\t$\u000e \u0003="), 10, sprevc.spr_u2156__u201C_("[\u001b}\u000bz\u000fW2"), 5);
        spr_u00A9_ = new sprtfba(sprnsc.spr_u2156__u201C_("5\u0015&\b0\u000e "), 11, sprevc.spr_u2156__u201C_(":a\t|\u001fz\u000f"), 11);
        sprtfba[] sprtfbaArray = new sprtfba[12];
        sprtfbaArray[0] = spr_u2122_;
        sprtfbaArray[1] = spr_u2046_;
        sprtfbaArray[2] = spr_u2022_;
        sprtfbaArray[3] = spr_u00AE_;
        sprtfbaArray[4] = spr_u2018_;
        sprtfbaArray[5] = spr_u203C_;
        sprtfbaArray[6] = spr_u2031_;
        sprtfbaArray[7] = spr_u2020_;
        sprtfbaArray[8] = spr_u2026_;
        sprtfbaArray[9] = spr_u2019_;
        sprtfbaArray[10] = spr_u201C_;
        sprtfbaArray[11] = spr_u00A9_;
        spr_u00B6_ = sprtfbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprtfba[] values() {
        return (sprtfba[])spr_u00B6_.clone();
    }

    private sprtfba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2021_ = value;
    }

    public static sprtfba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtfba.class, name);
    }
}

