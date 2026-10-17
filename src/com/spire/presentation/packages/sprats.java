/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcez
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprpsz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcez;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprpsz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprats
extends recovery.build.EnumBase<sprats> {
    public static final /* enum */ sprats spr_u2021_;
    public static final /* enum */ sprats spr_u2022_;
    public static final /* enum */ sprats spr_u00AE_;
    public static final /* enum */ sprats spr_u00A9_;
    public static final /* enum */ sprats spr_u2019_;
    public static final /* enum */ sprats spr_u00B6_;
    private static final /* synthetic */ sprats[] spr_u201C_;
    public static final /* enum */ sprats spr_u2018_;
    public static final /* enum */ sprats spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprats spr_u203C_;
    public static final /* enum */ sprats spr_u201D_;
    private int spr_u2031_;

    static {
        spr_u00A9_ = new sprats(sprcez.spr_u2156__u201C_("6E8Z:Y<^0"), 0, sprpsz.spr_u2156__u201C_("\u001fe1z3y5~9"), 0);
        spr_u2022_ = new sprats(sprcez.spr_u2156__u201C_("6E;D0I!E'U4F2E'C!B8"), 1, sprpsz.spr_u2156__u201C_("\u001fe2d9i(e.U\u001df;e.c(b1"), 1);
        spr_u2019_ = new sprats(sprcez.spr_u2156__u201C_("6S6F0U4F2E'C!B8"), 2, sprpsz.spr_u2156__u201C_("\u001fs?f9U\u001df;e.c(b1"), 2);
        spr_u203C_ = new sprats(sprcez.spr_u2156__u201C_("=C0X4X6B,U6B<F1U4F2E'C!B8"), 3, sprpsz.spr_u2156__u201C_("\u0014c9x=x?b%U\u001fb5f8U\u001df;e.c(b1"), 3);
        spr_u00AE_ = new sprats(sprcez.spr_u2156__u201C_("B<O'K'I=S*X:E!U4F2E'C!B8"), 4, sprpsz.spr_u2156__u201C_("B5o.k.i4s\u0003X3e(U\u001df;e.c(b1"), 4);
        spr_u00B6_ = new sprats(sprcez.spr_u2156__u201C_("F<D0K'U4F2E'C!B8"), 5, sprpsz.spr_u2156__u201C_("F5d9k.U\u001df;e.c(b1"), 5);
        spr_u2021_ = new sprats(sprcez.spr_u2156__u201C_("%S'K8C1U4F2E'C!B8"), 6, sprpsz.spr_u2156__u201C_("\fs.k1c8U\u001df;e.c(b1"), 6);
        spr_u2018_ = new sprats(sprcez.spr_u2156__u201C_("&D4A0U4F2E'C!B8"), 7, sprpsz.spr_u2156__u201C_("\u000fd=a9U\u001df;e.c(b1"), 7);
        spr_u201D_ = new sprats(sprcez.spr_u2156__u201C_("&Z4I0U4F2E'C!B8"), 8, sprpsz.spr_u2156__u201C_("\u000fz=i9U\u001df;e.c(b1"), 8);
        spr_u2020_ = new sprats(sprcez.spr_u2156__u201C_("^0R!U4F2E'C!B8"), 9, sprpsz.spr_u2156__u201C_("^9r(U\u001df;e.c(b1"), 9);
        sprats[] spratsArray = new sprats[10];
        spratsArray[0] = spr_u00A9_;
        spratsArray[1] = spr_u2022_;
        spratsArray[2] = spr_u2019_;
        spratsArray[3] = spr_u203C_;
        spratsArray[4] = spr_u00AE_;
        spratsArray[5] = spr_u00B6_;
        spratsArray[6] = spr_u2021_;
        spratsArray[7] = spr_u2018_;
        spratsArray[8] = spr_u201D_;
        spratsArray[9] = spr_u2020_;
        spr_u201C_ = spratsArray;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public static sprats spr_u2247__u2555_(long value) {
        int a;
        sprats[] a2 = sprats.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprcez.spr_u2156__u201C_("D\u001a*\u001dk\u0003oU~\u001dc\u0006*\u0006s\u0018h\u001af\u001am\f^\fz\u0010"));
    }

    public static sprats valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprats.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public static sprats[] values() {
        return (sprats[])spr_u201C_.clone();
    }

    private sprats(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2031_ = value;
    }
}

