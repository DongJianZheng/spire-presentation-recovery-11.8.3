/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprliy
 *  com.spire.presentation.packages.spruzf
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprliy;
import com.spire.presentation.packages.spruzf;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprlms
extends recovery.build.EnumBase<sprlms> {
    private static final /* synthetic */ sprlms[] spr_u2122_;
    public static final /* enum */ sprlms spr_u2021_;
    public static final /* enum */ sprlms spr_u2022_;
    private String spr_u00AE_;
    public static final /* enum */ sprlms spr_u00A9_;
    public static final /* enum */ sprlms spr_u2019_;
    public static final /* enum */ sprlms spr_u00B6_;
    public static final /* enum */ sprlms spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprlms spr_u2020_;
    public static final /* enum */ sprlms spr_u2026_;
    public static final /* enum */ sprlms spr_u203C_;
    public static final /* enum */ sprlms spr_u201D_;
    public static final /* enum */ sprlms spr_u2031_;

    public static sprlms valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprlms.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00AE_;
    }

    static {
        spr_u203C_ = new sprlms(sprliy.spr_u2156__u201C_("p\"o$g"), 0, spruzf.spr_u2156__u201C_("$a\u001bg\u0013"), 0);
        spr_u2021_ = new sprlms(sprliy.spr_u2156__u201C_("g\"w"), 1, spruzf.spr_u2156__u201C_("3a\u0003"), 1);
        spr_u2020_ = new sprlms(sprliy.spr_u2156__u201C_(")b>k"), 2, spruzf.spr_u2156__u201C_("J\u0016}\u001f"), 2);
        spr_u201D_ = new sprlms(sprliy.spr_u2156__u201C_("!b?d(|)b>k"), 3, spruzf.spr_u2156__u201C_("B\u0016|\u0010k(J\u0016}\u001f"), 3);
        spr_u00A9_ = new sprlms(sprliy.spr_u2156__u201C_(")b>k2g\"w"), 4, spruzf.spr_u2156__u201C_("J\u0016}\u001fQ3a\u0003"), 4);
        spr_u2019_ = new sprlms(sprliy.spr_u2156__u201C_("!b?d(|)b>k2g\"w"), 5, spruzf.spr_u2156__u201C_("B\u0016|\u0010k(J\u0016}\u001fQ3a\u0003"), 5);
        spr_u2022_ = new sprlms(sprliy.spr_u2156__u201C_("!b?d(|)b>k2g\"w2g\"w"), 6, spruzf.spr_u2156__u201C_("B\u0016|\u0010k(J\u0016}\u001fQ3a\u0003Q3a\u0003"), 6);
        spr_u2026_ = new sprlms(sprliy.spr_u2156__u201C_("p4p9f |)b>k"), 7, spruzf.spr_u2156__u201C_("$w\u0004z\u0012c(J\u0016}\u001f"), 7);
        spr_u00B6_ = new sprlms(sprliy.spr_u2156__u201C_(">z>w(n2g\"w"), 8, spruzf.spr_u2156__u201C_("]\u000e}\u0003k\u001aQ3a\u0003"), 8);
        spr_u2031_ = new sprlms(sprliy.spr_u2156__u201C_("p4p9f |)b>k2g\"w"), 9, spruzf.spr_u2156__u201C_("$w\u0004z\u0012c(J\u0016}\u001fQ3a\u0003"), 9);
        spr_u201C_ = new sprlms(sprliy.spr_u2156__u201C_("p4p9f |)b>k2g\"w2g\"w"), 10, spruzf.spr_u2156__u201C_("$w\u0004z\u0012c(J\u0016}\u001fQ3a\u0003Q3a\u0003"), 10);
        sprlms[] sprlmsArray = new sprlms[11];
        sprlmsArray[0] = spr_u203C_;
        sprlmsArray[1] = spr_u2021_;
        sprlmsArray[2] = spr_u2020_;
        sprlmsArray[3] = spr_u201D_;
        sprlmsArray[4] = spr_u00A9_;
        sprlmsArray[5] = spr_u2019_;
        sprlmsArray[6] = spr_u2022_;
        sprlmsArray[7] = spr_u2026_;
        sprlmsArray[8] = spr_u00B6_;
        sprlmsArray[9] = spr_u2031_;
        sprlmsArray[10] = spr_u201C_;
        spr_u2122_ = sprlmsArray;
    }

    public static sprlms[] values() {
        return (sprlms[])spr_u2122_.clone();
    }

    private sprlms(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00AE_ = displayName;
        this.spr_u2018_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprlms spr_u2523__u2557_(long value) {
        int a;
        sprlms[] a2 = sprlms.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprliy.spr_u2156__u201C_("#LMK\fU\b\u0003\u0019K\u0004PMP\u0014N\u000fL\u0001L\nZ9Z\u001dF"));
    }
}

