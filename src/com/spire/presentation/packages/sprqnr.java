/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprirca
 *  com.spire.presentation.packages.sprzfaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprirca;
import com.spire.presentation.packages.sprzfaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprqnr
extends recovery.build.EnumBase<sprqnr> {
    public static final /* enum */ sprqnr spr_u201C_;
    public static final /* enum */ sprqnr spr_u2018_;
    public static final /* enum */ sprqnr spr_u2020_;
    private int spr_u2026_;
    private String spr_u203C_;
    private static final /* synthetic */ sprqnr[] spr_u201D_;
    public static final /* enum */ sprqnr spr_u2031_;

    public static sprqnr[] values() {
        return (sprqnr[])spr_u201D_.clone();
    }

    static {
        spr_u2031_ = new sprqnr(sprzfaa.spr_u2156__u201C_("f)d-x<i'p"), 0, sprirca.spr_u2156__u201C_("p\u0003R\u0007N\u0016\u007f-F"), 0);
        spr_u2018_ = new sprqnr(sprzfaa.spr_u2156__u201C_("f:s;s&b)b!y&i'p"), 1, sprirca.spr_u2156__u201C_("p\u0010E\u0011E\fT\u0003T\u000bO\f\u007f-F"), 1);
        spr_u201C_ = new sprqnr(sprzfaa.spr_u2156__u201C_("8d-e-x<w<\u007f'x7f)d-x<i'p"), 2, sprirca.spr_u2156__u201C_("2R\u0007S\u0007N\u0016A\u0016I\rN=p\u0003R\u0007N\u0016\u007f-F"), 2);
        spr_u2020_ = new sprqnr(sprzfaa.spr_u2156__u201C_("c&u&y?x"), 3, sprirca.spr_u2156__u201C_("u\fC\fO\u0015N"), 3);
        sprqnr[] sprqnrArray = new sprqnr[4];
        sprqnrArray[0] = spr_u2031_;
        sprqnrArray[1] = spr_u2018_;
        sprqnrArray[2] = spr_u201C_;
        sprqnrArray[3] = spr_u2020_;
        spr_u201D_ = sprqnrArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    private sprqnr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprqnr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprqnr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }
}

