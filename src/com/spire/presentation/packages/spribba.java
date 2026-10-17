/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprlyja
 *  com.spire.presentation.packages.sprylaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprlyja;
import com.spire.presentation.packages.sprylaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spribba
extends recovery.build.EnumBase<spribba> {
    private String spr_u2018_;
    public static final /* enum */ spribba spr_u2020_;
    private static final /* synthetic */ spribba[] spr_u2026_;
    public static final /* enum */ spribba spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ spribba spr_u2031_;

    public static spribba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spribba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    private spribba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        spr_u2031_ = new spribba(sprylaa.spr_u2156__u201C_("vNtJgGf"), 0, "Default", 0);
        spr_u203C_ = new spribba(sprlyja.spr_u2156__u201C_("g\u0004`\f|\u0006q\u0001b\u0002`\b"), 1, sprylaa.spr_u2156__u201C_("BUe]yWTpgSeY"), 1);
        spr_u2020_ = new spribba(sprlyja.spr_u2156__u201C_("g\u0004`\f|\u0006q\u0010z\u001ab\u0006"), 2, sprylaa.spr_u2156__u201C_("BUe]yWTa\u007fKgW"), 2);
        spribba[] spribbaArray = new spribba[3];
        spribbaArray[0] = spr_u2031_;
        spribbaArray[1] = spr_u203C_;
        spribbaArray[2] = spr_u2020_;
        spr_u2026_ = spribbaArray;
    }

    public static spribba[] values() {
        return (spribba[])spr_u2026_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }
}

