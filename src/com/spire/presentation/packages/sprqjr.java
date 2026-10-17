/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprdqz
 *  com.spire.presentation.packages.sprsph
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprdqz;
import com.spire.presentation.packages.sprsph;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
final class sprqjr
extends recovery.build.EnumBase<sprqjr> {
    public static final /* enum */ sprqjr spr_u00B6_;
    public static final /* enum */ sprqjr spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprqjr spr_u2020_;
    public static final /* enum */ sprqjr spr_u2026_;
    private static final /* synthetic */ sprqjr[] spr_u203C_;
    public static final /* enum */ sprqjr spr_u201D_;
    private String spr_u2031_;

    public static sprqjr[] values() {
        return (sprqjr[])spr_u203C_.clone();
    }

    public static sprqjr spr_u2531__u253E_(long value) {
        int a;
        sprqjr[] a2 = sprqjr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprsph.spr_u2156__u201C_(":'T \u0015>\u0011h\u0000 \u001d;T;\r%\u0016'\u0018'\u00131 1\u0004-"));
    }

    static {
        spr_u201C_ = new sprqjr(sprdqz.spr_u2156__u201C_("\u0014B\u000eE\u0019I"), 0, sprsph.spr_u2156__u201C_("=&\u0007!\u0010-"), 0);
        spr_u2026_ = new sprqjr(sprdqz.spr_u2156__u201C_("\u0011I\u001bX"), 1, "Left", 1);
        spr_u00B6_ = new sprqjr(sprsph.spr_u2156__u201C_("\u001a=\u000f<\u001c"), 2, "Right", 16);
        spr_u201D_ = new sprqjr(sprdqz.spr_u2156__u201C_("\u001fC\tX\u0012A"), 3, "Bottom", 256);
        spr_u2020_ = new sprqjr(sprsph.spr_u2156__u201C_("\u001c;\u0018"), 4, "Top", 4096);
        sprqjr[] sprqjrArray = new sprqjr[5];
        sprqjrArray[0] = spr_u201C_;
        sprqjrArray[1] = spr_u2026_;
        sprqjrArray[2] = spr_u00B6_;
        sprqjrArray[3] = spr_u201D_;
        sprqjrArray[4] = spr_u2020_;
        spr_u203C_ = sprqjrArray;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    private sprqjr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprqjr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprqjr.class, name);
    }

    public static /* synthetic */ int spr_u00A9__u253E_(sprqjr x0) {
        return x0.spr_u2018_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }
}
