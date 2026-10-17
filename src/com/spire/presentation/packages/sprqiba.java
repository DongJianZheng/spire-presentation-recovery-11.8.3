/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprqlfa
 *  com.spire.presentation.packages.sprver
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprqlfa;
import com.spire.presentation.packages.sprver;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprqiba
extends recovery.build.EnumBase<sprqiba> {
    public static final /* enum */ sprqiba spr_u201C_ = new sprqiba(sprqlfa.spr_u2156__u201C_("zPzZ"), (int)0, sprver.spr_u2156__u201C_("j?J5"), (byte)0);
    private byte spr_u2018_;
    public static final /* enum */ sprqiba spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprqiba spr_u203C_;
    private static final /* synthetic */ sprqiba[] spr_u201D_;
    public static final /* enum */ sprqiba spr_u2031_;

    static {
        spr_u203C_ = new sprqiba(sprqlfa.spr_u2156__u201C_("z^fM{H"), 1, sprver.spr_u2156__u201C_("j1V\"K'"), (byte)0);
        spr_u2020_ = new sprqiba(sprqlfa.spr_u2156__u201C_("yZpVaR"), 2, sprver.spr_u2156__u201C_("i5@9Q="), (byte)1);
        spr_u2031_ = new sprqiba(sprqlfa.spr_u2156__u201C_("cVpZ"), 3, sprver.spr_u2156__u201C_("s9@5"), (byte)2);
        sprqiba[] sprqibaArray = new sprqiba[4];
        sprqibaArray[0] = spr_u201C_;
        sprqibaArray[1] = spr_u203C_;
        sprqibaArray[2] = spr_u2020_;
        sprqibaArray[3] = spr_u2031_;
        spr_u201D_ = sprqibaArray;
    }

    public static sprqiba[] values() {
        return (sprqiba[])spr_u201D_.clone();
    }

    public byte spr_u2540_() {
        return this.spr_u2018_;
    }

    private sprqiba(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprqiba spr_u2444__u322D__u20DF_(long value) {
        int a;
        sprqiba[] a2 = sprqiba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        return spr_u201C_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public static sprqiba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprqiba.class, name);
    }
}
