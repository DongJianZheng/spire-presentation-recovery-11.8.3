/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprufba
 *  com.spire.presentation.packages.spruvy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprufba;
import com.spire.presentation.packages.spruvy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprrfr
extends recovery.build.EnumBase<sprrfr> {
    public static final /* enum */ sprrfr spr_u2019_ = new sprrfr(sprufba.spr_u2156__u201C_("\u0007N\n"), 0, spruvy.spr_u2156__u201C_("fKK"), 0);
    private int spr_u00B6_;
    public static final /* enum */ sprrfr spr_u201C_;
    public static final /* enum */ sprrfr spr_u2018_;
    private static final /* synthetic */ sprrfr[] spr_u2020_;
    public static final /* enum */ sprrfr spr_u2026_;
    public static final /* enum */ sprrfr spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprrfr spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprrfr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprrfr.class, name);
    }

    public static sprrfr spr_u2547__u253A_(long value) {
        int a;
        sprrfr[] a2 = sprrfr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spruvy.spr_u2156__u201C_("iH\u0007OFQB\u0007SONT\u0007T^JEHKH@^s^WB"));
    }

    static {
        spr_u2026_ = new sprrfr(sprufba.spr_u2156__u201C_("@\u0007A\rE\u0014M\u0013L\u0002"), 1, spruvy.spr_u2156__u201C_("eFDL@UHRIC"), 1);
        spr_u2018_ = new sprrfr(sprufba.spr_u2156__u201C_("\u0015W\u0004]\u0015J\u0007R\u0003"), 2, spruvy.spr_u2156__u201C_("tRExtOFWB"), 2);
        spr_u201C_ = new sprrfr(sprufba.spr_u2156__u201C_("\tN\u0003]\u0005J\u0007P\u0012]\u0003N\u0003O\u0003L\u0012"), 3, spruvy.spr_u2156__u201C_("hKBxdOFUSxbKBJBIS"), 3);
        spr_u2031_ = new sprrfr(sprufba.spr_u2156__u201C_("V\u0003Z\u0012]\u0003N\u0003O\u0003L\u0012"), 4, spruvy.spr_u2156__u201C_("sB_SxbKBJBIS"), 4);
        spr_u203C_ = new sprrfr(sprufba.spr_u2156__u201C_("\u0001P\u0007R\u000eK\u0005]\u0003N\u0003O\u0003L\u0012"), 5, spruvy.spr_u2156__u201C_("`UFWONDxbKBJBIS"), 5);
        sprrfr[] sprrfrArray = new sprrfr[6];
        sprrfrArray[0] = spr_u2019_;
        sprrfrArray[1] = spr_u2026_;
        sprrfrArray[2] = spr_u2018_;
        sprrfrArray[3] = spr_u201C_;
        sprrfrArray[4] = spr_u2031_;
        sprrfrArray[5] = spr_u203C_;
        spr_u2020_ = sprrfrArray;
    }

    public int spr_u2540_() {
        return this.spr_u00B6_;
    }

    public static sprrfr[] values() {
        return (sprrfr[])spr_u2020_.clone();
    }

    private sprrfr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u00B6_ = value;
    }
}

