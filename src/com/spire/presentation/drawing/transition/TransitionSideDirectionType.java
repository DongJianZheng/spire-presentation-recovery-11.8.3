/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbfaa
 *  com.spire.presentation.packages.sprqks
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprbfaa;
import com.spire.presentation.packages.sprqks;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionSideDirectionType
extends recovery.build.EnumBase<TransitionSideDirectionType> {
    public static final /* synthetic */ TransitionSideDirectionType[] spr_u203C_;
    public static final /* enum */ TransitionSideDirectionType RIGHT;
    private String spr_u201D_;
    public static final /* enum */ TransitionSideDirectionType LEFT;
    public static final /* enum */ TransitionSideDirectionType UP;
    private int spr_u2031_;
    public static final /* enum */ TransitionSideDirectionType DOWN;

    private TransitionSideDirectionType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public static TransitionSideDirectionType[] values() {
        return (TransitionSideDirectionType[])spr_u203C_.clone();
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public String getName() {
        return this.spr_u201D_;
    }

    static {
        LEFT = new TransitionSideDirectionType(sprqks.spr_u2156__u201C_("!9+("), 0, "Left", 0);
        UP = new TransitionSideDirectionType(sprbfaa.spr_u2156__u201C_("Wi"), 1, sprqks.spr_u2156__u201C_("8\f"), 1);
        DOWN = new TransitionSideDirectionType(sprbfaa.spr_u2156__u201C_("FvUw"), 2, sprqks.spr_u2156__u201C_(")\u0013\u001a\u0012"), 2);
        RIGHT = new TransitionSideDirectionType(sprbfaa.spr_u2156__u201C_("kK~Jm"), 3, "Right", 3);
        TransitionSideDirectionType[] transitionSideDirectionTypeArray = new TransitionSideDirectionType[4];
        transitionSideDirectionTypeArray[0] = LEFT;
        transitionSideDirectionTypeArray[1] = UP;
        transitionSideDirectionTypeArray[2] = DOWN;
        transitionSideDirectionTypeArray[3] = RIGHT;
        spr_u203C_ = transitionSideDirectionTypeArray;
    }

    public static TransitionSideDirectionType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionSideDirectionType.class, name);
    }
}

