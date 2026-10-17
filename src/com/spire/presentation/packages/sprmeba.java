/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprvlh
 *  com.spire.presentation.packages.sprvsr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprvlh;
import com.spire.presentation.packages.sprvsr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmeba
extends recovery.build.EnumBase<sprmeba> {
    public static final /* enum */ sprmeba spr_u2020_ = new sprmeba(sprvlh.spr_u2156__u201C_("G\\FPQJ"), 0, sprvsr.spr_u2156__u201C_("Y\u0000x\fo\u0016"), 1);
    public static final /* enum */ sprmeba spr_u2026_ = new sprmeba(sprvlh.spr_u2156__u201C_("MF\\Z]XPZ\\"), 1, sprvsr.spr_u2156__u201C_("1x\u0000d\u0001f\fd\u0000"), 2);
    private static final /* synthetic */ sprmeba[] spr_u203C_;
    private String spr_u201D_;
    private int spr_u2031_;

    public static sprmeba[] values() {
        return (sprmeba[])spr_u203C_.clone();
    }

    static {
        sprmeba[] sprmebaArray = new sprmeba[2];
        sprmebaArray[0] = spr_u2020_;
        sprmebaArray[1] = spr_u2026_;
        spr_u203C_ = sprmebaArray;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprmeba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmeba.class, name);
    }

    private sprmeba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }
}

