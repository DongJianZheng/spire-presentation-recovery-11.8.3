/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnuba
 *  com.spire.presentation.packages.spronq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprnuba;
import com.spire.presentation.packages.spronq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhhba
extends recovery.build.EnumBase<sprhhba> {
    private String spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprhhba spr_u2020_;
    public static final /* enum */ sprhhba spr_u2026_;
    private static final /* synthetic */ sprhhba[] spr_u203C_;
    public static final /* enum */ sprhhba spr_u201D_;
    public static final /* enum */ sprhhba spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public static sprhhba[] values() {
        return (sprhhba[])spr_u203C_.clone();
    }

    static {
        spr_u2031_ = new sprhhba(sprnuba.spr_u2156__u201C_("\b1\u00070"), 0, spronq.spr_u2156__u201C_("S\\|]"), 0);
        spr_u201D_ = new sprhhba(sprnuba.spr_u2156__u201C_("4\u000f/"), 1, spronq.spr_u2156__u201C_("ytB"), 1);
        spr_u2026_ = new sprhhba(sprnuba.spr_u2156__u201C_("\u000e=\u0018,\u001f,\u000f'\u0001 \t+"), 2, spronq.spr_u2156__u201C_("UPcADatjZMrF"), 2);
        spr_u2020_ = new sprhhba(sprnuba.spr_u2156__u201C_("\u000e7\u000e="), 3, spronq.spr_u2156__u201C_("UZuP"), 3);
        sprhhba[] sprhhbaArray = new sprhhba[4];
        sprhhbaArray[0] = spr_u2031_;
        sprhhbaArray[1] = spr_u201D_;
        sprhhbaArray[2] = spr_u2026_;
        sprhhbaArray[3] = spr_u2020_;
        spr_u203C_ = sprhhbaArray;
    }

    private sprhhba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2018_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprhhba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhhba.class, name);
    }
}

