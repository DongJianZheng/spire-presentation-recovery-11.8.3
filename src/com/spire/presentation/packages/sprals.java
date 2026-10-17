/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdlca
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjgba
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdlca;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjgba;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprals
extends recovery.build.EnumBase<sprals> {
    public static final /* enum */ sprals spr_u00A9_;
    private static final /* synthetic */ sprals[] spr_u2019_;
    public static final /* enum */ sprals spr_u00B6_;
    public static final /* enum */ sprals spr_u201C_;
    public static final /* enum */ sprals spr_u2018_;
    public static final /* enum */ sprals spr_u2020_;
    private String spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprals spr_u201D_;
    public static final /* enum */ sprals spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    private sprals(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        spr_u00B6_ = new sprals(sprdlca.spr_u2156__u201C_("ZxX|KqJ"), 0, "Default", -1);
        spr_u2018_ = new sprals(sprjgba.spr_u2156__u201C_("S\\SV"), 1, sprdlca.spr_u2156__u201C_("sqS{"), 0);
        spr_u201C_ = new sprals(sprjgba.spr_u2156__u201C_("GOZ\\]Z_XL\\AO\\JLUV\\W"), 2, sprdlca.spr_u2156__u201C_("JOw\\pZrXA|lOqJAu{\\z"), 1);
        spr_u2031_ = new sprals(sprjgba.spr_u2156__u201C_("@IV\\_I[BROARD"), 3, sprdlca.spr_u2156__u201C_("MI{\\rIvb_OlRi"), 2);
        spr_u00A9_ = new sprals(sprjgba.spr_u2156__u201C_("WTRP\\SW"), 4, sprdlca.spr_u2156__u201C_("ZT\u007fPqSz"), 3);
        spr_u2020_ = new sprals(sprjgba.spr_u2156__u201C_("RE\\_"), 5, sprdlca.spr_u2156__u201C_("rh\\r"), 4);
        spr_u201D_ = new sprals(sprjgba.spr_u2156__u201C_("\\AO\\JLUV\\W"), 6, sprdlca.spr_u2156__u201C_("|lOqJAu{\\z"), 5);
        sprals[] spralsArray = new sprals[7];
        spralsArray[0] = spr_u00B6_;
        spralsArray[1] = spr_u2018_;
        spralsArray[2] = spr_u201C_;
        spralsArray[3] = spr_u2031_;
        spralsArray[4] = spr_u00A9_;
        spralsArray[5] = spr_u2020_;
        spralsArray[6] = spr_u201D_;
        spr_u2019_ = spralsArray;
    }

    public static sprals spr_u252A__u2557_(long value) {
        int a;
        sprals[] a2 = sprals.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprjgba.spr_u2156__u201C_("S|={|ex3i{t`=`d~\u007f|q|zjIjmv"));
    }

    public static sprals valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprals.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public static sprals[] values() {
        return (sprals[])spr_u2019_.clone();
    }
}

