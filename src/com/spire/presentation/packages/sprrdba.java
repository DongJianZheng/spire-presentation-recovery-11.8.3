/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprmpd
 *  com.spire.presentation.packages.sprzgg
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprmpd;
import com.spire.presentation.packages.sprzgg;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprrdba
extends recovery.build.EnumBase<sprrdba> {
    public static final /* enum */ sprrdba spr_u2019_;
    private static final /* synthetic */ sprrdba[] spr_u00B6_;
    private int spr_u201C_;
    public static final /* enum */ sprrdba spr_u2018_;
    public static final /* enum */ sprrdba spr_u2020_;
    public static final /* enum */ sprrdba spr_u2026_;
    public static final /* enum */ sprrdba spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprrdba spr_u2031_;

    public static sprrdba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprrdba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public static sprrdba[] values() {
        return (sprrdba[])spr_u00B6_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    private sprrdba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u201C_ = value;
    }

    static {
        spr_u2020_ = new sprrdba(sprzgg.spr_u2156__u201C_("v/`4{-"), 0, "Bottom", 0);
        spr_u2031_ = new sprrdba(sprmpd.spr_u2156__u201C_("g`vaa}"), 1, sprzgg.spr_u2156__u201C_("w\u000fF\u000eQ\u0012"), 1);
        spr_u2018_ = new sprrdba(sprmpd.spr_u2156__u201C_("hjb{"), 2, "Left", 2);
        spr_u2019_ = new sprrdba(sprzgg.spr_u2156__u201C_("z/`?p/w+q$"), 3, sprmpd.spr_u2156__u201C_("j@Pp`@GDAK"), 3);
        spr_u2026_ = new sprrdba(sprzgg.spr_u2156__u201C_("2}'|4"), 4, "Right", 4);
        spr_u203C_ = new sprrdba(sprmpd.spr_u2156__u201C_("{k\u007f"), 5, "Top", 5);
        sprrdba[] sprrdbaArray = new sprrdba[6];
        sprrdbaArray[0] = spr_u2020_;
        sprrdbaArray[1] = spr_u2031_;
        sprrdbaArray[2] = spr_u2018_;
        sprrdbaArray[3] = spr_u2019_;
        sprrdbaArray[4] = spr_u2026_;
        sprrdbaArray[5] = spr_u203C_;
        spr_u00B6_ = sprrdbaArray;
    }
}

