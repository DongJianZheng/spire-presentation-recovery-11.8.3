/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprniaa
 *  com.spire.presentation.packages.sprzoaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprniaa;
import com.spire.presentation.packages.sprzoaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtpq
extends recovery.build.EnumBase<sprtpq> {
    private static final /* synthetic */ sprtpq[] spr_u2018_;
    public static final /* enum */ sprtpq spr_u2020_;
    public static final /* enum */ sprtpq spr_u2026_;
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprtpq spr_u2031_;

    static {
        spr_u2031_ = new sprtpq("Name", 0, "Name", 0);
        spr_u2026_ = new sprtpq(sprzoaa.spr_u2156__u201C_("Y1d"), 1, sprniaa.spr_u2156__u201C_("TEi"), 1);
        spr_u2020_ = new sprtpq(sprzoaa.spr_u2156__u201C_("\ru>|"), 2, sprniaa.spr_u2156__u201C_("yxJq"), 2);
        sprtpq[] sprtpqArray = new sprtpq[3];
        sprtpqArray[0] = spr_u2031_;
        sprtpqArray[1] = spr_u2026_;
        sprtpqArray[2] = spr_u2020_;
        spr_u2018_ = sprtpqArray;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static sprtpq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtpq.class, name);
    }

    private sprtpq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprtpq[] values() {
        return (sprtpq[])spr_u2018_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }
}

