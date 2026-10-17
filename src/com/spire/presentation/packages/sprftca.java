/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sproxn
 *  com.spire.presentation.packages.sprwzj
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sproxn;
import com.spire.presentation.packages.sprwzj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprftca
extends recovery.build.EnumBase<sprftca> {
    private int spr_u203C_;
    public static final /* enum */ sprftca EAST_ASIAN;
    private static final /* synthetic */ sprftca[] spr_u201D_;
    public static final /* enum */ sprftca LATIN;
    public static final /* enum */ sprftca COMPLEX_SCRIPT;
    private String spr_u2031_;

    public static sprftca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprftca.class, name);
    }

    public static sprftca spr_u203C__u2158_(long value) {
        int a;
        sprftca[] a2 = sprftca.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprwzj.spr_u2156__u201C_(" \u001bN\u001c\u000f\u0002\u000bT\u001a\u001c\u0007\u0007N\u0007\u0017\u0019\f\u001b\u0002\u001b\t\r:\r\u001e\u0011"));
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static sprftca[] values() {
        return (sprftca[])spr_u201D_.clone();
    }

    public static int[] spr_u2551__u00AC_() {
        int[] nArray = new int[3];
        nArray[0] = 0;
        nArray[1] = 1;
        nArray[2] = 2;
        return nArray;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    private sprftca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        LATIN = new sprftca(sproxn.spr_u2156__u201C_("?0'8="), 0, sprwzj.spr_u2156__u201C_("8\u000f\u0000\u0007\u001a"), 0);
        EAST_ASIAN = new sprftca(sproxn.spr_u2156__u201C_("42\"'.2\":0="), 1, sprwzj.spr_u2156__u201C_("+\u0015\u001d\u000015\u001d\u001d\u000f\u001a"), 1);
        COMPLEX_SCRIPT = new sprftca(sproxn.spr_u2156__u201C_("2<<#=6),\"0#:!'"), 2, sprwzj.spr_u2156__u201C_("-\u001b\u0003\u0004\u0002\u0011\u0016+=\u0017\u001c\u001d\u001e\u0000"), 2);
        sprftca[] sprftcaArray = new sprftca[3];
        sprftcaArray[0] = LATIN;
        sprftcaArray[1] = EAST_ASIAN;
        sprftcaArray[2] = COMPLEX_SCRIPT;
        spr_u201D_ = sprftcaArray;
    }
}

