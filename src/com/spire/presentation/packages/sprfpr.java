/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprpug
 *  com.spire.presentation.packages.sprqad
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprpug;
import com.spire.presentation.packages.sprqad;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprfpr
extends recovery.build.EnumBase<sprfpr> {
    private int spr_u2020_;
    public static final /* enum */ sprfpr spr_u2026_ = new sprfpr(sprpug.spr_u2156__u201C_("]`Y{L"), 0, sprqad.spr_u2156__u201C_("\"\\\u0006G\u0013"), 0);
    private static final /* synthetic */ sprfpr[] spr_u203C_;
    public static final /* enum */ sprfpr spr_u201D_ = new sprfpr(sprpug.spr_u2156__u201C_("j]tYlQn]"), 1, sprqad.spr_u2156__u201C_("v\u0002H\u0006P\u000eR\u0002"), 1);
    private String spr_u2031_;

    public static sprfpr[] values() {
        return (sprfpr[])spr_u203C_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    static {
        sprfpr[] sprfprArray = new sprfpr[2];
        sprfprArray[0] = spr_u2026_;
        sprfprArray[1] = spr_u201D_;
        spr_u203C_ = sprfprArray;
    }

    public static sprfpr spr_uFE34__u253F_(long value) {
        int a;
        sprfpr[] a2 = sprfpr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprpug.spr_u2156__u201C_("vw\u0018pYn]8LpQk\u0018kAuZwTw_alaH}"));
    }

    public static sprfpr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprfpr.class, name);
    }

    private sprfpr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2020_ = value;
    }
}

