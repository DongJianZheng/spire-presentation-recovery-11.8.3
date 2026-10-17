/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprkqo
 *  com.spire.presentation.packages.spruofa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprkqo;
import com.spire.presentation.packages.spruofa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprfbca
extends recovery.build.EnumBase<sprfbca> {
    private static final /* synthetic */ sprfbca[] spr_u2020_;
    public static final /* enum */ sprfbca spr_u2026_ = new sprfbca("X", 0, "X", 0);
    private String spr_u203C_;
    public static final /* enum */ sprfbca spr_u201D_ = new sprfbca(sprkqo.spr_u2156__u201C_("S"), 1, spruofa.spr_u2156__u201C_("H"), 1);
    private int spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public static sprfbca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprfbca.class, name);
    }

    public static sprfbca[] values() {
        return (sprfbca[])spr_u2020_.clone();
    }

    private sprfbca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    static {
        sprfbca[] sprfbcaArray = new sprfbca[2];
        sprfbcaArray[0] = spr_u2026_;
        sprfbcaArray[1] = spr_u201D_;
        spr_u2020_ = sprfbcaArray;
    }
}

