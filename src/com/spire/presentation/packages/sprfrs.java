/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprufba
 *  com.spire.presentation.packages.sprwbf
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprufba;
import com.spire.presentation.packages.sprwbf;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprfrs
extends recovery.build.EnumBase<sprfrs> {
    public static final /* enum */ sprfrs spr_u00B6_;
    private int spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ sprfrs spr_u2020_;
    public static final /* enum */ sprfrs spr_u2026_;
    private static final /* synthetic */ sprfrs[] spr_u203C_;
    public static final /* enum */ sprfrs spr_u201D_;
    public static final /* enum */ sprfrs spr_u2031_;

    public static sprfrs[] values() {
        return (sprfrs[])spr_u203C_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    static {
        spr_u2020_ = new sprfrs(sprwbf.spr_u2156__u201C_("\u0014y\u001es\u0004q\by\u0004s"), 0, sprufba.spr_u2156__u201C_("W(]\u0002g k(g\""), 0);
        spr_u2026_ = new sprfrs(sprwbf.spr_u2156__u201C_("c\rg\u0003c\u001ev\r{\u001ev\u0015h\u000ey\u0002r"), 1, sprufba.spr_u2156__u201C_("2n6`2]\u0007n*]\u0007v\u0019M(a#"), 1);
        spr_u2031_ = new sprfrs(sprwbf.spr_u2156__u201C_("c\rg\u0003c\u001eg"), 2, sprufba.spr_u2156__u201C_("2n6`2]\u0016"), 2);
        spr_u201D_ = new sprfrs(sprwbf.spr_u2156__u201C_("\u0015{\u0011u\u0015h\u0002b\u0012c"), 3, sprufba.spr_u2156__u201C_("v*r$v\u0019A3q2"), 3);
        spr_u00B6_ = new sprfrs(sprwbf.spr_u2156__u201C_("c\rg\u0003c\u001e`\tx\rr"), 4, sprufba.spr_u2156__u201C_("2n6`2]\u0011j)n#"), 4);
        sprfrs[] sprfrsArray = new sprfrs[5];
        sprfrsArray[0] = spr_u2020_;
        sprfrsArray[1] = spr_u2026_;
        sprfrsArray[2] = spr_u2031_;
        sprfrsArray[3] = spr_u201D_;
        sprfrsArray[4] = spr_u00B6_;
        spr_u203C_ = sprfrsArray;
    }

    public static sprfrs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprfrs.class, name);
    }

    private sprfrs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201C_ = value;
    }

    public static sprfrs spr_u251E__u2556_(int value) {
        int a;
        sprfrs[] a2 = sprfrs.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprwbf.spr_u2156__u201C_("\u000fXa_ A$\u00175_(DaD5E(Y&v-^&Y,R/C"));
    }
}

