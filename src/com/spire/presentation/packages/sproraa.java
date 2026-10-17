/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdgb
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprzbp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdgb;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprzbp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sproraa
extends recovery.build.EnumBase<sproraa> {
    public static final /* enum */ sproraa spr_u00AE_;
    public static final /* enum */ sproraa spr_u00A9_;
    public static final /* enum */ sproraa spr_u2019_;
    private static final /* synthetic */ sproraa[] spr_u00B6_;
    public static final /* enum */ sproraa spr_u201C_;
    private String spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sproraa spr_u2026_;
    public static final /* enum */ sproraa spr_u203C_;
    public static final /* enum */ sproraa spr_u201D_;
    public static final /* enum */ sproraa spr_u2031_;

    private sproraa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2020_ = value;
    }

    public static sproraa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sproraa.class, name);
    }

    public static sproraa[] values() {
        return (sproraa[])spr_u00B6_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static sproraa spr_u25A9__u25A2_(long value) {
        int a;
        sproraa[] a2 = sproraa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprdgb.spr_u2156__u201C_("rc\u001cd]zY,HdU\u007f\u001c\u007fH~Ub[MPe[bQiRx"));
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    static {
        spr_u2019_ = new sproraa(sprzbp.spr_u2156__u201C_("A\u007fVbV"), 0, sprdgb.spr_u2156__u201C_("IN~S~"), 0);
        spr_u203C_ = new sproraa(sprzbp.spr_u2156__u201C_("QcOcKzJ"), 1, sprdgb.spr_u2156__u201C_("YRgRcKb"), 1);
        spr_u201D_ = new sproraa(sprzbp.spr_u2156__u201C_("A`B"), 2, sprdgb.spr_u2156__u201C_("IQj"), 2);
        spr_u00AE_ = new sproraa(sprzbp.spr_u2156__u201C_("S`B"), 3, sprdgb.spr_u2156__u201C_("[Qj"), 3);
        spr_u2031_ = new sproraa(sprzbp.spr_u2156__u201C_("}MnP"), 4, sprdgb.spr_u2156__u201C_("le_x"), 4);
        spr_u201C_ = new sproraa(sprzbp.spr_u2156__u201C_("gThC"), 5, sprdgb.spr_u2156__u201C_("v|Yk"), 5);
        spr_u2026_ = new sproraa(sprzbp.spr_u2156__u201C_("TcC"), 6, sprdgb.spr_u2156__u201C_("\\Rk"), 6);
        spr_u00A9_ = new sproraa(sprzbp.spr_u2156__u201C_("@dF"), 7, sprdgb.spr_u2156__u201C_("HUn"), 7);
        sproraa[] sproraaArray = new sproraa[8];
        sproraaArray[0] = spr_u2019_;
        sproraaArray[1] = spr_u203C_;
        sproraaArray[2] = spr_u201D_;
        sproraaArray[3] = spr_u00AE_;
        sproraaArray[4] = spr_u2031_;
        sproraaArray[5] = spr_u201C_;
        sproraaArray[6] = spr_u2026_;
        sproraaArray[7] = spr_u00A9_;
        spr_u00B6_ = sproraaArray;
    }
}

