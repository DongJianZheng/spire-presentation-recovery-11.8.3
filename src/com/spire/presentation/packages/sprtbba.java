/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprmro
 *  com.spire.presentation.packages.sprvih
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprmro;
import com.spire.presentation.packages.sprvih;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtbba
extends recovery.build.EnumBase<sprtbba> {
    public static final /* enum */ sprtbba spr_u00B6_;
    private int spr_u201C_;
    public static final /* enum */ sprtbba spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprtbba spr_u2026_;
    public static final /* enum */ sprtbba spr_u203C_;
    private static final /* synthetic */ sprtbba[] spr_u201D_;
    public static final /* enum */ sprtbba spr_u2031_;

    private sprtbba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201C_ = value;
    }

    public static sprtbba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtbba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    static {
        spr_u203C_ = new sprtbba(sprmro.spr_u2156__u201C_("8q:u)x("), 0, "Default", 0);
        spr_u00B6_ = new sprtbba(sprvih.spr_u2156__u201C_("A/W:"), 1, sprmro.spr_u2156__u201C_("q\u001dG\b"), 1);
        spr_u2026_ = new sprtbba(sprvih.spr_u2156__u201C_(" K<P&"), 2, sprmro.spr_u2156__u201C_("2[\u000e@\u0014"), 2);
        spr_u2031_ = new sprtbba(sprvih.spr_u2156__u201C_("S+W:"), 3, sprmro.spr_u2156__u201C_("c\u0019G\b"), 3);
        spr_u2018_ = new sprtbba(sprvih.spr_u2156__u201C_("=K;P&"), 4, sprmro.spr_u2156__u201C_("/[\t@\u0014"), 4);
        sprtbba[] sprtbbaArray = new sprtbba[5];
        sprtbbaArray[0] = spr_u203C_;
        sprtbbaArray[1] = spr_u00B6_;
        sprtbbaArray[2] = spr_u2026_;
        sprtbbaArray[3] = spr_u2031_;
        sprtbbaArray[4] = spr_u2018_;
        spr_u201D_ = sprtbbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprtbba[] values() {
        return (sprtbba[])spr_u201D_.clone();
    }
}

