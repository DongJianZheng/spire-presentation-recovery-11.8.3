/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.VideoData
 *  com.spire.presentation.packages.spraqe
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.VideoData;
import com.spire.presentation.packages.spraqe;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class GlitterTransitionDirection
extends recovery.build.EnumBase<GlitterTransitionDirection> {
    private static final /* synthetic */ GlitterTransitionDirection[] spr_u203C_;
    private String spr_u201D_;
    private int spr_u2031_;
    public static final /* enum */ GlitterTransitionDirection HEXAGON_FROM_DOWN;
    public static final /* enum */ GlitterTransitionDirection HEXAGON_FROM_UP;
    public static final /* enum */ GlitterTransitionDirection HEXAGON_FROM_LEFT;
    public static final /* enum */ GlitterTransitionDirection HEXAGON_FROM_RIGHT;
    public static final /* enum */ GlitterTransitionDirection DIAMOND_FROM_LEFT;
    public static final /* enum */ GlitterTransitionDirection DIAMOND_FROM_RIGHT;
    public static final /* enum */ GlitterTransitionDirection DIAMOND_FROM_UP;
    public static final /* enum */ GlitterTransitionDirection DIAMOND_FROM_DOWN;

    static {
        HEXAGON_FROM_LEFT = new GlitterTransitionDirection(spraqe.spr_u2156__u201C_("`LpHoFfVn[gDwEmO|"), 0, VideoData.spr_u2156__u201C_("\u000fO?K E)u\u0001X(G\u0018f\"L3"), 0);
        HEXAGON_FROM_UP = new GlitterTransitionDirection(spraqe.spr_u2156__u201C_("`LpHoFfVn[gDw\\x"), 1, VideoData.spr_u2156__u201C_("\u000fO?K E)u\u0001X(G\u0018\u007f7"), 1);
        HEXAGON_FROM_DOWN = new GlitterTransitionDirection(spraqe.spr_u2156__u201C_("`LpHoFfVn[gDwMg^f"), 2, VideoData.spr_u2156__u201C_("\u000fO?K E)u\u0001X(G\u0018n(])"), 2);
        HEXAGON_FROM_RIGHT = new GlitterTransitionDirection(spraqe.spr_u2156__u201C_("AmQiNgGwOzFeVz@oA|"), 3, VideoData.spr_u2156__u201C_("b\"R&M(D\u0018l5E*u\u0015C B3"), 3);
        DIAMOND_FROM_LEFT = new GlitterTransitionDirection(spraqe.spr_u2156__u201C_("l@iDgGlVn[gDwEmO|"), 4, VideoData.spr_u2156__u201C_("\u0003C&G(D#u\u0001X(G\u0018f\"L3"), 4);
        DIAMOND_FROM_UP = new GlitterTransitionDirection(spraqe.spr_u2156__u201C_("l@iDgGlVn[gDw\\x"), 5, VideoData.spr_u2156__u201C_("\u0003C&G(D#u\u0001X(G\u0018\u007f7"), 5);
        DIAMOND_FROM_DOWN = new GlitterTransitionDirection(spraqe.spr_u2156__u201C_("l@iDgGlVn[gDwMg^f"), 6, VideoData.spr_u2156__u201C_("\u0003C&G(D#u\u0001X(G\u0018n(])"), 6);
        DIAMOND_FROM_RIGHT = new GlitterTransitionDirection(spraqe.spr_u2156__u201C_("MaHeFfMwOzFeVz@oA|"), 7, VideoData.spr_u2156__u201C_("n.K*E)N\u0018l5E*u\u0015C B3"), 7);
        GlitterTransitionDirection[] glitterTransitionDirectionArray = new GlitterTransitionDirection[8];
        glitterTransitionDirectionArray[0] = HEXAGON_FROM_LEFT;
        glitterTransitionDirectionArray[1] = HEXAGON_FROM_UP;
        glitterTransitionDirectionArray[2] = HEXAGON_FROM_DOWN;
        glitterTransitionDirectionArray[3] = HEXAGON_FROM_RIGHT;
        glitterTransitionDirectionArray[4] = DIAMOND_FROM_LEFT;
        glitterTransitionDirectionArray[5] = DIAMOND_FROM_UP;
        glitterTransitionDirectionArray[6] = DIAMOND_FROM_DOWN;
        glitterTransitionDirectionArray[7] = DIAMOND_FROM_RIGHT;
        spr_u203C_ = glitterTransitionDirectionArray;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    private GlitterTransitionDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public static GlitterTransitionDirection[] values() {
        return (GlitterTransitionDirection[])spr_u203C_.clone();
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public static GlitterTransitionDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(GlitterTransitionDirection.class, name);
    }
}

