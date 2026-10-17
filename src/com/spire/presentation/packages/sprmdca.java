/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcmn
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprito
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcmn;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprito;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprmdca
extends recovery.build.EnumBase<sprmdca> {
    public static final /* enum */ sprmdca spr_u201C_;
    public static final /* enum */ sprmdca spr_u2018_;
    public static final /* enum */ sprmdca spr_u2020_;
    private int spr_u2026_;
    private static final /* synthetic */ sprmdca[] spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprmdca spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprmdca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprmdca.class, name);
    }

    private sprmdca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprmdca spr_u2589__u3027_(int value) {
        int a;
        sprmdca[] a2 = sprmdca.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprcmn.spr_u2156__u201C_("\u0014|z{;e?3.{3`z`#~8|6|=j\u000ej*v"));
    }

    static {
        spr_u2018_ = new sprmdca(sprito.spr_u2156__u201C_("F\u001eD\u001aW\u0017V"), 0, "Default", 0);
        spr_u2031_ = new sprmdca(sprcmn.spr_u2156__u201C_("G\u0013G\u0016V"), 1, "Title", 1);
        spr_u2020_ = new sprmdca(sprito.spr_u2156__u201C_("\u0019M\u001f["), 2, sprcmn.spr_u2156__u201C_("\u0018|>j"), 2);
        spr_u201C_ = new sprmdca(sprito.spr_u2156__u201C_("M\u000fJ\u001eP"), 3, sprcmn.spr_u2156__u201C_("\\.{?a"), 3);
        sprmdca[] sprmdcaArray = new sprmdca[4];
        sprmdcaArray[0] = spr_u2018_;
        sprmdcaArray[1] = spr_u2031_;
        sprmdcaArray[2] = spr_u2020_;
        sprmdcaArray[3] = spr_u201C_;
        spr_u203C_ = sprmdcaArray;
    }

    public static sprmdca[] values() {
        return (sprmdca[])spr_u203C_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }
}

