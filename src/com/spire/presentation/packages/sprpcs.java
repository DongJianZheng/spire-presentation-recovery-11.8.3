/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprpgp
 *  com.spire.presentation.packages.sprtjp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprpgp;
import com.spire.presentation.packages.sprtjp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprpcs
extends recovery.build.EnumBase<sprpcs> {
    public static final /* enum */ sprpcs spr_u2046_;
    private static final /* synthetic */ sprpcs[] spr_u2122_;
    public static final /* enum */ sprpcs spr_u2021_;
    private String spr_u2022_;
    public static final /* enum */ sprpcs spr_u00AE_;
    public static final /* enum */ sprpcs spr_u00A9_;
    public static final /* enum */ sprpcs spr_u2019_;
    public static final /* enum */ sprpcs spr_u00B6_;
    public static final /* enum */ sprpcs spr_u201C_;
    public static final /* enum */ sprpcs spr_u2018_;
    public static final /* enum */ sprpcs spr_u2020_;
    public static final /* enum */ sprpcs spr_u2026_;
    public static final /* enum */ sprpcs spr_u203C_;
    public static final /* enum */ sprpcs spr_u201D_;
    private int spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    private sprpcs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2022_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprpcs[] values() {
        return (sprpcs[])spr_u2122_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2022_;
    }

    static {
        spr_u00AE_ = new sprpcs(sprpgp.spr_u2156__u201C_("\u0006|\u0000~\u0002"), 0, sprtjp.spr_u2156__u201C_("k\u0005M\u0007O"), 0);
        spr_u2018_ = new sprpcs(sprpgp.spr_u2156__u201C_("s\u0015f\u0018v\u0002q\b"), 1, sprtjp.spr_u2156__u201C_("*X\u001fu/O\bE"), 1);
        spr_u2021_ = new sprpcs(sprpgp.spr_u2156__u201C_("q\u000e`\u0004~\u0002"), 2, sprtjp.spr_u2156__u201C_("(C\u0019I\u0007O"), 2);
        spr_u201D_ = new sprpcs(sprpgp.spr_u2156__u201C_("q\b|\u0011w\u001f"), 3, sprtjp.spr_u2156__u201C_("(E\u0005\\\u000eR"), 3);
        spr_u201C_ = new sprpcs(sprpgp.spr_u2156__u201C_("q\b}\u000bm\u0014~\u0006|\u0013"), 4, sprtjp.spr_u2156__u201C_("(E\u0004F4y\u0007K\u0005^"), 4);
        spr_u2019_ = new sprpcs(sprpgp.spr_u2156__u201C_("\u0004`\ba\u0014"), 5, sprtjp.spr_u2156__u201C_("i\u0019E\u0018Y"), 5);
        spr_u00A9_ = new sprpcs(sprpgp.spr_u2156__u201C_("\u0003{\u0011}\u0013"), 6, sprtjp.spr_u2156__u201C_("n\u0002\\\u0004^"), 6);
        spr_u2026_ = new sprpcs(sprpgp.spr_u2156__u201C_("\u000fs\u0015v\u0018w\u0003u\u0002"), 7, sprtjp.spr_u2156__u201C_("b\nX\u000fu.N\fO"), 7);
        spr_u00B6_ = new sprpcs(sprpgp.spr_u2156__u201C_("\u0015w\u000bs\u001fw\u0003m\u000e|\u0014w\u0013"), 8, sprtjp.spr_u2156__u201C_("x\u000eF\nR\u000eN4c\u0005Y\u000e^"), 8);
        spr_u2046_ = new sprpcs(sprpgp.spr_u2156__u201C_("`\u000ep\u000bw\u0013"), 9, sprtjp.spr_u2156__u201C_("9C\tF\u000e^"), 9);
        spr_u203C_ = new sprpcs(sprpgp.spr_u2156__u201C_("\u0014~\bb\u0002"), 10, sprtjp.spr_u2156__u201C_("y\u0007E\u001bO"), 10);
        spr_u2020_ = new sprpcs(sprpgp.spr_u2156__u201C_("a\bt\u0013m\u0015}\u0012|\u0003"), 11, sprtjp.spr_u2156__u201C_("8E\r^4x\u0004_\u0005N"), 11);
        sprpcs[] sprpcsArray = new sprpcs[12];
        sprpcsArray[0] = spr_u00AE_;
        sprpcsArray[1] = spr_u2018_;
        sprpcsArray[2] = spr_u2021_;
        sprpcsArray[3] = spr_u201D_;
        sprpcsArray[4] = spr_u201C_;
        sprpcsArray[5] = spr_u2019_;
        sprpcsArray[6] = spr_u00A9_;
        sprpcsArray[7] = spr_u2026_;
        sprpcsArray[8] = spr_u00B6_;
        sprpcsArray[9] = spr_u2046_;
        sprpcsArray[10] = spr_u203C_;
        sprpcsArray[11] = spr_u2020_;
        spr_u2122_ = sprpcsArray;
    }

    public static sprpcs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprpcs.class, name);
    }

    public static sprpcs spr_u322D__u20DF__u2544_(long value) {
        int a;
        sprpcs[] a2 = sprpcs.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprpgp.spr_u2156__u201C_("|(\u0012/S1WgF/[4\u00124K*P(^(U>f>B\""));
    }
}

