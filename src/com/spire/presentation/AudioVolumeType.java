/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spravy
 *  com.spire.presentation.packages.sprujaa
 */
package com.spire.presentation;

import com.spire.presentation.packages.spravy;
import com.spire.presentation.packages.sprujaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AudioVolumeType
extends recovery.build.EnumBase<AudioVolumeType> {
    public static final /* enum */ AudioVolumeType LOUD;
    public static final /* enum */ AudioVolumeType MEDIUM;
    public static final /* enum */ AudioVolumeType MUTE;
    private static final /* synthetic */ AudioVolumeType[] spr_u203C_;
    private String spr_u201D_;
    private int spr_u2031_;
    public static final /* enum */ AudioVolumeType MIXED;
    public static final /* enum */ AudioVolumeType LOW;

    public static AudioVolumeType[] values() {
        return (AudioVolumeType[])spr_u203C_.clone();
    }

    public String getName() {
        return this.spr_u201D_;
    }

    private AudioVolumeType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public static AudioVolumeType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AudioVolumeType.class, name);
    }

    static {
        MIXED = new AudioVolumeType(spravy.spr_u2156__u201C_("w!b-~"), 0, sprujaa.spr_u2156__u201C_("&#\u0013/\u000f"), -1);
        MUTE = new AudioVolumeType(spravy.spr_u2156__u201C_("%o<\u007f"), 1, sprujaa.spr_u2156__u201C_("\u0007\u001e>\u000e"), 0);
        LOW = new AudioVolumeType(spravy.spr_u2156__u201C_("v'm"), 2, sprujaa.spr_u2156__u201C_("'%\u001c"), 1);
        MEDIUM = new AudioVolumeType(spravy.spr_u2156__u201C_("%\u007f,s=w"), 3, sprujaa.spr_u2156__u201C_("\u0007\u000e.\u0002?\u0006"), 2);
        LOUD = new AudioVolumeType(spravy.spr_u2156__u201C_("$u=~"), 4, sprujaa.spr_u2156__u201C_("\u0006\u0004?\u000f"), 3);
        AudioVolumeType[] audioVolumeTypeArray = new AudioVolumeType[5];
        audioVolumeTypeArray[0] = MIXED;
        audioVolumeTypeArray[1] = MUTE;
        audioVolumeTypeArray[2] = LOW;
        audioVolumeTypeArray[3] = MEDIUM;
        audioVolumeTypeArray[4] = LOUD;
        spr_u203C_ = audioVolumeTypeArray;
    }
}

