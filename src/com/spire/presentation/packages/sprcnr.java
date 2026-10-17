/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprple
 *  com.spire.presentation.packages.sprweaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprple;
import com.spire.presentation.packages.sprweaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprcnr
extends recovery.build.EnumBase<sprcnr> {
    private static final /* synthetic */ sprcnr[] spr_u2020_;
    private int spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprcnr spr_u201D_;
    public static final /* enum */ sprcnr spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprcnr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprcnr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    private sprcnr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprcnr spr_u2042__u253F_(long value) {
        int a;
        sprcnr[] a2 = sprcnr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprweaa.spr_u2156__u201C_("KY%^d@`\u0016q^lE%E|[gYiYbOQOuS"));
    }

    static {
        spr_u2031_ = new sprcnr(sprple.spr_u2156__u201C_("KcWaD`ZhL~@oQeJb"), 0, sprweaa.spr_u2156__u201C_("KYw[dZZrlD`Uq_jX"), 0);
        spr_u201D_ = new sprcnr(sprple.spr_u2156__u201C_("WiSiW\u007f@hZhL~@oQeJb"), 1, sprweaa.spr_u2156__u201C_("WSsSwE`RZrlD`Uq_jX"), 1);
        sprcnr[] sprcnrArray = new sprcnr[2];
        sprcnrArray[0] = spr_u2031_;
        sprcnrArray[1] = spr_u201D_;
        spr_u2020_ = sprcnrArray;
    }

    public static sprcnr[] values() {
        return (sprcnr[])spr_u2020_.clone();
    }
}

