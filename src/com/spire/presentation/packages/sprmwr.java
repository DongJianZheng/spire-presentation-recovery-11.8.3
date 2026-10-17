/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprtpia
 *  com.spire.presentation.packages.spryae
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprtpia;
import com.spire.presentation.packages.spryae;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmwr
extends recovery.build.EnumBase<sprmwr> {
    public static final /* enum */ sprmwr spr_u00A9_;
    public static final /* enum */ sprmwr spr_u2019_;
    public static final /* enum */ sprmwr spr_u00B6_;
    private int spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ sprmwr spr_u2020_;
    public static final /* enum */ sprmwr spr_u2026_;
    private static final /* synthetic */ sprmwr[] spr_u203C_;
    public static final /* enum */ sprmwr spr_u201D_;
    public static final /* enum */ sprmwr spr_u2031_;

    static {
        spr_u2026_ = new sprmwr(spryae.spr_u2156__u201C_("\u000e\u001c\u0004\r"), 0, "Left", 0);
        spr_u201D_ = new sprmwr(sprtpia.spr_u2156__u201C_("EzHkCm"), 1, spryae.spr_u2156__u201C_("\u0001<,-'+"), 1);
        spr_u2020_ = new sprmwr(sprtpia.spr_u2156__u201C_("mOxNk"), 2, "Right", 2);
        spr_u00B6_ = new sprmwr(spryae.spr_u2156__u201C_("\u0013\u0017\n\u0016\u0010\u0004\u0010\u0007\u001d"), 3, sprtpia.spr_u2156__u201C_("usLrV`Vc["), 3);
        spr_u2031_ = new sprmwr(spryae.spr_u2156__u201C_("\u001d\u000b\n\u0016\u000b\u000b\u001b\u0017\r\u0007\u001d"), 4, sprtpia.spr_u2156__u201C_("{oLrMo]sKc["), 4);
        spr_u2019_ = new sprmwr(spryae.spr_u2156__u201C_("\u0013\u0017\n\u0016\u0010\u0004\u0010\u0007\u001d\u001d\u0015\r\u000e"), 5, sprtpia.spr_u2156__u201C_("usLrV`Vc[YsiH"), 5);
        spr_u00A9_ = new sprmwr(spryae.spr_u2156__u201C_("\u0016\u0011\u0003\u0010\u001d\u001d\u000b\n\u0016\u000b\u000b\u001b\u0017\r\u0007\u001d"), 6, sprtpia.spr_u2156__u201C_("RWgVY{oLrMo]sKc["), 6);
        sprmwr[] sprmwrArray = new sprmwr[7];
        sprmwrArray[0] = spr_u2026_;
        sprmwrArray[1] = spr_u201D_;
        sprmwrArray[2] = spr_u2020_;
        sprmwrArray[3] = spr_u00B6_;
        sprmwrArray[4] = spr_u2031_;
        sprmwrArray[5] = spr_u2019_;
        sprmwrArray[6] = spr_u00A9_;
        spr_u203C_ = sprmwrArray;
    }

    public static sprmwr[] values() {
        return (sprmwr[])spr_u203C_.clone();
    }

    private sprmwr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201C_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static sprmwr spr_u2121__u2544_(long value) {
        int a;
        sprmwr[] a2 = sprmwr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spryae.spr_u2156__u201C_("\f6b1#/'y61+*b*6++7%\u0018.0%7/<,-"));
    }

    public static sprmwr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmwr.class, name);
    }
}

