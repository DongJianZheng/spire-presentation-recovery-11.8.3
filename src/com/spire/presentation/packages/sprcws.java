/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcvo
 *  com.spire.presentation.packages.sprmqr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcvo;
import com.spire.presentation.packages.sprmqr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprcws
extends recovery.build.EnumBase<sprcws> {
    public static final /* enum */ sprcws spr_u2020_ = new sprcws(sprcvo.spr_u2156__u201C_("pcTp"), 0, sprmqr.spr_u2156__u201C_("\u0007M#^"), 0);
    private static final /* synthetic */ sprcws[] spr_u2026_;
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprcws spr_u2031_ = new sprcws("Width", 1, "Width", 1);

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static sprcws[] values() {
        return (sprcws[])spr_u2026_.clone();
    }

    public static sprcws valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprcws.class, name);
    }

    static {
        sprcws[] sprcwsArray = new sprcws[2];
        sprcwsArray[0] = spr_u2020_;
        sprcwsArray[1] = spr_u2031_;
        spr_u2026_ = sprcwsArray;
    }

    private sprcws(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }
}

