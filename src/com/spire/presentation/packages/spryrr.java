/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfwe
 *  com.spire.presentation.packages.sprksz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprfwe;
import com.spire.presentation.packages.sprksz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spryrr
extends recovery.build.EnumBase<spryrr> {
    private static final /* synthetic */ spryrr[] spr_u2018_;
    public static final /* enum */ spryrr spr_u2020_;
    public static final /* enum */ spryrr spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ spryrr spr_u201D_;
    private String spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static spryrr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spryrr.class, name);
    }

    static {
        spr_u2026_ = new spryrr(sprfwe.spr_u2156__u201C_("n@oQhOeXj]"), 0, sprksz.spr_u2156__u201C_("~p_Ax\u007fUhZm"), 0);
        spr_u2020_ = new spryrr(sprfwe.spr_u2156__u201C_("iOgOeMnJ"), 1, sprksz.spr_u2156__u201C_("y\u007fW\u007fU}^z"), 1);
        spr_u201D_ = new spryrr(sprfwe.spr_u2156__u201C_("HbVnJ"), 2, sprksz.spr_u2156__u201C_("XRf^z"), 2);
        spryrr[] spryrrArray = new spryrr[3];
        spryrrArray[0] = spr_u2026_;
        spryrrArray[1] = spr_u2020_;
        spryrrArray[2] = spr_u201D_;
        spr_u2018_ = spryrrArray;
    }

    public static spryrr[] values() {
        return (spryrr[])spr_u2018_.clone();
    }

    private spryrr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }
}

