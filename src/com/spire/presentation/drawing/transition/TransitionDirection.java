/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprlfo
 *  com.spire.presentation.packages.sprlhs
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprlfo;
import com.spire.presentation.packages.sprlhs;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionDirection
extends recovery.build.EnumBase<TransitionDirection> {
    private String spr_u203C_;
    public static final /* enum */ TransitionDirection NONE;
    public static final /* enum */ TransitionDirection HORIZONTAL;
    private static final /* synthetic */ TransitionDirection[] spr_u201D_;
    private int spr_u2031_;
    public static final /* enum */ TransitionDirection VERTICAL;

    private TransitionDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public static TransitionDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionDirection.class, name);
    }

    static {
        HORIZONTAL = new TransitionDirection(sprlhs.spr_u2156__u201C_(" 6:026&-)5"), 0, "Horizontal", 0);
        VERTICAL = new TransitionDirection(sprlfo.spr_u2156__u201C_("D\u0010@\u0001[\u0016S\u0019"), 1, "Vertical", 1);
        NONE = new TransitionDirection(sprlhs.spr_u2156__u201C_("&6&<"), 2, sprlfo.spr_u2156__u201C_("\\:|0"), 2);
        TransitionDirection[] transitionDirectionArray = new TransitionDirection[3];
        transitionDirectionArray[0] = HORIZONTAL;
        transitionDirectionArray[1] = VERTICAL;
        transitionDirectionArray[2] = NONE;
        spr_u201D_ = transitionDirectionArray;
    }

    public static TransitionDirection[] values() {
        return (TransitionDirection[])spr_u201D_.clone();
    }
}

