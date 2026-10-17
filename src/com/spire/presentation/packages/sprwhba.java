/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprepaa
 *  com.spire.presentation.packages.sprxqr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprepaa;
import com.spire.presentation.packages.sprxqr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprwhba
extends recovery.build.EnumBase<sprwhba> {
    private String spr_uFE3C_;
    public static final /* enum */ sprwhba spr_u2023_;
    public static final /* enum */ sprwhba spr_u2013_;
    public static final /* enum */ sprwhba spr_uFEFF__u2014_;
    public static final /* enum */ sprwhba spr_u00AC_;
    public static final /* enum */ sprwhba spr_uFE3B_;
    private static final /* synthetic */ sprwhba[] spr_u203B_;
    public static final /* enum */ sprwhba spr_u00A7_;
    public static final /* enum */ sprwhba spr_u2046_;
    public static final /* enum */ sprwhba spr_u2122_;
    public static final /* enum */ sprwhba spr_u2021_;
    public static final /* enum */ sprwhba spr_u2022_;
    public static final /* enum */ sprwhba spr_u00AE_;
    public static final /* enum */ sprwhba spr_u00A9_;
    private int spr_u2019_;
    public static final /* enum */ sprwhba spr_u00B6_;
    public static final /* enum */ sprwhba spr_u201C_;
    public static final /* enum */ sprwhba spr_u2018_;
    public static final /* enum */ sprwhba spr_u2020_;
    public static final /* enum */ sprwhba spr_u2026_;
    public static final /* enum */ sprwhba spr_u203C_;
    public static final /* enum */ sprwhba spr_u201D_;
    public static final /* enum */ sprwhba spr_u2031_;

    public static sprwhba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprwhba.class, name);
    }

    private sprwhba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_uFE3C_ = displayName;
        this.spr_u2019_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_uFE3C_;
    }

    public static sprwhba spr_u250C__u322D__u20DF_(long value) {
        int a;
        sprwhba[] a2 = sprwhba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprepaa.spr_u2156__u201C_("7OYH\u0018V\u001c\u0000\rH\u0010SYS\rR\u0010N\u001ea\u0015I\u001eN\u0014E\u0017T"));
    }

    public int spr_u2540_() {
        return this.spr_u2019_;
    }

    public static sprwhba[] values() {
        return (sprwhba[])spr_u203B_.clone();
    }

    static {
        spr_u2021_ = new sprwhba(sprxqr.spr_u2156__u201C_(",\u001e>\u00192\u0013%\u0011?\u0003(\u0004"), 0, sprepaa.spr_u2156__u201C_("8n*i&c1a+s<t"), 0);
        spr_u00A7_ = new sprwhba(sprxqr.spr_u2156__u201C_("\u0014(\u0016,\u0005!\u00042\u0013%\u0011?\u0003(\u0004"), 1, sprepaa.spr_u2156__u201C_("d<f8u5t&c1a+s<t"), 1);
        spr_u2122_ = new sprwhba(sprxqr.spr_u2156__u201C_(">\t \u0012\"\u001c2\u0013%\u0011?\u0003(\u0004"), 2, sprepaa.spr_u2156__u201C_("*y4b6l&c1a+s<t"), 2);
        spr_u00A9_ = new sprwhba(sprxqr.spr_u2156__u201C_("\u001d,\u00132\u0013%\u0011?\u0003(\u0004"), 3, sprepaa.spr_u2156__u201C_("m8c&c1a+s<t"), 77);
        spr_u2022_ = new sprwhba(sprxqr.spr_u2156__u201C_(">\u0018$\u00169\u001a$\u00032\u0013%\u0011?\u0003(\u0004"), 4, sprepaa.spr_u2156__u201C_("*h0f-j0s&c1a+s<t"), 128);
        spr_u201C_ = new sprwhba(sprxqr.spr_u2156__u201C_("\u0018,\u001e*\u00158\u001c2\u0013%\u0011?\u0003(\u0004"), 5, sprepaa.spr_u2156__u201C_("h8n>e,l&c1a+s<t"), 129);
        spr_u00AC_ = new sprwhba(sprxqr.spr_u2156__u201C_("%\u0011#\u00178\u001c2\u0013%\u0011?\u0003(\u0004"), 6, sprepaa.spr_u2156__u201C_("1a7g,l&c1a+s<t"), 129);
        spr_u2026_ = new sprwhba(sprxqr.spr_u2156__u201C_("\u001a\"\u0018,\u00122\u0013%\u0011?\u0003(\u0004"), 7, sprepaa.spr_u2156__u201C_("j6h8b&c1a+s<t"), 130);
        spr_u2013_ = new sprwhba(sprxqr.spr_u2156__u201C_("\u0017/\u000f_c\\b2\u0013%\u0011?\u0003(\u0004"), 8, sprepaa.spr_u2156__u201C_("g;\u007fK\u0013H\u0012&c1a+s<t"), 134);
        spr_u203C_ = new sprwhba(sprxqr.spr_u2156__u201C_(".\u0018$\u001e(\u0003(\u0012$\u00172e2\u0013%\u0011?\u0003(\u0004"), 9, sprepaa.spr_u2156__u201C_(":h0n<s<b0g&\u0015&c1a+s<t"), 136);
        spr_u2031_ = new sprwhba(sprxqr.spr_u2156__u201C_("\u0017?\u0015(\u001b2\u0013%\u0011?\u0003(\u0004"), 10, sprepaa.spr_u2156__u201C_("g+e<k&c1a+s<t"), 161);
        spr_u2023_ = new sprwhba(sprxqr.spr_u2156__u201C_("\u00048\u0002&\u0019>\u00182\u0013%\u0011?\u0003(\u0004"), 11, sprepaa.spr_u2156__u201C_("t,r2i*h&c1a+s<t"), 162);
        spr_uFE3B_ = new sprwhba(sprxqr.spr_u2156__u201C_(";\u0019(\u0004#\u0011 \u0015>\u00152\u0013%\u0011?\u0003(\u0004"), 12, sprepaa.spr_u2156__u201C_("/i<t7a4e*e&c1a+s<t"), 163);
        spr_u201D_ = new sprwhba(sprxqr.spr_u2156__u201C_("%\u0015/\u0002(\u00072\u0013%\u0011?\u0003(\u0004"), 13, sprepaa.spr_u2156__u201C_("1e;r<w&c1a+s<t"), 177);
        spr_u2046_ = new sprwhba(sprxqr.spr_u2156__u201C_(",\u0002,\u0012$\u00132\u0013%\u0011?\u0003(\u0004"), 14, sprepaa.spr_u2156__u201C_("8r8b0c&c1a+s<t"), 178);
        spr_u00B6_ = new sprwhba(sprxqr.spr_u2156__u201C_("/\u0011!\u0004$\u00132\u0013%\u0011?\u0003(\u0004"), 15, sprepaa.spr_u2156__u201C_(";a5t0c&c1a+s<t"), 186);
        spr_u2018_ = new sprwhba(sprxqr.spr_u2156__u201C_("\u00028\u0003>\u0019,\u001e2\u0013%\u0011?\u0003(\u0004"), 16, sprepaa.spr_u2156__u201C_("r,s*i8n&c1a+s<t"), 204);
        spr_uFEFF__u2014_ = new sprwhba(sprxqr.spr_u2156__u201C_("9\u0018,\u00192\u0013%\u0011?\u0003(\u0004"), 17, sprepaa.spr_u2156__u201C_("-h8i&c1a+s<t"), 222);
        spr_u00AE_ = new sprwhba(sprxqr.spr_u2156__u201C_("(\u0011>\u0004(\u0005?\u001f=\u00152\u0013%\u0011?\u0003(\u0004"), 18, sprepaa.spr_u2156__u201C_("<a*t<u+o)e&c1a+s<t"), 238);
        spr_u2020_ = new sprwhba(sprxqr.spr_u2156__u201C_("\u001f(\u001d2\u0013%\u0011?\u0003(\u0004"), 19, sprepaa.spr_u2156__u201C_("o<m&c1a+s<t"), 255);
        sprwhba[] sprwhbaArray = new sprwhba[20];
        sprwhbaArray[0] = spr_u2021_;
        sprwhbaArray[1] = spr_u00A7_;
        sprwhbaArray[2] = spr_u2122_;
        sprwhbaArray[3] = spr_u00A9_;
        sprwhbaArray[4] = spr_u2022_;
        sprwhbaArray[5] = spr_u201C_;
        sprwhbaArray[6] = spr_u00AC_;
        sprwhbaArray[7] = spr_u2026_;
        sprwhbaArray[8] = spr_u2013_;
        sprwhbaArray[9] = spr_u203C_;
        sprwhbaArray[10] = spr_u2031_;
        sprwhbaArray[11] = spr_u2023_;
        sprwhbaArray[12] = spr_uFE3B_;
        sprwhbaArray[13] = spr_u201D_;
        sprwhbaArray[14] = spr_u2046_;
        sprwhbaArray[15] = spr_u00B6_;
        sprwhbaArray[16] = spr_u2018_;
        sprwhbaArray[17] = spr_uFEFF__u2014_;
        sprwhbaArray[18] = spr_u00AE_;
        sprwhbaArray[19] = spr_u2020_;
        spr_u203B_ = sprwhbaArray;
    }
}

