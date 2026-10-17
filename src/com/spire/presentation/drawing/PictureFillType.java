/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spriko
 *  com.spire.presentation.packages.sprvei
 */
package com.spire.presentation.drawing;

import com.spire.presentation.packages.spriko;
import com.spire.presentation.packages.sprvei;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PictureFillType
extends recovery.build.EnumBase<PictureFillType> {
    private static final /* synthetic */ PictureFillType[] spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ PictureFillType STRETCH;
    public static final /* enum */ PictureFillType TILE;
    private int spr_u2031_;

    public static PictureFillType[] values() {
        return (PictureFillType[])spr_u203C_.clone();
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    static {
        TILE = new PictureFillType(sprvei.spr_u2156__u201C_("\u0007O\u001fC"), 0, spriko.spr_u2156__u201C_("s@KL"), 0);
        STRETCH = new PictureFillType(sprvei.spr_u2156__u201C_("U\u0007T\u0016R\u0010N"), 1, spriko.spr_u2156__u201C_("zS[B]DA"), 1);
        PictureFillType[] pictureFillTypeArray = new PictureFillType[2];
        pictureFillTypeArray[0] = TILE;
        pictureFillTypeArray[1] = STRETCH;
        spr_u203C_ = pictureFillTypeArray;
    }

    public static PictureFillType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PictureFillType.class, name);
    }

    public String getName() {
        return this.spr_u201D_;
    }

    private PictureFillType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }
}

