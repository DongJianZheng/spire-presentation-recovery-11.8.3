/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcty
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprvco
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprcty;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprvco;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class LineDashStyleType
extends recovery.build.EnumBase<LineDashStyleType> {
    public static final /* enum */ LineDashStyleType LARGE_DASH_DOT_DOT;
    private static final /* synthetic */ LineDashStyleType[] spr_u203C_;
    public static final /* enum */ LineDashStyleType SYSTEM_DASH;
    public static final /* enum */ LineDashStyleType SYSTEM_DASH_DOT_DOT;
    public static final /* enum */ LineDashStyleType LARGE_DASH;
    private byte spr_u201D_;
    public static final /* enum */ LineDashStyleType NONE;
    public static final /* enum */ LineDashStyleType DASH;
    public static final /* enum */ LineDashStyleType SYSTEM_DASH_DOT;
    public static final /* enum */ LineDashStyleType SYSTEM_DOT;
    public static final /* enum */ LineDashStyleType LARGE_DASH_DOT;
    private String spr_u2031_;
    public static final /* enum */ LineDashStyleType CUSTOM;
    public static final /* enum */ LineDashStyleType DOT;
    public static final /* enum */ LineDashStyleType SOLID;
    public static final /* enum */ LineDashStyleType DASH_DOT;

    public static LineDashStyleType getLineDashStyleTypeFromValue(long value) {
        int a;
        LineDashStyleType[] a2 = LineDashStyleType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprcty.spr_u2156__u201C_("\n4d3%-!{03-(d(0)-5#\u001a(2#5)>*/"));
    }

    public static LineDashStyleType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(LineDashStyleType.class, name);
    }

    private LineDashStyleType(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        NONE = new LineDashStyleType(sprvco.spr_u2156__u201C_("%\u001f%\u0015"), 0, sprcty.spr_u2156__u201C_("\n4*>"), (byte)-1);
        SOLID = new LineDashStyleType(sprvco.spr_u2156__u201C_("\u0003$\u001c\"\u0014"), 1, sprcty.spr_u2156__u201C_("\b+7-?"), (byte)0);
        DOT = new LineDashStyleType(sprvco.spr_u2156__u201C_("\u0014$\u0004"), 2, sprcty.spr_u2156__u201C_("\u001f+/"), (byte)1);
        DASH = new LineDashStyleType(sprvco.spr_u2156__u201C_("/\u00118\u0018"), 3, sprcty.spr_u2156__u201C_("\u0000:73"), (byte)2);
        LARGE_DASH = new LineDashStyleType(sprvco.spr_u2156__u201C_("'\u00119\u0017.\u000f/\u00118\u0018"), 4, sprcty.spr_u2156__u201C_("\b:6<!\u0004\u0000:73"), (byte)3);
        DASH_DOT = new LineDashStyleType(sprvco.spr_u2156__u201C_("/\u00118\u00184\u0014$\u0004"), 5, sprcty.spr_u2156__u201C_("\u0000:73\u001b\u001f+/"), (byte)4);
        LARGE_DASH_DOT = new LineDashStyleType(sprvco.spr_u2156__u201C_("'\u00119\u0017.\u000f/\u00118\u00184\u0014$\u0004"), 6, sprcty.spr_u2156__u201C_("\b:6<!\u0004\u0000:73\u001b\u001f+/"), (byte)5);
        LARGE_DASH_DOT_DOT = new LineDashStyleType(sprvco.spr_u2156__u201C_("'\u00119\u0017.\u000f/\u00118\u00184\u0014$\u00044\u0014$\u0004"), 7, sprcty.spr_u2156__u201C_("\b:6<!\u0004\u0000:73\u001b\u001f+/\u001b\u001f+/"), (byte)6);
        SYSTEM_DASH = new LineDashStyleType(sprvco.spr_u2156__u201C_("\u00032\u0003?\u0015&\u000f/\u00118\u0018"), 8, sprcty.spr_u2156__u201C_("\b=(0>)\u0004\u0000:73"), (byte)7);
        SYSTEM_DOT = new LineDashStyleType(sprvco.spr_u2156__u201C_("8\t8\u0004.\u001d4\u0014$\u0004"), 9, sprcty.spr_u2156__u201C_("\u0017\"7/!6\u001b\u001f+/"), (byte)8);
        SYSTEM_DASH_DOT = new LineDashStyleType(sprvco.spr_u2156__u201C_("\u00032\u0003?\u0015&\u000f/\u00118\u00184\u0014$\u0004"), 10, sprcty.spr_u2156__u201C_("\b=(0>)\u0004\u0000:73\u001b\u001f+/"), (byte)9);
        SYSTEM_DASH_DOT_DOT = new LineDashStyleType(sprvco.spr_u2156__u201C_("\u00032\u0003?\u0015&\u000f/\u00118\u00184\u0014$\u00044\u0014$\u0004"), 11, sprcty.spr_u2156__u201C_("\b=(0>)\u0004\u0000:73\u001b\u001f+/\u001b\u001f+/"), (byte)10);
        CUSTOM = new LineDashStyleType(sprvco.spr_u2156__u201C_("(\u00058\u0004$\u001d"), 12, sprcty.spr_u2156__u201C_("\u0007.7/+6"), (byte)11);
        LineDashStyleType[] lineDashStyleTypeArray = new LineDashStyleType[13];
        lineDashStyleTypeArray[0] = NONE;
        lineDashStyleTypeArray[1] = SOLID;
        lineDashStyleTypeArray[2] = DOT;
        lineDashStyleTypeArray[3] = DASH;
        lineDashStyleTypeArray[4] = LARGE_DASH;
        lineDashStyleTypeArray[5] = DASH_DOT;
        lineDashStyleTypeArray[6] = LARGE_DASH_DOT;
        lineDashStyleTypeArray[7] = LARGE_DASH_DOT_DOT;
        lineDashStyleTypeArray[8] = SYSTEM_DASH;
        lineDashStyleTypeArray[9] = SYSTEM_DOT;
        lineDashStyleTypeArray[10] = SYSTEM_DASH_DOT;
        lineDashStyleTypeArray[11] = SYSTEM_DASH_DOT_DOT;
        lineDashStyleTypeArray[12] = CUSTOM;
        spr_u203C_ = lineDashStyleTypeArray;
    }

    public byte getValue() {
        return this.spr_u201D_;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static LineDashStyleType[] values() {
        return (LineDashStyleType[])spr_u203C_.clone();
    }
}
