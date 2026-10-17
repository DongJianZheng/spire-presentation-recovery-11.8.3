/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprkqo
 *  com.spire.presentation.packages.sprrbia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprkqo;
import com.spire.presentation.packages.sprrbia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtsr
extends recovery.build.EnumBase<sprtsr> {
    public static final /* enum */ sprtsr spr_u2020_;
    private int spr_u2026_;
    private static final /* synthetic */ sprtsr[] spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprtsr spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    static {
        spr_u2031_ = new sprtsr(sprkqo.spr_u2156__u201C_("\u0005F\u000fZ"), 0, sprrbia.spr_u2156__u201C_("'\u0000\r\u001c"), 0);
        spr_u2020_ = new sprtsr(sprkqo.spr_u2156__u201C_("\t\\\u0003X\u0000F\t]"), 1, sprrbia.spr_u2156__u201C_("+\u001a\u0001\u001e\u0002\u0000\u000b\u001b"), 1);
        sprtsr[] sprtsrArray = new sprtsr[2];
        sprtsrArray[0] = spr_u2031_;
        sprtsrArray[1] = spr_u2020_;
        spr_u203C_ = sprtsrArray;
    }

    public static sprtsr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtsr.class, name);
    }

    public static sprtsr[] values() {
        return (sprtsr[])spr_u203C_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    private sprtsr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2026_ = value;
    }
}

