/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjth
 *  com.spire.presentation.packages.sprqzz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjth;
import com.spire.presentation.packages.sprqzz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjsca
extends recovery.build.EnumBase<sprjsca> {
    private String spr_u203C_;
    private static final /* synthetic */ sprjsca[] spr_u201D_;
    public static final /* enum */ sprjsca NONE = new sprjsca(sprjth.spr_u2156__u201C_("EbEh"), 0, sprqzz.spr_u2156__u201C_("\u0017\u00007\n"), -1);
    public static final /* enum */ sprjsca AUDIO_CD;
    public static final /* enum */ sprjsca WAV_AUDIO_FILE;
    public static final /* enum */ sprjsca AUDIO_FILE;
    private int spr_u2031_;

    private sprjsca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprjsca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjsca.class, name);
    }

    static {
        AUDIO_FILE = new sprjsca(sprjth.spr_u2156__u201C_("JxOdDrMdGh"), 1, sprqzz.spr_u2156__u201C_("\u0018\u001a=\u000660\u001f\u00065\n"), 0);
        WAV_AUDIO_FILE = new sprjsca(sprjth.spr_u2156__u201C_("\\l]rJxOdDrMdGh"), 2, sprqzz.spr_u2156__u201C_("\u000e\u000e/0\u0018\u001a=\u000660\u001f\u00065\n"), 1);
        AUDIO_CD = new sprjsca(sprjth.spr_u2156__u201C_("JxOdDrHi"), 3, sprqzz.spr_u2156__u201C_("\u0018\u001a=\u000660\u001a+"), 2);
        sprjsca[] sprjscaArray = new sprjsca[4];
        sprjscaArray[0] = NONE;
        sprjscaArray[1] = AUDIO_FILE;
        sprjscaArray[2] = WAV_AUDIO_FILE;
        sprjscaArray[3] = AUDIO_CD;
        spr_u201D_ = sprjscaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public void spr_u2503__u00AC_(String name) {
        this.spr_u203C_ = name;
    }

    public static sprjsca[] values() {
        return (sprjsca[])spr_u201D_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public void spr_u224C__u252C_(int value) {
        this.spr_u2031_ = value;
    }

    public static sprjsca spr_u322D__u20DF__u2157_(long value) {
        int a;
        sprjsca[] a2 = sprjsca.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprjth.spr_u2156__u201C_("EB+Ej[n\r\u007fEb^+l~IbB_T{H"));
    }
}

