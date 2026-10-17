/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnxe
 *  com.spire.presentation.packages.sprsaz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprnxe;
import com.spire.presentation.packages.sprsaz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprzfba
extends recovery.build.EnumBase<sprzfba> {
    public static final /* enum */ sprzfba spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sprzfba spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprzfba spr_u201D_;
    private static final /* synthetic */ sprzfba[] spr_u2031_;

    public static sprzfba[] values() {
        return (sprzfba[])spr_u2031_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    private sprzfba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2020_ = value;
    }

    static {
        spr_u201D_ = new sprzfba(sprsaz.spr_u2156__u201C_("\u001a=\u0006.\u001b+"), 0, sprnxe.spr_u2156__u201C_("7\u001c\u000b\u000f\u0016\n"), 0);
        spr_u2026_ = new sprzfba(sprsaz.spr_u2156__u201C_("\u00199\u00105\u00011"), 1, sprnxe.spr_u2156__u201C_("4\u0018\u001d\u0014\f\u0010"), 1);
        spr_u2018_ = new sprzfba(sprsaz.spr_u2156__u201C_("\u00035\u00109"), 2, sprnxe.spr_u2156__u201C_(".\u0014\u001d\u0018"), 2);
        sprzfba[] sprzfbaArray = new sprzfba[3];
        sprzfbaArray[0] = spr_u201D_;
        sprzfbaArray[1] = spr_u2026_;
        sprzfbaArray[2] = spr_u2018_;
        spr_u2031_ = sprzfbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprzfba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprzfba.class, name);
    }
}

