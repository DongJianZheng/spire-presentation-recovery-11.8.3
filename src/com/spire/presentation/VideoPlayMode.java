/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprmcp
 *  com.spire.presentation.packages.sprucq
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprmcp;
import com.spire.presentation.packages.sprucq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class VideoPlayMode
extends recovery.build.EnumBase<VideoPlayMode> {
    public static final /* enum */ VideoPlayMode AUTO;
    public static final /* enum */ VideoPlayMode PRESENTATION;
    private int spr_u203C_;
    private String spr_u201D_;
    private static final /* synthetic */ VideoPlayMode[] spr_u2031_;
    public static final /* enum */ VideoPlayMode ON_CLICK;
    public static final /* enum */ VideoPlayMode MIXED;

    private VideoPlayMode(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    public String getName() {
        return this.spr_u201D_;
    }

    static {
        MIXED = new VideoPlayMode(sprmcp.spr_u2156__u201C_("_YJUV"), 0, sprucq.spr_u2156__u201C_("t5A9]"), -1);
        AUTO = new VideoPlayMode(sprmcp.spr_u2156__u201C_("QGD]"), 1, sprucq.spr_u2156__u201C_("\u001dL(V"), 0);
        ON_CLICK = new VideoPlayMode(sprmcp.spr_u2156__u201C_("_\\OQ\\[SY"), 2, sprucq.spr_u2156__u201C_("\u0013W\u0003z0P?R"), 1);
        PRESENTATION = new VideoPlayMode(sprmcp.spr_u2156__u201C_("@@UAU\\DSD[_\\"), 3, sprucq.spr_u2156__u201C_("\fK9J9W(X(P3W"), 2);
        VideoPlayMode[] videoPlayModeArray = new VideoPlayMode[4];
        videoPlayModeArray[0] = MIXED;
        videoPlayModeArray[1] = AUTO;
        videoPlayModeArray[2] = ON_CLICK;
        videoPlayModeArray[3] = PRESENTATION;
        spr_u2031_ = videoPlayModeArray;
    }

    public static VideoPlayMode[] values() {
        return (VideoPlayMode[])spr_u2031_.clone();
    }

    public static VideoPlayMode valueOf(String name) {
        return recovery.build.EnumBase.valueOf(VideoPlayMode.class, name);
    }
}

