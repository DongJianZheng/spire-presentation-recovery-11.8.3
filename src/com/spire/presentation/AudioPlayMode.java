/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprqxe
 *  com.spire.presentation.packages.sprvoo
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprqxe;
import com.spire.presentation.packages.sprvoo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AudioPlayMode
extends recovery.build.EnumBase<AudioPlayMode> {
    public static final /* enum */ AudioPlayMode MIXED = new AudioPlayMode(sprqxe.spr_u2156__u201C_("&\u00063\n/"), 0, sprvoo.spr_u2156__u201C_("\u0017>\"2>"), -1);
    public static final /* enum */ AudioPlayMode ON_CLICK;
    private int spr_u203C_;
    private static final /* synthetic */ AudioPlayMode[] spr_u201D_;
    public static final /* enum */ AudioPlayMode PRESENTATION;
    private String spr_u2031_;
    public static final /* enum */ AudioPlayMode AUTO;

    private AudioPlayMode(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        AUTO = new AudioPlayMode(sprqxe.spr_u2156__u201C_("\u000e>\u001b$"), 1, sprvoo.spr_u2156__u201C_("\u0016/#5"), 0);
        ON_CLICK = new AudioPlayMode(sprqxe.spr_u2156__u201C_("\u0000%\u0010(\u0003\"\f "), 2, sprvoo.spr_u2156__u201C_("\u00184\b\u0019;341"), 1);
        PRESENTATION = new AudioPlayMode(sprqxe.spr_u2156__u201C_("\u001f9\n8\n%\u001b*\u001b\"\u0000%"), 3, sprvoo.spr_u2156__u201C_("\u0007(2)24#;#384"), 2);
        AudioPlayMode[] audioPlayModeArray = new AudioPlayMode[4];
        audioPlayModeArray[0] = MIXED;
        audioPlayModeArray[1] = AUTO;
        audioPlayModeArray[2] = ON_CLICK;
        audioPlayModeArray[3] = PRESENTATION;
        spr_u201D_ = audioPlayModeArray;
    }

    public static AudioPlayMode[] values() {
        return (AudioPlayMode[])spr_u201D_.clone();
    }

    public static AudioPlayMode valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AudioPlayMode.class, name);
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public int getValue() {
        return this.spr_u203C_;
    }
}

