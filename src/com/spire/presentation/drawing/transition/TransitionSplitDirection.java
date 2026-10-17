/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprexl
 *  com.spire.presentation.packages.sprsso
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprexl;
import com.spire.presentation.packages.sprsso;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionSplitDirection
extends recovery.build.EnumBase<TransitionSplitDirection> {
    private static final /* synthetic */ TransitionSplitDirection[] spr_u203C_;
    public static final /* enum */ TransitionSplitDirection HORIZONTAL_OUT;
    public static final /* enum */ TransitionSplitDirection VERTICAL_IN;
    private int spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ TransitionSplitDirection VERTICAL_OUT;
    public static final /* enum */ TransitionSplitDirection HORIZONTAL_IN;

    public static TransitionSplitDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionSplitDirection.class, name);
    }

    public String getName() {
        return this.spr_u2031_;
    }

    static {
        VERTICAL_OUT = new TransitionSplitDirection(sprsso.spr_u2156__u201C_("\u0016{\u0012j\t}\u0001r\u001fq\u0015j"), 0, sprexl.spr_u2156__u201C_("DK`Z{MsBMagZ"), 0);
        VERTICAL_IN = new TransitionSplitDirection(sprsso.spr_u2156__u201C_("h\u0005l\u0014w\u0003\u007f\fa\tp"), 1, sprexl.spr_u2156__u201C_("xw\\fGqO~q[@"), 1);
        HORIZONTAL_OUT = new TransitionSplitDirection(sprsso.spr_u2156__u201C_("\bq\u0012w\u001aq\u000ej\u0001r\u001fq\u0015j"), 2, sprexl.spr_u2156__u201C_("ZA`GhA|ZsBMagZ"), 2);
        HORIZONTAL_IN = new TransitionSplitDirection(sprsso.spr_u2156__u201C_("v\u000fl\td\u000fp\u0014\u007f\fa\tp"), 3, sprexl.spr_u2156__u201C_("f}\\{T}@fO~q[@"), 3);
        TransitionSplitDirection[] transitionSplitDirectionArray = new TransitionSplitDirection[4];
        transitionSplitDirectionArray[0] = VERTICAL_OUT;
        transitionSplitDirectionArray[1] = VERTICAL_IN;
        transitionSplitDirectionArray[2] = HORIZONTAL_OUT;
        transitionSplitDirectionArray[3] = HORIZONTAL_IN;
        spr_u203C_ = transitionSplitDirectionArray;
    }

    public static TransitionSplitDirection[] values() {
        return (TransitionSplitDirection[])spr_u203C_.clone();
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    private TransitionSplitDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }
}

