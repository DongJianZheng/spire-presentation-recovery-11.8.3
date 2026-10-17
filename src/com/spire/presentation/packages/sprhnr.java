/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprnas
 *  com.spire.presentation.packages.sprpgo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprnas;
import com.spire.presentation.packages.sprpgo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhnr
extends recovery.build.EnumBase<sprhnr> {
    private String spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprhnr spr_u2020_;
    public static final /* enum */ sprhnr spr_u2026_;
    public static final /* enum */ sprhnr spr_u203C_;
    public static final /* enum */ sprhnr spr_u201D_;
    private static final /* synthetic */ sprhnr[] spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprhnr spr_u251F__u2541_(long value) {
        int a;
        sprhnr[] a2 = sprhnr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprnas.spr_u2156__u201C_("k\\\u0005[DE@\u0013Q[L@\u0005qJ\\IVD]f\\K@QADZKG"));
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    static {
        spr_u203C_ = new sprhnr(sprpgo.spr_u2156__u201C_("xChSq"), 0, sprnas.spr_u2156__u201C_("vTFD_"), 0);
        spr_u201D_ = new sprhnr(sprpgo.spr_u2156__u201C_("UoW|Fx@bFuSsMr@bWlG|^bFr"), 1, sprnas.spr_u2156__u201C_("bA@RQVWlq[D]z|Wl`BPRIlq\\"), 1);
        spr_u2020_ = new sprhnr(sprpgo.spr_u2156__u201C_("qWnAbFuSsMr@bWlG|^bFr"), 2, sprnas.spr_u2156__u201C_("\u007f@@Vlq[D]z|Wl`BPRIlq\\"), 2);
        spr_u2026_ = new sprhnr(sprpgo.spr_u2156__u201C_("\\r\\x"), 3, sprnas.spr_u2156__u201C_("k\\KV"), 3);
        sprhnr[] sprhnrArray = new sprhnr[4];
        sprhnrArray[0] = spr_u203C_;
        sprhnrArray[1] = spr_u201D_;
        sprhnrArray[2] = spr_u2020_;
        sprhnrArray[3] = spr_u2026_;
        spr_u2031_ = sprhnrArray;
    }

    private sprhnr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprhnr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhnr.class, name);
    }

    public static sprhnr[] values() {
        return (sprhnr[])spr_u2031_.clone();
    }
}

