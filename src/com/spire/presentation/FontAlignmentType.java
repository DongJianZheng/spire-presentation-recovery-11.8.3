/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprazaa
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprlrc
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprazaa;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprlrc;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class FontAlignmentType
extends recovery.build.EnumBase<FontAlignmentType> {
    private String spr_u203C_;
    public static final /* enum */ FontAlignmentType CENTER;
    public static final /* enum */ FontAlignmentType AUTO;
    public static final /* enum */ FontAlignmentType BASELINE;
    public static final /* enum */ FontAlignmentType BOTTOM;
    private static final /* synthetic */ FontAlignmentType[] spr_u201D_;
    private int spr_u2031_;
    public static final /* enum */ FontAlignmentType TOP;
    public static final /* enum */ FontAlignmentType NONE;

    public String getName() {
        return this.spr_u203C_;
    }

    public static FontAlignmentType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(FontAlignmentType.class, name);
    }

    public static FontAlignmentType[] values() {
        return (FontAlignmentType[])spr_u201D_.clone();
    }

    static {
        NONE = new FontAlignmentType(sprlrc.spr_u2156__u201C_("}\u0003}\t"), 0, sprazaa.spr_u2156__u201C_("\u001d==7"), -1);
        AUTO = new FontAlignmentType(sprlrc.spr_u2156__u201C_("r\u0019g\u0003"), 1, sprazaa.spr_u2156__u201C_("\u0012''="), 0);
        TOP = new FontAlignmentType(sprlrc.spr_u2156__u201C_("\u0018|\u001c"), 2, "Top", 1);
        CENTER = new FontAlignmentType(sprazaa.spr_u2156__u201C_("\u0010\u0017\u001d\u0006\u0016\u0000"), 3, sprlrc.spr_u2156__u201C_("p)]8V>"), 2);
        BOTTOM = new FontAlignmentType(sprazaa.spr_u2156__u201C_("\u0011\u001d\u0007\u0006\u001c\u001f"), 4, "Bottom", 3);
        BASELINE = new FontAlignmentType(sprlrc.spr_u2156__u201C_("q\r`\t\u007f\u0005}\t"), 5, sprazaa.spr_u2156__u201C_("\u00113 7?;=7"), 4);
        FontAlignmentType[] fontAlignmentTypeArray = new FontAlignmentType[6];
        fontAlignmentTypeArray[0] = NONE;
        fontAlignmentTypeArray[1] = AUTO;
        fontAlignmentTypeArray[2] = TOP;
        fontAlignmentTypeArray[3] = CENTER;
        fontAlignmentTypeArray[4] = BOTTOM;
        fontAlignmentTypeArray[5] = BASELINE;
        spr_u201D_ = fontAlignmentTypeArray;
    }

    private FontAlignmentType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public static FontAlignmentType getFontAlignmentTypeFromValue(long value) {
        int a;
        FontAlignmentType[] a2 = FontAlignmentType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprlrc.spr_u2156__u201C_("}#\u0013$R:VlG$Z?\u0013?G>Z\"T\r_%T\"^)]8"));
    }
}

