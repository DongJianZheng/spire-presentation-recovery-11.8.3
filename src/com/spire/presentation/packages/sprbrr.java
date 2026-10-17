/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprqkh
 *  com.spire.presentation.packages.sprvmz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprqkh;
import com.spire.presentation.packages.sprvmz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprbrr
extends recovery.build.EnumBase<sprbrr> {
    private static final /* synthetic */ sprbrr[] spr_u2018_;
    public static final /* enum */ sprbrr spr_u2020_ = new sprbrr(sprqkh.spr_u2156__u201C_("KbY|"), 0, sprvmz.spr_u2156__u201C_("O!}?"), 0);
    public static final /* enum */ sprbrr spr_u2026_;
    public static final /* enum */ sprbrr spr_u203C_;
    private String spr_u201D_;
    private int spr_u2031_;

    static {
        spr_u203C_ = new sprbrr(sprqkh.spr_u2156__u201C_("qAqTw"), 1, sprvmz.spr_u2156__u201C_("\u0012e2p4"), 1);
        spr_u2026_ = new sprbrr(sprqkh.spr_u2156__u201C_("JwHwYf"), 2, sprvmz.spr_u2156__u201C_("N4l4}%"), 2);
        sprbrr[] sprbrrArray = new sprbrr[3];
        sprbrrArray[0] = spr_u2020_;
        sprbrrArray[1] = spr_u203C_;
        sprbrrArray[2] = spr_u2026_;
        spr_u2018_ = sprbrrArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprbrr[] values() {
        return (sprbrr[])spr_u2018_.clone();
    }

    private sprbrr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprbrr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprbrr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }
}

