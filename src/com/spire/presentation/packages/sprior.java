/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprnrj
 *  com.spire.presentation.packages.sprpzy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprnrj;
import com.spire.presentation.packages.sprpzy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprior
extends recovery.build.EnumBase<sprior> {
    public static final /* enum */ sprior spr_u201C_ = new sprior(sprnrj.spr_u2156__u201C_("d=d7"), 0, sprpzy.spr_u2156__u201C_("\u0011X1R"), 0);
    private String spr_u2018_;
    private int spr_u2020_;
    private static final /* synthetic */ sprior[] spr_u2026_;
    public static final /* enum */ sprior spr_u203C_;
    public static final /* enum */ sprior spr_u201D_;
    public static final /* enum */ sprior spr_u2031_;

    private sprior(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2020_ = value;
    }

    public static sprior spr_u322D__u20DF__u253E_(long value) {
        int a;
        sprior[] a2 = sprior.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprpzy.spr_u2156__u201C_("\u0011X\u007f_>A:\u0017+_6D\u007fD&Z=X3X8N\u000bN/R"));
    }

    static {
        spr_u201D_ = new sprior(sprnrj.spr_u2156__u201C_("&e\""), 1, "Top", 1);
        spr_u203C_ = new sprior(sprpzy.spr_u2156__u201C_("\u0012~\u001bs\u0013r"), 2, sprnrj.spr_u2156__u201C_("g\u001bN\u0016F\u0017"), 2);
        spr_u2031_ = new sprior(sprpzy.spr_u2156__u201C_("\u001dx\u000bc\u0010z"), 3, "Bottom", 3);
        sprior[] spriorArray = new sprior[4];
        spriorArray[0] = spr_u201C_;
        spriorArray[1] = spr_u201D_;
        spriorArray[2] = spr_u203C_;
        spriorArray[3] = spr_u2031_;
        spr_u2026_ = spriorArray;
    }

    public static sprior valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprior.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public static sprior[] values() {
        return (sprior[])spr_u2026_.clone();
    }
}

