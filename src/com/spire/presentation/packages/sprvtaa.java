/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhsaa
 *  com.spire.presentation.packages.sprreha
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhsaa;
import com.spire.presentation.packages.sprreha;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprvtaa
extends recovery.build.EnumBase<sprvtaa> {
    public static final /* enum */ sprvtaa spr_u00B6_;
    public int spr_u201C_;
    public static final /* enum */ sprvtaa spr_u2018_;
    public static final /* enum */ sprvtaa spr_u2020_;
    public static final /* enum */ sprvtaa spr_u2026_;
    private static final /* synthetic */ sprvtaa[] spr_u203C_;
    public String spr_u201D_;
    public static final /* enum */ sprvtaa spr_u2031_;

    public static sprvtaa[] values() {
        return (sprvtaa[])spr_u203C_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public static sprvtaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprvtaa.class, name);
    }

    private sprvtaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u201C_ = value;
    }

    static {
        spr_u2020_ = new sprvtaa(sprreha.spr_u2156__u201C_("80\u0000<"), 0, sprhsaa.spr_u2156__u201C_("ES}_"), 0);
        spr_u2026_ = new sprvtaa(sprreha.spr_u2156__u201C_("\r\u00055\t\u001f\u00000\u001c\u0001"), 1, sprhsaa.spr_u2156__u201C_("nxVt|}Sab"), 1);
        spr_u2031_ = new sprvtaa(sprreha.spr_u2156__u201C_("\r\u00055\t\u001f\u00000\u001c\u0000"), 2, sprhsaa.spr_u2156__u201C_("nxVt|}Sac"), 2);
        spr_u2018_ = new sprvtaa(sprreha.spr_u2156__u201C_("80\u0000<*5\u0005)4\u0000"), 3, sprhsaa.spr_u2156__u201C_("ES}_WVxJIc"), 3);
        spr_u00B6_ = new sprvtaa(sprreha.spr_u2156__u201C_("\u001a\u00008\u0001)"), 4, sprhsaa.spr_u2156__u201C_("y}[|J"), 4);
        sprvtaa[] sprvtaaArray = new sprvtaa[5];
        sprvtaaArray[0] = spr_u2020_;
        sprvtaaArray[1] = spr_u2026_;
        sprvtaaArray[2] = spr_u2031_;
        sprvtaaArray[3] = spr_u2018_;
        sprvtaaArray[4] = spr_u00B6_;
        spr_u203C_ = sprvtaaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }
}

