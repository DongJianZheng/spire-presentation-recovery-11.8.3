/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spraws
 *  com.spire.presentation.packages.spriai
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spraws;
import com.spire.presentation.packages.spriai;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprshba
extends recovery.build.EnumBase<sprshba> {
    private int spr_u2019_;
    public static final /* enum */ sprshba spr_u00B6_;
    public static final /* enum */ sprshba spr_u201C_;
    public static final /* enum */ sprshba spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprshba spr_u2026_;
    public static final /* enum */ sprshba spr_u203C_;
    private static final /* synthetic */ sprshba[] spr_u201D_;
    public static final /* enum */ sprshba spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    private sprshba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2019_ = value;
    }

    static {
        spr_u2031_ = new sprshba(spriai.spr_u2156__u201C_("2D#M5G0"), 0, spraws.spr_u2156__u201C_("o&~\u000fH%M"), 0);
        spr_u2018_ = new sprshba(spriai.spr_u2156__u201C_("9S(Y=T0B;C("), 1, spraws.spr_u2156__u201C_("d1U;@\u0016m F!U"), 1);
        spr_u203C_ = new sprshba(spriai.spr_u2156__u201C_("0B;C("), 2, spraws.spr_u2156__u201C_("m F!U"), 2);
        spr_u201C_ = new sprshba(spriai.spr_u2156__u201C_("E3Y1J0"), 3, "Normal", 3);
        spr_u00B6_ = new sprshba(spraws.spr_u2156__u201C_("\r`\u001bj"), 4, spriai.spr_u2156__u201C_("O\u001dy\u0017"), 4);
        spr_u2026_ = new sprshba(spraws.spr_u2156__u201C_("\fy\u001ds\b~\r`\u001bj"), 5, spriai.spr_u2156__u201C_("N\u0004\u007f\u000ej#O\u001dy\u0017"), 5);
        sprshba[] sprshbaArray = new sprshba[6];
        sprshbaArray[0] = spr_u2031_;
        sprshbaArray[1] = spr_u2018_;
        sprshbaArray[2] = spr_u203C_;
        sprshbaArray[3] = spr_u201C_;
        sprshbaArray[4] = spr_u00B6_;
        sprshbaArray[5] = spr_u2026_;
        spr_u201D_ = sprshbaArray;
    }

    public static sprshba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprshba.class, name);
    }

    public static sprshba[] values() {
        return (sprshba[])spr_u201D_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2019_;
    }
}
