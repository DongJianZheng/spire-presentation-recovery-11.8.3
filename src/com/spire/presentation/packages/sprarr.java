/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprfica
 *  com.spire.presentation.packages.sprvsq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprfica;
import com.spire.presentation.packages.sprvsq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprarr
extends recovery.build.EnumBase<sprarr> {
    public static final /* enum */ sprarr spr_u00AE_;
    private static final /* synthetic */ sprarr[] spr_u00A9_;
    public static final /* enum */ sprarr spr_u2019_;
    public static final /* enum */ sprarr spr_u00B6_;
    private int spr_u201C_;
    public static final /* enum */ sprarr spr_u2018_;
    public static final /* enum */ sprarr spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprarr spr_u203C_;
    public static final /* enum */ sprarr spr_u201D_;
    public static final /* enum */ sprarr spr_u2031_;

    static {
        spr_u203C_ = new sprarr(sprfica.spr_u2156__u201C_("0`&a'"), 0, sprvsq.spr_u2156__u201C_("`\fV\rW"), 0);
        spr_u00B6_ = new sprarr(sprfica.spr_u2156__u201C_("7j#{;"), 1, sprvsq.spr_u2156__u201C_("g\u0006S\u0017K"), 1);
        spr_u00AE_ = new sprarr(sprfica.spr_u2156__u201C_(">n+p7j#{;"), 2, sprvsq.spr_u2156__u201C_("n\u0002[<g\u0006S\u0017K"), 2);
        spr_u2019_ = new sprarr(sprfica.spr_u2156__u201C_("\u007f<|:{:`="), 3, "Position", 3);
        spr_u2031_ = new sprarr(sprvsq.spr_u2156__u201C_("s,p*w*l-|&u&m"), 4, sprfica.spr_u2156__u201C_("#@\u0000F\u0007F\u001cA,j\u0005J\u001d"), 4);
        spr_u2018_ = new sprarr(sprvsq.spr_u2156__u201C_("3l0j7j,m<l'g"), 5, sprfica.spr_u2156__u201C_("\u007f\u001c\\\u001a[\u001a@\u001dp<K\u0017"), 5);
        spr_u2020_ = new sprarr(sprvsq.spr_u2156__u201C_("1f5f1p&|3l0j7j,m"), 6, sprfica.spr_u2156__u201C_("}\u0016Y\u0016]\u0000J,\u007f\u001c\\\u001a[\u001a@\u001d"), 6);
        spr_u201D_ = new sprarr(sprvsq.spr_u2156__u201C_("5b1j\"a/f"), 7, sprfica.spr_u2156__u201C_("y\u0012]\u001aN\u0011C\u0016"), 7);
        sprarr[] sprarrArray = new sprarr[8];
        sprarrArray[0] = spr_u203C_;
        sprarrArray[1] = spr_u00B6_;
        sprarrArray[2] = spr_u00AE_;
        sprarrArray[3] = spr_u2019_;
        sprarrArray[4] = spr_u2031_;
        sprarrArray[5] = spr_u2018_;
        sprarrArray[6] = spr_u2020_;
        sprarrArray[7] = spr_u201D_;
        spr_u00A9_ = sprarrArray;
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public static sprarr spr_u2153__u253E_(long value) {
        int a;
        sprarr[] a2 = sprarr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprvsq.spr_u2156__u201C_("-LCK\u0002U\u0006\u0003\u0017K\nPCP\u001aN\u0001L\u000fL\u0004Z7Z\u0013F"));
    }

    private sprarr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u201C_ = value;
    }

    public static sprarr[] values() {
        return (sprarr[])spr_u00A9_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public static sprarr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprarr.class, name);
    }
}

