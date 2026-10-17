/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprwzj
 *  com.spire.presentation.packages.sprywea
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprwzj;
import com.spire.presentation.packages.sprywea;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionEightDirection
extends recovery.build.EnumBase<TransitionEightDirection> {
    public static final /* enum */ TransitionEightDirection LEFT;
    private static final /* synthetic */ TransitionEightDirection[] spr_u203C_;
    public static final /* enum */ TransitionEightDirection RIGHT_DOWN;
    public static final /* enum */ TransitionEightDirection LEFT_DOWN;
    private int spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ TransitionEightDirection LEFT_UP;
    public static final /* enum */ TransitionEightDirection RIGHT;
    public static final /* enum */ TransitionEightDirection NONE;
    public static final /* enum */ TransitionEightDirection DOWN;
    public static final /* enum */ TransitionEightDirection UP;
    public static final /* enum */ TransitionEightDirection RIGHT_UP;

    private TransitionEightDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static TransitionEightDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionEightDirection.class, name);
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static TransitionEightDirection[] values() {
        return (TransitionEightDirection[])spr_u203C_.clone();
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    static {
        LEFT_DOWN = new TransitionEightDirection(sprwzj.spr_u2156__u201C_("8+2:+*;9:"), 0, sprywea.spr_u2156__u201C_("%.\u000f?6\u000f\u0006<\u0007"), 0);
        LEFT_UP = new TransitionEightDirection(sprwzj.spr_u2156__u201C_("8+2:+;$"), 1, sprywea.spr_u2156__u201C_("%.\u000f?6\u001e\u0019"), 1);
        RIGHT_DOWN = new TransitionEightDirection(sprwzj.spr_u2156__u201C_("<=)<:+*;9:"), 2, sprywea.spr_u2156__u201C_("\u0019\u0000,\u0001?6\u000f\u0006<\u0007"), 2);
        RIGHT_UP = new TransitionEightDirection(sprwzj.spr_u2156__u201C_("<=)<:+;$"), 3, sprywea.spr_u2156__u201C_("\u0019\u0000,\u0001?6\u001e\u0019"), 3);
        LEFT = new TransitionEightDirection(sprwzj.spr_u2156__u201C_("\"1( "), 4, "Left", 4);
        UP = new TransitionEightDirection(sprywea.spr_u2156__u201C_("\u001e9"), 5, sprwzj.spr_u2156__u201C_(";\u0004"), 5);
        DOWN = new TransitionEightDirection(sprywea.spr_u2156__u201C_("\u000f&\u001c'"), 6, sprwzj.spr_u2156__u201C_("*\u001b\u0019\u001a"), 6);
        RIGHT = new TransitionEightDirection(sprywea.spr_u2156__u201C_(";\u0002.\u0003="), 7, "Right", 7);
        NONE = new TransitionEightDirection(sprwzj.spr_u2156__u201C_(" ; 1"), 8, sprywea.spr_u2156__u201C_("\u0005\u0006%\f"), 8);
        TransitionEightDirection[] transitionEightDirectionArray = new TransitionEightDirection[9];
        transitionEightDirectionArray[0] = LEFT_DOWN;
        transitionEightDirectionArray[1] = LEFT_UP;
        transitionEightDirectionArray[2] = RIGHT_DOWN;
        transitionEightDirectionArray[3] = RIGHT_UP;
        transitionEightDirectionArray[4] = LEFT;
        transitionEightDirectionArray[5] = UP;
        transitionEightDirectionArray[6] = DOWN;
        transitionEightDirectionArray[7] = RIGHT;
        transitionEightDirectionArray[8] = NONE;
        spr_u203C_ = transitionEightDirectionArray;
    }
}

