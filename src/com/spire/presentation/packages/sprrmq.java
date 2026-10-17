/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprtkm
 *  com.spire.presentation.packages.spryoy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprtkm;
import com.spire.presentation.packages.spryoy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprrmq
extends recovery.build.EnumBase<sprrmq> {
    private int spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprrmq spr_u203C_;
    private static final /* synthetic */ sprrmq[] spr_u201D_;
    public static final /* enum */ sprrmq spr_u2031_;

    public static sprrmq[] values() {
        return (sprrmq[])spr_u201D_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public static sprrmq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprrmq.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    private sprrmq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2020_ = value;
    }

    static {
        spr_u2031_ = new sprrmq(spryoy.spr_u2156__u201C_("F/}6`4l\u0005[?g>l(l("), 0, sprtkm.spr_u2156__u201C_("l*W3J1F\u0000q:M;F-F-"), 0);
        spr_u203C_ = new sprrmq(spryoy.spr_u2156__u201C_("[?z.l(` l(V\fVk"), 1, sprtkm.spr_u2156__u201C_("q:P+F-J%F-|\t|n"), 1);
        sprrmq[] sprrmqArray = new sprrmq[2];
        sprrmqArray[0] = spr_u2031_;
        sprrmqArray[1] = spr_u203C_;
        spr_u201D_ = sprrmqArray;
    }
}

