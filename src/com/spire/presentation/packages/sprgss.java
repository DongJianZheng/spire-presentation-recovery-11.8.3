/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spralz
 *  com.spire.presentation.packages.sprrxj
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spralz;
import com.spire.presentation.packages.sprrxj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprgss
extends recovery.build.EnumBase<sprgss> {
    private String spr_u00B6_;
    public static final /* enum */ sprgss spr_u201C_;
    public static final /* enum */ sprgss spr_u2018_;
    private static final /* synthetic */ sprgss[] spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprgss spr_u203C_;
    public static final /* enum */ sprgss spr_u201D_;
    public static final /* enum */ sprgss spr_u2031_;

    static {
        spr_u2031_ = new sprgss(spralz.spr_u2156__u201C_("9g;c(n)"), 0, "Default", 0);
        spr_u201D_ = new sprgss(sprrxj.spr_u2156__u201C_("r@bA~X"), 1, spralz.spr_u2156__u201C_("a\bQ\tM\u0010"), 1);
        spr_u201C_ = new sprgss(sprrxj.spr_u2156__u201C_("WhJaPcVt[eTvP"), 2, spralz.spr_u2156__u201C_("?[\"r\u0018P\u001eG\u0013V\u001cE\u0018"), 2);
        spr_u2018_ = new sprgss(sprrxj.spr_u2156__u201C_("sLnE~F"), 3, spralz.spr_u2156__u201C_("`\u0004}-M\u000e"), 3);
        spr_u203C_ = new sprgss(sprrxj.spr_u2156__u201C_("sLnCpYdP"), 4, spralz.spr_u2156__u201C_("`\u0004}+C\u0011W\u0018"), 4);
        sprgss[] sprgssArray = new sprgss[5];
        sprgssArray[0] = spr_u2031_;
        sprgssArray[1] = spr_u201D_;
        sprgssArray[2] = spr_u201C_;
        sprgssArray[3] = spr_u2018_;
        sprgssArray[4] = spr_u203C_;
        spr_u2020_ = sprgssArray;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static sprgss valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprgss.class, name);
    }

    private sprgss(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u2026_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }

    public static sprgss[] values() {
        return (sprgss[])spr_u2020_.clone();
    }
}

