/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjuaa
 *  com.spire.presentation.packages.sprzxe
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjuaa;
import com.spire.presentation.packages.sprzxe;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjhs
extends recovery.build.EnumBase<sprjhs> {
    public static final /* enum */ sprjhs spr_u00B6_;
    public static final /* enum */ sprjhs spr_u201C_;
    public static final /* enum */ sprjhs spr_u2018_;
    public static final /* enum */ sprjhs spr_u2020_;
    private String spr_u2026_;
    private static final /* synthetic */ sprjhs[] spr_u203C_;
    public static final /* enum */ sprjhs spr_u201D_;
    private int spr_u2031_;

    public static sprjhs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjhs.class, name);
    }

    public static sprjhs spr_u250F__u2557_(int value) {
        int a;
        sprjhs[] a2 = sprjhs.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprjuaa.spr_u2156__u201C_("=-S*\u00124\u0016b\u0007*\u001a1S1\u00070\u001a,\u0014\u0003\u001f+\u0014,\u001e'\u001d6"));
    }

    private sprjhs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2031_ = value;
    }

    static {
        spr_u2018_ = new sprjhs(sprzxe.spr_u2156__u201C_("3m9g#e/m#g"), 0, sprjuaa.spr_u2156__u201C_("&,,\u0006\u0016$\u001a,\u0016&"), -1);
        spr_u2020_ = new sprjhs(sprzxe.spr_u2156__u201C_("(l(f"), 1, sprjuaa.spr_u2156__u201C_("=-\u001d'"), 0);
        spr_u00B6_ = new sprjhs(sprzxe.spr_u2156__u201C_(".l4j<l(w'o"), 2, "Horizontal", 1);
        spr_u201C_ = new sprjhs(sprjuaa.spr_u2156__u201C_("%\u0007!\u0016:\u00012\u000e"), 3, "Vertical", 2);
        spr_u201D_ = new sprjhs(sprzxe.spr_u2156__u201C_("k)q/y)m2b*|'m\"|0f4w/`'o"), 4, sprjuaa.spr_u2156__u201C_("\n\u001c0\u001a8\u001c,\u0007#\u001f\u001d2,\u0017\u001d%'\u00016\u001a!\u0012."), 3);
        sprjhs[] sprjhsArray = new sprjhs[5];
        sprjhsArray[0] = spr_u2018_;
        sprjhsArray[1] = spr_u2020_;
        sprjhsArray[2] = spr_u00B6_;
        sprjhsArray[3] = spr_u201C_;
        sprjhsArray[4] = spr_u201D_;
        spr_u203C_ = sprjhsArray;
    }

    public static sprjhs[] values() {
        return (sprjhs[])spr_u203C_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }
}

