/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprloja
 *  com.spire.presentation.packages.sprqvca
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprloja;
import com.spire.presentation.packages.sprqvca;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprodba
extends recovery.build.EnumBase<sprodba> {
    private String spr_u2018_;
    public static final /* enum */ sprodba spr_u2020_ = new sprodba(sprqvca.spr_u2156__u201C_("\u001c-\u00007\u001b"), 0, sprloja.spr_u2156__u201C_("\u0005V9L\""), 0);
    private static final /* synthetic */ sprodba[] spr_u2026_;
    public static final /* enum */ sprodba spr_u203C_ = new sprodba(sprqvca.spr_u2156__u201C_("(\n!\u00060\u0002"), 1, sprloja.spr_u2156__u201C_("s3Z?K;"), 1);
    public static final /* enum */ sprodba spr_u201D_ = new sprodba(sprqvca.spr_u2156__u201C_(")\u0000+\b"), 2, sprloja.spr_u2156__u201C_("r9P1"), 2);
    private int spr_u2031_;

    public static sprodba[] values() {
        return (sprodba[])spr_u2026_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static sprodba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprodba.class, name);
    }

    static {
        sprodba[] sprodbaArray = new sprodba[3];
        sprodbaArray[0] = spr_u2020_;
        sprodbaArray[1] = spr_u203C_;
        sprodbaArray[2] = spr_u201D_;
        spr_u2026_ = sprodbaArray;
    }

    private sprodba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2031_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }
}

