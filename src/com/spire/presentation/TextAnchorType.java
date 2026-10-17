/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprqmn
 *  com.spire.presentation.packages.sprwdj
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprqmn;
import com.spire.presentation.packages.sprwdj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TextAnchorType
extends recovery.build.EnumBase<TextAnchorType> {
    public static final /* enum */ TextAnchorType JUSTIFIED;
    public static final /* enum */ TextAnchorType RIGHT;
    public static final /* enum */ TextAnchorType TOP;
    private String spr_u203C_;
    public static final /* enum */ TextAnchorType NONE;
    private byte spr_u201D_;
    public static final /* enum */ TextAnchorType LEFT;
    private static final /* synthetic */ TextAnchorType[] spr_u2031_;
    public static final /* enum */ TextAnchorType BOTTOM;
    public static final /* enum */ TextAnchorType CENTER;
    public static final /* enum */ TextAnchorType DISTRIBUTED;

    public String getName() {
        return this.spr_u203C_;
    }

    public static TextAnchorType getBarCodeTypeFromValue(int value) {
        int a;
        TextAnchorType[] a2 = TextAnchorType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprwdj.spr_u2156__u201C_("\u0010<~;?%;s*;7 ~ '><<2<9*\n*.6"));
    }

    private TextAnchorType(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        NONE = new TextAnchorType(sprqmn.spr_u2156__u201C_("\u0017\u000b\u0017\u0001"), 0, sprwdj.spr_u2156__u201C_("\u0010<06"), (byte)-1);
        TOP = new TextAnchorType(sprqmn.spr_u2156__u201C_("\u0010\u0016\u0014"), 1, "Top", (byte)0);
        CENTER = new TextAnchorType(sprwdj.spr_u2156__u201C_("\u001d\u0016\u0010\u0007\u001b\u0001"), 2, sprqmn.spr_u2156__u201C_("\u001a!70<6"), (byte)1);
        BOTTOM = new TextAnchorType(sprwdj.spr_u2156__u201C_("\u001c\u001c\n\u0007\u0011\u001e"), 3, "Bottom", (byte)2);
        JUSTIFIED = new TextAnchorType(sprqmn.spr_u2156__u201C_("\u000e\f\u0017\r\r\u001f\r\u001c\u0000"), 4, sprwdj.spr_u2156__u201C_("\u0019+ *:8:;7"), (byte)3);
        DISTRIBUTED = new TextAnchorType(sprqmn.spr_u2156__u201C_("\u0000\u0010\u0017\r\u0016\u0010\u0006\f\u0010\u001c\u0000"), 5, sprwdj.spr_u2156__u201C_("\u00177 *!71+';7"), (byte)4);
        RIGHT = new TextAnchorType(sprqmn.spr_u2156__u201C_("\u0016\u0010\u0003\u0011\u0010"), 6, "Right", (byte)5);
        LEFT = new TextAnchorType(sprwdj.spr_u2156__u201C_("\u0012\u0016\u0018\u0007"), 7, "Left", (byte)6);
        TextAnchorType[] textAnchorTypeArray = new TextAnchorType[8];
        textAnchorTypeArray[0] = NONE;
        textAnchorTypeArray[1] = TOP;
        textAnchorTypeArray[2] = CENTER;
        textAnchorTypeArray[3] = BOTTOM;
        textAnchorTypeArray[4] = JUSTIFIED;
        textAnchorTypeArray[5] = DISTRIBUTED;
        textAnchorTypeArray[6] = RIGHT;
        textAnchorTypeArray[7] = LEFT;
        spr_u2031_ = textAnchorTypeArray;
    }

    public byte getValue() {
        return this.spr_u201D_;
    }

    public static TextAnchorType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TextAnchorType.class, name);
    }

    public static TextAnchorType[] values() {
        return (TextAnchorType[])spr_u2031_.clone();
    }
}
