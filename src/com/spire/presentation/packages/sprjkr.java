/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.SaveToPdfOption
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprvwja
 */
package com.spire.presentation.packages;

import com.spire.presentation.SaveToPdfOption;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprvwja;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjkr
extends recovery.build.EnumBase<sprjkr> {
    public static final /* enum */ sprjkr spr_u2122_;
    public static final /* enum */ sprjkr spr_u2021_;
    private int spr_u2022_;
    public static final /* enum */ sprjkr spr_u00AE_;
    private static final /* synthetic */ sprjkr[] spr_u00A9_;
    public static final /* enum */ sprjkr spr_u2019_;
    private String spr_u00B6_;
    public static final /* enum */ sprjkr spr_u201C_;
    public static final /* enum */ sprjkr spr_u2018_;
    public static final /* enum */ sprjkr spr_u2020_;
    public static final /* enum */ sprjkr spr_u2026_;
    public static final /* enum */ sprjkr spr_u203C_;
    public static final /* enum */ sprjkr spr_u201D_;
    public static final /* enum */ sprjkr spr_u2031_;

    public static sprjkr[] values() {
        return (sprjkr[])spr_u00A9_.clone();
    }

    public static sprjkr spr_u2524__u253F_(long value) {
        int a;
        sprjkr[] a2 = sprjkr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(SaveToPdfOption.spr_u2156__u201C_("\u000b\u0001e\u0006$\u0018 N1\u0006,\u001de+)\u000b(\u000b+\u001a\u0011\u00175\u000b"));
    }

    public static sprjkr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjkr.class, name);
    }

    static {
        spr_u2018_ = new sprjkr(sprvwja.spr_u2156__u201C_("\u0003-\u0003'"), 0, SaveToPdfOption.spr_u2156__u201C_("\u000b\u0001+\u000b"), -1);
        spr_u2031_ = new sprjkr(sprvwja.spr_u2156__u201C_("#\u0001."), 1, SaveToPdfOption.spr_u2156__u201C_("/)\u0002"), 0);
        spr_u201C_ = new sprjkr(sprvwja.spr_u2156__u201C_("#\u001e1\u00041\u0019#\u00036"), 2, SaveToPdfOption.spr_u2156__u201C_("/6\u001d,\u001d1\u000f+\u001a"), 1);
        spr_u2020_ = new sprjkr(sprvwja.spr_u2156__u201C_("\t-\u000e7\u0000'\u00036"), 3, SaveToPdfOption.spr_u2156__u201C_("\u0001\u0001&\u001b(\u000b+\u001a"), 2);
        spr_u2021_ = new sprjkr(sprvwja.spr_u2156__u201C_("\u0003-\t'"), 4, SaveToPdfOption.spr_u2156__u201C_("\u000b\u0001!\u000b"), 3);
        spr_u203C_ = new sprjkr(sprvwja.spr_u2156__u201C_(",\u0002,\u0012#\u001e1\u00041\u0019#\u00036"), 5, SaveToPdfOption.spr_u2156__u201C_(" *\u0000\u001a/6\u001d,\u001d1\u000f+\u001a"), 4);
        spr_u2026_ = new sprjkr(sprvwja.spr_u2156__u201C_("\u0003-\u0003=\u0003-\u001f/\f."), 6, SaveToPdfOption.spr_u2156__u201C_("\u000b\u0001+1\u000b\u00017\u0003$\u0002"), 5);
        spr_u2122_ = new sprjkr(sprvwja.spr_u2156__u201C_("\u0003-\u001f/\f."), 7, "Normal", 6);
        spr_u00AE_ = new sprjkr(SaveToPdfOption.spr_u2156__u201C_(">\u0004<\u0000 \u00111\u0011<\u0004 \u0016'\u0011'\n "), 8, sprvwja.spr_u2156__u201C_("2,\u0010(\f9=\u0019\u0010,\f>\u000b9\u000b\"\f"), 7);
        spr_u201D_ = new sprjkr(SaveToPdfOption.spr_u2156__u201C_("\u0015<\u0000=\u0000 \u0011/\u0011'\n "), 9, sprvwja.spr_u2156__u201C_("\u001d\u0010(\u0011(\f9\u00039\u000b\"\f"), 8);
        spr_u2019_ = new sprjkr(SaveToPdfOption.spr_u2156__u201C_("\u0016'\u0007\"\f \u00021\u0011<\u0004 \u0016'\u0011'\n "), 10, sprvwja.spr_u2156__u201C_("\u001e\u000b/\u000e$\f*=\u0019\u0010,\f>\u000b9\u000b\"\f"), 9);
        sprjkr[] sprjkrArray = new sprjkr[11];
        sprjkrArray[0] = spr_u2018_;
        sprjkrArray[1] = spr_u2031_;
        sprjkrArray[2] = spr_u201C_;
        sprjkrArray[3] = spr_u2020_;
        sprjkrArray[4] = spr_u2021_;
        sprjkrArray[5] = spr_u203C_;
        sprjkrArray[6] = spr_u2026_;
        sprjkrArray[7] = spr_u2122_;
        sprjkrArray[8] = spr_u00AE_;
        sprjkrArray[9] = spr_u201D_;
        sprjkrArray[10] = spr_u2019_;
        spr_u00A9_ = sprjkrArray;
    }

    public int spr_u2540_() {
        return this.spr_u2022_;
    }

    private sprjkr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u2022_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }
}

