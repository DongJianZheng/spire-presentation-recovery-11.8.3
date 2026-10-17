/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprhbga
 *  com.spire.presentation.packages.sprpaia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprhbga;
import com.spire.presentation.packages.sprpaia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sproaba
extends recovery.build.EnumBase<sproaba> {
    private static final /* synthetic */ sproaba[] spr_u2018_;
    public static final /* enum */ sproaba spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sproaba spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sproaba spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    private sproaba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        spr_u203C_ = new sproaba(sprhbga.spr_u2156__u201C_(").<4%:<2+$;8)7-"), 0, sprpaia.spr_u2156__u201C_("=\u000f\b\u0015\u0011\u001b\b\u0013\u001f%/\u0019\u001d\u0016\u0019"), 0);
        spr_u2020_ = new sproaba(sprhbga.spr_u2156__u201C_("8)/-<')1$;8)7-"), 1, sprpaia.spr_u2156__u201C_("9\u001d\u000e\u0019\u001d\u0013\b\u0005%/\u0019\u001d\u0016\u0019"), 1);
        spr_u2031_ = new sproaba(sprhbga.spr_u2156__u201C_("/!6-$;8)7-"), 2, sprpaia.spr_u2156__u201C_(".\u0015\u0017\u0019%/\u0019\u001d\u0016\u0019"), 2);
        sproaba[] sproabaArray = new sproaba[3];
        sproabaArray[0] = spr_u203C_;
        sproabaArray[1] = spr_u2020_;
        sproabaArray[2] = spr_u2031_;
        spr_u2018_ = sproabaArray;
    }

    public static sproaba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sproaba.class, name);
    }

    public static sproaba[] values() {
        return (sproaba[])spr_u2018_.clone();
    }
}

