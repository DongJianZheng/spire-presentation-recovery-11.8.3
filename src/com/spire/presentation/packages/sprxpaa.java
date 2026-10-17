/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprndo
 *  com.spire.presentation.packages.sprtar
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprndo;
import com.spire.presentation.packages.sprtar;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprxpaa
extends recovery.build.EnumBase<sprxpaa> {
    private int spr_u2020_;
    public static final /* enum */ sprxpaa spr_u2026_;
    public static final /* enum */ sprxpaa spr_u203C_;
    private static final /* synthetic */ sprxpaa[] spr_u201D_;
    private String spr_u2031_;

    public static sprxpaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprxpaa.class, name);
    }

    public static sprxpaa[] values() {
        return (sprxpaa[])spr_u201D_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    public static sprxpaa spr_u215A__u25A4_(long value) {
        int a;
        sprxpaa[] a2 = sprxpaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprndo.spr_u2156__u201C_("(NFI\u0007W\u0003\u0001\u0012I\u000fRFR\u0012S\u000fO\u0001`\nH\u0001O\u000bD\bU"));
    }

    static {
        spr_u203C_ = new sprxpaa(sprtar.spr_u2156__u201C_("KeIlNtJ"), 0, sprndo.spr_u2156__u201C_("e\u0003G\n@\u0012D"), 0);
        spr_u2026_ = new sprxpaa(sprtar.spr_u2156__u201C_("n@nJ"), 1, sprndo.spr_u2156__u201C_("(N\bD"), 254);
        sprxpaa[] sprxpaaArray = new sprxpaa[2];
        sprxpaaArray[0] = spr_u203C_;
        sprxpaaArray[1] = spr_u2026_;
        spr_u201D_ = sprxpaaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    private sprxpaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2020_ = value;
    }
}

