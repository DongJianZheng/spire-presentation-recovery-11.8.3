/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhqba
 *  com.spire.presentation.packages.sprqum
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhqba;
import com.spire.presentation.packages.sprqum;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprgfca
extends recovery.build.EnumBase<sprgfca> {
    private int spr_u2018_;
    private static final /* synthetic */ sprgfca[] spr_u2020_;
    public static final /* enum */ sprgfca spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprgfca spr_u201D_;
    public static final /* enum */ sprgfca spr_u2031_;

    private sprgfca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2018_ = value;
    }

    static {
        spr_u201D_ = new sprgfca(sprhqba.spr_u2156__u201C_("xzuk~m"), 0, sprqum.spr_u2156__u201C_("~-S<X:"), 0);
        spr_u2026_ = new sprgfca(sprhqba.spr_u2156__u201C_("wz}k"), 1, "Left", 1);
        spr_u2031_ = new sprgfca(sprqum.spr_u2156__u201C_("\u001at\u000fu\u001c"), 2, "Right", 2);
        sprgfca[] sprgfcaArray = new sprgfca[3];
        sprgfcaArray[0] = spr_u201D_;
        sprgfcaArray[1] = spr_u2026_;
        sprgfcaArray[2] = spr_u2031_;
        spr_u2020_ = sprgfcaArray;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprgfca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprgfca.class, name);
    }

    public static sprgfca[] values() {
        return (sprgfca[])spr_u2020_.clone();
    }
}

