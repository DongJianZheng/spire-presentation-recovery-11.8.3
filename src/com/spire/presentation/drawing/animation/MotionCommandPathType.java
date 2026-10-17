/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjrj
 *  com.spire.presentation.packages.sprktk
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprjrj;
import com.spire.presentation.packages.sprktk;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class MotionCommandPathType
extends recovery.build.EnumBase<MotionCommandPathType> {
    public static final /* enum */ MotionCommandPathType CURVE_TO;
    public static final /* enum */ MotionCommandPathType MOVE_TO;
    public static final /* enum */ MotionCommandPathType LINE_TO;
    private static final /* synthetic */ MotionCommandPathType[] spr_u203C_;
    public static final /* enum */ MotionCommandPathType END;
    private int spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ MotionCommandPathType CLOSE_LOOP;

    static {
        MOVE_TO = new MotionCommandPathType(sprktk.spr_u2156__u201C_("\u001dl\u0006f\u000fw\u001f"), 0, sprjrj.spr_u2156__u201C_("JyqsXBh"), 0);
        LINE_TO = new MotionCommandPathType(sprktk.spr_u2156__u201C_("\u001cj\u001ef\u000fw\u001f"), 1, sprjrj.spr_u2156__u201C_("K\u007fisXBh"), 1);
        CURVE_TO = new MotionCommandPathType(sprktk.spr_u2156__u201C_("`\u0005q\u0006f\u000fw\u001f"), 2, sprjrj.spr_u2156__u201C_("UrdqsXBh"), 2);
        CLOSE_LOOP = new MotionCommandPathType(sprktk.spr_u2156__u201C_("`\u001cl\u0003f\u000fo\u001fl\u0000"), 3, sprjrj.spr_u2156__u201C_("UkytsXZhyw"), 3);
        END = new MotionCommandPathType(sprktk.spr_u2156__u201C_("\u0015m\u0014"), 4, "End", 4);
        MotionCommandPathType[] motionCommandPathTypeArray = new MotionCommandPathType[5];
        motionCommandPathTypeArray[0] = MOVE_TO;
        motionCommandPathTypeArray[1] = LINE_TO;
        motionCommandPathTypeArray[2] = CURVE_TO;
        motionCommandPathTypeArray[3] = CLOSE_LOOP;
        motionCommandPathTypeArray[4] = END;
        spr_u203C_ = motionCommandPathTypeArray;
    }

    private MotionCommandPathType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static MotionCommandPathType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(MotionCommandPathType.class, name);
    }

    public static MotionCommandPathType[] values() {
        return (MotionCommandPathType[])spr_u203C_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }
}

