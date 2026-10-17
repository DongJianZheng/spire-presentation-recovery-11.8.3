/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprtkh
 *  com.spire.presentation.packages.sprzgp
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprtkh;
import com.spire.presentation.packages.sprzgp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionInOutDirection
extends recovery.build.EnumBase<TransitionInOutDirection> {
    private int spr_u203C_;
    private String spr_u201D_;
    private static final /* synthetic */ TransitionInOutDirection[] spr_u2031_;
    public static final /* enum */ TransitionInOutDirection IN = new TransitionInOutDirection(sprtkh.spr_u2156__u201C_("r'"), 0, sprzgp.spr_u2156__u201C_("bV"), 0);
    public static final /* enum */ TransitionInOutDirection OUT = new TransitionInOutDirection(sprtkh.spr_u2156__u201C_("&n="), 1, sprzgp.spr_u2156__u201C_("w^L"), 1);
    public static final /* enum */ TransitionInOutDirection NONE = new TransitionInOutDirection(sprtkh.spr_u2156__u201C_("u&u,"), 2, sprzgp.spr_u2156__u201C_("eWE]"), 2);

    private TransitionInOutDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public static TransitionInOutDirection[] values() {
        return (TransitionInOutDirection[])spr_u2031_.clone();
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public static TransitionInOutDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionInOutDirection.class, name);
    }

    static {
        TransitionInOutDirection[] transitionInOutDirectionArray = new TransitionInOutDirection[3];
        transitionInOutDirectionArray[0] = IN;
        transitionInOutDirectionArray[1] = OUT;
        transitionInOutDirectionArray[2] = NONE;
        spr_u2031_ = transitionInOutDirectionArray;
    }
}

