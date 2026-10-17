/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfpf
 *  com.spire.presentation.packages.sprhcaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprfpf;
import com.spire.presentation.packages.sprhcaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprsdba
extends recovery.build.EnumBase<sprsdba> {
    public static final /* enum */ sprsdba spr_u201C_;
    private static final /* synthetic */ sprsdba[] spr_u2018_;
    public static final /* enum */ sprsdba spr_u2020_;
    private String spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprsdba spr_u201D_;
    public static final /* enum */ sprsdba spr_u2031_;

    static {
        spr_u2020_ = new sprsdba(sprhcaa.spr_u2156__u201C_("g\u0019q\u0002j\u001b"), 0, "Bottom", 0);
        spr_u201D_ = new sprsdba(sprfpf.spr_u2156__u201C_("O\u0007E\u0016"), 1, "Left", 1);
        spr_u201C_ = new sprsdba(sprhcaa.spr_u2156__u201C_("\u0004l\u0011m\u0002"), 2, "Right", 2);
        spr_u2031_ = new sprsdba(sprfpf.spr_u2156__u201C_("\u0016L\u0012"), 3, "Top", 3);
        sprsdba[] sprsdbaArray = new sprsdba[4];
        sprsdbaArray[0] = spr_u2020_;
        sprsdbaArray[1] = spr_u201D_;
        sprsdbaArray[2] = spr_u201C_;
        sprsdbaArray[3] = spr_u2031_;
        spr_u2018_ = sprsdbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    private sprsdba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprsdba[] values() {
        return (sprsdba[])spr_u2018_.clone();
    }

    public static sprsdba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprsdba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }
}

