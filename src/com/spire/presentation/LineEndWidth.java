/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprolha
 *  com.spire.presentation.packages.sprose
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprolha;
import com.spire.presentation.packages.sprose;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class LineEndWidth
extends recovery.build.EnumBase<LineEndWidth> {
    private String spr_u203C_;
    private byte spr_u201D_;
    public static final /* enum */ LineEndWidth NONE = new LineEndWidth(sprose.spr_u2156__u201C_("G\u0002G\b"), 0, sprolha.spr_u2156__u201C_("Rlrf"), (byte)-1);
    public static final /* enum */ LineEndWidth NARROW = new LineEndWidth(sprose.spr_u2156__u201C_("G\f[\u001fF\u001a"), 1, sprolha.spr_u2156__u201C_("Rbnqst"), (byte)0);
    public static final /* enum */ LineEndWidth WIDE;
    public static final /* enum */ LineEndWidth MEDIUM;
    private static final /* synthetic */ LineEndWidth[] spr_u2031_;

    static {
        MEDIUM = new LineEndWidth(sprose.spr_u2156__u201C_("D\bM\u0004\\\u0000"), 2, sprolha.spr_u2156__u201C_("Qfxjin"), (byte)1);
        WIDE = new LineEndWidth(sprose.spr_u2156__u201C_("^\u0004M\b"), 3, sprolha.spr_u2156__u201C_("Kjxf"), (byte)2);
        LineEndWidth[] lineEndWidthArray = new LineEndWidth[4];
        lineEndWidthArray[0] = NONE;
        lineEndWidthArray[1] = NARROW;
        lineEndWidthArray[2] = MEDIUM;
        lineEndWidthArray[3] = WIDE;
        spr_u2031_ = lineEndWidthArray;
    }

    public static LineEndWidth valueOf(String name) {
        return recovery.build.EnumBase.valueOf(LineEndWidth.class, name);
    }

    private LineEndWidth(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public static LineEndWidth[] values() {
        return (LineEndWidth[])spr_u2031_.clone();
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public byte getValue() {
        return this.spr_u201D_;
    }
}
