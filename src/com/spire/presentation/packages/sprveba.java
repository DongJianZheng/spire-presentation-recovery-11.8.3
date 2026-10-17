/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprmzn
 *  com.spire.presentation.packages.sprtkh
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprmzn;
import com.spire.presentation.packages.sprtkh;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprveba
extends recovery.build.EnumBase<sprveba> {
    public static final /* enum */ sprveba spr_u00A9_;
    public static final /* enum */ sprveba spr_u2019_;
    public static final /* enum */ sprveba spr_u00B6_;
    private static final /* synthetic */ sprveba[] spr_u201C_;
    public static final /* enum */ sprveba spr_u2018_;
    public static final /* enum */ sprveba spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprveba spr_u203C_;
    public static final /* enum */ sprveba spr_u201D_;
    private int spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    static {
        spr_u203C_ = new sprveba(sprtkh.spr_u2156__u201C_("z<o&"), 0, sprmzn.spr_u2156__u201C_(",y\u0019c"), 0);
        spr_u2020_ = new sprveba(sprtkh.spr_u2156__u201C_("9k="), 1, sprmzn.spr_u2156__u201C_("\\\u001dx"), 1);
        spr_u2018_ = new sprveba(sprtkh.spr_u2156__u201C_("9k:"), 2, sprmzn.spr_u2156__u201C_("\\\u001d\u007f"), 2);
        spr_u00A9_ = new sprveba(sprtkh.spr_u2156__u201C_("k9o1"), 3, sprmzn.spr_u2156__u201C_("=|\u0019t"), 3);
        spr_u00B6_ = new sprveba(sprtkh.spr_u2156__u201C_("k9h1"), 4, sprmzn.spr_u2156__u201C_("=|\u001et"), 4);
        spr_u201D_ = new sprveba(sprtkh.spr_u2156__u201C_("&\u007f9"), 5, sprmzn.spr_u2156__u201C_("C\t|"), 5);
        spr_u2019_ = new sprveba(sprtkh.spr_u2156__u201C_("v\bI\u0002_\u0006L\u0007"), 6, sprmzn.spr_u2156__u201C_(" m\u001fg\tc\u001ab"), 5);
        sprveba[] sprvebaArray = new sprveba[7];
        sprvebaArray[0] = spr_u203C_;
        sprvebaArray[1] = spr_u2020_;
        sprvebaArray[2] = spr_u2018_;
        sprvebaArray[3] = spr_u00A9_;
        sprvebaArray[4] = spr_u00B6_;
        sprvebaArray[5] = spr_u201D_;
        sprvebaArray[6] = spr_u2019_;
        spr_u201C_ = sprvebaArray;
    }

    private sprveba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprveba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprveba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public static sprveba[] values() {
        return (sprveba[])spr_u201C_.clone();
    }
}

