/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprabi
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprhxr
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprabi;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprhxr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PictureType
extends recovery.build.EnumBase<PictureType> {
    public static final /* enum */ PictureType STACK_SCALE;
    public static final /* enum */ PictureType STRETCH;
    private int spr_u203C_;
    public static final /* enum */ PictureType NONE;
    private static final /* synthetic */ PictureType[] spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ PictureType STACK;

    public String getName() {
        return this.spr_u2031_;
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    private PictureType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        NONE = new PictureType(sprhxr.spr_u2156__u201C_("?/?%"), 0, sprabi.spr_u2156__u201C_("l\u0012L\u0018"), -1);
        STACK = new PictureType(sprhxr.spr_u2156__u201C_("3%!2+"), 1, sprabi.spr_u2156__u201C_(".V\u001cA\u0016"), 0);
        STACK_SCALE = new PictureType(sprhxr.spr_u2156__u201C_("3%!2+.32!=%"), 2, sprabi.spr_u2156__u201C_(".V\u001cA\u0016}.A\u001cN\u0018"), 1);
        STRETCH = new PictureType(sprhxr.spr_u2156__u201C_("3%2442("), 3, sprabi.spr_u2156__u201C_(".V\u000fG\tA\u0015"), 2);
        PictureType[] pictureTypeArray = new PictureType[4];
        pictureTypeArray[0] = NONE;
        pictureTypeArray[1] = STACK;
        pictureTypeArray[2] = STACK_SCALE;
        pictureTypeArray[3] = STRETCH;
        spr_u201D_ = pictureTypeArray;
    }

    public static PictureType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PictureType.class, name);
    }

    public static PictureType[] values() {
        return (PictureType[])spr_u201D_.clone();
    }

    public static PictureType getPictureTypeFromValue(long value) {
        int a;
        PictureType[] a2 = PictureType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprhxr.spr_u2156__u201C_("?\u000fQ\b\u0010\u0016\u0014@\u0005\b\u0018\u0013Q\u0013\u0005\u0012\u0018\u000e\u0016!\u001d\t\u0016\u000e\u001c\u0005\u001f\u0014"));
    }
}

