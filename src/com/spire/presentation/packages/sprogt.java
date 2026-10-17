/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprabl
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprvsq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprabl;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprvsq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprogt
extends recovery.build.EnumBase<sprogt> {
    public static final /* enum */ sprogt spr_u201C_;
    private int spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprogt spr_u2026_;
    public static final /* enum */ sprogt spr_u203C_;
    private static final /* synthetic */ sprogt[] spr_u201D_;
    public static final /* enum */ sprogt spr_u2031_;

    public static sprogt valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprogt.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprogt[] values() {
        return (sprogt[])spr_u201D_.clone();
    }

    private sprogt(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2018_ = value;
    }

    static {
        spr_u2031_ = new sprogt(sprvsq.spr_u2156__u201C_("6M<g\u0006E\nM\u0006G"), 0, sprabl.spr_u2156__u201C_("\tE\u0003o9M5E9O"), 0);
        spr_u203C_ = new sprogt(sprvsq.spr_u2156__u201C_("\u0000S<q\u0010B<b&p"), 1, sprabl.spr_u2156__u201C_("?[\u0003y/J\u0003j\u0019x"), 1);
        spr_u2026_ = new sprogt(sprvsq.spr_u2156__u201C_("@\u0013|1P\u0002|%V\u000fO"), 2, sprabl.spr_u2156__u201C_("H,t\u000eX=t\u001a^0G"), 2);
        spr_u201C_ = new sprogt(sprvsq.spr_u2156__u201C_("\u0000S<j\rU\u0002O\nG"), 3, sprabl.spr_u2156__u201C_("?[\u0003b2]=G5O"), 3);
        sprogt[] sprogtArray = new sprogt[4];
        sprogtArray[0] = spr_u2031_;
        sprogtArray[1] = spr_u203C_;
        sprogtArray[2] = spr_u2026_;
        sprogtArray[3] = spr_u201C_;
        spr_u201D_ = sprogtArray;
    }

    public static sprogt spr_u2328__u2554_(long value) {
        int a;
        sprogt[] a2 = sprogt.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprvsq.spr_u2156__u201C_("-LCK\u0002U\u0006\u0003\u0017K\nPCP\u001aN\u0001L\u000fL\u0004Z7Z\u0013F"));
    }
}

