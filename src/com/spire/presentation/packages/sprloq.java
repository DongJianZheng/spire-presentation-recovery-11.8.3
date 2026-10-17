/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprucda
 *  com.spire.presentation.packages.sprzfaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprucda;
import com.spire.presentation.packages.sprzfaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprloq
extends recovery.build.EnumBase<sprloq> {
    private int spr_u2122_;
    public static final /* enum */ sprloq spr_u2021_;
    public static final /* enum */ sprloq spr_u2022_;
    private String spr_u00AE_;
    public static final /* enum */ sprloq spr_u00A9_;
    public static final /* enum */ sprloq spr_u2019_;
    public static final /* enum */ sprloq spr_u00B6_;
    public static final /* enum */ sprloq spr_u201C_;
    public static final /* enum */ sprloq spr_u2018_;
    public static final /* enum */ sprloq spr_u2020_;
    public static final /* enum */ sprloq spr_u2026_;
    public static final /* enum */ sprloq spr_u203C_;
    private static final /* synthetic */ sprloq[] spr_u201D_;
    public static final /* enum */ sprloq spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00AE_;
    }

    public static sprloq spr_u00A9__u252D_(long value) {
        int a;
        sprloq[] a2 = sprloq.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprzfaa.spr_u2156__u201C_("x\u0007\u0016\u0000W\u001eSHB\u0000_\u001b\u0016%e8Z\tB\u000eY\u001a[;F\rU\u0001P\u0001U!r"));
    }

    private sprloq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00AE_ = displayName;
        this.spr_u2122_ = value;
    }

    public static sprloq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprloq.class, name);
    }

    static {
        spr_u2022_ = new sprloq("Symbol", 0, "Symbol", 0);
        spr_u2018_ = new sprloq(sprucda.spr_u2156__u201C_("Nurxt\u007f~DYVKDNXHD)"), 1, sprzfaa.spr_u2156__u201C_("c\u0006_\u000bY\fS7t%f7c+e7\u0004"), 1);
        spr_u2019_ = new sprloq(sprucda.spr_u2156__u201C_("Hsr}oDQRH"), 2, sprzfaa.spr_u2156__u201C_("e\u0000_\u000eB7|!e"), 2);
        spr_u00B6_ = new sprloq(sprucda.spr_u2156__u201C_("KIX"), 3, sprzfaa.spr_u2156__u201C_("f:u"), 3);
        spr_u201C_ = new sprloq(sprucda.spr_u2156__u201C_("Yr|D."), 4, sprzfaa.spr_u2156__u201C_("t\u0001Q7\u0003"), 4);
        spr_u2020_ = new sprloq(sprucda.spr_u2156__u201C_("Lzuhnu|"), 5, sprzfaa.spr_u2156__u201C_("a\tX\u001bC\u0006Q"), 5);
        spr_u2021_ = new sprloq(sprucda.spr_u2156__u201C_("Qtszy"), 6, sprzfaa.spr_u2156__u201C_("|\u0007^\tT"), 6);
        spr_u203C_ = new sprloq(sprucda.spr_u2156__u201C_("I~h~im~\u007fD*"), 7, sprzfaa.spr_u2156__u201C_(":S\u001bS\u001a@\rR7\u0007"), 7);
        spr_u2031_ = new sprloq(sprucda.spr_u2156__u201C_("I~h~im~\u007fD)"), 8, sprzfaa.spr_u2156__u201C_(":S\u001bS\u001a@\rR7\u0004"), 8);
        spr_u2026_ = new sprloq(sprucda.spr_u2156__u201C_("I~h~im~\u007fD("), 9, sprzfaa.spr_u2156__u201C_(":S\u001bS\u001a@\rR7\u0005"), 9);
        spr_u00A9_ = new sprloq(sprucda.spr_u2156__u201C_("Nurxt\u007f~DNXHD/"), 10, sprzfaa.spr_u2156__u201C_("c\u0006_\u000bY\fS7c+e7\u0002"), 10);
        sprloq[] sprloqArray = new sprloq[11];
        sprloqArray[0] = spr_u2022_;
        sprloqArray[1] = spr_u2018_;
        sprloqArray[2] = spr_u2019_;
        sprloqArray[3] = spr_u00B6_;
        sprloqArray[4] = spr_u201C_;
        sprloqArray[5] = spr_u2020_;
        sprloqArray[6] = spr_u2021_;
        sprloqArray[7] = spr_u203C_;
        sprloqArray[8] = spr_u2031_;
        sprloqArray[9] = spr_u2026_;
        sprloqArray[10] = spr_u00A9_;
        spr_u201D_ = sprloqArray;
    }

    public int spr_u2540_() {
        return this.spr_u2122_;
    }

    public static sprloq[] values() {
        return (sprloq[])spr_u201D_.clone();
    }
}
