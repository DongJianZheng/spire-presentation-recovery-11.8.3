/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhln
 *  com.spire.presentation.packages.spruvy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhln;
import com.spire.presentation.packages.spruvy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprugba
extends recovery.build.EnumBase<sprugba> {
    private String spr_u2020_;
    public static final /* enum */ sprugba spr_u2026_ = new sprugba(sprhln.spr_u2156__u201C_("ZNSBVNZXHULF"), 0, spruvy.spr_u2156__u201C_("tN]BxnTxfUBF"), 0);
    public static final /* enum */ sprugba spr_u203C_ = new sprugba(sprhln.spr_u2156__u201C_("T@]LX@TVP@C]O"), 1, spruvy.spr_u2156__u201C_("tN]BxnTxpNCSO"), 1);
    private int spr_u201D_;
    private static final /* synthetic */ sprugba[] spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    static {
        sprugba[] sprugbaArray = new sprugba[2];
        sprugbaArray[0] = spr_u2026_;
        sprugbaArray[1] = spr_u203C_;
        spr_u2031_ = sprugbaArray;
    }

    public static sprugba[] values() {
        return (sprugba[])spr_u2031_.clone();
    }

    private sprugba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201D_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprugba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprugba.class, name);
    }
}

