/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprgnz
 *  com.spire.presentation.packages.spruwl
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprgnz;
import com.spire.presentation.packages.spruwl;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprcgba
extends recovery.build.EnumBase<sprcgba> {
    public static final /* enum */ sprcgba spr_u2021_;
    public static final /* enum */ sprcgba spr_u2022_;
    private int spr_u00AE_;
    public static final /* enum */ sprcgba spr_u00A9_;
    public static final /* enum */ sprcgba spr_u2019_;
    private static final /* synthetic */ sprcgba[] spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprcgba spr_u2018_;
    public static final /* enum */ sprcgba spr_u2020_;
    public static final /* enum */ sprcgba spr_u2026_;
    public static final /* enum */ sprcgba spr_u203C_;
    public static final /* enum */ sprcgba spr_u201D_;
    public static final /* enum */ sprcgba spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public static sprcgba[] values() {
        return (sprcgba[])spr_u00B6_.clone();
    }

    static {
        spr_u2018_ = new sprcgba(sprgnz.spr_u2156__u201C_("25#?8=9"), 0, spruwl.spr_u2156__u201C_("ol~FEdD"), 0);
        spr_u00A9_ = new sprcgba(sprgnz.spr_u2156__u201C_(")%)(?1%?505."), 1, spruwl.spr_u2156__u201C_("PXpUfL\\blMlS"), 1);
        spr_u2022_ = new sprcgba(sprgnz.spr_u2156__u201C_("//.<=99%?505."), 2, spruwl.spr_u2156__u201C_("rvSe@`D\\blMlS"), 2);
        spr_u2019_ = new sprcgba(sprgnz.spr_u2156__u201C_("8;.19(#.4;2%//.<=99"), 3, spruwl.spr_u2156__u201C_("ebShDq~WIbO\\rvSe@`D"), 3);
        spr_u2026_ = new sprcgba(sprgnz.spr_u2156__u201C_(">=(7?.%8;.19(#.4;2%//.<=99"), 4, spruwl.spr_u2156__u201C_("G@qJfS\\ebShDq~WIbO\\rvSe@`D"), 4);
        spr_u201D_ = new sprcgba(sprgnz.spr_u2156__u201C_("65=4.9(#.4;2%//.<=99"), 5, spruwl.spr_u2156__u201C_("OHdIwDq~WIbO\\rvSe@`D"), 5);
        spr_u2031_ = new sprcgba(sprgnz.spr_u2156__u201C_("65=4.9(#65=4.9(#.4;2%//.<=99"), 6, spruwl.spr_u2156__u201C_("OHdIwDq~OHdIwDq~WIbO\\rvSe@`D"), 6);
        spr_u2021_ = new sprcgba(sprgnz.spr_u2156__u201C_("934((=)("), 7, "Contrast", 7);
        spr_u2020_ = new sprcgba(spruwl.spr_u2156__u201C_("dMiBo@dG~@nMuQ`Pu"), 8, sprgnz.spr_u2156__u201C_("9\u0014\u0014\u001b\u0012\u0019\u0019\u001e#9\u0013\u0014\b\b\u001d\t\b"), 8);
        spr_u203C_ = new sprcgba(spruwl.spr_u2156__u201C_("gVmO~@nMuQ`Pu"), 9, sprgnz.spr_u2156__u201C_(":\u000f\u0010\u0016#9\u0013\u0014\b\b\u001d\t\b"), 9);
        sprcgba[] sprcgbaArray = new sprcgba[10];
        sprcgbaArray[0] = spr_u2018_;
        sprcgbaArray[1] = spr_u00A9_;
        sprcgbaArray[2] = spr_u2022_;
        sprcgbaArray[3] = spr_u2019_;
        sprcgbaArray[4] = spr_u2026_;
        sprcgbaArray[5] = spr_u201D_;
        sprcgbaArray[6] = spr_u2031_;
        sprcgbaArray[7] = spr_u2021_;
        sprcgbaArray[8] = spr_u2020_;
        sprcgbaArray[9] = spr_u203C_;
        spr_u00B6_ = sprcgbaArray;
    }

    private sprcgba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u00AE_ = value;
    }

    public static sprcgba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprcgba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u00AE_;
    }
}

