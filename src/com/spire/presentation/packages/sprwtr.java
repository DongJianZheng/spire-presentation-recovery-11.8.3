/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.AppException
 *  com.spire.presentation.packages.sprlyn
 */
package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import com.spire.presentation.packages.sprlyn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprwtr
extends recovery.build.EnumBase<sprwtr> {
    public static final /* enum */ sprwtr spr_u2020_;
    public static final /* enum */ sprwtr spr_u2026_;
    private String spr_u203C_;
    private static final /* synthetic */ sprwtr[] spr_u201D_;
    private int spr_u2031_;

    private sprwtr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprwtr[] values() {
        return (sprwtr[])spr_u201D_.clone();
    }

    public static sprwtr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprwtr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    static {
        spr_u2026_ = new sprwtr(AppException.spr_u2156__u201C_("k\u000fk\u0005"), 0, sprlyn.spr_u2156__u201C_("&F\u0006L"), 0);
        spr_u2020_ = new sprwtr(AppException.spr_u2156__u201C_("v\u0011p\u0001w\u0005"), 1, sprlyn.spr_u2156__u201C_(";X\u001dH\u001aL"), 1);
        sprwtr[] sprwtrArray = new sprwtr[2];
        sprwtrArray[0] = spr_u2026_;
        sprwtrArray[1] = spr_u2020_;
        spr_u201D_ = sprwtrArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }
}

