/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.spruoo
 *  com.spire.presentation.packages.spryio
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spruoo;
import com.spire.presentation.packages.spryio;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprwpba
extends recovery.build.EnumBase<sprwpba> {
    public static final /* enum */ sprwpba spr_u2019_;
    public static final /* enum */ sprwpba spr_u00B6_;
    private String spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprwpba spr_u2020_;
    public static final /* enum */ sprwpba spr_u2026_;
    public static final /* enum */ sprwpba spr_u203C_;
    private static final /* synthetic */ sprwpba[] spr_u201D_;
    public static final /* enum */ sprwpba spr_u2031_;

    private sprwpba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2018_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprwpba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprwpba.class, name);
    }

    public static sprwpba spr_u232B__u3027_(long value) {
        int a;
        sprwpba[] a2 = sprwpba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spruoo.spr_u2156__u201C_("hi\u0006nGpC&RnOu\u0006uRtOhAGJoAhKcHr"));
    }

    public static sprwpba[] values() {
        return (sprwpba[])spr_u201D_.clone();
    }

    static {
        spr_u2020_ = new sprwpba(spryio.spr_u2156__u201C_("o:m6"), 0, spruoo.spr_u2156__u201C_("joHc"), 0);
        spr_u2026_ = new sprwpba(spryio.spr_u2156__u201C_("?j=f,t:w;|>b!h6q "), 1, spruoo.spr_u2156__u201C_("JOhCYqoRnyKGtMcTu"), 1);
        spr_u203C_ = new sprwpba(spryio.spr_u2156__u201C_("n2q8f!"), 2, spruoo.spr_u2156__u201C_("kgTmCt"), 2);
        spr_u00B6_ = new sprwpba(spryio.spr_u2156__u201C_("m<m6"), 3, spruoo.spr_u2156__u201C_("hiHc"), 3);
        spr_u2031_ = new sprwpba(spryio.spr_u2156__u201C_("p>l<w;"), 4, spruoo.spr_u2156__u201C_("ukIiRn"), 4);
        spr_u2019_ = new sprwpba(spryio.spr_u2156__u201C_(" n<l'k,t:w;|>b!h6q "), 5, spruoo.spr_u2156__u201C_("UKiIrNYqoRnyKGtMcTu"), 5);
        sprwpba[] sprwpbaArray = new sprwpba[6];
        sprwpbaArray[0] = spr_u2020_;
        sprwpbaArray[1] = spr_u2026_;
        sprwpbaArray[2] = spr_u203C_;
        sprwpbaArray[3] = spr_u00B6_;
        sprwpbaArray[4] = spr_u2031_;
        sprwpbaArray[5] = spr_u2019_;
        spr_u201D_ = sprwpbaArray;
    }
}

