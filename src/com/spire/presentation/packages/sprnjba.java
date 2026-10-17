/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprpaz
 *  com.spire.presentation.packages.sprsqr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprpaz;
import com.spire.presentation.packages.sprsqr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprnjba
extends recovery.build.EnumBase<sprnjba> {
    private String spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprnjba spr_u2020_;
    public static final /* enum */ sprnjba spr_u2026_;
    private static final /* synthetic */ sprnjba[] spr_u203C_;
    public static final /* enum */ sprnjba spr_u201D_;
    public static final /* enum */ sprnjba spr_u2031_;

    public static sprnjba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprnjba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    static {
        spr_u2031_ = new sprnjba(sprsqr.spr_u2156__u201C_("Z0_5A#M)A#\\-K6A!V+R&L'P"), 0, sprpaz.spr_u2156__u201C_("`3E6{\u0000W*{\u0000F.Q5{\u0002L(H%V$J"), 0);
        spr_u2026_ = new sprnjba(sprsqr.spr_u2156__u201C_("&L#I"), 1, sprpaz.spr_u2156__u201C_("\u0005V S"), 1);
        spr_u201D_ = new sprnjba(sprsqr.spr_u2156__u201C_("W%P-L'A#M)A#\\-K6A!V+R&L'P"), 2, sprpaz.spr_u2156__u201C_("m&J.V${\u0000W*{\u0000F.Q5{\u0002L(H%V$J"), 2);
        spr_u2020_ = new sprnjba(sprsqr.spr_u2156__u201C_("+Y,Q0["), 3, sprpaz.spr_u2156__u201C_("\bC/K3A"), 3);
        sprnjba[] sprnjbaArray = new sprnjba[4];
        sprnjbaArray[0] = spr_u2031_;
        sprnjbaArray[1] = spr_u2026_;
        sprnjbaArray[2] = spr_u201D_;
        sprnjbaArray[3] = spr_u2020_;
        spr_u203C_ = sprnjbaArray;
    }

    private sprnjba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprnjba[] values() {
        return (sprnjba[])spr_u203C_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }
}

