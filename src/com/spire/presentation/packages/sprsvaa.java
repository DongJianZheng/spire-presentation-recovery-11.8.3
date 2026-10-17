/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbvca
 *  com.spire.presentation.packages.sprrcba
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbvca;
import com.spire.presentation.packages.sprrcba;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprsvaa
extends recovery.build.EnumBase<sprsvaa> {
    public static final /* enum */ sprsvaa spr_u2018_;
    public static final /* enum */ sprsvaa spr_u2020_;
    private static final /* synthetic */ sprsvaa[] spr_u2026_;
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprsvaa spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static sprsvaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprsvaa.class, name);
    }

    static {
        spr_u2020_ = new sprsvaa(sprrcba.spr_u2156__u201C_("KCIGZJ["), 0, "Default", -1);
        spr_u2031_ = new sprsvaa(sprbvca.spr_u2156__u201C_("\ru\u0007d\u001ed\u000eo\u0013y\u0006x\u0015"), 1, sprrcba.spr_u2156__u201C_("CcirPR`Y]ohn{"), 0);
        spr_u2018_ = new sprsvaa(sprbvca.spr_u2156__u201C_("\u0013y\u0006x\u0015o\u0015\u007f\u001e|\u0004v\u0015"), 2, sprrcba.spr_u2156__u201C_("]ohn{Y[iPJj`{"), 1);
        sprsvaa[] sprsvaaArray = new sprsvaa[3];
        sprsvaaArray[0] = spr_u2020_;
        sprsvaaArray[1] = spr_u2031_;
        sprsvaaArray[2] = spr_u2018_;
        spr_u2026_ = sprsvaaArray;
    }

    public static sprsvaa[] values() {
        return (sprsvaa[])spr_u2026_.clone();
    }

    private sprsvaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }
}

