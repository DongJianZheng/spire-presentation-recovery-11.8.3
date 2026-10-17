/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcul
 *  com.spire.presentation.packages.sprihp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcul;
import com.spire.presentation.packages.sprihp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprwkba
extends recovery.build.EnumBase<sprwkba> {
    public static final /* enum */ sprwkba spr_u2019_;
    public static final /* enum */ sprwkba spr_u00B6_;
    private int spr_u201C_;
    public static final /* enum */ sprwkba spr_u2018_;
    public static final /* enum */ sprwkba spr_u2020_;
    public static final /* enum */ sprwkba spr_u2026_;
    public static final /* enum */ sprwkba spr_u203C_;
    private String spr_u201D_;
    private static final /* synthetic */ sprwkba[] spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    private sprwkba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u201C_ = value;
    }

    public static sprwkba[] values() {
        return (sprwkba[])spr_u2031_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public static sprwkba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprwkba.class, name);
    }

    static {
        spr_u2018_ = new sprwkba(sprihp.spr_u2156__u201C_("p\u0001z\u001aw\u000ff\u000b"), 0, sprcul.spr_u2156__u201C_("_,U7X\"I&"), 0);
        spr_u2019_ = new sprwkba(sprihp.spr_u2156__u201C_("\u001c{\u0003u\u0000"), 1, sprcul.spr_u2156__u201C_("1T.Z-"), 16);
        spr_u00B6_ = new sprwkba(sprihp.spr_u2156__u201C_("\u001dc\u0007g\u001d"), 2, sprcul.spr_u2156__u201C_("0L*H0"), 32);
        spr_u2026_ = new sprwkba(sprihp.spr_u2156__u201C_("y\u0001p\u000bf\u0000"), 3, sprcul.spr_u2156__u201C_("V,_&I-"), 48);
        spr_u2020_ = new sprwkba(sprihp.spr_u2156__u201C_("g\rf\u0007d\u001a"), 4, sprcul.spr_u2156__u201C_("H I*K7"), 64);
        spr_u203C_ = new sprwkba(sprihp.spr_u2156__u201C_("p\u000bw\u0001f\u000f`\u0007b\u000b"), 5, sprcul.spr_u2156__u201C_("_&X,I\"O*M&"), 80);
        sprwkba[] sprwkbaArray = new sprwkba[6];
        sprwkbaArray[0] = spr_u2018_;
        sprwkbaArray[1] = spr_u2019_;
        sprwkbaArray[2] = spr_u00B6_;
        sprwkbaArray[3] = spr_u2026_;
        sprwkbaArray[4] = spr_u2020_;
        sprwkbaArray[5] = spr_u203C_;
        spr_u2031_ = sprwkbaArray;
    }
}

