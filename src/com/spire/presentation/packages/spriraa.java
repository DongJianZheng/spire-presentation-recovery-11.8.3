/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprkqa
 *  com.spire.presentation.packages.sprxxy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprkqa;
import com.spire.presentation.packages.sprxxy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spriraa
extends recovery.build.EnumBase<spriraa> {
    public static final /* enum */ spriraa spr_u2018_ = new spriraa(sprkqa.spr_u2156__u201C_("h.t1d'w*"), 0, sprxxy.spr_u2156__u201C_("O>s!C\u0017p:"), 0);
    private int spr_u2020_;
    public static final /* enum */ spriraa spr_u2026_;
    private static final /* synthetic */ spriraa[] spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ spriraa spr_u2031_;

    private spriraa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2020_ = value;
    }

    public static spriraa[] values() {
        return (spriraa[])spr_u203C_.clone();
    }

    public static spriraa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spriraa.class, name);
    }

    static {
        spr_u2031_ = new spriraa(sprkqa.spr_u2156__u201C_("5s)l9u'v#\u007f9h*r\"~9h.t1"), 1, sprxxy.spr_u2156__u201C_("\u0005t9k\tR7q3x\tO:u2y\tO>s!"), 1);
        spr_u2026_ = new spriraa(sprkqa.spr_u2156__u201C_("h.t1d5w/\u007f#d4z(|#"), 2, sprxxy.spr_u2156__u201C_("O>s!C\u0005p?x3C\u0004}8{3"), 2);
        spriraa[] spriraaArray = new spriraa[3];
        spriraaArray[0] = spr_u2018_;
        spriraaArray[1] = spr_u2031_;
        spriraaArray[2] = spr_u2026_;
        spr_u203C_ = spriraaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }
}

