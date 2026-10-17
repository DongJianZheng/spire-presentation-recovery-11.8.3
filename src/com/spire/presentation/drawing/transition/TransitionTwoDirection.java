/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprrcba
 *  com.spire.presentation.packages.sprzcf
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprrcba;
import com.spire.presentation.packages.sprzcf;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionTwoDirection
extends recovery.build.EnumBase<TransitionTwoDirection> {
    private String spr_u203C_;
    public static final /* enum */ TransitionTwoDirection LEFT = new TransitionTwoDirection(sprrcba.spr_u2156__u201C_("JJ@["), 0, "Left", 0);
    public static final /* enum */ TransitionTwoDirection RIGHT = new TransitionTwoDirection(sprzcf.spr_u2156__u201C_("3z&{5"), 1, "Right", 1);
    private int spr_u201D_;
    private static final /* synthetic */ TransitionTwoDirection[] spr_u2031_;

    public String getName() {
        return this.spr_u203C_;
    }

    public static TransitionTwoDirection[] values() {
        return (TransitionTwoDirection[])spr_u2031_.clone();
    }

    public static TransitionTwoDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionTwoDirection.class, name);
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    static {
        TransitionTwoDirection[] transitionTwoDirectionArray = new TransitionTwoDirection[2];
        transitionTwoDirectionArray[0] = LEFT;
        transitionTwoDirectionArray[1] = RIGHT;
        spr_u2031_ = transitionTwoDirectionArray;
    }

    private TransitionTwoDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }
}

