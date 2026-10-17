/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprnrj
 *  com.spire.presentation.packages.sprxqr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprnrj;
import com.spire.presentation.packages.sprxqr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprais
extends recovery.build.EnumBase<sprais> {
    public static final /* enum */ sprais spr_u201C_;
    public static final /* enum */ sprais spr_u2018_;
    private int spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprais spr_u203C_;
    public static final /* enum */ sprais spr_u201D_;
    private static final /* synthetic */ sprais[] spr_u2031_;

    public static sprais spr_u2526__u2557_(long value) {
        int a;
        sprais[] a2 = sprais.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprnrj.spr_u2156__u201C_("d\u001d\n\u001aK\u0004OR^\u001aC\u0001\n\u0001S\u001fH\u001dF\u001dM\u000b~\u000bZ\u0017"));
    }

    static {
        spr_u203C_ = new sprais(sprxqr.spr_u2156__u201C_("\u0014(\u0016,\u0005!\u0004"), 0, "Default", -1);
        spr_u201C_ = new sprais(sprnrj.spr_u2156__u201C_("!g3f>"), 1, sprxqr.spr_u2156__u201C_("\u0003\u00001\u0001<"), 0);
        spr_u201D_ = new sprais(sprnrj.spr_u2156__u201C_("g7n;\u007f?"), 2, sprxqr.spr_u2156__u201C_(" 5\t9\u0018="), 1);
        spr_u2018_ = new sprais(sprnrj.spr_u2156__u201C_(">k m7"), 3, sprxqr.spr_u2156__u201C_("\u001c\f\"\n5"), 2);
        sprais[] spraisArray = new sprais[4];
        spraisArray[0] = spr_u203C_;
        spraisArray[1] = spr_u201C_;
        spraisArray[2] = spr_u201D_;
        spraisArray[3] = spr_u2018_;
        spr_u2031_ = spraisArray;
    }

    public static sprais[] values() {
        return (sprais[])spr_u2031_.clone();
    }

    public static sprais valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprais.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    private sprais(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2020_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }
}

