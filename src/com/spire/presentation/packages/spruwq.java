/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhnn
 *  com.spire.presentation.packages.sprnqo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhnn;
import com.spire.presentation.packages.sprnqo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spruwq
extends recovery.build.EnumBase<spruwq> {
    private int spr_u2020_;
    public static final /* enum */ spruwq spr_u2026_;
    private static final /* synthetic */ spruwq[] spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ spruwq spr_u2031_;

    static {
        spr_u2031_ = new spruwq(sprhnn.spr_u2156__u201C_("O\u0016\u007f\u0000y\u0010o"), 0, sprnqo.spr_u2156__u201C_("\\%l3j#|"), 0);
        spr_u2026_ = new spruwq(sprhnn.spr_u2156__u201C_("3}\u0011o\u0006x<K\nh\u000bC&n\u0011s\u0011o"), 1, sprnqo.spr_u2156__u201C_("\u0000n\"|5k\u000fX9{8P\u0015}\"`\"|"), 1);
        spruwq[] spruwqArray = new spruwq[2];
        spruwqArray[0] = spr_u2031_;
        spruwqArray[1] = spr_u2026_;
        spr_u203C_ = spruwqArray;
    }

    private spruwq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2020_ = value;
    }

    public static spruwq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spruwq.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static spruwq[] values() {
        return (spruwq[])spr_u203C_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }
}

