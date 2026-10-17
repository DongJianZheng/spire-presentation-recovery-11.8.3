/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spramk
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprucaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spramk;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprucaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprlwaa
extends recovery.build.EnumBase<sprlwaa> {
    private static final /* synthetic */ sprlwaa[] spr_u2018_;
    private int spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprlwaa spr_u203C_;
    public static final /* enum */ sprlwaa spr_u201D_;
    public static final /* enum */ sprlwaa spr_u2031_;

    public static sprlwaa spr_u215C__u25A4_(long value) {
        int a;
        sprlwaa[] a2 = sprlwaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spramk.spr_u2156__u201C_("gB\tEH[L\r]E@^\t^]_@CNlEDNCDHGY"));
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    private sprlwaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2020_ = value;
    }

    public static sprlwaa[] values() {
        return (sprlwaa[])spr_u2018_.clone();
    }

    public static sprlwaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprlwaa.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    static {
        spr_u201D_ = new sprlwaa(sprucaa.spr_u2156__u201C_("$z,y$` k'm:d$f$s7u5|"), 0, spramk.spr_u2156__u201C_("hC@@HYLrkTv}H_HJ[LYE"), 0);
        spr_u203C_ = new sprlwaa(sprucaa.spr_u2156__u201C_("u+}(u1q:v<k2{7p"), 1, spramk.spr_u2156__u201C_("lGDDL]HvoPr~B[I"), 1);
        spr_u2031_ = new sprlwaa(sprucaa.spr_u2156__u201C_("$z,y$` k'm:w-u7u&` f"), 2, spramk.spr_u2156__u201C_("hC@@HYLrkTvnAL[LJYL_"), 2);
        sprlwaa[] sprlwaaArray = new sprlwaa[3];
        sprlwaaArray[0] = spr_u201D_;
        sprlwaaArray[1] = spr_u203C_;
        sprlwaaArray[2] = spr_u2031_;
        spr_u2018_ = sprlwaaArray;
    }
}

