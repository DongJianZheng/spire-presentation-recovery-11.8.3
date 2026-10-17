/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprqas
 *  com.spire.presentation.packages.sprrkaa
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprqas;
import com.spire.presentation.packages.sprrkaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class SlideSizeType
extends recovery.build.EnumBase<SlideSizeType> {
    public static final /* enum */ SlideSizeType NONE = new SlideSizeType(sprrkaa.spr_u2156__u201C_("vdvn"), 0, sprqas.spr_u2156__u201C_("\f\u0013,\u0019"), -1);
    public static final /* enum */ SlideSizeType CUSTOM;
    private String spr_u203C_;
    public static final /* enum */ SlideSizeType FILM_35_MM;
    public static final /* enum */ SlideSizeType LEDGER;
    private int spr_u201D_;
    public static final /* enum */ SlideSizeType SCREEN_16_X_10;
    public static final /* enum */ SlideSizeType B5JIS;
    public static final /* enum */ SlideSizeType A4;
    public static final /* enum */ SlideSizeType OVERHEAD;
    public static final /* enum */ SlideSizeType B4ISO;
    public static final /* enum */ SlideSizeType SCREEN_4_X_3;
    public static final /* enum */ SlideSizeType A3;
    private static final /* synthetic */ SlideSizeType[] spr_u2031_;
    public static final /* enum */ SlideSizeType HAGAKI_CARD;
    public static final /* enum */ SlideSizeType SCREEN_16_X_9;
    public static final /* enum */ SlideSizeType BANNER;
    public static final /* enum */ SlideSizeType B5ISO;
    public static final /* enum */ SlideSizeType LETTER;
    public static final /* enum */ SlideSizeType B4JIS;

    private SlideSizeType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static SlideSizeType[] values() {
        return (SlideSizeType[])spr_u2031_.clone();
    }

    static {
        SCREEN_4_X_3 = new SlideSizeType(sprrkaa.spr_u2156__u201C_("khjn}eg\u001fgsg\u0018"), 1, sprqas.spr_u2156__u201C_("\u0011\u001f0\u0019'\u0012\u001dH\u001d\u0004\u001dO"), 0);
        LETTER = new SlideSizeType(sprrkaa.spr_u2156__u201C_("tnl\u007f}y"), 2, sprqas.spr_u2156__u201C_("\u000e\u00196\b'\u000e"), 1);
        A4 = new SlideSizeType("A4", 3, "A4", 2);
        FILM_35_MM = new SlideSizeType(sprrkaa.spr_u2156__u201C_("~btfg\u0018\rtuf"), 4, sprqas.spr_u2156__u201C_("\u0004\u0015.\u0011\u001dOw#/\u0011"), 3);
        OVERHEAD = new SlideSizeType(sprrkaa.spr_u2156__u201C_("w}}ypnyo"), 5, sprqas.spr_u2156__u201C_("\r\n'\u000e*\u0019#\u0018"), 4);
        BANNER = new SlideSizeType(sprrkaa.spr_u2156__u201C_("zjve}y"), 6, sprqas.spr_u2156__u201C_("\u0000\u001d,\u0012'\u000e"), 5);
        CUSTOM = new SlideSizeType(sprrkaa.spr_u2156__u201C_("{~k\u007fwf"), 7, sprqas.spr_u2156__u201C_("\u0001\t1\b-\u0011"), 6);
        LEDGER = new SlideSizeType(sprrkaa.spr_u2156__u201C_("tn|l}y"), 8, sprqas.spr_u2156__u201C_("\u000e\u0019&\u001b'\u000e"), 7);
        A3 = new SlideSizeType("A3", 9, "A3", 8);
        B4ISO = new SlideSizeType("B4ISO", 10, "B4ISO", 9);
        B5ISO = new SlideSizeType("B5ISO", 11, "B5ISO", 10);
        B4JIS = new SlideSizeType("B4JIS", 12, "B4JIS", 11);
        B5JIS = new SlideSizeType("B5JIS", 13, "B5JIS", 12);
        HAGAKI_CARD = new SlideSizeType(sprrkaa.spr_u2156__u201C_("cyly`qt{jjo"), 14, sprqas.spr_u2156__u201C_("4#\u001b#\u0017+#\u0001\u001d0\u0018"), 13);
        SCREEN_16_X_9 = new SlideSizeType(sprrkaa.spr_u2156__u201C_("x{y}nvt\t\u001dgsg\u0012"), 15, sprqas.spr_u2156__u201C_("/!\u000e'\u0019,#sJ\u001d\u0004\u001dE"), 14);
        SCREEN_16_X_10 = new SlideSizeType(sprrkaa.spr_u2156__u201C_("khjn}eg\u001a\u000et`t\t\u001b"), 16, sprqas.spr_u2156__u201C_("\u0011\u001f0\u0019'\u0012\u001dMt#:#sL"), 15);
        SlideSizeType[] slideSizeTypeArray = new SlideSizeType[17];
        slideSizeTypeArray[0] = NONE;
        slideSizeTypeArray[1] = SCREEN_4_X_3;
        slideSizeTypeArray[2] = LETTER;
        slideSizeTypeArray[3] = A4;
        slideSizeTypeArray[4] = FILM_35_MM;
        slideSizeTypeArray[5] = OVERHEAD;
        slideSizeTypeArray[6] = BANNER;
        slideSizeTypeArray[7] = CUSTOM;
        slideSizeTypeArray[8] = LEDGER;
        slideSizeTypeArray[9] = A3;
        slideSizeTypeArray[10] = B4ISO;
        slideSizeTypeArray[11] = B5ISO;
        slideSizeTypeArray[12] = B4JIS;
        slideSizeTypeArray[13] = B5JIS;
        slideSizeTypeArray[14] = HAGAKI_CARD;
        slideSizeTypeArray[15] = SCREEN_16_X_9;
        slideSizeTypeArray[16] = SCREEN_16_X_10;
        spr_u2031_ = slideSizeTypeArray;
    }

    public static SlideSizeType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(SlideSizeType.class, name);
    }

    public static SlideSizeType getSlideSizeTypeFromValue(long value) {
        int a;
        SlideSizeType[] a2 = SlideSizeType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprrkaa.spr_u2156__u201C_("vD\u0018CY]]\u000bLCQX\u0018XAFZDTD_RlRHN"));
    }
}

