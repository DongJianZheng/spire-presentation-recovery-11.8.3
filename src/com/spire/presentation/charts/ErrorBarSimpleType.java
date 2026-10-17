/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprsyo
 *  com.spire.presentation.packages.sprzyo
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprsyo;
import com.spire.presentation.packages.sprzyo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ErrorBarSimpleType
extends recovery.build.EnumBase<ErrorBarSimpleType> {
    public static final /* enum */ ErrorBarSimpleType BOTH = new ErrorBarSimpleType(sprsyo.spr_u2156__u201C_("o\by\u000f"), 0, sprzyo.spr_u2156__u201C_("l Z'"), 0);
    private static final /* synthetic */ ErrorBarSimpleType[] spr_u203C_;
    public static final /* enum */ ErrorBarSimpleType MINUS = new ErrorBarSimpleType(sprsyo.spr_u2156__u201C_("\nd\tx\u0014"), 1, sprzyo.spr_u2156__u201C_("\u0002G![<"), 1);
    private int spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ ErrorBarSimpleType PLUS = new ErrorBarSimpleType(sprsyo.spr_u2156__u201C_("}\u000bx\u0014"), 2, sprzyo.spr_u2156__u201C_("~#[<"), 2);

    static {
        ErrorBarSimpleType[] errorBarSimpleTypeArray = new ErrorBarSimpleType[3];
        errorBarSimpleTypeArray[0] = BOTH;
        errorBarSimpleTypeArray[1] = MINUS;
        errorBarSimpleTypeArray[2] = PLUS;
        spr_u203C_ = errorBarSimpleTypeArray;
    }

    private ErrorBarSimpleType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static ErrorBarSimpleType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ErrorBarSimpleType.class, name);
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static ErrorBarSimpleType[] values() {
        return (ErrorBarSimpleType[])spr_u203C_.clone();
    }
}

