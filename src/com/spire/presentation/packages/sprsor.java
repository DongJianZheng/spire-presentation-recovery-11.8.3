/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprlik
 *  com.spire.presentation.packages.sprpfm
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprlik;
import com.spire.presentation.packages.sprpfm;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprsor
extends recovery.build.EnumBase<sprsor> {
    private int spr_u00B6_;
    public static final /* enum */ sprsor spr_u201C_;
    public static final /* enum */ sprsor spr_u2018_;
    public static final /* enum */ sprsor spr_u2020_;
    public static final /* enum */ sprsor spr_u2026_;
    private String spr_u203C_;
    private static final /* synthetic */ sprsor[] spr_u201D_;
    public static final /* enum */ sprsor spr_u2031_;

    static {
        spr_u2018_ = new sprsor(sprlik.spr_u2156__u201C_("\u00155\u0015?"), 0, sprpfm.spr_u2156__u201C_("U3u9"), 0);
        spr_u201C_ = new sprsor(sprlik.spr_u2156__u201C_("\u00195\u000f.\u00147"), 1, "Bottom", 1);
        spr_u2031_ = new sprsor(sprpfm.spr_u2156__u201C_("W\u0019]\b"), 2, "Left", 2);
        spr_u2026_ = new sprsor(sprlik.spr_u2156__u201C_("(\u0012=\u0013."), 3, "Right", 3);
        spr_u2020_ = new sprsor(sprpfm.spr_u2156__u201C_("\bT\f"), 4, "Top", 4);
        sprsor[] sprsorArray = new sprsor[5];
        sprsorArray[0] = spr_u2018_;
        sprsorArray[1] = spr_u201C_;
        sprsorArray[2] = spr_u2031_;
        sprsorArray[3] = spr_u2026_;
        sprsorArray[4] = spr_u2020_;
        spr_u201D_ = sprsorArray;
    }

    private sprsor(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u00B6_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u00B6_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprsor[] values() {
        return (sprsor[])spr_u201D_.clone();
    }

    public static sprsor valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprsor.class, name);
    }
}

