/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjoca
 *  com.spire.presentation.packages.sprvih
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprjoca;
import com.spire.presentation.packages.sprvih;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sproys
extends recovery.build.EnumBase<sproys> {
    private int spr_u2018_;
    public static final /* enum */ sproys spr_u2020_ = new sproys(sprjoca.spr_u2156__u201C_("=u!n\r^7|"), 0, sprvih.spr_u2156__u201C_("k\u0001w\u001a[*a\b"), 0);
    public static final /* enum */ sproys spr_u2026_;
    public static final /* enum */ sproys spr_u203C_;
    private String spr_u201D_;
    private static final /* synthetic */ sproys[] spr_u2031_;

    private sproys(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sproys valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sproys.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sproys[] values() {
        return (sproys[])spr_u2031_.clone();
    }

    static {
        spr_u203C_ = new sproys(sprjoca.spr_u2156__u201C_("=u!n\rU4|"), 1, sprvih.spr_u2156__u201C_("k\u0001w\u001a[!b\b"), 1);
        spr_u2026_ = new sproys(sprjoca.spr_u2156__u201C_("u=i&E\u001dt"), 2, sprvih.spr_u2156__u201C_("\u0001k\u001dp1K\u0000"), 2);
        sproys[] sproysArray = new sproys[3];
        sproysArray[0] = spr_u2020_;
        sproysArray[1] = spr_u203C_;
        sproysArray[2] = spr_u2026_;
        spr_u2031_ = sproysArray;
    }
}

