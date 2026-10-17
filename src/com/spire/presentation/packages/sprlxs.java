/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprhzz
 *  com.spire.presentation.pdf.security.PdfSecurity
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprhzz;
import com.spire.presentation.pdf.security.PdfSecurity;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprlxs
extends recovery.build.EnumBase<sprlxs> {
    public static final /* enum */ sprlxs spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprlxs spr_u2020_;
    public static final /* enum */ sprlxs spr_u2026_;
    private String spr_u203C_;
    private static final /* synthetic */ sprlxs[] spr_u201D_;
    public static final /* enum */ sprlxs spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprlxs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprlxs.class, name);
    }

    static {
        spr_u2026_ = new sprlxs(PdfSecurity.spr_u2156__u201C_("2983\"1.9\"3"), 0, sprhzz.spr_u2156__u201C_("JR@xzZvRzX"), 0);
        spr_u2031_ = new sprlxs(PdfSecurity.spr_u2156__u201C_("#+#5981.%4#"), 1, sprhzz.spr_u2156__u201C_("HsHmR@zvNlH"), 1);
        spr_u201C_ = new sprlxs(PdfSecurity.spr_u2156__u201C_("3;3%)(+64#"), 2, sprhzz.spr_u2156__u201C_("kPkNqcS]lH"), 2);
        spr_u2020_ = new sprlxs(PdfSecurity.spr_u2156__u201C_("#+#5986+;"), 3, sprhzz.spr_u2156__u201C_("HsHmR@}sP"), 3);
        sprlxs[] sprlxsArray = new sprlxs[4];
        sprlxsArray[0] = spr_u2026_;
        sprlxsArray[1] = spr_u2031_;
        sprlxsArray[2] = spr_u201C_;
        sprlxsArray[3] = spr_u2020_;
        spr_u201D_ = sprlxsArray;
    }

    private sprlxs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprlxs spr_u224B__u2556_(int value) {
        int a;
        sprlxs[] a2 = sprlxs.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(PdfSecurity.spr_u2156__u201C_(")\u0018G\u001f\u0006\u0001\u0002W\u0013\u001f\u000e\u0004G\u0004\u0013\u0005\u000e\u0019\u00006\u000b\u001e\u0000\u0019\n\u0012\t\u0003"));
    }

    public static sprlxs[] values() {
        return (sprlxs[])spr_u201D_.clone();
    }
}

