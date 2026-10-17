/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spropca
 *  com.spire.presentation.packages.sprrhn
 */
package com.spire.presentation;

import com.spire.presentation.packages.spropca;
import com.spire.presentation.packages.sprrhn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class LineEndType
extends recovery.build.EnumBase<LineEndType> {
    public static final /* enum */ LineEndType OVAL;
    public static final /* enum */ LineEndType NO_END;
    public static final /* enum */ LineEndType STEALTH_ARROW;
    private static final /* synthetic */ LineEndType[] spr_u203C_;
    private byte spr_u201D_;
    public static final /* enum */ LineEndType UN_DEFINED;
    public static final /* enum */ LineEndType NONE;
    private String spr_u2031_;
    public static final /* enum */ LineEndType TRIANGLE_ARROW_HEAD;
    public static final /* enum */ LineEndType DIAMOND;

    public byte getValue() {
        return this.spr_u201D_;
    }

    public static LineEndType[] values() {
        return (LineEndType[])spr_u203C_.clone();
    }

    public static LineEndType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(LineEndType.class, name);
    }

    static {
        UN_DEFINED = new LineEndType(spropca.spr_u2156__u201C_("\u000e?\u00045\u001e7\u0012?\u001e5"), 0, sprrhn.spr_u2156__u201C_("TM^gdEhMdG"), (byte)-1);
        NONE = new LineEndType(spropca.spr_u2156__u201C_("\u0015>\u00154"), 1, sprrhn.spr_u2156__u201C_("OLoF"), (byte)0);
        TRIANGLE_ARROW_HEAD = new LineEndType(spropca.spr_u2156__u201C_("%\t8\u001a?\u001c=\u001e.\u001a#\t>\f.\u00134\u001a5"), 2, sprrhn.spr_u2156__u201C_("wsJ`MfOd|@QsLv|IF`G"), (byte)1);
        STEALTH_ARROW = new LineEndType(spropca.spr_u2156__u201C_("\"\u000f4\u001a=\u000f9\u00040\t#\u0014&"), 3, sprrhn.spr_u2156__u201C_("puF`OuK^bsQnT"), (byte)2);
        DIAMOND = new LineEndType(spropca.spr_u2156__u201C_("5\u00120\u0016>\u00155"), 4, sprrhn.spr_u2156__u201C_("ghBlLoG"), (byte)3);
        OVAL = new LineEndType(spropca.spr_u2156__u201C_("\u0014'\u001a="), 5, sprrhn.spr_u2156__u201C_("NU`O"), (byte)4);
        NO_END = new LineEndType(spropca.spr_u2156__u201C_("\u0015>\u00044\u00155"), 6, sprrhn.spr_u2156__u201C_("OL^foG"), (byte)5);
        LineEndType[] lineEndTypeArray = new LineEndType[7];
        lineEndTypeArray[0] = UN_DEFINED;
        lineEndTypeArray[1] = NONE;
        lineEndTypeArray[2] = TRIANGLE_ARROW_HEAD;
        lineEndTypeArray[3] = STEALTH_ARROW;
        lineEndTypeArray[4] = DIAMOND;
        lineEndTypeArray[5] = OVAL;
        lineEndTypeArray[6] = NO_END;
        spr_u203C_ = lineEndTypeArray;
    }

    private LineEndType(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public String getName() {
        return this.spr_u2031_;
    }
}
