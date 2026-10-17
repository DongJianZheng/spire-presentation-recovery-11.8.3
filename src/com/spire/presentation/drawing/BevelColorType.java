/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcdh
 *  com.spire.presentation.packages.sprrxg
 */
package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprcdh;
import com.spire.presentation.packages.sprrxg;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class BevelColorType
extends recovery.build.EnumBase<BevelColorType> {
    public static final /* enum */ BevelColorType CONTOUR = new BevelColorType(sprrxg.spr_u2156__u201C_("~\u0014s\u000fr\u000eo"), 0, sprcdh.spr_u2156__u201C_("a\\LGMFP"), 0);
    private int spr_u203C_;
    private static final /* synthetic */ BevelColorType[] spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ BevelColorType EXTRUSION = new BevelColorType(sprrxg.spr_u2156__u201C_("x\u0003i\th\bt\u0014s"), 1, sprcdh.spr_u2156__u201C_("gKVAW@K\\L"), 1);

    public int getValue() {
        return this.spr_u203C_;
    }

    public static BevelColorType[] values() {
        return (BevelColorType[])spr_u201D_.clone();
    }

    public static BevelColorType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(BevelColorType.class, name);
    }

    private BevelColorType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        BevelColorType[] bevelColorTypeArray = new BevelColorType[2];
        bevelColorTypeArray[0] = CONTOUR;
        bevelColorTypeArray[1] = EXTRUSION;
        spr_u201D_ = bevelColorTypeArray;
    }

    public String getName() {
        return this.spr_u2031_;
    }
}

