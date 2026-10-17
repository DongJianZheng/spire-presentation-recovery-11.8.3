/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfhf
 *  com.spire.presentation.packages.sprkpl
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprfhf;
import com.spire.presentation.packages.sprkpl;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprpdr
extends recovery.build.EnumBase<sprpdr> {
    public static final /* enum */ sprpdr spr_u2020_;
    private int spr_u2026_;
    private String spr_u203C_;
    private static final /* synthetic */ sprpdr[] spr_u201D_;
    public static final /* enum */ sprpdr spr_u2031_;

    public static sprpdr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprpdr.class, name);
    }

    private sprpdr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2026_ = value;
    }

    static {
        spr_u2031_ = new sprpdr(sprfhf.spr_u2156__u201C_("M<l!}<"), 0, sprkpl.spr_u2156__u201C_("\u0013>2##>"), 0);
        spr_u2020_ = new sprpdr(sprfhf.spr_u2156__u201C_("J'r-l)p<"), 1, sprkpl.spr_u2156__u201C_("\u0014%,/2+.>"), 1);
        sprpdr[] sprpdrArray = new sprpdr[2];
        sprpdrArray[0] = spr_u2031_;
        sprpdrArray[1] = spr_u2020_;
        spr_u201D_ = sprpdrArray;
    }

    public static sprpdr[] values() {
        return (sprpdr[])spr_u201D_.clone();
    }
}
