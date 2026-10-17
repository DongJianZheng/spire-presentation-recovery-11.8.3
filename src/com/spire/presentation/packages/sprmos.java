/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdkg
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprylaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdkg;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprylaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmos
extends recovery.build.EnumBase<sprmos> {
    private int spr_u201C_;
    private static final /* synthetic */ sprmos[] spr_u2018_;
    public static final /* enum */ sprmos spr_u2020_;
    public static final /* enum */ sprmos spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprmos spr_u201D_;
    public static final /* enum */ sprmos spr_u2031_;

    public static sprmos valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmos.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    private sprmos(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201C_ = value;
    }

    static {
        spr_u201D_ = new sprmos(sprdkg.spr_u2156__u201C_("*\u001a(\u001e;\u0013:"), 0, "Default", -1);
        spr_u2031_ = new sprmos(sprylaa.spr_u2156__u201C_("`DgEv"), 1, sprdkg.spr_u2156__u201C_("<0\u001b1\n"), 0);
        spr_u2026_ = new sprmos(sprylaa.spr_u2156__u201C_("pNdN~"), 2, sprdkg.spr_u2156__u201C_(",:\u0018:\u0002"), 1);
        spr_u2020_ = new sprmos(sprylaa.spr_u2156__u201C_("\u007fBfN`"), 3, sprdkg.spr_u2156__u201C_("#6\u001a:\u001c"), 2);
        sprmos[] sprmosArray = new sprmos[4];
        sprmosArray[0] = spr_u201D_;
        sprmosArray[1] = spr_u2031_;
        sprmosArray[2] = spr_u2026_;
        sprmosArray[3] = spr_u2020_;
        spr_u2018_ = sprmosArray;
    }

    public static sprmos[] values() {
        return (sprmos[])spr_u2018_.clone();
    }

    public static sprmos spr_u254B__u2547_(long value) {
        int a;
        sprmos[] a2 = sprmos.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprylaa.spr_u2156__u201C_("E]+ZjDn\u0012\u007fZbA+Ar_i]g]lK_K{W"));
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }
}

