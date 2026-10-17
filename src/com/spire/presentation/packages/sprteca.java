/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprkyp
 *  com.spire.presentation.packages.sprttg
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprkyp;
import com.spire.presentation.packages.sprttg;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprteca
extends recovery.build.EnumBase<sprteca> {
    private String spr_u2020_;
    private static final /* synthetic */ sprteca[] spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprteca spr_u201D_ = new sprteca(sprkyp.spr_u2156__u201C_("&;?:\""), 0, sprttg.spr_u2156__u201C_("Y?`>}"), 0);
    public static final /* enum */ sprteca spr_u2031_ = new sprteca(sprkyp.spr_u2156__u201C_("&1$73:\""), 1, sprttg.spr_u2156__u201C_("Y5{3l>}"), 1);

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static sprteca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprteca.class, name);
    }

    private sprteca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprteca[] values() {
        return (sprteca[])spr_u2026_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    static {
        sprteca[] sprtecaArray = new sprteca[2];
        sprtecaArray[0] = spr_u201D_;
        sprtecaArray[1] = spr_u2031_;
        spr_u2026_ = sprtecaArray;
    }
}

