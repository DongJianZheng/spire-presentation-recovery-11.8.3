/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprihp
 *  com.spire.presentation.packages.sprqrq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprihp;
import com.spire.presentation.packages.sprqrq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprliba
extends recovery.build.EnumBase<sprliba> {
    public static final /* enum */ sprliba spr_u2020_ = new sprliba(sprqrq.spr_u2156__u201C_("6C4Y!TG;E8"), 0, sprihp.spr_u2156__u201C_("w&U<@\u0011\u0006~\u0004}"), 1);
    private static final /* synthetic */ sprliba[] spr_u2026_;
    public static final /* enum */ sprliba spr_u203C_ = new sprliba(sprqrq.spr_u2156__u201C_("6C4Y!TG;E<"), 1, sprihp.spr_u2156__u201C_("w&U<@\u0011\u0006~\u0004y"), 2);
    private int spr_u201D_;
    private String spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static sprliba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprliba.class, name);
    }

    private sprliba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        sprliba[] sprlibaArray = new sprliba[2];
        sprlibaArray[0] = spr_u2020_;
        sprlibaArray[1] = spr_u203C_;
        spr_u2026_ = sprlibaArray;
    }

    public static sprliba[] values() {
        return (sprliba[])spr_u2026_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }
}

