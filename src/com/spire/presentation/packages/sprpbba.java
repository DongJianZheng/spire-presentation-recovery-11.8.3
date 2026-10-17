/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfzk
 *  com.spire.presentation.packages.sprokk
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprfzk;
import com.spire.presentation.packages.sprokk;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprpbba
extends recovery.build.EnumBase<sprpbba> {
    public static final /* enum */ sprpbba spr_u2019_;
    public static final /* enum */ sprpbba spr_u00B6_;
    private int spr_u201C_;
    private String spr_u2018_;
    private static final /* synthetic */ sprpbba[] spr_u2020_;
    public static final /* enum */ sprpbba spr_u2026_;
    public static final /* enum */ sprpbba spr_u203C_;
    public static final /* enum */ sprpbba spr_u201D_;
    public static final /* enum */ sprpbba spr_u2031_;

    static {
        spr_u00B6_ = new sprpbba(sprfzk.spr_u2156__u201C_("\u0007*\u0007 "), 0, sprokk.spr_u2156__u201C_("I\u0005i\u000f"), 0);
        spr_u2031_ = new sprpbba(sprfzk.spr_u2156__u201C_("$\u001c1\u0006(\b1\u0000&"), 1, sprokk.spr_u2156__u201C_("+r\u001eh\u0007f\u001en\t"), 1);
        spr_u2026_ = new sprpbba(sprfzk.spr_u2156__u201C_("6\u0006)\u0000!"), 2, sprokk.spr_u2156__u201C_("9h\u0006n\u000e"), 2);
        spr_u201D_ = new sprpbba(sprfzk.spr_u2156__u201C_("\u000e7\b!\u0000 \u00071"), 3, sprokk.spr_u2156__u201C_("@\u0018f\u000en\u000fi\u001e"), 3);
        spr_u2019_ = new sprpbba(sprfzk.spr_u2156__u201C_("\u0019,\n1\u001c7\f:\u00067\u00161\f=\u001d0\u001b "), 4, sprokk.spr_u2156__u201C_("W\u0003d\u001er\u0018b5H\u0018X>b\u0012s\u001fu\u000f"), 4);
        spr_u203C_ = new sprpbba(sprfzk.spr_u2156__u201C_("5\b1\u001d \u001b+"), 5, sprokk.spr_u2156__u201C_(":f\u001es\u000fu\u0004"), 5);
        sprpbba[] sprpbbaArray = new sprpbba[6];
        sprpbbaArray[0] = spr_u00B6_;
        sprpbbaArray[1] = spr_u2031_;
        sprpbbaArray[2] = spr_u2026_;
        sprpbbaArray[3] = spr_u201D_;
        sprpbbaArray[4] = spr_u2019_;
        sprpbbaArray[5] = spr_u203C_;
        spr_u2020_ = sprpbbaArray;
    }

    private sprpbba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201C_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public static sprpbba[] values() {
        return (sprpbba[])spr_u2020_.clone();
    }

    public static sprpbba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprpbba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }
}

