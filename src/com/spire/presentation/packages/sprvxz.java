/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprmwy
 *  com.spire.presentation.packages.sprtiz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprmwy;
import com.spire.presentation.packages.sprtiz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprvxz
extends recovery.build.EnumBase<sprvxz> {
    public static final /* enum */ sprvxz spr_u2018_;
    public static final /* enum */ sprvxz spr_u2020_;
    private static final /* synthetic */ sprvxz[] spr_u2026_;
    private String spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprvxz spr_u2031_;

    static {
        spr_u2031_ = new sprvxz(sprtiz.spr_u2156__u201C_("6?;"), 0, sprmwy.spr_u2156__u201C_("f\u000bK"), 0);
        spr_u2020_ = new sprvxz(sprtiz.spr_u2156__u201C_("'2+#,5</"), 1, sprmwy.spr_u2156__u201C_("3B\u001fS8e\b_"), 1);
        spr_u2018_ = new sprvxz(sprtiz.spr_u2156__u201C_("#6!64%2';(<9?."), 2, sprmwy.spr_u2156__u201C_("7F\u0015F\u0000U\u0006W\u000fx(I\u000b^"), 2);
        sprvxz[] sprvxzArray = new sprvxz[3];
        sprvxzArray[0] = spr_u2031_;
        sprvxzArray[1] = spr_u2020_;
        sprvxzArray[2] = spr_u2018_;
        spr_u2026_ = sprvxzArray;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprvxz[] values() {
        return (sprvxz[])spr_u2026_.clone();
    }

    public static sprvxz valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprvxz.class, name);
    }

    private sprvxz(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }
}

