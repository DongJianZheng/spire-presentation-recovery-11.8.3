/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjlp
 *  com.spire.presentation.packages.sprjvg
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprjlp;
import com.spire.presentation.packages.sprjvg;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprorq
extends recovery.build.EnumBase<sprorq> {
    private int spr_u2020_;
    public static final /* enum */ sprorq spr_u2026_ = new sprorq(sprjvg.spr_u2156__u201C_("5]\b]\u0013"), 0, sprjlp.spr_u2156__u201C_("\u001b2&2="), 0);
    private static final /* synthetic */ sprorq[] spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprorq spr_u2031_ = new sprorq(sprjvg.spr_u2156__u201C_("{\u0018Y\u0002K\u0004J\u0019V\u0017"), 1, sprjlp.spr_u2156__u201C_("\u001466,$*%799"), 1);

    public static sprorq[] values() {
        return (sprorq[])spr_u203C_.clone();
    }

    private sprorq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2020_ = value;
    }

    public static sprorq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprorq.class, name);
    }

    static {
        sprorq[] sprorqArray = new sprorq[2];
        sprorqArray[0] = spr_u2026_;
        sprorqArray[1] = spr_u2031_;
        spr_u203C_ = sprorqArray;
    }
}
