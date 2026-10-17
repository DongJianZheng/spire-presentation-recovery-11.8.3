/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.spridfa
 *  com.spire.presentation.packages.sprjmo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spridfa;
import com.spire.presentation.packages.sprjmo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprdgba
extends recovery.build.EnumBase<sprdgba> {
    public static final /* enum */ sprdgba spr_u00AE_;
    private static final /* synthetic */ sprdgba[] spr_u00A9_;
    public static final /* enum */ sprdgba spr_u2019_;
    public static final /* enum */ sprdgba spr_u00B6_;
    public static final /* enum */ sprdgba spr_u201C_;
    private int spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprdgba spr_u2026_;
    public static final /* enum */ sprdgba spr_u203C_;
    public static final /* enum */ sprdgba spr_u201D_;
    public static final /* enum */ sprdgba spr_u2031_;

    private sprdgba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprdgba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprdgba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprdgba spr_u2589__u322E__u20DE_(long value) {
        int a;
        sprdgba[] a2 = sprdgba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprjmo.spr_u2156__u201C_("DA*FkXo\u000e~Fc]*]~\\c@mofGm@gKdZ"));
    }

    static {
        spr_u2026_ = new sprdgba(spridfa.spr_u2156__u201C_("\"Y(\\9X Y"), 0, sprjmo.spr_u2156__u201C_("_@UedA}@"), -1);
        spr_u00B6_ = new sprdgba(spridfa.spr_u2156__u201C_("9X9R"), 1, sprjmo.spr_u2156__u201C_("DAdK"), 0);
        spr_u203C_ = new sprdgba(spridfa.spr_u2156__u201C_("$C6Y3V%S"), 2, sprjmo.spr_u2156__u201C_("YZk@nOxJ"), 1);
        spr_u00AE_ = new sprdgba(spridfa.spr_u2156__u201C_("Q%X:H4X%Y2E(&"), 3, sprjmo.spr_u2156__u201C_("hxAgqIAx@o\\U\u001f"), 2);
        spr_u201C_ = new sprdgba(spridfa.spr_u2156__u201C_("Q%X:H4X%Y2E(%"), 4, sprjmo.spr_u2156__u201C_("hxAgqIAx@o\\U\u001c"), 3);
        spr_u2031_ = new sprdgba(spridfa.spr_u2156__u201C_("Q%X:H4X%Y2E($"), 5, sprjmo.spr_u2156__u201C_("hxAgqIAx@o\\U\u001d"), 4);
        spr_u2019_ = new sprdgba(spridfa.spr_u2156__u201C_("Q%X:H4X%Y2E(#"), 6, sprjmo.spr_u2156__u201C_("hxAgqIAx@o\\U\u001a"), 5);
        spr_u201D_ = new sprdgba(spridfa.spr_u2156__u201C_("Q%X:H4R9C2E"), 7, sprjmo.spr_u2156__u201C_("hxAgqIKdZo\\"), 6);
        sprdgba[] sprdgbaArray = new sprdgba[8];
        sprdgbaArray[0] = spr_u2026_;
        sprdgbaArray[1] = spr_u00B6_;
        sprdgbaArray[2] = spr_u203C_;
        sprdgbaArray[3] = spr_u00AE_;
        sprdgbaArray[4] = spr_u201C_;
        sprdgbaArray[5] = spr_u2031_;
        sprdgbaArray[6] = spr_u2019_;
        sprdgbaArray[7] = spr_u201D_;
        spr_u00A9_ = sprdgbaArray;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprdgba[] values() {
        return (sprdgba[])spr_u00A9_.clone();
    }
}

