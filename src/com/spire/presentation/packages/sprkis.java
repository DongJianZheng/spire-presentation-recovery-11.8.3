/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spratc
 *  com.spire.presentation.packages.sprkza
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spratc;
import com.spire.presentation.packages.sprkza;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprkis
extends recovery.build.EnumBase<sprkis> {
    private static final /* synthetic */ sprkis[] spr_u2020_;
    public static final /* enum */ sprkis spr_u2026_ = new sprkis(sprkza.spr_u2156__u201C_("\t1\u000b=\u0004*"), 0, spratc.spr_u2156__u201C_("-5\u000f9\u0000."), 0);
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprkis spr_u2031_ = new sprkis(sprkza.spr_u2156__u201C_("\u00159\u00110"), 1, spratc.spr_u2156__u201C_("1=\u00154"), 1);

    public static sprkis valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprkis.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    static {
        sprkis[] sprkisArray = new sprkis[2];
        sprkisArray[0] = spr_u2026_;
        sprkisArray[1] = spr_u2031_;
        spr_u2020_ = sprkisArray;
    }

    public static sprkis[] values() {
        return (sprkis[])spr_u2020_.clone();
    }

    private sprkis(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }
}

