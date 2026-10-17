/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcye
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprgpx
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcye;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprgpx;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtwaa
extends recovery.build.EnumBase<sprtwaa> {
    private static final /* synthetic */ sprtwaa[] spr_u2018_;
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprtwaa spr_u203C_;
    public static final /* enum */ sprtwaa spr_u201D_;
    public static final /* enum */ sprtwaa spr_u2031_;

    private sprtwaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprtwaa spr_u2588__u3180_(long value) {
        int a;
        sprtwaa[] a2 = sprtwaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprgpx.spr_u2156__u201C_("5\t[\u000e\u001a\u0010\u001eF\u000f\u000e\u0012\u0015[\u0015\u000f\u0014\u0012\b\u001c'\u0017\u000f\u001c\b\u0016\u0003\u0015\u0012"));
    }

    static {
        spr_u2031_ = new sprtwaa(sprcye.spr_u2156__u201C_("\u000e0\u001f!\u001d;\u001b9\u0019"), 0, sprgpx.spr_u2156__u201C_("4\u001e\u0005\u000f\u0007\u0015\u0001\u0017\u0003"), 1);
        spr_u203C_ = new sprtwaa(sprcye.spr_u2156__u201C_("\u00199\u0010<\f&\u0019"), 1, sprgpx.spr_u2156__u201C_("#\u0017\n\u0012\u0016\b\u0003"), 3);
        spr_u201D_ = new sprtwaa(sprcye.spr_u2156__u201C_("9\u0015;\u0019"), 2, sprgpx.spr_u2156__u201C_("7\u000f\u0015\u0003"), 20);
        sprtwaa[] sprtwaaArray = new sprtwaa[3];
        sprtwaaArray[0] = spr_u2031_;
        sprtwaaArray[1] = spr_u203C_;
        sprtwaaArray[2] = spr_u201D_;
        spr_u2018_ = sprtwaaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprtwaa[] values() {
        return (sprtwaa[])spr_u2018_.clone();
    }

    public static sprtwaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtwaa.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }
}

