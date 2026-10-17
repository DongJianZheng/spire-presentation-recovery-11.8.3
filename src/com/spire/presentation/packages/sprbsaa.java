/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprraz
 *  com.spire.presentation.packages.sprvtb
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprraz;
import com.spire.presentation.packages.sprvtb;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprbsaa
extends recovery.build.EnumBase<sprbsaa> {
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprbsaa spr_u203C_ = new sprbsaa(sprraz.spr_u2156__u201C_("q n&f"), 0, sprvtb.spr_u2156__u201C_("\u001aU%S-"), 0);
    private static final /* synthetic */ sprbsaa[] spr_u201D_;
    public static final /* enum */ sprbsaa spr_u2031_ = new sprbsaa(sprraz.spr_u2156__u201C_("u&p*d=c\"g"), 1, sprvtb.spr_u2156__u201C_("\u001eS;_/H(W,"), 1);

    private sprbsaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    static {
        sprbsaa[] sprbsaaArray = new sprbsaa[2];
        sprbsaaArray[0] = spr_u203C_;
        sprbsaaArray[1] = spr_u2031_;
        spr_u201D_ = sprbsaaArray;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static sprbsaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprbsaa.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprbsaa spr_u2589__u25A2_(long value) {
        int a;
        sprbsaa[] a2 = sprbsaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprraz.spr_u2156__u201C_("!MOJ\u000eT\n\u0002\u001bJ\u0006QOQ\u001bP\u0006L\bc\u0003K\bL\u0002G\u0001V"));
    }

    public static sprbsaa[] values() {
        return (sprbsaa[])spr_u201D_.clone();
    }
}

