/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprboj
 *  com.spire.presentation.packages.sprcoca
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprboj;
import com.spire.presentation.packages.sprcoca;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprosaa
extends recovery.build.EnumBase<sprosaa> {
    private static final /* synthetic */ sprosaa[] spr_u2018_;
    public static final /* enum */ sprosaa spr_u2020_ = new sprosaa(sprboj.spr_u2156__u201C_("Dm_|XiF"), 0, sprcoca.spr_u2156__u201C_("t\u0011O\u0000H\u0015V"), 0);
    private int spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprosaa spr_u201D_;
    public static final /* enum */ sprosaa spr_u2031_;

    public static sprosaa[] values() {
        return (sprosaa[])spr_u2018_.clone();
    }

    static {
        spr_u2031_ = new sprosaa(sprboj.spr_u2156__u201C_("FmL|U|EwXaM`^"), 1, sprcoca.spr_u2156__u201C_("v\u0011\\\u0000e U+h\u001d]\u001cN"), 1);
        spr_u201D_ = new sprosaa(sprboj.spr_u2156__u201C_("XaM`^w^gUdOn^"), 2, sprcoca.spr_u2156__u201C_("h\u001d]\u001cN+n\u001be8_\u0012N"), 2);
        sprosaa[] sprosaaArray = new sprosaa[3];
        sprosaaArray[0] = spr_u2020_;
        sprosaaArray[1] = spr_u2031_;
        sprosaaArray[2] = spr_u201D_;
        spr_u2018_ = sprosaaArray;
    }

    public static sprosaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprosaa.class, name);
    }

    private sprosaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2026_ = value;
    }
}
