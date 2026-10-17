/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprsvda
 *  com.spire.presentation.packages.sprxmf
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprsvda;
import com.spire.presentation.packages.sprxmf;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhxaa
extends recovery.build.EnumBase<sprhxaa> {
    public static final /* enum */ sprhxaa spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprhxaa spr_u2020_;
    public static final /* enum */ sprhxaa spr_u2026_;
    private static final /* synthetic */ sprhxaa[] spr_u203C_;
    public static final /* enum */ sprhxaa spr_u201D_;
    private String spr_u2031_;

    public static sprhxaa[] values() {
        return (sprhxaa[])spr_u203C_.clone();
    }

    private sprhxaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprhxaa spr_uFE34__u3180_(long value) {
        int a;
        sprhxaa[] a2 = sprhxaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprsvda.spr_u2156__u201C_("nE\u0000BA\\E\nTBIY\u0000YTXIDGkLCGDMON^"));
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    static {
        spr_u2026_ = new sprhxaa(sprxmf.spr_u2156__u201C_("A\\CP"), 0, sprsvda.spr_u2156__u201C_("lCNO"), 0);
        spr_u201C_ = new sprhxaa(sprxmf.spr_u2156__u201C_("VXG[P"), 1, sprsvda.spr_u2156__u201C_("iUXVO"), 1);
        spr_u201D_ = new sprhxaa(sprxmf.spr_u2156__u201C_("[HBREBYTRB["), 2, sprsvda.spr_u2156__u201C_("dE]\u007fzOFYMOD"), 2);
        spr_u2020_ = new sprhxaa(sprxmf.spr_u2156__u201C_("VAZ^PREBYTRB["), 3, sprsvda.spr_u2156__u201C_("iLESO\u007fzOFYMOD"), 3);
        sprhxaa[] sprhxaaArray = new sprhxaa[4];
        sprhxaaArray[0] = spr_u2026_;
        sprhxaaArray[1] = spr_u201C_;
        sprhxaaArray[2] = spr_u201D_;
        sprhxaaArray[3] = spr_u2020_;
        spr_u203C_ = sprhxaaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static sprhxaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhxaa.class, name);
    }
}

