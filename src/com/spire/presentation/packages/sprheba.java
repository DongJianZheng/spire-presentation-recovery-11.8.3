/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spravr
 *  com.spire.presentation.packages.sprmuea
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spravr;
import com.spire.presentation.packages.sprmuea;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprheba
extends recovery.build.EnumBase<sprheba> {
    private int spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprheba spr_u2018_;
    public static final /* enum */ sprheba spr_u2020_;
    public static final /* enum */ sprheba spr_u2026_;
    public static final /* enum */ sprheba spr_u203C_;
    public static final /* enum */ sprheba spr_u201D_;
    private static final /* synthetic */ sprheba[] spr_u2031_;

    public static sprheba[] values() {
        return (sprheba[])spr_u2031_.clone();
    }

    private sprheba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u00B6_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u00B6_;
    }

    public static sprheba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprheba.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    static {
        spr_u2026_ = new sprheba(spravr.spr_u2156__u201C_("z\tt\u0016k\u0003j\u0015p\tw\u0019w\tw\u0003"), 0, sprmuea.spr_u2156__u201C_("U\f{\u0013d\u0006e\u0010\u007f\fx<X\fx\u0006"), 0);
        spr_u203C_ = new sprheba(spravr.spr_u2156__u201C_("\u0005v\u000bi\u0014|\u0015j\u000fv\bf\u0014u\u0003"), 1, sprmuea.spr_u2156__u201C_(" y\u000ef\u0011s\u0010e\ny\rI1z\u0006"), 1);
        spr_u2018_ = new sprheba(spravr.spr_u2156__u201C_("\u0005v\u000bi\u0014|\u0015j\u000fv\bf\nc\u0011"), 2, sprmuea.spr_u2156__u201C_(" y\u000ef\u0011s\u0010e\ny\rI/L4"), 2);
        spr_u2020_ = new sprheba(spravr.spr_u2156__u201C_("\u0005v\u000bi\u0014|\u0015j\u000fv\bf\u0005z\u000fm\u0012fu"), 3, sprmuea.spr_u2156__u201C_(" y\u000ef\u0011s\u0010e\ny\rI U*B7IP"), 3);
        spr_u201D_ = new sprheba(spravr.spr_u2156__u201C_("\u0005v\u000bi\u0014|\u0015j\u000fv\bf\u0005z\u000fm\u0012fr"), 4, sprmuea.spr_u2156__u201C_(" y\u000ef\u0011s\u0010e\ny\rI U*B7IW"), 4);
        sprheba[] sprhebaArray = new sprheba[5];
        sprhebaArray[0] = spr_u2026_;
        sprhebaArray[1] = spr_u203C_;
        sprhebaArray[2] = spr_u2018_;
        sprhebaArray[3] = spr_u2020_;
        sprhebaArray[4] = spr_u201D_;
        spr_u2031_ = sprhebaArray;
    }
}

