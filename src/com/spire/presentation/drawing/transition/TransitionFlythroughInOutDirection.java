/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprald
 *  com.spire.presentation.packages.sprrqr
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprald;
import com.spire.presentation.packages.sprrqr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionFlythroughInOutDirection
extends recovery.build.EnumBase<TransitionFlythroughInOutDirection> {
    private static final /* synthetic */ TransitionFlythroughInOutDirection[] spr_u203C_;
    public static final /* enum */ TransitionFlythroughInOutDirection IN = new TransitionFlythroughInOutDirection(sprrqr.spr_u2156__u201C_("(u"), 0, sprald.spr_u2156__u201C_("f)"), 0);
    private int spr_u201D_;
    public static final /* enum */ TransitionFlythroughInOutDirection BOUNCE_IN;
    private String spr_u2031_;
    public static final /* enum */ TransitionFlythroughInOutDirection OUT;
    public static final /* enum */ TransitionFlythroughInOutDirection BOUNCE_OUT;

    public static TransitionFlythroughInOutDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionFlythroughInOutDirection.class, name);
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static TransitionFlythroughInOutDirection[] values() {
        return (TransitionFlythroughInOutDirection[])spr_u203C_.clone();
    }

    private TransitionFlythroughInOutDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        OUT = new TransitionFlythroughInOutDirection(sprrqr.spr_u2156__u201C_("t4o"), 1, sprald.spr_u2156__u201C_("\bZ3"), 1);
        BOUNCE_IN = new TransitionFlythroughInOutDirection(sprrqr.spr_u2156__u201C_("y.n/x$d(u"), 2, sprald.spr_u2156__u201C_("\u0005@2A$J\u0018f)"), 2);
        BOUNCE_OUT = new TransitionFlythroughInOutDirection(sprrqr.spr_u2156__u201C_("#t4u\"~>t4o"), 3, sprald.spr_u2156__u201C_("m(Z)L\"p\bZ3"), 3);
        TransitionFlythroughInOutDirection[] transitionFlythroughInOutDirectionArray = new TransitionFlythroughInOutDirection[4];
        transitionFlythroughInOutDirectionArray[0] = IN;
        transitionFlythroughInOutDirectionArray[1] = OUT;
        transitionFlythroughInOutDirectionArray[2] = BOUNCE_IN;
        transitionFlythroughInOutDirectionArray[3] = BOUNCE_OUT;
        spr_u203C_ = transitionFlythroughInOutDirectionArray;
    }

    public int getValue() {
        return this.spr_u201D_;
    }
}

