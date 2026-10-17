/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprito
 *  com.spire.presentation.packages.sprtaca
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprito;
import com.spire.presentation.packages.sprtaca;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spriwaa
extends recovery.build.EnumBase<spriwaa> {
    public static final /* enum */ spriwaa spr_u2018_ = new spriwaa(sprito.spr_u2156__u201C_("Q\u0013M\f]\u000f[\u000bG\u0004I\u0012M\bI"), 0, sprtaca.spr_u2156__u201C_("e/Y0i\u0013O7S\u0018}.Y4]"), 0);
    private String spr_u2020_;
    private static final /* synthetic */ spriwaa[] spr_u2026_;
    public static final /* enum */ spriwaa spr_u203C_;
    public static final /* enum */ spriwaa spr_u201D_;
    private int spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    private spriwaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2031_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    static {
        spr_u201D_ = new spriwaa(sprito.spr_u2156__u201C_("Q\u0013M\f]\u000f[\u000bG\u0004Q\u000bG\u001aI\u001eP"), 1, sprtaca.spr_u2156__u201C_("e/Y0i\u0013O7S\u0018e7S&]\"D"), 1);
        spr_u203C_ = new spriwaa(sprito.spr_u2156__u201C_("\bJ\u0014U\u0004V\u0002R\u001e]\fK\u0015F\u0014U"), 2, sprtaca.spr_u2156__u201C_("\u0014^(A\u0018b>F\"i\u0010_)R(A"), 2);
        spriwaa[] spriwaaArray = new spriwaa[3];
        spriwaaArray[0] = spr_u2018_;
        spriwaaArray[1] = spr_u201D_;
        spriwaaArray[2] = spr_u203C_;
        spr_u2026_ = spriwaaArray;
    }

    public static spriwaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spriwaa.class, name);
    }

    public static spriwaa[] values() {
        return (spriwaa[])spr_u2026_.clone();
    }
}

