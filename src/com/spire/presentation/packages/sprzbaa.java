/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdiaa
 *  com.spire.presentation.packages.spreqea
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdiaa;
import com.spire.presentation.packages.spreqea;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprzbaa
extends recovery.build.EnumBase<sprzbaa> {
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprzbaa spr_u203C_;
    private static final /* synthetic */ sprzbaa[] spr_u201D_;
    public static final /* enum */ sprzbaa spr_u2031_;

    public static sprzbaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprzbaa.class, name);
    }

    static {
        spr_u2031_ = new sprzbaa(spreqea.spr_u2156__u201C_("ebeh"), 0, sprdiaa.spr_u2156__u201C_("=\u0007\u001d\r"), 0);
        spr_u203C_ = new sprzbaa(spreqea.spr_u2156__u201C_("kgl\u007fh"), 1, sprdiaa.spr_u2156__u201C_(".\u001f\t\u0007\r"), 1);
        sprzbaa[] sprzbaaArray = new sprzbaa[2];
        sprzbaaArray[0] = spr_u2031_;
        sprzbaaArray[1] = spr_u203C_;
        spr_u201D_ = sprzbaaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    private sprzbaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    public static sprzbaa[] values() {
        return (sprzbaa[])spr_u201D_.clone();
    }
}

