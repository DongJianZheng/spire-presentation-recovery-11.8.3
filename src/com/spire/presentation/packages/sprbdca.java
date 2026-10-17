/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprsdp
 *  com.spire.presentation.packages.sprssa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprsdp;
import com.spire.presentation.packages.sprssa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprbdca
extends recovery.build.EnumBase<sprbdca> {
    private int spr_u2018_;
    public static final /* enum */ sprbdca spr_u2020_;
    private static final /* synthetic */ sprbdca[] spr_u2026_;
    public static final /* enum */ sprbdca spr_u203C_;
    public static final /* enum */ sprbdca spr_u201D_;
    private String spr_u2031_;

    public static sprbdca[] values() {
        return (sprbdca[])spr_u2026_.clone();
    }

    static {
        spr_u201D_ = new sprbdca(sprssa.spr_u2156__u201C_("\u001b\u0010\n\f\u0003\u001f\u000e\u000f\u0005\u0005\u0014\u0004"), 0, sprsdp.spr_u2156__u201C_("8X\tD\u0000w-G&m\u0017L"), 0);
        spr_u2020_ = new sprbdca(sprssa.spr_u2156__u201C_("\u001b\u0010\n\f\u0003\u001f\u000e\u000f\u0005\u0006\b\u000f\u0014\u0014"), 1, sprsdp.spr_u2156__u201C_("8X\tD\u0000w-G&n\u000bG\u0017\\"), 1);
        spr_u203C_ = new sprbdca(sprssa.spr_u2156__u201C_("\u001b\u0010\n\f\u0003\u001f\u000e\u000f\u0005\u0013\u0013\u0004\u001f\u0013"), 2, sprsdp.spr_u2156__u201C_("8X\tD\u0000w-G&{\u0010L\u001c["), 2);
        sprbdca[] sprbdcaArray = new sprbdca[3];
        sprbdcaArray[0] = spr_u201D_;
        sprbdcaArray[1] = spr_u2020_;
        sprbdcaArray[2] = spr_u203C_;
        spr_u2026_ = sprbdcaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprbdca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprbdca.class, name);
    }

    private sprbdca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2018_ = value;
    }
}

