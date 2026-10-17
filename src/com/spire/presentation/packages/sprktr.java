/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprgjd
 *  com.spire.presentation.packages.sprwtba
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprgjd;
import com.spire.presentation.packages.sprwtba;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprktr
extends recovery.build.EnumBase<sprktr> {
    private static final /* synthetic */ sprktr[] spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprktr spr_u2026_ = new sprktr(sprwtba.spr_u2156__u201C_("\u0011w\u0000k\u000bj\u0016s\u001a"), 0, sprgjd.spr_u2156__u201C_("=C,\u007f\u0007^\u001aG\u0016"), 0);
    public static final /* enum */ sprktr spr_u203C_ = new sprktr(sprwtba.spr_u2156__u201C_("\fq\u0011\u007f\u0013}\u0000k\u000bj\u0016s\u001a"), 1, sprgjd.spr_u2156__u201C_(" E\u001dK\u001fI,\u007f\u0007^\u001aG\u0016"), 1);
    public static final /* enum */ sprktr spr_u201D_ = new sprktr(sprwtba.spr_u2156__u201C_("\u001bw\nz\u0013}\u0000k\u000bj\u0016s\u001a"), 2, sprgjd.spr_u2156__u201C_("7C\u0006N\u001fI,\u007f\u0007^\u001aG\u0016"), 2);
    private int spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public static sprktr spr_u258D__u2543_(long value) {
        int a;
        sprktr[] a2 = sprktr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprgjd.spr_u2156__u201C_("b\u001c\f\u001bM\u0005ISX\u001bE\u0000\f\u0000U\u001eN\u001c@\u001cK\nx\n\\\u0016"));
    }

    private sprktr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2031_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprktr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprktr.class, name);
    }

    public static sprktr[] values() {
        return (sprktr[])spr_u2018_.clone();
    }

    static {
        sprktr[] sprktrArray = new sprktr[3];
        sprktrArray[0] = spr_u2026_;
        sprktrArray[1] = spr_u203C_;
        sprktrArray[2] = spr_u201D_;
        spr_u2018_ = sprktrArray;
    }
}

