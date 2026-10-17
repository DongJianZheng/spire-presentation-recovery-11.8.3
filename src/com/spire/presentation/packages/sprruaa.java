/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprkpr
 *  com.spire.presentation.packages.sprwcq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprkpr;
import com.spire.presentation.packages.sprwcq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprruaa
extends recovery.build.EnumBase<sprruaa> {
    private int spr_u201C_;
    public static final /* enum */ sprruaa spr_u2018_;
    public static final /* enum */ sprruaa spr_u2020_;
    public static final /* enum */ sprruaa spr_u2026_;
    public static final /* enum */ sprruaa spr_u203C_;
    private String spr_u201D_;
    private static final /* synthetic */ sprruaa[] spr_u2031_;

    public static sprruaa spr_u203C__u3181_(long value) {
        int a;
        sprruaa[] a2 = sprruaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprwcq.spr_u2156__u201C_("Y077v)r\u007fc7~,7,c-~1p\u001e{6p1z:y+"));
    }

    public static sprruaa[] values() {
        return (sprruaa[])spr_u2031_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    static {
        spr_u203C_ = new sprruaa(sprkpr.spr_u2156__u201C_("@]BYQTP"), 0, "Default", 0);
        spr_u2018_ = new sprruaa(sprwcq.spr_u2156__u201C_("S\u0010B\u001d[\u001a"), 1, sprkpr.spr_u2156__u201C_("\\kmfta"), 1);
        spr_u2020_ = new sprruaa(sprwcq.spr_u2156__u201C_("D\u0016Y\u0018[\u001a"), 2, sprkpr.spr_u2156__u201C_("Kmvcta"), 2);
        spr_u2026_ = new sprruaa(sprwcq.spr_u2156__u201C_("R\u0012U\u0010D\fR\u001b"), 3, sprkpr.spr_u2156__u201C_("]izkkw}`"), 5);
        sprruaa[] sprruaaArray = new sprruaa[4];
        sprruaaArray[0] = spr_u203C_;
        sprruaaArray[1] = spr_u2018_;
        sprruaaArray[2] = spr_u2020_;
        sprruaaArray[3] = spr_u2026_;
        spr_u2031_ = sprruaaArray;
    }

    private sprruaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u201C_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public static sprruaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprruaa.class, name);
    }
}

