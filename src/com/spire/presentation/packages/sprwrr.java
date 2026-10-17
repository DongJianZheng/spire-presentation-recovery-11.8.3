/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprosq
 *  com.spire.presentation.packages.sprqyy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprosq;
import com.spire.presentation.packages.sprqyy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprwrr
extends recovery.build.EnumBase<sprwrr> {
    public static final /* enum */ sprwrr spr_u00B6_;
    private static final /* synthetic */ sprwrr[] spr_u201C_;
    public static final /* enum */ sprwrr spr_u2018_;
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprwrr spr_u203C_;
    public static final /* enum */ sprwrr spr_u201D_;
    public static final /* enum */ sprwrr spr_u2031_;

    static {
        spr_u2031_ = new sprwrr(sprqyy.spr_u2156__u201C_("p@zQ"), 0, "Left", 0);
        spr_u203C_ = new sprwrr(sprosq.spr_u2156__u201C_("P4E5V"), 1, "Right", 1);
        spr_u2018_ = new sprwrr(sprqyy.spr_u2156__u201C_("M}K{LrB"), 2, sprosq.spr_u2156__u201C_("J\u001cl\u001ak\u0013e"), 2);
        spr_u00B6_ = new sprwrr(sprqyy.spr_u2156__u201C_("oQ}KxDnQ"), 3, sprosq.spr_u2156__u201C_(".v\u001cl\u0019c\u000fv"), 3);
        spr_u201D_ = new sprwrr(sprqyy.spr_u2156__u201C_("LrLhL}I"), 4, sprosq.spr_u2156__u201C_("K\u0013k\tk\u001cn"), 4);
        sprwrr[] sprwrrArray = new sprwrr[5];
        sprwrrArray[0] = spr_u2031_;
        sprwrrArray[1] = spr_u203C_;
        sprwrrArray[2] = spr_u2018_;
        sprwrrArray[3] = spr_u00B6_;
        sprwrrArray[4] = spr_u201D_;
        spr_u201C_ = sprwrrArray;
    }

    private sprwrr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprwrr[] values() {
        return (sprwrr[])spr_u201C_.clone();
    }

    public static sprwrr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprwrr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }
}

