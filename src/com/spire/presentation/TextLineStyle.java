/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprtkc
 *  com.spire.presentation.packages.spruhm
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprtkc;
import com.spire.presentation.packages.spruhm;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TextLineStyle
extends recovery.build.EnumBase<TextLineStyle> {
    public static final /* enum */ TextLineStyle SINGLE;
    private String spr_u203C_;
    public static final /* enum */ TextLineStyle THIN_THIN;
    public static final /* enum */ TextLineStyle THICK_BETWEEN_THIN;
    public static final /* enum */ TextLineStyle THIN_THICK;
    private static final /* synthetic */ TextLineStyle[] spr_u201D_;
    public static final /* enum */ TextLineStyle THICK_THIN;
    public static final /* enum */ TextLineStyle NONE;
    private byte spr_u2031_;

    public static TextLineStyle[] values() {
        return (TextLineStyle[])spr_u201D_.clone();
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public static TextLineStyle getTextLineStyleFromValue(long value) {
        int a;
        TextLineStyle[] a2 = TextLineStyle.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spruhm.spr_u2156__u201C_("\u000fOaH V$\u00005H(SaS5R(N&a-I&N,E/T"));
    }

    public byte getValue() {
        return this.spr_u2031_;
    }

    static {
        NONE = new TextLineStyle(sprtkc.spr_u2156__u201C_("\u0015t\u0015~"), 0, spruhm.spr_u2156__u201C_("\u000fo\u000fe"), (byte)-1);
        SINGLE = new TextLineStyle(sprtkc.spr_u2156__u201C_("\br\u0015|\u0017~"), 1, spruhm.spr_u2156__u201C_("\u0012i\u000fg\re"), (byte)0);
        THIN_THIN = new TextLineStyle(sprtkc.spr_u2156__u201C_("o\u0013r\u0015d\u000fs\u0012u"), 2, spruhm.spr_u2156__u201C_("t\ti\u000f\u007f\u0015h\bn"), (byte)1);
        THIN_THICK = new TextLineStyle(sprtkc.spr_u2156__u201C_("\u000fs\u0012u\u0004o\u0013r\u0018p"), 3, spruhm.spr_u2156__u201C_("\u0015h\bn\u001et\ti\u0002k"), (byte)2);
        THICK_THIN = new TextLineStyle(sprtkc.spr_u2156__u201C_("\u000fs\u0012x\u0010d\u000fs\u0012u"), 4, spruhm.spr_u2156__u201C_("\u0015h\bc\n\u007f\u0015h\bn"), (byte)3);
        THICK_BETWEEN_THIN = new TextLineStyle(sprtkc.spr_u2156__u201C_("\u000fs\u0012x\u0010d\u0019~\u000fl\u001e~\u0015d\u000fs\u0012u"), 5, spruhm.spr_u2156__u201C_("\u0015h\bc\n\u007f\u0003e\u0015w\u0004e\u000f\u007f\u0015h\bn"), (byte)4);
        TextLineStyle[] textLineStyleArray = new TextLineStyle[6];
        textLineStyleArray[0] = NONE;
        textLineStyleArray[1] = SINGLE;
        textLineStyleArray[2] = THIN_THIN;
        textLineStyleArray[3] = THIN_THICK;
        textLineStyleArray[4] = THICK_THIN;
        textLineStyleArray[5] = THICK_BETWEEN_THIN;
        spr_u201D_ = textLineStyleArray;
    }

    private TextLineStyle(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static TextLineStyle valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TextLineStyle.class, name);
    }
}
