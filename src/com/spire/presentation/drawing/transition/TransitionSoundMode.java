/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprmzn
 *  com.spire.presentation.packages.sprufba
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprmzn;
import com.spire.presentation.packages.sprufba;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionSoundMode
extends recovery.build.EnumBase<TransitionSoundMode> {
    private String spr_u203C_;
    public static final /* enum */ TransitionSoundMode START_SOUND;
    public static final /* enum */ TransitionSoundMode STOP_PREVOIUS_SOUND;
    private int spr_u201D_;
    public static final /* enum */ TransitionSoundMode NONE;
    private static final /* synthetic */ TransitionSoundMode[] spr_u2031_;

    public static TransitionSoundMode[] values() {
        return (TransitionSoundMode[])spr_u2031_.clone();
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    private TransitionSoundMode(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        NONE = new TransitionSoundMode(sprufba.spr_u2156__u201C_("L\tL\u0003"), 0, sprmzn.spr_u2156__u201C_("#c\u0003i"), -1);
        START_SOUND = new TransitionSoundMode(sprufba.spr_u2156__u201C_("\u0015V\u0007P\u0012]\u0015M\u0013L\u0002"), 1, sprmzn.spr_u2156__u201C_("_\u0019m\u001fx2_\u0002y\u0003h"), 0);
        STOP_PREVOIUS_SOUND = new TransitionSoundMode(sprufba.spr_u2156__u201C_("\u0015V\tR\u0019R\u0014G\u0010M\u000fW\u0015]\u0015M\u0013L\u0002"), 2, sprmzn.spr_u2156__u201C_("_\u0019c\u001dS=~\bz\u0002e\u0018\u007f2_\u0002y\u0003h"), 1);
        TransitionSoundMode[] transitionSoundModeArray = new TransitionSoundMode[3];
        transitionSoundModeArray[0] = NONE;
        transitionSoundModeArray[1] = START_SOUND;
        transitionSoundModeArray[2] = STOP_PREVOIUS_SOUND;
        spr_u2031_ = transitionSoundModeArray;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public static TransitionSoundMode valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionSoundMode.class, name);
    }
}

