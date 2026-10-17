/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbdd
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprpgp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbdd;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprpgp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhdba
extends recovery.build.EnumBase<sprhdba> {
    private static final /* synthetic */ sprhdba[] spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ sprhdba spr_u2020_;
    private byte spr_u2026_;
    public static final /* enum */ sprhdba spr_u203C_;
    public static final /* enum */ sprhdba spr_u201D_;
    public static final /* enum */ sprhdba spr_u2031_;

    public static sprhdba[] values() {
        return (sprhdba[])spr_u201C_.clone();
    }

    private sprhdba(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprhdba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhdba.class, name);
    }

    static {
        spr_u2031_ = new sprhdba(sprpgp.spr_u2156__u201C_("|\b|\u0002"), (int)0, sprbdd.spr_u2156__u201C_("\n\u000b*\u0001"), (byte)0);
        spr_u203C_ = new sprhdba(sprpgp.spr_u2156__u201C_("\u0014z\b`\u0013"), 1, sprbdd.spr_u2156__u201C_("7,\u000b6\u0010"), (byte)0);
        spr_u2020_ = new sprhdba(sprpgp.spr_u2156__u201C_("\u007f\u0002v\u000eg\n"), 2, sprbdd.spr_u2156__u201C_("\t\u0001 \r1\t"), (byte)1);
        spr_u201D_ = new sprhdba(sprpgp.spr_u2156__u201C_("~\b|\u0000"), 3, sprbdd.spr_u2156__u201C_("\b\u000b*\u0003"), (byte)2);
        sprhdba[] sprhdbaArray = new sprhdba[4];
        sprhdbaArray[0] = spr_u2031_;
        sprhdbaArray[1] = spr_u203C_;
        sprhdbaArray[2] = spr_u2020_;
        sprhdbaArray[3] = spr_u201D_;
        spr_u201C_ = sprhdbaArray;
    }

    public static sprhdba spr_u3004__u322D__u20DF_(long value) {
        int a;
        sprhdba[] a2 = sprhdba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprpgp.spr_u2156__u201C_("|(\u0012/S1WgF/[4\u00124F5[)U\u0006^.U)_\"\\3"));
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public byte spr_u2540_() {
        return this.spr_u2026_;
    }
}
