/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprasy
 *  com.spire.presentation.packages.sprosq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprasy;
import com.spire.presentation.packages.sprosq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprirr
extends recovery.build.EnumBase<sprirr> {
    public static final /* enum */ sprirr spr_u2020_ = new sprirr(sprosq.spr_u2156__u201C_("M3G\"F4O8L.K2L"), 0, sprasy.spr_u2156__u201C_("g;M\nl<E0F&A:F"), 0);
    public static final /* enum */ sprirr spr_u2026_ = new sprirr(sprosq.spr_u2156__u201C_("V*M\"F4O8L.K2L"), 1, sprasy.spr_u2156__u201C_("|\"G\nl<E0F&A:F"), 1);
    private int spr_u203C_;
    private static final /* synthetic */ sprirr[] spr_u201D_;
    private String spr_u2031_;

    public static sprirr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprirr.class, name);
    }

    private sprirr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprirr[] values() {
        return (sprirr[])spr_u201D_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    static {
        sprirr[] sprirrArray = new sprirr[2];
        sprirrArray[0] = spr_u2020_;
        sprirrArray[1] = spr_u2026_;
        spr_u201D_ = sprirrArray;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }
}

