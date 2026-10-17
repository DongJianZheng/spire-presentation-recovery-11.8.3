/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprlwba
 *  com.spire.presentation.packages.sprzuo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprlwba;
import com.spire.presentation.packages.sprzuo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprogba
extends recovery.build.EnumBase<sprogba> {
    public static final /* enum */ sprogba spr_u00B6_;
    private int spr_u201C_;
    public static final /* enum */ sprogba spr_u2018_;
    public static final /* enum */ sprogba spr_u2020_;
    public static final /* enum */ sprogba spr_u2026_;
    private static final /* synthetic */ sprogba[] spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprogba spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    private sprogba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u201C_ = value;
    }

    static {
        spr_u2031_ = new sprogba(sprzuo.spr_u2156__u201C_("\u0005 \u000f%\u001e!\u0007 "), 0, sprlwba.spr_u2156__u201C_("\u001a6\u0010\u0013!786"), -1);
        spr_u00B6_ = new sprogba(sprzuo.spr_u2156__u201C_("\u001e!\u001e+"), 1, sprlwba.spr_u2156__u201C_("\u00017!="), 0);
        spr_u2026_ = new sprogba(sprzuo.spr_u2156__u201C_("!\u001e+\u000f-\u001f\"\u001f<"), 2, sprlwba.spr_u2156__u201C_("\u0017!=\u0010\u001b 4 *"), 1);
        spr_u2020_ = new sprogba(sprzuo.spr_u2156__u201C_("\u00049\u001f1\u0013!\u001c!\u0002="), 3, sprlwba.spr_u2156__u201C_("\u001b/ \u0007\f7#7=+"), 2);
        spr_u2018_ = new sprogba(sprzuo.spr_u2156__u201C_("\u0000<\u0015=\u0015:"), 4, sprlwba.spr_u2156__u201C_("\u001f**+*,"), 3);
        sprogba[] sprogbaArray = new sprogba[5];
        sprogbaArray[0] = spr_u2031_;
        sprogbaArray[1] = spr_u00B6_;
        sprogbaArray[2] = spr_u2026_;
        sprogbaArray[3] = spr_u2020_;
        sprogbaArray[4] = spr_u2018_;
        spr_u203C_ = sprogbaArray;
    }

    public static sprogba spr_u2158__u322D__u20DF_(long value) {
        int a;
        sprogba[] a2 = sprogba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprzuo.spr_u2156__u201C_("\u001e\u0001p\u00061\u00185N$\u00069\u001dp\u001d$\u001c9\u00007/<\u00077\u0000=\u000b>\u001a"));
    }

    public static sprogba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprogba.class, name);
    }

    public static sprogba[] values() {
        return (sprogba[])spr_u203C_.clone();
    }
}

