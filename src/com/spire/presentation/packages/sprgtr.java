/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprryr
 *  com.spire.presentation.packages.sprzro
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprryr;
import com.spire.presentation.packages.sprzro;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprgtr
extends recovery.build.EnumBase<sprgtr> {
    public static final /* enum */ sprgtr spr_u00B6_ = new sprgtr(sprryr.spr_u2156__u201C_("IAM"), 0, "Top", 0);
    public static final /* enum */ sprgtr spr_u201C_;
    private int spr_u2018_;
    private String spr_u2020_;
    private static final /* synthetic */ sprgtr[] spr_u2026_;
    public static final /* enum */ sprgtr spr_u203C_;
    public static final /* enum */ sprgtr spr_u201D_;
    public static final /* enum */ sprgtr spr_u2031_;

    private sprgtr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2018_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    static {
        spr_u201D_ = new sprgtr(sprzro.spr_u2156__u201C_("*F<]'D"), 1, "Bottom", 1);
        spr_u203C_ = new sprgtr(sprryr.spr_u2156__u201C_("MX@IKO"), 2, sprzro.spr_u2156__u201C_("+l\u0006}\r{"), 2);
        spr_u2031_ = new sprgtr(sprryr.spr_u2156__u201C_("YGNZOG_[IKY"), 3, sprzro.spr_u2156__u201C_("M\u0001z\u001c{\u0001k\u001d}\rm"), 3);
        spr_u201C_ = new sprgtr(sprryr.spr_u2156__u201C_("W[NZTHTKY"), 4, sprzro.spr_u2156__u201C_("C\u001dz\u001c`\u000e`\rm"), 4);
        sprgtr[] sprgtrArray = new sprgtr[5];
        sprgtrArray[0] = spr_u00B6_;
        sprgtrArray[1] = spr_u201D_;
        sprgtrArray[2] = spr_u203C_;
        sprgtrArray[3] = spr_u2031_;
        sprgtrArray[4] = spr_u201C_;
        spr_u2026_ = sprgtrArray;
    }

    public static sprgtr[] values() {
        return (sprgtr[])spr_u2026_.clone();
    }

    public static sprgtr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprgtr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }
}

