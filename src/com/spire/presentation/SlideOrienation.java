/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.collections.CommentList
 *  com.spire.presentation.packages.sprqhca
 */
package com.spire.presentation;

import com.spire.presentation.collections.CommentList;
import com.spire.presentation.packages.sprqhca;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class SlideOrienation
extends recovery.build.EnumBase<SlideOrienation> {
    public static final /* enum */ SlideOrienation LANDSCAPE = new SlideOrienation(CommentList.spr_u2156__u201C_("\u0002#\u0000&\u001d!\u000f2\u000b"), 0, sprqhca.spr_u2156__u201C_("\te+`6g$t "), 0);
    public static final /* enum */ SlideOrienation PORTRAIT = new SlideOrienation(CommentList.spr_u2156__u201C_("2\u00010\u001a0\u000f+\u001a"), 1, sprqhca.spr_u2156__u201C_("T*v1v$m1"), 1);
    private int spr_u203C_;
    private String spr_u201D_;
    private static final /* synthetic */ SlideOrienation[] spr_u2031_;

    static {
        SlideOrienation[] slideOrienationArray = new SlideOrienation[2];
        slideOrienationArray[0] = LANDSCAPE;
        slideOrienationArray[1] = PORTRAIT;
        spr_u2031_ = slideOrienationArray;
    }

    private SlideOrienation(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    public static SlideOrienation[] values() {
        return (SlideOrienation[])spr_u2031_.clone();
    }

    public static SlideOrienation valueOf(String name) {
        return recovery.build.EnumBase.valueOf(SlideOrienation.class, name);
    }
}

