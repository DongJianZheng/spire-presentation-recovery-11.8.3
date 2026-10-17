/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbye
 *  com.spire.presentation.packages.sprkqo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbye;
import com.spire.presentation.packages.sprkqo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprotba
extends recovery.build.EnumBase<sprotba> {
    private static final /* synthetic */ sprotba[] spr_u2020_;
    public static final /* enum */ sprotba spr_u2026_ = new sprotba(sprkqo.spr_u2156__u201C_("\u0007X\u0003K"), 0, sprbye.spr_u2156__u201C_("I}mn"), 0);
    private int spr_u203C_;
    public static final /* enum */ sprotba spr_u201D_ = new sprotba(sprkqo.spr_u2156__u201C_("]\u000fN\u0012B"), 1, "Width", 1);
    private String spr_u2031_;

    private sprotba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static sprotba[] values() {
        return (sprotba[])spr_u2020_.clone();
    }

    public static sprotba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprotba.class, name);
    }

    static {
        sprotba[] sprotbaArray = new sprotba[2];
        sprotbaArray[0] = spr_u2026_;
        sprotbaArray[1] = spr_u201D_;
        spr_u2020_ = sprotbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }
}

