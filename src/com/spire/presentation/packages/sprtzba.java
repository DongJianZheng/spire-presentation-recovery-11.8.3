/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprnyn
 *  com.spire.presentation.packages.sprwkh
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprnyn;
import com.spire.presentation.packages.sprwkh;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtzba
extends recovery.build.EnumBase<sprtzba> {
    private int spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ sprtzba spr_u2020_;
    public static final /* enum */ sprtzba spr_u2026_;
    public static final /* enum */ sprtzba spr_u203C_;
    private static final /* synthetic */ sprtzba[] spr_u201D_;
    public static final /* enum */ sprtzba spr_u2031_;

    public static sprtzba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtzba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    private sprtzba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201C_ = value;
    }

    public static sprtzba[] values() {
        return (sprtzba[])spr_u201D_.clone();
    }

    static {
        spr_u2031_ = new sprtzba(sprnyn.spr_u2156__u201C_("O\"Y=X+^+H"), 0, sprwkh.spr_u2156__u201C_("m4[+Z=\\=J"), 0);
        spr_u2026_ = new sprtzba(sprnyn.spr_u2156__u201C_("\\+^-I X1_:M-G+H"), 1, sprwkh.spr_u2156__u201C_("~=\\;K6Z\u0007},O;E=J"), 1);
        spr_u203C_ = new sprtzba(sprnyn.spr_u2156__u201C_("_:M-G+H"), 2, sprwkh.spr_u2156__u201C_("},O;E=J"), 2);
        spr_u2020_ = new sprtzba(sprnyn.spr_u2156__u201C_("=X/B*M<H"), 3, sprwkh.spr_u2156__u201C_("\u000bZ9@<O*J"), 3);
        sprtzba[] sprtzbaArray = new sprtzba[4];
        sprtzbaArray[0] = spr_u2031_;
        sprtzbaArray[1] = spr_u2026_;
        sprtzbaArray[2] = spr_u203C_;
        sprtzbaArray[3] = spr_u2020_;
        spr_u201D_ = sprtzbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static sprtzba spr_u251E__u3028_(int value) {
        int a;
        sprtzba[] a2 = sprtzba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprnyn.spr_u2156__u201C_(" cNd\u000fz\u000b,\u001ad\u0007\u007fN\u007f\u0017a\fc\u0002c\tu:u\u001ei"));
    }
}

