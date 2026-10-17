/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjpl
 *  com.spire.presentation.packages.sprukq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprjpl;
import com.spire.presentation.packages.sprukq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprxkba
extends recovery.build.EnumBase<sprxkba> {
    private String spr_u2018_;
    public static final /* enum */ sprxkba spr_u2020_ = new sprxkba(sprukq.spr_u2156__u201C_("ujdvsd\u007fjl"), 0, sprjpl.spr_u2156__u201C_("\u001db\f^;l7b$"), 0);
    private static final /* synthetic */ sprxkba[] spr_u2026_;
    public static final /* enum */ sprxkba spr_u203C_ = new sprxkba(sprukq.spr_u2156__u201C_("pul}jihdvsd\u007fjl"), 1, sprjpl.spr_u2156__u201C_("X=d5b!`\f^;l7b$"), 1);
    public static final /* enum */ sprxkba spr_u201D_ = new sprxkba(sprukq.spr_u2156__u201C_("bid\u007fpzidvsd\u007fjl"), 2, sprjpl.spr_u2156__u201C_("J!l7x2a\f^;l7b$"), 2);
    private int spr_u2031_;

    static {
        sprxkba[] sprxkbaArray = new sprxkba[3];
        sprxkbaArray[0] = spr_u2020_;
        sprxkbaArray[1] = spr_u203C_;
        sprxkbaArray[2] = spr_u201D_;
        spr_u2026_ = sprxkbaArray;
    }

    private sprxkba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2031_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public static sprxkba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprxkba.class, name);
    }

    public static sprxkba[] values() {
        return (sprxkba[])spr_u2026_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }
}

