/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sproxfa
 *  com.spire.presentation.packages.sprxpo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sproxfa;
import com.spire.presentation.packages.sprxpo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprxjba
extends recovery.build.EnumBase<sprxjba> {
    private static final /* synthetic */ sprxjba[] spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprxjba spr_u2026_;
    public static final /* enum */ sprxjba spr_u203C_;
    public static final /* enum */ sprxjba spr_u201D_;
    private int spr_u2031_;

    private sprxjba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprxjba[] values() {
        return (sprxjba[])spr_u2018_.clone();
    }

    static {
        spr_u201D_ = new sprxjba(sproxfa.spr_u2156__u201C_("&V3L*B3J$"), 0, sprxpo.spr_u2156__u201C_("\u0016>#$:*#\"4"), 0);
        spr_u203C_ = new sprxjba(sproxfa.spr_u2156__u201C_("*B?J*V*"), 1, sprxpo.spr_u2156__u201C_("\u001a*/\":>:"), 1);
        spr_u2026_ = new sprxjba(sproxfa.spr_u2156__u201C_("@2P3L*"), 2, sprxpo.spr_u2156__u201C_("\b\"8#$:"), 2);
        sprxjba[] sprxjbaArray = new sprxjba[3];
        sprxjbaArray[0] = spr_u201D_;
        sprxjbaArray[1] = spr_u203C_;
        sprxjbaArray[2] = spr_u2026_;
        spr_u2018_ = sprxjbaArray;
    }

    public static sprxjba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprxjba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }
}

