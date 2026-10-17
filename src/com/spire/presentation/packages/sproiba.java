/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjto
 *  com.spire.presentation.packages.sprrsd
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprjto;
import com.spire.presentation.packages.sprrsd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sproiba
extends recovery.build.EnumBase<sproiba> {
    private static final /* synthetic */ sproiba[] spr_u2018_;
    public static final /* enum */ sproiba spr_u2020_;
    private String spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sproiba spr_u201D_;
    public static final /* enum */ sproiba spr_u2031_;

    public static sproiba[] values() {
        return (sproiba[])spr_u2018_.clone();
    }

    static {
        spr_u201D_ = new sproiba(sprrsd.spr_u2156__u201C_("\u0002%\u00139\u00188\u0003!\t"), 0, sprjto.spr_u2156__u201C_("\\\u001cM f\u0001}\u0018w"), 0);
        spr_u2031_ = new sproiba(sprrsd.spr_u2156__u201C_("$\u00038\u0001+\u0000"), 1, "Normal", 1);
        spr_u2020_ = new sproiba(sprjto.spr_u2156__u201C_("Q2B?W A"), 2, sprrsd.spr_u2156__u201C_("\u000f\u000b<\u0006)\u0019?"), 2);
        sproiba[] sproibaArray = new sproiba[3];
        sproibaArray[0] = spr_u201D_;
        sproibaArray[1] = spr_u2031_;
        sproibaArray[2] = spr_u2020_;
        spr_u2018_ = sproibaArray;
    }

    public static sproiba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sproiba.class, name);
    }

    private sproiba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u203C_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }
}
