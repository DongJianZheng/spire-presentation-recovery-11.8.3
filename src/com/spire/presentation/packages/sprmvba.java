/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprqnaa
 *  com.spire.presentation.packages.sprzvo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprqnaa;
import com.spire.presentation.packages.sprzvo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmvba
extends recovery.build.EnumBase<sprmvba> {
    private static final /* synthetic */ sprmvba[] spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprmvba spr_u203C_ = new sprmvba(sprqnaa.spr_u2156__u201C_("\u0012\u0004\u0002"), 0, sprzvo.spr_u2156__u201C_("w&G"), 0);
    public static final /* enum */ sprmvba spr_u201D_ = new sprmvba(sprqnaa.spr_u2156__u201C_("\u0000\f\u0015"), 1, sprzvo.spr_u2156__u201C_("e.P"), 1);
    private String spr_u2031_;

    public static sprmvba spr_u251B__u3020_(long value) {
        int a;
        sprmvba[] a2 = sprmvba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprzvo.spr_u2156__u201C_("\tZg]&C\"\u00153].FgF3G.[ t+\\ [*P)A"));
    }

    static {
        sprmvba[] sprmvbaArray = new sprmvba[2];
        sprmvbaArray[0] = spr_u203C_;
        sprmvbaArray[1] = spr_u201D_;
        spr_u2020_ = sprmvbaArray;
    }

    public static sprmvba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmvba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static sprmvba[] values() {
        return (sprmvba[])spr_u2020_.clone();
    }

    private sprmvba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2026_ = value;
    }
}

