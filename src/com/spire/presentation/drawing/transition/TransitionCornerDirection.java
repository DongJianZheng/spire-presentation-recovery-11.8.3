/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprmsf
 *  com.spire.presentation.packages.sprplc
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprmsf;
import com.spire.presentation.packages.sprplc;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionCornerDirection
extends recovery.build.EnumBase<TransitionCornerDirection> {
    public static final /* enum */ TransitionCornerDirection RIGHT_DOWN;
    public static final /* enum */ TransitionCornerDirection RIGHT_UP;
    public static final /* enum */ TransitionCornerDirection LEFT_DOWN;
    public static final /* enum */ TransitionCornerDirection LEFT_UP;
    private static final /* synthetic */ TransitionCornerDirection[] spr_u203C_;
    private String spr_u201D_;
    private int spr_u2031_;
    public static final /* enum */ TransitionCornerDirection NONE;

    public static TransitionCornerDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionCornerDirection.class, name);
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    private TransitionCornerDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public static TransitionCornerDirection[] values() {
        return (TransitionCornerDirection[])spr_u203C_.clone();
    }

    static {
        LEFT_DOWN = new TransitionCornerDirection(sprmsf.spr_u2156__u201C_("\u0014&\u001e7\u0007'\u00174\u0016"), 0, sprplc.spr_u2156__u201C_("\u0001\u0003+\u0012\u0012\"\"\u0011#"), 0);
        LEFT_UP = new TransitionCornerDirection(sprmsf.spr_u2156__u201C_("\u0014&\u001e7\u00076\b"), 1, sprplc.spr_u2156__u201C_("\u0001\u0003+\u0012\u00123="), 1);
        RIGHT_DOWN = new TransitionCornerDirection(sprmsf.spr_u2156__u201C_("1\u0011$\u00107\u0007'\u00174\u0016"), 2, sprplc.spr_u2156__u201C_("4$\u0001%\u0012\u0012\"\"\u0011#"), 2);
        RIGHT_UP = new TransitionCornerDirection(sprmsf.spr_u2156__u201C_("1\u0011$\u00107\u00076\b"), 3, sprplc.spr_u2156__u201C_("4$\u0001%\u0012\u00123="), 3);
        NONE = new TransitionCornerDirection(sprmsf.spr_u2156__u201C_("-\u0017-\u001d"), 4, sprplc.spr_u2156__u201C_("(\"\b("), 4);
        TransitionCornerDirection[] transitionCornerDirectionArray = new TransitionCornerDirection[5];
        transitionCornerDirectionArray[0] = LEFT_DOWN;
        transitionCornerDirectionArray[1] = LEFT_UP;
        transitionCornerDirectionArray[2] = RIGHT_DOWN;
        transitionCornerDirectionArray[3] = RIGHT_UP;
        transitionCornerDirectionArray[4] = NONE;
        spr_u203C_ = transitionCornerDirectionArray;
    }
}

