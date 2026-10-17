/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbho
 *  com.spire.presentation.packages.sprdkg
 *  com.spire.presentation.packages.sprdmia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbho;
import com.spire.presentation.packages.sprdkg;
import com.spire.presentation.packages.sprdmia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprijs
extends recovery.build.EnumBase<sprijs> {
    private static final /* synthetic */ sprijs[] spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sprijs spr_u2026_;
    public static final /* enum */ sprijs spr_u203C_;
    public static final /* enum */ sprijs spr_u201D_;
    private String spr_u2031_;

    static {
        spr_u203C_ = new sprijs(sprdkg.spr_u2156__u201C_("\r+\u001c:"), 0, sprbho.spr_u2156__u201C_("\u0011Z K"), 1);
        spr_u201D_ = new sprijs(sprdkg.spr_u2156__u201C_("\u001c'\r-\u0013+"), 1, sprbho.spr_u2156__u201C_("\u0000V1\\/Z"), 2);
        spr_u2026_ = new sprijs(sprdkg.spr_u2156__u201C_("=\u0017/\u000f+"), 2, sprbho.spr_u2156__u201C_("l+^3Z"), 3);
        sprijs[] sprijsArray = new sprijs[3];
        sprijsArray[0] = spr_u203C_;
        sprijsArray[1] = spr_u201D_;
        sprijsArray[2] = spr_u2026_;
        spr_u2018_ = sprijsArray;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public static sprijs[] values() {
        return (sprijs[])spr_u2018_.clone();
    }

    public static sprijs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprijs.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    private sprijs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2020_ = value;
    }

    public static sprijs spr_u2109__u2547_(long value) {
        int a;
        sprijs[] a2 = sprijs.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprdkg.spr_u2156__u201C_("\u0011\u0001\u007f\u0006>\u0018:N+\u00066\u001d\u007f\u001d&\u0003=\u00013\u00018\u0017\u000b\u0017/\u000b"));
    }
}

