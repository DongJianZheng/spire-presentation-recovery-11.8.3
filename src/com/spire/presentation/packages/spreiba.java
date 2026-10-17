/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprawba
 *  com.spire.presentation.packages.sprdlg
 *  com.spire.presentation.packages.sprdmia
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprawba;
import com.spire.presentation.packages.sprdlg;
import com.spire.presentation.packages.sprdmia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spreiba
extends recovery.build.EnumBase<spreiba> {
    public static final /* enum */ spreiba spr_u2019_;
    public static final /* enum */ spreiba spr_u00B6_;
    private byte spr_u201C_;
    public static final /* enum */ spreiba spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ spreiba spr_u2026_;
    private static final /* synthetic */ spreiba[] spr_u203C_;
    public static final /* enum */ spreiba spr_u201D_;
    public static final /* enum */ spreiba spr_u2031_;

    public static spreiba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spreiba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    private spreiba(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201C_ = value;
    }

    static {
        spr_u00B6_ = new spreiba(sprawba.spr_u2156__u201C_("?.?$"), (int)0, sprdlg.spr_u2156__u201C_("\\i|c"), (byte)0);
        spr_u2026_ = new spreiba(sprawba.spr_u2156__u201C_("%38 ?&=$"), (int)1, sprdlg.spr_u2156__u201C_("Ft{g|a~c"), (byte)1);
        spr_u2031_ = new spreiba(sprawba.spr_u2156__u201C_("2%$0-%)"), (int)2, sprdlg.spr_u2156__u201C_("Ufcsjfn"), (byte)2);
        spr_u201D_ = new spreiba(sprawba.spr_u2156__u201C_("%8 <.?%"), (int)3, sprdlg.spr_u2156__u201C_("B{g\u007fi|b"), (byte)3);
        spr_u2018_ = new spreiba(sprawba.spr_u2156__u201C_(">70-"), (int)4, sprdlg.spr_u2156__u201C_("]psj"), (byte)4);
        spr_u2019_ = new spreiba(sprawba.spr_u2156__u201C_(">14/"), (int)5, sprdlg.spr_u2156__u201C_("]vwh"), (byte)5);
        spreiba[] spreibaArray = new spreiba[6];
        spreibaArray[0] = spr_u00B6_;
        spreibaArray[1] = spr_u2026_;
        spreibaArray[2] = spr_u2031_;
        spreibaArray[3] = spr_u201D_;
        spreibaArray[4] = spr_u2018_;
        spreibaArray[5] = spr_u2019_;
        spr_u203C_ = spreibaArray;
    }

    public byte spr_u2540_() {
        return this.spr_u201C_;
    }

    public static spreiba spr_u2327__u322D__u20DF_(long value) {
        int a;
        spreiba[] a2 = spreiba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprawba.spr_u2156__u201C_("?\u000eQ\t\u0010\u0017\u0014A\u0005\t\u0018\u0012Q\u0012\u0005\u0013\u0018\u000f\u0016 \u001d\b\u0016\u000f\u001c\u0004\u001f\u0015"));
    }

    public static spreiba[] values() {
        return (spreiba[])spr_u203C_.clone();
    }
}
