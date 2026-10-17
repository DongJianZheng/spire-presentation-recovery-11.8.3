/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprgyj
 *  com.spire.presentation.packages.sprniy
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprgyj;
import com.spire.presentation.packages.sprniy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class MotionPathPointsType
extends recovery.build.EnumBase<MotionPathPointsType> {
    public static final /* enum */ MotionPathPointsType STRAIGHT;
    public static final /* enum */ MotionPathPointsType AUTO;
    private String spr_u203C_;
    public static final /* enum */ MotionPathPointsType CURVE_SMOOTH;
    public static final /* enum */ MotionPathPointsType CURVE_AUTO;
    public static final /* enum */ MotionPathPointsType CORNER;
    public static final /* enum */ MotionPathPointsType SMOOTH;
    public static final /* enum */ MotionPathPointsType CURVE_STRAIGHT;
    public static final /* enum */ MotionPathPointsType NONE;
    public static final /* enum */ MotionPathPointsType CURVE_CORNER;
    private int spr_u201D_;
    private static final /* synthetic */ MotionPathPointsType[] spr_u2031_;

    public int getValue() {
        return this.spr_u201D_;
    }

    public static MotionPathPointsType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(MotionPathPointsType.class, name);
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public static MotionPathPointsType[] values() {
        return (MotionPathPointsType[])spr_u2031_.clone();
    }

    static {
        NONE = new MotionPathPointsType(sprgyj.spr_u2156__u201C_("\u0010D\u0010N"), 0, sprniy.spr_u2156__u201C_("\u0003\u0015#\u001f"), 0);
        AUTO = new MotionPathPointsType(sprgyj.spr_u2156__u201C_("\u001f^\nD"), 1, sprniy.spr_u2156__u201C_("\f\u000f9\u0015"), 1);
        CORNER = new MotionPathPointsType(sprgyj.spr_u2156__u201C_("\u001dD\fE\u001bY"), 2, sprniy.spr_u2156__u201C_("\u000e\u0015?\u0014(\b"), 2);
        STRAIGHT = new MotionPathPointsType(sprgyj.spr_u2156__u201C_("\r_\fJ\u0017L\u0016_"), 3, sprniy.spr_u2156__u201C_("\u001e\u000e?\u001b$\u001d%\u000e"), 3);
        SMOOTH = new MotionPathPointsType(sprgyj.spr_u2156__u201C_("\rF\u0011D\nC"), 4, sprniy.spr_u2156__u201C_("\u001e\u0017\"\u00159\u0012"), 4);
        CURVE_AUTO = new MotionPathPointsType(sprgyj.spr_u2156__u201C_("\u001d^\f]\u001bT\u001f^\nD"), 5, sprniy.spr_u2156__u201C_("\u000e\u000f?\f(%\f\u000f9\u0015"), 5);
        CURVE_CORNER = new MotionPathPointsType(sprgyj.spr_u2156__u201C_("\u001d^\f]\u001bT\u001dD\fE\u001bY"), 6, sprniy.spr_u2156__u201C_("\u000e\u000f?\f(%\u000e\u0015?\u0014(\b"), 6);
        CURVE_STRAIGHT = new MotionPathPointsType(sprgyj.spr_u2156__u201C_("\u001d^\f]\u001bT\r_\fJ\u0017L\u0016_"), 7, sprniy.spr_u2156__u201C_("\u000e\u000f?\f(%\u001e\u000e?\u001b$\u001d%\u000e"), 7);
        CURVE_SMOOTH = new MotionPathPointsType(sprgyj.spr_u2156__u201C_("\u001d^\f]\u001bT\rF\u0011D\nC"), 8, sprniy.spr_u2156__u201C_("\u000e\u000f?\f(%\u001e\u0017\"\u00159\u0012"), 8);
        MotionPathPointsType[] motionPathPointsTypeArray = new MotionPathPointsType[9];
        motionPathPointsTypeArray[0] = NONE;
        motionPathPointsTypeArray[1] = AUTO;
        motionPathPointsTypeArray[2] = CORNER;
        motionPathPointsTypeArray[3] = STRAIGHT;
        motionPathPointsTypeArray[4] = SMOOTH;
        motionPathPointsTypeArray[5] = CURVE_AUTO;
        motionPathPointsTypeArray[6] = CURVE_CORNER;
        motionPathPointsTypeArray[7] = CURVE_STRAIGHT;
        motionPathPointsTypeArray[8] = CURVE_SMOOTH;
        spr_u2031_ = motionPathPointsTypeArray;
    }

    private MotionPathPointsType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }
}

