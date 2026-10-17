/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spraxo
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprvzy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spraxo;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprvzy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjhba
extends recovery.build.EnumBase<sprjhba> {
    public static final /* enum */ sprjhba spr_u201C_;
    public static final /* enum */ sprjhba spr_u2018_;
    private String spr_u2020_;
    private static final /* synthetic */ sprjhba[] spr_u2026_;
    public static final /* enum */ sprjhba spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprjhba spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprjhba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjhba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    static {
        spr_u2018_ = new sprjhba(sprvzy.spr_u2156__u201C_("MaMk"), 0, spraxo.spr_u2156__u201C_("Q:q0"), 0);
        spr_u201C_ = new sprjhba(sprvzy.spr_u2156__u201C_("IaJ`\\lFxFb"), 1, spraxo.spr_u2156__u201C_("U:v;@\u0017z#z9"), 0);
        spr_u2031_ = new sprjhba(sprvzy.spr_u2156__u201C_("IaJ`\\cJzF|"), 2, spraxo.spr_u2156__u201C_("U:v;@\u0018v!z'"), 1);
        spr_u203C_ = new sprjhba(sprvzy.spr_u2156__u201C_("IaJ`\\|L{Mj"), 3, spraxo.spr_u2156__u201C_("U:v;@\u0007p q1"), 2);
        sprjhba[] sprjhbaArray = new sprjhba[4];
        sprjhbaArray[0] = spr_u2018_;
        sprjhbaArray[1] = spr_u201C_;
        sprjhbaArray[2] = spr_u2031_;
        sprjhbaArray[3] = spr_u203C_;
        spr_u2026_ = sprjhbaArray;
    }

    private sprjhba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprjhba[] values() {
        return (sprjhba[])spr_u2026_.clone();
    }

    public static sprjhba spr_u2109__u322E__u20DE_(long value) {
        int a;
        sprjhba[] a2 = sprjhba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprvzy.spr_u2156__u201C_("MA#FbXf\u000ewFj]#]w\\j@dooGd@nKmZ"));
    }
}

