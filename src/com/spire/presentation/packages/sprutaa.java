/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprkyca
 *  com.spire.presentation.packages.sproxc
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprkyca;
import com.spire.presentation.packages.sproxc;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprutaa
extends recovery.build.EnumBase<sprutaa> {
    private int spr_u2018_;
    public static final /* enum */ sprutaa spr_u2020_ = new sprutaa(sprkyca.spr_u2156__u201C_("mE\u007f]{"), 0, sproxc.spr_u2156__u201C_("$@\u0016X\u0012"), 0);
    private String spr_u2026_;
    public static final /* enum */ sprutaa spr_u203C_;
    private static final /* synthetic */ sprutaa[] spr_u201D_;
    public static final /* enum */ sprutaa spr_u2031_;

    private sprutaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprutaa[] values() {
        return (sprutaa[])spr_u201D_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprutaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprutaa.class, name);
    }

    static {
        spr_u2031_ = new sprutaa(sprkyca.spr_u2156__u201C_("^vLzBi"), 1, sproxc.spr_u2156__u201C_("{\u001fI\u0013G\u0000"), 1);
        spr_u203C_ = new sprutaa(sprkyca.spr_u2156__u201C_("{Uj_k^wBp"), 2, sproxc.spr_u2156__u201C_("2P\u0003Z\u0002[\u001eG\u0019"), 2);
        sprutaa[] sprutaaArray = new sprutaa[3];
        sprutaaArray[0] = spr_u2020_;
        sprutaaArray[1] = spr_u2031_;
        sprutaaArray[2] = spr_u203C_;
        spr_u201D_ = sprutaaArray;
    }
}

