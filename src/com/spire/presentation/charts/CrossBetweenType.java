/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprigk
 *  com.spire.presentation.packages.sprxro
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprigk;
import com.spire.presentation.packages.sprxro;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class CrossBetweenType
extends recovery.build.EnumBase<CrossBetweenType> {
    public static final /* enum */ CrossBetweenType MIDPOINT_OF_CATEGORY;
    private String spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ CrossBetweenType NONE;
    public static final /* enum */ CrossBetweenType BETWEEN;
    private static final /* synthetic */ CrossBetweenType[] spr_u2031_;

    private CrossBetweenType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    static {
        NONE = new CrossBetweenType(sprigk.spr_u2156__u201C_("Q3Q9"), 0, sprxro.spr_u2156__u201C_(";v\u001b|"), 0);
        BETWEEN = new CrossBetweenType(sprigk.spr_u2156__u201C_(">Z(H9Z2"), 1, sprxro.spr_u2156__u201C_("[\u0010m\u0002|\u0010w"), 0);
        MIDPOINT_OF_CATEGORY = new CrossBetweenType(sprigk.spr_u2156__u201C_("R5[,P5Q(@3Y#\\=K9X3M%"), 2, sprxro.spr_u2156__u201C_("8p\u0011i\u001ap\u001bm*V\u0013F6x\u0001|\u0012v\u0007`"), 1);
        CrossBetweenType[] crossBetweenTypeArray = new CrossBetweenType[3];
        crossBetweenTypeArray[0] = NONE;
        crossBetweenTypeArray[1] = BETWEEN;
        crossBetweenTypeArray[2] = MIDPOINT_OF_CATEGORY;
        spr_u2031_ = crossBetweenTypeArray;
    }

    public static CrossBetweenType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(CrossBetweenType.class, name);
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static CrossBetweenType[] values() {
        return (CrossBetweenType[])spr_u2031_.clone();
    }
}

