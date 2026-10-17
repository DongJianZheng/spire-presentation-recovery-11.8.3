/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprqxe
 *  com.spire.presentation.packages.spryth
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprqxe;
import com.spire.presentation.packages.spryth;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class LineEndLength
extends recovery.build.EnumBase<LineEndLength> {
    private static final /* synthetic */ LineEndLength[] spr_u203C_;
    public static final /* enum */ LineEndLength SHORT;
    public static final /* enum */ LineEndLength NONE;
    public static final /* enum */ LineEndLength LONG;
    private byte spr_u201D_;
    public static final /* enum */ LineEndLength MEDIUM;
    private String spr_u2031_;

    static {
        NONE = new LineEndLength(sprqxe.spr_u2156__u201C_("\u0001$\u0001."), 0, spryth.spr_u2156__u201C_("_s\u007fy"), (byte)-1);
        SHORT = new LineEndLength(sprqxe.spr_u2156__u201C_("8\u0007$\u001d?"), 1, spryth.spr_u2156__u201C_("Oysch"), (byte)0);
        MEDIUM = new LineEndLength(sprqxe.spr_u2156__u201C_("\u0002.\u000b\"\u001a&"), 2, spryth.spr_u2156__u201C_("\\yuudq"), (byte)1);
        LONG = new LineEndLength(sprqxe.spr_u2156__u201C_("\u0003$\u0001,"), 3, spryth.spr_u2156__u201C_("]s\u007f{"), (byte)2);
        LineEndLength[] lineEndLengthArray = new LineEndLength[4];
        lineEndLengthArray[0] = NONE;
        lineEndLengthArray[1] = SHORT;
        lineEndLengthArray[2] = MEDIUM;
        lineEndLengthArray[3] = LONG;
        spr_u203C_ = lineEndLengthArray;
    }

    public byte getValue() {
        return this.spr_u201D_;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    private LineEndLength(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static LineEndLength getLineEndLengthFromValue(int value) {
        int a;
        LineEndLength[] a2 = LineEndLength.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprqxe.spr_u2156__u201C_("\u0001\u0004o\u0003.\u001d*K;\u0003&\u0018o\u0018;\u0019&\u0005(*#\u0002(\u0005\"\u000e!\u001f"));
    }

    public static LineEndLength[] values() {
        return (LineEndLength[])spr_u203C_.clone();
    }

    public static LineEndLength valueOf(String name) {
        return recovery.build.EnumBase.valueOf(LineEndLength.class, name);
    }
}
