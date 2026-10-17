/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprned
 *  com.spire.presentation.packages.sprquo
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprned;
import com.spire.presentation.packages.sprquo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ErrorValueType
extends recovery.build.EnumBase<ErrorValueType> {
    public static final /* enum */ ErrorValueType STANDARD_DEVIATION;
    private static final /* synthetic */ ErrorValueType[] spr_u203C_;
    public static final /* enum */ ErrorValueType FIXED_VALUE;
    private int spr_u201D_;
    public static final /* enum */ ErrorValueType PERCENTAGE;
    public static final /* enum */ ErrorValueType STANDARD_ERROR;
    public static final /* enum */ ErrorValueType CUSTOM_ERROR_BARS;
    private String spr_u2031_;

    public static ErrorValueType[] values() {
        return (ErrorValueType[])spr_u203C_.clone();
    }

    static {
        CUSTOM_ERROR_BARS = new ErrorValueType(sprned.spr_u2156__u201C_("X\u0014H\u0015T\fD\u0004I\u0013T\u0013D\u0003Z\u0013H"), 0, sprquo.spr_u2156__u201C_("lQ\\P@Ipa]V@VpfNV\\"), 0);
        FIXED_VALUE = new ErrorValueType(sprned.spr_u2156__u201C_("]\bC\u0004_\u001eM\u0000W\u0014^"), 1, sprquo.spr_u2156__u201C_("iMWAK{yECQJ"), 1);
        PERCENTAGE = new ErrorValueType(sprned.spr_u2156__u201C_("\u0011^\u0013X\u0004U\u0015Z\u0006^"), 2, sprquo.spr_u2156__u201C_("tJVLAAPNCJ"), 2);
        STANDARD_DEVIATION = new ErrorValueType(sprned.spr_u2156__u201C_("\u0012O\u0000U\u0005Z\u0013_\u001e_\u0004M\bZ\u0015R\u000eU"), 3, sprquo.spr_u2156__u201C_("w[EA@NVK{kAYMNPFKA"), 3);
        STANDARD_ERROR = new ErrorValueType(sprned.spr_u2156__u201C_("\u0012O\u0000U\u0005Z\u0013_\u001e^\u0013I\u000eI"), 4, sprquo.spr_u2156__u201C_("w[EA@NVK{jV]K]"), 4);
        ErrorValueType[] errorValueTypeArray = new ErrorValueType[5];
        errorValueTypeArray[0] = CUSTOM_ERROR_BARS;
        errorValueTypeArray[1] = FIXED_VALUE;
        errorValueTypeArray[2] = PERCENTAGE;
        errorValueTypeArray[3] = STANDARD_DEVIATION;
        errorValueTypeArray[4] = STANDARD_ERROR;
        spr_u203C_ = errorValueTypeArray;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static ErrorValueType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ErrorValueType.class, name);
    }

    private ErrorValueType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public int getValue() {
        return this.spr_u201D_;
    }
}

