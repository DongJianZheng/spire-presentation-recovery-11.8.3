/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprfuy
 *  com.spire.presentation.packages.sprhrn
 *  com.spire.presentation.packages.spriifa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprfuy;
import com.spire.presentation.packages.sprhrn;
import com.spire.presentation.packages.spriifa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprlhn
extends recovery.build.EnumBase<sprlhn> {
    private static final /* synthetic */ sprlhn[] spr_u00B6_;
    public static final /* enum */ sprlhn spr_u201C_;
    private int spr_u2018_;
    public static final int spr_u2020_ = 4;
    private String spr_u2026_;
    public static final /* enum */ sprlhn spr_u203C_;
    public static final /* enum */ sprlhn spr_u201D_;
    public static final /* enum */ sprlhn spr_u2031_;

    public static sprlhn[] values() {
        return (sprlhn[])spr_u00B6_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    private sprlhn(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprlhn spr_u00AC__u2506_(int arg0) {
        int n;
        sprlhn[] sprlhnArray = sprlhn.spr_u2551__u00AC_();
        int n2 = n = 0;
        while (n2 < sprlhnArray.length) {
            if (arg0 == sprlhnArray[n].spr_u2540_()) {
                return sprlhnArray[n];
            }
            n2 = ++n;
        }
        throw new sprdmia(new StringBuilder().insert(0, sprfuy.spr_u2156__u201C_("\u00074i3(-,{=3 (i-(7<>i")).append(arg0).toString());
    }

    public static sprlhn[] spr_u2551__u00AC_() {
        sprlhn[] sprlhnArray = new sprlhn[4];
        sprlhnArray[0] = spr_u2031_;
        sprlhnArray[1] = spr_u201C_;
        sprlhnArray[2] = spr_u201D_;
        sprlhnArray[3] = spr_u203C_;
        return sprlhnArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_u251B__u2506_(sprlhn arg0) {
        switch (sprhrn.spr_u2031_[arg0.ordinal()]) {
            case 1: {
                return spriifa.spr_u2156__u201C_("!\t\u00160\u001d\u0019\u0007\u0011\u0017");
            }
            case 2: {
                return sprfuy.spr_u2156__u201C_("\n7((:\u0016&?<7,");
            }
            case 3: {
                return spriifa.spr_u2156__u201C_("0\u0001;\u001d\u000f\u001f");
            }
            case 4: {
                return sprfuy.spr_u2156__u201C_("\u001f&8<6,5=");
            }
        }
        return spriifa.spr_u2156__u201C_("(\u001c\u0016\u001c\u0012\u0005\u0013R+0<?\u0012\u0016\b\u001e\u0018&\u0004\u0002\u0018R\u000b\u0013\u0011\u0007\u0018\\");
    }

    public static sprlhn spr_u322B__u20E1__u222F_(String arg0) {
        if (sprfuy.spr_u2156__u201C_("\u001a/-\u0016&?<7,").equals(arg0)) {
            return spr_u2031_;
        }
        if (spriifa.spr_u2156__u201C_("1\u0011\u0013\u000e\u00010\u001d\u0019\u0007\u0011\u0017").equals(arg0)) {
            return spr_u201C_;
        }
        if (sprfuy.spr_u2156__u201C_("\u0016:\u001d&)$").equals(arg0)) {
            return spr_u201D_;
        }
        if (spriifa.spr_u2156__u201C_("9\u001d\u001e\u0007\u0010\u0017\u0013\u0006").equals(arg0)) {
            return spr_u203C_;
        }
        throw new IllegalArgumentException(sprfuy.spr_u2156__u201C_("\u001c5\"5&,'{\u001f\u0019\b\u0016&?<7,\u000f0+,{':$>g"));
    }

    static {
        spr_u2031_ = new sprlhn(spriifa.spr_u2156__u201C_("!\t\u00160\u001d\u0019\u0007\u0011\u0017"), 0, sprfuy.spr_u2156__u201C_("\u001a/-\u0016&?<7,"), 0);
        spr_u201C_ = new sprlhn(spriifa.spr_u2156__u201C_("1\u0011\u0013\u000e\u00010\u001d\u0019\u0007\u0011\u0017"), 1, sprfuy.spr_u2156__u201C_("\n7((:\u0016&?<7,"), 1);
        spr_u201D_ = new sprlhn(spriifa.spr_u2156__u201C_("0\u0001;\u001d\u000f\u001f"), 2, sprfuy.spr_u2156__u201C_("\u0016:\u001d&)$"), 2);
        spr_u203C_ = new sprlhn(spriifa.spr_u2156__u201C_("9\u001d\u001e\u0007\u0010\u0017\u0013\u0006"), 3, sprfuy.spr_u2156__u201C_("\u001f&8<6,5="), 3);
        sprlhn[] sprlhnArray = new sprlhn[4];
        sprlhnArray[0] = spr_u2031_;
        sprlhnArray[1] = spr_u201C_;
        sprlhnArray[2] = spr_u201D_;
        sprlhnArray[3] = spr_u203C_;
        spr_u00B6_ = sprlhnArray;
    }

    public static sprlhn valueOf(String arg0) {
        return recovery.build.EnumBase.valueOf(sprlhn.class, arg0);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String spr_uFE3C__u2507_(sprlhn arg0) {
        switch (sprhrn.spr_u2031_[arg0.ordinal()]) {
            case 1: {
                return spriifa.spr_u2156__u201C_("!\t\u00160\u001d\u0019\u0007\u0011\u0017");
            }
            case 2: {
                return sprfuy.spr_u2156__u201C_("\n7((:\u0016&?<7,");
            }
            case 3: {
                return spriifa.spr_u2156__u201C_("0\u0001;\u001d\u000f\u001f");
            }
            case 4: {
                return sprfuy.spr_u2156__u201C_("\u001f&8<6,5=");
            }
        }
        return spriifa.spr_u2156__u201C_("(\u001c\u0016\u001c\u0012\u0005\u0013R+0<?\u0012\u0016\b\u001e\u0018&\u0004\u0002\u0018R\u000b\u0013\u0011\u0007\u0018\\");
    }
}

