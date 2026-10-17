/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprlob
 *  com.spire.presentation.packages.sprmln
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprlob;
import com.spire.presentation.packages.sprmln;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spruraa
extends recovery.build.EnumBase<spruraa> {
    private String spr_u201C_;
    public static final /* enum */ spruraa spr_u2018_;
    public static final /* enum */ spruraa spr_u2020_;
    public static final /* enum */ spruraa spr_u2026_;
    private int spr_u203C_;
    private static final /* synthetic */ spruraa[] spr_u201D_;
    public static final /* enum */ spruraa spr_u2031_;

    public static spruraa[] values() {
        return (spruraa[])spr_u201D_.clone();
    }

    public static spruraa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spruraa.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    private spruraa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        spr_u2020_ = new spruraa(sprmln.spr_u2156__u201C_("\u001dW\bM\u0011C\bK\u001f"), 0, sprlob.spr_u2156__u201C_("JJ\u007fPf^\u007fVh"), 0);
        spr_u2031_ = new spruraa(sprmln.spr_u2156__u201C_("\u001bP\u001d[\u000fA\u001dN\u0019"), 1, sprlob.spr_u2156__u201C_("LMjFx\\jSn"), 1);
        spr_u2026_ = new spruraa(sprmln.spr_u2156__u201C_("\u001eN\u001dA\u0017]\u001dL\u0018]\u000bJ\u0015V\u0019"), 2, sprlob.spr_u2156__u201C_("ISj\\``JQo`\\WbKn"), 2);
        spr_u2018_ = new spruraa(sprmln.spr_u2156__u201C_("\u000bC\bG\u000eO\u001dP\u0017"), 3, sprlob.spr_u2156__u201C_("\\^\u007fZyRjM`"), 3);
        spruraa[] spruraaArray = new spruraa[4];
        spruraaArray[0] = spr_u2020_;
        spruraaArray[1] = spr_u2031_;
        spruraaArray[2] = spr_u2026_;
        spruraaArray[3] = spr_u2018_;
        spr_u201D_ = spruraaArray;
    }
}

