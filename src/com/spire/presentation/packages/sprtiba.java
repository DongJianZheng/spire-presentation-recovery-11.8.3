/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprffb
 *  com.spire.presentation.packages.sprtno
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprffb;
import com.spire.presentation.packages.sprtno;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtiba
extends recovery.build.EnumBase<sprtiba> {
    public static final /* enum */ sprtiba spr_u2021_;
    private String spr_u2022_;
    private int spr_u00AE_;
    public static final /* enum */ sprtiba spr_u00A9_;
    public static final /* enum */ sprtiba spr_u2019_;
    public static final /* enum */ sprtiba spr_u00B6_;
    public static final /* enum */ sprtiba spr_u201C_;
    public static final /* enum */ sprtiba spr_u2018_;
    public static final /* enum */ sprtiba spr_u2020_;
    public static final /* enum */ sprtiba spr_u2026_;
    public static final /* enum */ sprtiba spr_u203C_;
    public static final /* enum */ sprtiba spr_u201D_;
    private static final /* synthetic */ sprtiba[] spr_u2031_;

    static {
        spr_u2026_ = new sprtiba(sprtno.spr_u2156__u201C_("F\u0005B"), 0, "Top", 0);
        spr_u201C_ = new sprtiba(sprffb.spr_u2156__u201C_("}\u0017t\u001a|\u001b"), 1, sprtno.spr_u2156__u201C_("\u0007{.v&w"), 1);
        spr_u2019_ = new sprtiba(sprffb.spr_u2156__u201C_("r\u0011d\n\u007f\u0013"), 2, "Bottom", 2);
        spr_u00B6_ = new sprtiba(sprtno.spr_u2156__u201C_("\u001e]\u001aM\tW\u0004F\u000f@\u000fV"), 3, sprffb.spr_u2156__u201C_("d1@\u0001s;^*U,U:"), 3);
        spr_u2020_ = new sprtiba(sprtno.spr_u2156__u201C_("_\u0003V\u000e^\u000fM\tW\u0004F\u000f@\u000fV"), 4, sprffb.spr_u2156__u201C_("\u0013Y:T2U\u0001s;^*U,U:"), 4);
        spr_u2021_ = new sprtiba(sprtno.spr_u2156__u201C_("P\u0005F\u001e]\u0007M\tW\u0004F\u000f@\u000fV"), 5, sprffb.spr_u2156__u201C_("\u001c_*D1]\u0001s;^*U,U:"), 5);
        spr_u00A9_ = new sprtiba(sprtno.spr_u2156__u201C_("\u001e]\u001aM\bS\u0019W\u0006[\u0004W"), 6, sprffb.spr_u2156__u201C_("d1@\u0001r?C;\\7^;"), 6);
        spr_u2018_ = new sprtiba(sprtno.spr_u2156__u201C_("P\u0005F\u001e]\u0007M\bS\u0019W\u0006[\u0004W"), 7, sprffb.spr_u2156__u201C_("\u001c_*D1]\u0001r?C;\\7^;"), 7);
        spr_u201D_ = new sprtiba(sprtno.spr_u2156__u201C_("F\u0005B\u0015Q\u000f\\\u001eW\u0018W\u000eM\bS\u0019W\u0006[\u0004W"), 8, sprffb.spr_u2156__u201C_("\n_.o\u001dU0D;B;T\u0001r?C;\\7^;"), 8);
        spr_u203C_ = new sprtiba(sprtno.spr_u2156__u201C_("\b]\u001eF\u0005_\u0015Q\u000f\\\u001eW\u0018W\u000eM\bS\u0019W\u0006[\u0004W"), 9, sprffb.spr_u2156__u201C_("r1D*_3o\u001dU0D;B;T\u0001r?C;\\7^;"), 9);
        sprtiba[] sprtibaArray = new sprtiba[10];
        sprtibaArray[0] = spr_u2026_;
        sprtibaArray[1] = spr_u201C_;
        sprtibaArray[2] = spr_u2019_;
        sprtibaArray[3] = spr_u00B6_;
        sprtibaArray[4] = spr_u2020_;
        sprtibaArray[5] = spr_u2021_;
        sprtibaArray[6] = spr_u00A9_;
        sprtibaArray[7] = spr_u2018_;
        sprtibaArray[8] = spr_u201D_;
        sprtibaArray[9] = spr_u203C_;
        spr_u2031_ = sprtibaArray;
    }

    private sprtiba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2022_ = displayName;
        this.spr_u00AE_ = value;
    }

    public static sprtiba spr_u00A9__u322F__u20E0_(long value) {
        int a;
        sprtiba[] a2 = sprtiba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprtno.spr_u2156__u201C_("\u0004}jz+d/2>z#aja>`#|-S&{-|'w$f"));
    }

    public static sprtiba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtiba.class, name);
    }

    public static sprtiba[] values() {
        return (sprtiba[])spr_u2031_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u00AE_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2022_;
    }
}

