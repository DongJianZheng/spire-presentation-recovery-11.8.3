/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spregm
 *  com.spire.presentation.packages.sprehea
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spregm;
import com.spire.presentation.packages.sprehea;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmxr
extends recovery.build.EnumBase<sprmxr> {
    private String spr_u2018_;
    private static final /* synthetic */ sprmxr[] spr_u2020_;
    public static final /* enum */ sprmxr spr_u2026_ = new sprmxr(spregm.spr_u2156__u201C_("\u001c\u0002\u001e\u001b"), 0, sprehea.spr_u2156__u201C_("*}\bd"), 0);
    private int spr_u203C_;
    public static final /* enum */ sprmxr spr_u201D_ = new sprmxr(spregm.spr_u2156__u201C_("\u0006\u0005\u0007\u0012"), 1, "True", 1);
    public static final /* enum */ sprmxr spr_u2031_ = new sprmxr(sprehea.spr_u2156__u201C_("N%D7M"), 2, "False", 2);

    static {
        sprmxr[] sprmxrArray = new sprmxr[3];
        sprmxrArray[0] = spr_u2026_;
        sprmxrArray[1] = spr_u201D_;
        sprmxrArray[2] = spr_u2031_;
        spr_u2020_ = sprmxrArray;
    }

    public static sprmxr[] values() {
        return (sprmxr[])spr_u2020_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static sprmxr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmxr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    private sprmxr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u203C_ = value;
    }
}

