/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spravy
 *  com.spire.presentation.packages.sprimp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spravy;
import com.spire.presentation.packages.sprimp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhhca
extends recovery.build.EnumBase<sprhhca> {
    private String spr_u2020_;
    private static final /* synthetic */ sprhhca[] spr_u2026_;
    public static final /* enum */ sprhhca spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprhhca spr_u2031_;

    private sprhhca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprhhca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhhca.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    static {
        spr_u2031_ = new sprhhca(sprimp.spr_u2156__u201C_("\u0014X\u0011M\u001dK"), 0, spravy.spr_u2156__u201C_(".[\u000bN\u0007H"), 0);
        spr_u203C_ = new sprhhca(sprimp.spr_u2156__u201C_("\u0017]\u0015\\"), 1, spravy.spr_u2156__u201C_("-^\u000f_"), 1);
        sprhhca[] sprhhcaArray = new sprhhca[2];
        sprhhcaArray[0] = spr_u2031_;
        sprhhcaArray[1] = spr_u203C_;
        spr_u2026_ = sprhhcaArray;
    }

    public static sprhhca[] values() {
        return (sprhhca[])spr_u2026_.clone();
    }
}

