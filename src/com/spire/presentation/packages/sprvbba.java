/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprawc
 *  com.spire.presentation.packages.sprtwn
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprawc;
import com.spire.presentation.packages.sprtwn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprvbba
extends recovery.build.EnumBase<sprvbba> {
    public static final /* enum */ sprvbba spr_u00A9_;
    private static final /* synthetic */ sprvbba[] spr_u2019_;
    private String spr_u00B6_;
    private int spr_u201C_;
    public static final /* enum */ sprvbba spr_u2018_;
    public static final /* enum */ sprvbba spr_u2020_;
    public static final /* enum */ sprvbba spr_u2026_;
    public static final /* enum */ sprvbba spr_u203C_;
    public static final /* enum */ sprvbba spr_u201D_;
    public static final /* enum */ sprvbba spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    static {
        spr_u201D_ = new sprvbba(sprawc.spr_u2156__u201C_("Ol^iTnQ"), 0, sprtwn.spr_u2156__u201C_("\u0016p\u0007U-r("), 0);
        spr_u00A9_ = new sprvbba(sprawc.spr_u2156__u201C_("mD{U|RoHgD"), 1, sprtwn.spr_u2156__u201C_("Q=g,@\u000bs1{="), 1);
        spr_u2020_ = new sprvbba(sprawc.spr_u2156__u201C_("sSfWjNvR|RoHgD"), 2, sprtwn.spr_u2156__u201C_("O*z.v7j+@\u000bs1{="), 2);
        spr_u2018_ = new sprvbba(sprawc.spr_u2156__u201C_("GjSpU|RoHgD"), 3, sprtwn.spr_u2156__u201C_("\u001ev*l,@\u000bs1{="), 3);
        spr_u203C_ = new sprvbba(sprawc.spr_u2156__u201C_("o@pU|RoHgD"), 4, sprtwn.spr_u2156__u201C_("S9l,@\u000bs1{="), 4);
        spr_u2031_ = new sprvbba(sprawc.spr_u2156__u201C_("MbRw^pMjEf^uHfVfE"), 5, sprtwn.spr_u2156__u201C_("\u0014~+k\u0007L4v<z\u0007I1z/z<"), 5);
        spr_u2026_ = new sprvbba(sprawc.spr_u2156__u201C_("fOg^pIlV"), 6, sprtwn.spr_u2156__u201C_("Z6{\u0007L0p/"), 6);
        sprvbba[] sprvbbaArray = new sprvbba[7];
        sprvbbaArray[0] = spr_u201D_;
        sprvbbaArray[1] = spr_u00A9_;
        sprvbbaArray[2] = spr_u2020_;
        sprvbbaArray[3] = spr_u2018_;
        sprvbbaArray[4] = spr_u203C_;
        sprvbbaArray[5] = spr_u2031_;
        sprvbbaArray[6] = spr_u2026_;
        spr_u2019_ = sprvbbaArray;
    }

    public static sprvbba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprvbba.class, name);
    }

    private sprvbba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u201C_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }

    public static sprvbba[] values() {
        return (sprvbba[])spr_u2019_.clone();
    }
}

