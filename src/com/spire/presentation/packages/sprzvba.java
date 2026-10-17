/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprwwn
 *  com.spire.presentation.packages.sprywe
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprwwn;
import com.spire.presentation.packages.sprywe;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprzvba
extends recovery.build.EnumBase<sprzvba> {
    private String spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sprzvba spr_u2026_ = new sprzvba(sprwwn.spr_u2156__u201C_("^\u0001L\u0016F"), 0, sprywe.spr_u2156__u201C_("\u0000-2:8"), 0);
    public static final /* enum */ sprzvba spr_u203C_;
    private static final /* synthetic */ sprzvba[] spr_u201D_;
    public static final /* enum */ sprzvba spr_u2031_;

    public static sprzvba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprzvba.class, name);
    }

    static {
        spr_u2031_ = new sprzvba(sprwwn.spr_u2156__u201C_("^\u0001L\u0016F\nL\u001bI\n^\u0016L\u0019H"), 1, sprywe.spr_u2156__u201C_("\u0000-2:8\u0006\u001277\u0006\u0000:256"), 1);
        spr_u203C_ = new sprzvba(sprwwn.spr_u2156__u201C_("^\u0001_\u0010Y\u0016E"), 2, sprywe.spr_u2156__u201C_("\u0000-!<':;"), 2);
        sprzvba[] sprzvbaArray = new sprzvba[3];
        sprzvbaArray[0] = spr_u2026_;
        sprzvbaArray[1] = spr_u2031_;
        sprzvbaArray[2] = spr_u203C_;
        spr_u201D_ = sprzvbaArray;
    }

    private sprzvba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2020_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static sprzvba spr_u2510__u3027_(long value) {
        int a;
        sprzvba[] a2 = sprzvba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprwwn.spr_u2156__u201C_("\u001bbue4{0-!e<~u~!\u007f<c2L9d2c8h;y"));
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public static sprzvba[] values() {
        return (sprzvba[])spr_u201D_.clone();
    }
}

