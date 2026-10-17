/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprqwl
 *  com.spire.presentation.packages.spruym
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprqwl;
import com.spire.presentation.packages.spruym;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprfaca
extends recovery.build.EnumBase<sprfaca> {
    private static final /* synthetic */ sprfaca[] spr_u00AE_;
    public static final /* enum */ sprfaca spr_u00A9_;
    private String spr_u2019_;
    public static final /* enum */ sprfaca spr_u00B6_;
    public static final /* enum */ sprfaca spr_u201C_;
    public static final /* enum */ sprfaca spr_u2018_;
    public static final /* enum */ sprfaca spr_u2020_;
    public static final /* enum */ sprfaca spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprfaca spr_u201D_;
    public static final /* enum */ sprfaca spr_u2031_;

    public static sprfaca spr_u201C__u2154_(long value) {
        int a;
        sprfaca[] a2 = sprfaca.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprqwl.spr_u2156__u201C_(".|@{\u0001e\u00053\u0014{\t`@`\u0019~\u0002|\f|\u0007j4j\u0010v"));
    }

    public static sprfaca[] values() {
        return (sprfaca[])spr_u00AE_.clone();
    }

    static {
        spr_u00B6_ = new sprfaca(spruym.spr_u2156__u201C_("n#{9"), 0, sprqwl.spr_u2156__u201C_("!f\u0014|"), -1);
        spr_u2018_ = new sprfaca(spruym.spr_u2156__u201C_("2`8{)l>n8h3"), 1, sprqwl.spr_u2156__u201C_("W\u000f}\u0014L#{\u0001}\u0007v"), 0);
        spr_u201C_ = new sprfaca(spruym.spr_u2156__u201C_("\u007f$j%j8{7{?`8"), 2, sprqwl.spr_u2156__u201C_("0a\u0005`\u0005}\u0014r\u0014z\u000f}"), 1);
        spr_u00A9_ = new sprfaca(spruym.spr_u2156__u201C_("\u007f$j%j8{7{?`8p;n5}9"), 3, sprqwl.spr_u2156__u201C_("0a\u0005`\u0005}\u0014r\u0014z\u000f}?^\u0001p\u0012|"), 2);
        spr_u2031_ = new sprfaca(spruym.spr_u2156__u201C_("%c?k3|>`!"), 4, sprqwl.spr_u2156__u201C_("@\fz\u0004v\u0013{\u000fd"), 3);
        spr_u2020_ = new sprfaca(spruym.spr_u2156__u201C_("%c?k3|>`!p;n5}9"), 5, sprqwl.spr_u2156__u201C_("@\fz\u0004v\u0013{\u000fd?^\u0001p\u0012|"), 4);
        spr_u2026_ = new sprfaca(spruym.spr_u2156__u201C_("{3b&c7{3"), 6, "Template", 5);
        spr_u201D_ = new sprfaca(sprqwl.spr_u2156__u201C_("4V-C,R4V?^!P2\\"), 7, spruym.spr_u2156__u201C_("{\u0013B\u0006C\u0017[\u0013p;N\u0015]\u0019"), 6);
        sprfaca[] sprfacaArray = new sprfaca[8];
        sprfacaArray[0] = spr_u00B6_;
        sprfacaArray[1] = spr_u2018_;
        sprfacaArray[2] = spr_u201C_;
        sprfacaArray[3] = spr_u00A9_;
        sprfacaArray[4] = spr_u2031_;
        sprfacaArray[5] = spr_u2020_;
        sprfacaArray[6] = spr_u2026_;
        sprfacaArray[7] = spr_u201D_;
        spr_u00AE_ = sprfacaArray;
    }

    public static sprfaca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprfaca.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    private sprfaca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2019_ = displayName;
        this.spr_u203C_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2019_;
    }
}

