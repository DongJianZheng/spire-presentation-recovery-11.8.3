/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprdsk
 *  com.spire.presentation.packages.sprpgp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprdsk;
import com.spire.presentation.packages.sprpgp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spramr
extends recovery.build.EnumBase<spramr> {
    public static final /* enum */ spramr spr_u2018_;
    public static final /* enum */ spramr spr_u2020_;
    public static final /* enum */ spramr spr_u2026_;
    private static final /* synthetic */ spramr[] spr_u203C_;
    private int spr_u201D_;
    private String spr_u2031_;

    private spramr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    static {
        spr_u2026_ = new spramr(sprpgp.spr_u2156__u201C_("\u0001`\b\u007f\u0018q\u0002|\u0013w\u0015m\u0006|\u000e\u007f\u0006f\u000e}\t"), 0, sprdsk.spr_u2156__u201C_("#1\n.:\u0000\u0000-\u0011&\u0017\u001c$-\f.\u00047\f,\u000b"), 0);
        spr_u2018_ = new spramr(sprpgp.spr_u2156__u201C_("p\u001em\u000bw\u0011w\u000bm\u0006|\u000e\u007f\u0006f\u000e}\t"), 1, sprdsk.spr_u2156__u201C_("\u0001\u001c\u001c)&\u0013&\t\u001c$-\f.\u00047\f,\u000b"), 1);
        spr_u2020_ = new spramr(sprpgp.spr_u2156__u201C_("\u0003{\u0014s\u0005~\u0002m\u000bw\u0011w\u000bm\u0006f\u0018}\tq\u0002"), 2, sprdsk.spr_u2156__u201C_("!*\u0016\"\u0007/\u0000\u001c)&\u0013&\t\u001c$7:\f\u000b \u0000"), 2);
        spramr[] spramrArray = new spramr[3];
        spramrArray[0] = spr_u2026_;
        spramrArray[1] = spr_u2018_;
        spramrArray[2] = spr_u2020_;
        spr_u203C_ = spramrArray;
    }

    public static spramr spr_u2536__u253F_(long value) {
        int a;
        spramr[] a2 = spramr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprpgp.spr_u2156__u201C_("|(\u0012/S1WgF/[4\u00124K*P(^(U>f>B\""));
    }

    public static spramr[] values() {
        return (spramr[])spr_u203C_.clone();
    }

    public static spramr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spramr.class, name);
    }
}

