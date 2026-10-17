/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfbp
 *  com.spire.presentation.packages.sprhnn
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprfbp;
import com.spire.presentation.packages.sprhnn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprpiba
extends recovery.build.EnumBase<sprpiba> {
    public static final /* enum */ sprpiba spr_u2020_;
    private int spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprpiba spr_u201D_;
    private static final /* synthetic */ sprpiba[] spr_u2031_;

    private sprpiba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2026_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    static {
        spr_u201D_ = new sprpiba(sprhnn.spr_u2156__u201C_("3N*Q\"N:C\"D*O"), 0, sprfbp.spr_u2156__u201C_("Mmtr|md@\\gtl"), 1);
        spr_u2020_ = new sprpiba(sprhnn.spr_u2156__u201C_("0Y S-X\"N:C\"D*O"), 1, sprfbp.spr_u2156__u201C_("Nz~ps{|md@\\gtl"), 2);
        sprpiba[] sprpibaArray = new sprpiba[2];
        sprpibaArray[0] = spr_u201D_;
        sprpibaArray[1] = spr_u2020_;
        spr_u2031_ = sprpibaArray;
    }

    public static sprpiba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprpiba.class, name);
    }

    public static sprpiba[] values() {
        return (sprpiba[])spr_u2031_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }
}

