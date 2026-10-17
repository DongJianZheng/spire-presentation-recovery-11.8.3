/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprahe
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprefs
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprahe;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprefs;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TextAlignmentType
extends recovery.build.EnumBase<TextAlignmentType> {
    public static final /* enum */ TextAlignmentType RIGHT;
    public static final /* enum */ TextAlignmentType NONE;
    private static final /* synthetic */ TextAlignmentType[] spr_u203C_;
    public static final /* enum */ TextAlignmentType CENTER;
    private int spr_u201D_;
    public static final /* enum */ TextAlignmentType JUSTIFY;
    private String spr_u2031_;
    public static final /* enum */ TextAlignmentType DISTRIBUTED;
    public static final /* enum */ TextAlignmentType LEFT;

    private TextAlignmentType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static TextAlignmentType[] values() {
        return (TextAlignmentType[])spr_u203C_.clone();
    }

    public static TextAlignmentType getTextAlignmentTypeFromValue(long value) {
        int a;
        TextAlignmentType[] a2 = TextAlignmentType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprefs.spr_u2156__u201C_("\u0014azf;x?..f3}z}.|3`=O6g=`7k4z"));
    }

    public static TextAlignmentType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TextAlignmentType.class, name);
    }

    static {
        NONE = new TextAlignmentType(sprahe.spr_u2156__u201C_("\u0011\u0015\u0011\u001f"), 0, sprefs.spr_u2156__u201C_("\u0014a4k"), -1);
        LEFT = new TextAlignmentType(sprahe.spr_u2156__u201C_("\u0013\u001f\u0019\u000e"), 1, "Left", 0);
        CENTER = new TextAlignmentType(sprefs.spr_u2156__u201C_("\u0019K\u0014Z\u001f\\"), 2, sprahe.spr_u2156__u201C_("\u001c?1.:("), 1);
        RIGHT = new TextAlignmentType(sprefs.spr_u2156__u201C_("\\\u0013I\u0012Z"), 3, "Right", 2);
        JUSTIFY = new TextAlignmentType(sprahe.spr_u2156__u201C_("\u0010\n\t\u000b\u0013\u0019\u0003"), 4, sprefs.spr_u2156__u201C_("D/}.g<w"), 3);
        DISTRIBUTED = new TextAlignmentType(sprahe.spr_u2156__u201C_("\u001e\u0016\t\u000b\b\u0016\u0018\n\u000e\u001a\u001e"), 5, sprefs.spr_u2156__u201C_("J3}.|3l/z?j"), 4);
        TextAlignmentType[] textAlignmentTypeArray = new TextAlignmentType[6];
        textAlignmentTypeArray[0] = NONE;
        textAlignmentTypeArray[1] = LEFT;
        textAlignmentTypeArray[2] = CENTER;
        textAlignmentTypeArray[3] = RIGHT;
        textAlignmentTypeArray[4] = JUSTIFY;
        textAlignmentTypeArray[5] = DISTRIBUTED;
        spr_u203C_ = textAlignmentTypeArray;
    }
}

