/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprnnca
 *  com.spire.presentation.packages.sproah
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprnnca;
import com.spire.presentation.packages.sproah;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprker
extends recovery.build.EnumBase<sprker> {
    public static final /* enum */ sprker spr_u201C_;
    private int spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprker spr_u2026_;
    private static final /* synthetic */ sprker[] spr_u203C_;
    public static final /* enum */ sprker spr_u201D_;
    public static final /* enum */ sprker spr_u2031_;

    public static sprker[] values() {
        return (sprker[])spr_u203C_.clone();
    }

    public static sprker valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprker.class, name);
    }

    static {
        spr_u201D_ = new sprker(sprnnca.spr_u2156__u201C_("\u001cY\u001cS"), 0, sproah.spr_u2156__u201C_("\u0012*\u0012 "), -1);
        spr_u201C_ = new sprker(sprnnca.spr_u2156__u201C_("\u0016_\u0001U\u0000S\u0006S"), 1, sproah.spr_u2156__u201C_("\u0018,\u000f&\u000e \b "), 0);
        spr_u2026_ = new sprker(sprnnca.spr_u2156__u201C_("\u001e_\u001cS\u0013D"), 2, sproah.spr_u2156__u201C_("\u0010,\u0012 \u001d7"), 1);
        spr_u2031_ = new sprker(sprnnca.spr_u2156__u201C_("P\u001dD\u001fC\u001eW"), 3, sproah.spr_u2156__u201C_("#\u00137\u00110\u0010$"), 2);
        sprker[] sprkerArray = new sprker[4];
        sprkerArray[0] = spr_u201D_;
        sprkerArray[1] = spr_u201C_;
        sprkerArray[2] = spr_u2026_;
        sprkerArray[3] = spr_u2031_;
        spr_u203C_ = sprkerArray;
    }

    public static sprker spr_u21A0__u253A_(long value) {
        int a;
        sprker[] a2 = sprker.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprnnca.spr_u2156__u201C_("\u001cyr~3`76&~;ere+{0y>y5o\u0006o\"s"));
    }

    private sprker(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2018_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }
}

