/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spridr
 *  com.spire.presentation.packages.sprizda
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.spridr;
import com.spire.presentation.packages.sprizda;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionRevealLRDirection
extends recovery.build.EnumBase<TransitionRevealLRDirection> {
    public static final /* enum */ TransitionRevealLRDirection SMOOTHLY_FROM_RIGHT;
    private static final /* synthetic */ TransitionRevealLRDirection[] spr_u203C_;
    public static final /* enum */ TransitionRevealLRDirection TROUGH_BLACK_FROM_LEFT;
    private int spr_u201D_;
    public static final /* enum */ TransitionRevealLRDirection SMOOTHLY_FROM_LEFT;
    private String spr_u2031_;
    public static final /* enum */ TransitionRevealLRDirection TROUGH_BLACK_FROM_RIGHT;

    public static TransitionRevealLRDirection[] values() {
        return (TransitionRevealLRDirection[])spr_u203C_.clone();
    }

    private TransitionRevealLRDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static TransitionRevealLRDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionRevealLRDirection.class, name);
    }

    static {
        SMOOTHLY_FROM_LEFT = new TransitionRevealLRDirection(spridr.spr_u2156__u201C_("9\t%\u000b>\f&\u001d5\u00028\u000b'\u001b&\u0001,\u0010"), 0, sprizda.spr_u2156__u201C_("Q-m/v(n9]\u0006p/o\u001fN%d4"), 0);
        SMOOTHLY_FROM_RIGHT = new TransitionRevealLRDirection(spridr.spr_u2156__u201C_("\u0017'\u000b%\u0010\"\b3\u001b,\u0016%\t5\u0016#\u0003\"\u0010"), 1, sprizda.spr_u2156__u201C_("\u0013o/m4j,{\u001fD2m-]\u0012k'j4"), 1);
        TROUGH_BLACK_FROM_LEFT = new TransitionRevealLRDirection(spridr.spr_u2156__u201C_(">\u0016%\u0011-\f5\u0006&\u0005)\u000f5\u00028\u000b'\u001b&\u0001,\u0010"), 2, sprizda.spr_u2156__u201C_("V2m5e(]\u0002n!a+]\u0006p/o\u001fN%d4"), 2);
        TROUGH_BLACK_FROM_RIGHT = new TransitionRevealLRDirection(spridr.spr_u2156__u201C_("\u00108\u000b?\u0003\"\u001b(\b+\u0007!\u001b,\u0016%\t5\u0016#\u0003\"\u0010"), 3, sprizda.spr_u2156__u201C_("\u0014p/w'j\u001f@,c#i\u001fD2m-]\u0012k'j4"), 3);
        TransitionRevealLRDirection[] transitionRevealLRDirectionArray = new TransitionRevealLRDirection[4];
        transitionRevealLRDirectionArray[0] = SMOOTHLY_FROM_LEFT;
        transitionRevealLRDirectionArray[1] = SMOOTHLY_FROM_RIGHT;
        transitionRevealLRDirectionArray[2] = TROUGH_BLACK_FROM_LEFT;
        transitionRevealLRDirectionArray[3] = TROUGH_BLACK_FROM_RIGHT;
        spr_u203C_ = transitionRevealLRDirectionArray;
    }

    public int getValue() {
        return this.spr_u201D_;
    }
}

