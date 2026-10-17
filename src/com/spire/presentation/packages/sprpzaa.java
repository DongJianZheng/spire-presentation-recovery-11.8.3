/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfwe
 *  com.spire.presentation.packages.sprpnia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprfwe;
import com.spire.presentation.packages.sprpnia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprpzaa
extends recovery.build.EnumBase<sprpzaa> {
    private static final /* synthetic */ sprpzaa[] spr_u00A9_;
    public static final /* enum */ sprpzaa spr_u2019_;
    public static final /* enum */ sprpzaa spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprpzaa spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sprpzaa spr_u2026_;
    public static final /* enum */ sprpzaa spr_u203C_;
    public static final /* enum */ sprpzaa spr_u201D_;
    public static final /* enum */ sprpzaa spr_u2031_;

    public static sprpzaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprpzaa.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    static {
        spr_u2018_ = new sprpzaa(sprfwe.spr_u2156__u201C_("eAeK"), 0, sprpnia.spr_u2156__u201C_("\u0007e'o"), 0);
        spr_u201D_ = new sprpzaa(sprfwe.spr_u2156__u201C_("F~@o\\n@o]"), 1, sprpnia.spr_u2156__u201C_("B<d-x,d-y"), -2);
        spr_u00B6_ = new sprpzaa(sprfwe.spr_u2156__u201C_("ZcA~]j@o]"), 2, sprpnia.spr_u2156__u201C_("^!e<y(d-y"), -3);
        spr_u203C_ = new sprpzaa(sprfwe.spr_u2156__u201C_("fGgBbAe]"), 3, sprpnia.spr_u2156__u201C_("\u0004c%f e'y"), -6);
        spr_u2019_ = new sprpzaa(sprfwe.spr_u2156__u201C_("iGgBbAe]"), 4, sprpnia.spr_u2156__u201C_("\u000bc%f e'y"), -9);
        spr_u2031_ = new sprpzaa(sprfwe.spr_u2156__u201C_("ZyGgBbAe]"), 5, sprpnia.spr_u2156__u201C_("^;c%f e'y"), -12);
        spr_u2026_ = new sprpzaa(sprfwe.spr_u2156__u201C_("{KyMn@\u007fOlK"), 6, sprpnia.spr_u2156__u201C_("\u0019o;i,d=k.o"), 0);
        sprpzaa[] sprpzaaArray = new sprpzaa[7];
        sprpzaaArray[0] = spr_u2018_;
        sprpzaaArray[1] = spr_u201D_;
        sprpzaaArray[2] = spr_u00B6_;
        sprpzaaArray[3] = spr_u203C_;
        sprpzaaArray[4] = spr_u2019_;
        sprpzaaArray[5] = spr_u2031_;
        sprpzaaArray[6] = spr_u2026_;
        spr_u00A9_ = sprpzaaArray;
    }

    private sprpzaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2020_ = value;
    }

    public static sprpzaa[] values() {
        return (sprpzaa[])spr_u00A9_.clone();
    }
}

