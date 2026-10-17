/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spresy
 *  com.spire.presentation.packages.spridb
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spresy;
import com.spire.presentation.packages.spridb;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sproqz
extends recovery.build.EnumBase<sproqz> {
    public static final /* enum */ sproqz spr_u2018_;
    private static final /* synthetic */ sproqz[] spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sproqz spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sproqz spr_u2031_;

    public static sproqz[] values() {
        return (sproqz[])spr_u2020_.clone();
    }

    public static sproqz valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sproqz.class, name);
    }

    private sproqz(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        spr_u2031_ = new sproqz(spresy.spr_u2156__u201C_("k`nd"), 0, spridb.spr_u2156__u201C_("MFhB"), 0);
        spr_u2018_ = new sproqz(spresy.spr_u2156__u201C_("qoldjoymgbtnvd"), 1, spridb.spr_u2156__u201C_("WIjBlI\u007fKAdrHpB"), 1);
        spr_u203C_ = new sproqz(spresy.spr_u2156__u201C_("}yldjoymgbtnvd"), 2, spridb.spr_u2156__u201C_("[_jBlI\u007fKAdrHpB"), 2);
        sproqz[] sproqzArray = new sproqz[3];
        sproqzArray[0] = spr_u2031_;
        sproqzArray[1] = spr_u2018_;
        sproqzArray[2] = spr_u203C_;
        spr_u2020_ = sproqzArray;
    }
}
