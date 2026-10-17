/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprolha
 *  com.spire.presentation.packages.spryth
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprolha;
import com.spire.presentation.packages.spryth;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionShredInOutDirection
extends recovery.build.EnumBase<TransitionShredInOutDirection> {
    public static final /* enum */ TransitionShredInOutDirection STRIP_OUT;
    public static final /* enum */ TransitionShredInOutDirection STRIP_IN;
    private String spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ TransitionShredInOutDirection RECTANGLE_IN;
    private static final /* synthetic */ TransitionShredInOutDirection[] spr_u2031_;
    public static final /* enum */ TransitionShredInOutDirection RECTANGLE_OUT;

    static {
        STRIP_IN = new TransitionShredInOutDirection(sprolha.spr_u2156__u201C_("OWNJL\\UM"), 0, spryth.spr_u2156__u201C_("BhcuaCXr"), 0);
        STRIP_OUT = new TransitionShredInOutDirection(sprolha.spr_u2156__u201C_("PHQUSCLIW"), 1, spryth.spr_u2156__u201C_("OenxlNSdh"), 1);
        RECTANGLE_IN = new TransitionShredInOutDirection(sprolha.spr_u2156__u201C_("NF_W]M[OY\\UM"), 2, spryth.spr_u2156__u201C_("CyrhprvptCXr"), 2);
        RECTANGLE_OUT = new TransitionShredInOutDirection(sprolha.spr_u2156__u201C_("QY@HBRDPFCLIW"), 3, spryth.spr_u2156__u201C_("Nt\u007fe}\u007f{}yNSdh"), 3);
        TransitionShredInOutDirection[] transitionShredInOutDirectionArray = new TransitionShredInOutDirection[4];
        transitionShredInOutDirectionArray[0] = STRIP_IN;
        transitionShredInOutDirectionArray[1] = STRIP_OUT;
        transitionShredInOutDirectionArray[2] = RECTANGLE_IN;
        transitionShredInOutDirectionArray[3] = RECTANGLE_OUT;
        spr_u2031_ = transitionShredInOutDirectionArray;
    }

    public static TransitionShredInOutDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionShredInOutDirection.class, name);
    }

    public String getName() {
        return this.spr_u203C_;
    }

    private TransitionShredInOutDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static TransitionShredInOutDirection[] values() {
        return (TransitionShredInOutDirection[])spr_u2031_.clone();
    }
}

