/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.spridb
 *  com.spire.presentation.packages.spruvy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spridb;
import com.spire.presentation.packages.spruvy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprgwba
extends recovery.build.EnumBase<sprgwba> {
    private static final /* synthetic */ sprgwba[] spr_u00B6_;
    public static final /* enum */ sprgwba spr_u201C_;
    public static final /* enum */ sprgwba spr_u2018_;
    public static final /* enum */ sprgwba spr_u2020_;
    public static final /* enum */ sprgwba spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprgwba spr_u201D_;
    private String spr_u2031_;

    public static sprgwba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprgwba.class, name);
    }

    public static sprgwba spr_u201C__u3027_(long value) {
        int a;
        sprgwba[] a2 = sprgwba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spridb.spr_u2156__u201C_("PH>O\u007fQ{\u0007jOwT>TjUwIyfrNyIsBpS"));
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    private sprgwba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprgwba[] values() {
        return (sprgwba[])spr_u00B6_.clone();
    }

    static {
        spr_u2026_ = new sprgwba(spruvy.spr_u2156__u201C_("cbafrks"), 0, "Default", 0);
        spr_u201D_ = new sprgwba(spridb.spr_u2156__u201C_("]rMsQj"), 1, spruvy.spr_u2156__u201C_("dRTSHJ"), 1);
        spr_u2018_ = new sprgwba(spridb.spr_u2156__u201C_("eGxNbLd[iJfYb"), 2, spruvy.spr_u2156__u201C_("e^xwBUDBISF@B"), 2);
        spr_u201C_ = new sprgwba(spridb.spr_u2156__u201C_("\\~AwQt"), 3, spruvy.spr_u2156__u201C_("e^xwHT"), 3);
        spr_u2020_ = new sprgwba(spridb.spr_u2156__u201C_("\\~Aq_kKb"), 4, spruvy.spr_u2156__u201C_("e^xqFKRB"), 4);
        sprgwba[] sprgwbaArray = new sprgwba[5];
        sprgwbaArray[0] = spr_u2026_;
        sprgwbaArray[1] = spr_u201D_;
        sprgwbaArray[2] = spr_u2018_;
        sprgwbaArray[3] = spr_u201C_;
        sprgwbaArray[4] = spr_u2020_;
        spr_u00B6_ = sprgwbaArray;
    }
}

