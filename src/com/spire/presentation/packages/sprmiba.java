/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprsqaa
 *  com.spire.presentation.packages.spruxy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprsqaa;
import com.spire.presentation.packages.spruxy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmiba
extends recovery.build.EnumBase<sprmiba> {
    public static final /* enum */ sprmiba spr_u201C_;
    private static final /* synthetic */ sprmiba[] spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sprmiba spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprmiba spr_u201D_;
    public static final /* enum */ sprmiba spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    static {
        spr_u201D_ = new sprmiba(spruxy.spr_u2156__u201C_("WIQ_Y^^O"), 0, sprsqaa.spr_u2156__u201C_("7@\u0011V\u0019W\u001eF"), 0);
        spr_u201C_ = new sprmiba(spruxy.spr_u2156__u201C_("OUCDNB^"), 1, "Texture", 1);
        spr_u2031_ = new sprmiba(sprsqaa.spr_u2156__u201C_("b1f$w\"|"), 2, spruxy.spr_u2156__u201C_("Kqod~bu"), 2);
        spr_u2026_ = new sprmiba(sprsqaa.spr_u2156__u201C_("b9q$g\"w"), 3, spruxy.spr_u2156__u201C_("Kyxdnb~"), 3);
        sprmiba[] sprmibaArray = new sprmiba[4];
        sprmibaArray[0] = spr_u201D_;
        sprmibaArray[1] = spr_u201C_;
        sprmibaArray[2] = spr_u2031_;
        sprmibaArray[3] = spr_u2026_;
        spr_u2018_ = sprmibaArray;
    }

    public static sprmiba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmiba.class, name);
    }

    public static sprmiba[] values() {
        return (sprmiba[])spr_u2018_.clone();
    }

    private sprmiba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2020_ = value;
    }
}

