/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprgur
 *  com.spire.presentation.packages.spridc
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprgur;
import com.spire.presentation.packages.spridc;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhvr
extends recovery.build.EnumBase<sprhvr> {
    public static final /* enum */ sprhvr spr_u2018_;
    public static final /* enum */ sprhvr spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprhvr spr_u203C_;
    private int spr_u201D_;
    private static final /* synthetic */ sprhvr[] spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprhvr spr_u2013__u2544_(long value) {
        int a;
        sprhvr[] a2 = sprhvr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spridc.spr_u2156__u201C_("\u0007EiB(\\,\n=B YiY0G+E%E.S\u001dS9O"));
    }

    private sprhvr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprhvr[] values() {
        return (sprhvr[])spr_u2031_.clone();
    }

    public static sprhvr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhvr.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    static {
        spr_u203C_ = new sprhvr(sprgur.spr_u2156__u201C_("cUc_"), 0, spridc.spr_u2156__u201C_("\u0007E'O"), 0);
        spr_u2018_ = new sprhvr(sprgur.spr_u2156__u201C_("I`[aV"), 1, spridc.spr_u2156__u201C_("y$K%F"), 1);
        spr_u2020_ = new sprhvr(sprgur.spr_u2156__u201C_("[aV"), 2, spridc.spr_u2156__u201C_("k%F"), 2);
        sprhvr[] sprhvrArray = new sprhvr[3];
        sprhvrArray[0] = spr_u203C_;
        sprhvrArray[1] = spr_u2018_;
        sprhvrArray[2] = spr_u2020_;
        spr_u2031_ = sprhvrArray;
    }
}

