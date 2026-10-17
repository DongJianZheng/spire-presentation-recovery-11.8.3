/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprrol
 *  com.spire.presentation.packages.spruuy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprrol;
import com.spire.presentation.packages.spruuy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprlkba
extends recovery.build.EnumBase<sprlkba> {
    private String spr_u201C_;
    private static final /* synthetic */ sprlkba[] spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sprlkba spr_u2026_;
    public static final /* enum */ sprlkba spr_u203C_;
    public static final /* enum */ sprlkba spr_u201D_;
    public static final /* enum */ sprlkba spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public static sprlkba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprlkba.class, name);
    }

    static {
        spr_u2031_ = new sprlkba(sprrol.spr_u2156__u201C_("AFAL"), 0, spruuy.spr_u2156__u201C_("+\u001d\u000b\u0017"), 0);
        spr_u2026_ = new sprlkba(sprrol.spr_u2156__u201C_("A@[FS@GNE"), 1, spruuy.spr_u2156__u201C_(":\n\u0000\f\b\n\u001c\u0004\u001e"), 1);
        spr_u201D_ = new sprlkba(sprrol.spr_u2156__u201C_("YL]]FJNE"), 2, "Vertical", 2);
        spr_u203C_ = new sprlkba(spruuy.spr_u2156__u201C_("'=1:"), 3, sprrol.spr_u2156__u201C_("Mf{a"), 3);
        sprlkba[] sprlkbaArray = new sprlkba[4];
        sprlkbaArray[0] = spr_u2031_;
        sprlkbaArray[1] = spr_u2026_;
        sprlkbaArray[2] = spr_u201D_;
        sprlkbaArray[3] = spr_u203C_;
        spr_u2018_ = sprlkbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public static sprlkba[] values() {
        return (sprlkba[])spr_u2018_.clone();
    }

    private sprlkba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2020_ = value;
    }
}

