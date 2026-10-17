/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhcaa
 *  com.spire.presentation.packages.sprmzo
 */
package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprhcaa;
import com.spire.presentation.packages.sprmzo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class GradientStyle
extends recovery.build.EnumBase<GradientStyle> {
    private String spr_u203C_;
    public static final /* enum */ GradientStyle FROM_CORNER_1;
    public static final /* enum */ GradientStyle NONE;
    public static final /* enum */ GradientStyle FROM_CORNER_3;
    public static final /* enum */ GradientStyle FROM_CENTER;
    private int spr_u201D_;
    public static final /* enum */ GradientStyle FROM_CORNER_4;
    private static final /* synthetic */ GradientStyle[] spr_u2031_;
    public static final /* enum */ GradientStyle FROM_CORNER_2;

    public String getName() {
        return this.spr_u203C_;
    }

    static {
        NONE = new GradientStyle(sprhcaa.spr_u2156__u201C_("k\u0019k\u0013"), 0, sprmzo.spr_u2156__u201C_("6[\u0016Q"), -1);
        FROM_CORNER_1 = new GradientStyle(sprhcaa.spr_u2156__u201C_("\u0010w\u0019h\tf\u0019w\u0018`\u0004zg"), 1, sprmzo.spr_u2156__u201C_("r\n[\u0015k;[\nZ\u001dF'\u0005"), 0);
        FROM_CORNER_2 = new GradientStyle(sprhcaa.spr_u2156__u201C_("\u0010w\u0019h\tf\u0019w\u0018`\u0004zd"), 2, sprmzo.spr_u2156__u201C_("r\n[\u0015k;[\nZ\u001dF'\u0006"), 1);
        FROM_CORNER_3 = new GradientStyle(sprhcaa.spr_u2156__u201C_("\u0010w\u0019h\tf\u0019w\u0018`\u0004ze"), 3, sprmzo.spr_u2156__u201C_("r\n[\u0015k;[\nZ\u001dF'\u0007"), 2);
        FROM_CORNER_4 = new GradientStyle(sprhcaa.spr_u2156__u201C_("\u0010w\u0019h\tf\u0019w\u0018`\u0004zb"), 4, sprmzo.spr_u2156__u201C_("r\n[\u0015k;[\nZ\u001dF'\u0000"), 3);
        FROM_CENTER = new GradientStyle(sprhcaa.spr_u2156__u201C_("\u0010w\u0019h\tf\u0013k\u0002`\u0004"), 5, sprmzo.spr_u2156__u201C_("r\n[\u0015k;Q\u0016@\u001dF"), 4);
        GradientStyle[] gradientStyleArray = new GradientStyle[6];
        gradientStyleArray[0] = NONE;
        gradientStyleArray[1] = FROM_CORNER_1;
        gradientStyleArray[2] = FROM_CORNER_2;
        gradientStyleArray[3] = FROM_CORNER_3;
        gradientStyleArray[4] = FROM_CORNER_4;
        gradientStyleArray[5] = FROM_CENTER;
        spr_u2031_ = gradientStyleArray;
    }

    private GradientStyle(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static GradientStyle valueOf(String name) {
        return recovery.build.EnumBase.valueOf(GradientStyle.class, name);
    }

    public static GradientStyle[] values() {
        return (GradientStyle[])spr_u2031_.clone();
    }
}

