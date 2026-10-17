/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnnca
 *  com.spire.presentation.packages.sprriq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprnnca;
import com.spire.presentation.packages.sprriq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprbwr
extends recovery.build.EnumBase<sprbwr> {
    public static final /* enum */ sprbwr spr_u00A9_ = new sprbwr(sprnnca.spr_u2156__u201C_("\u001aY\u0000_\bY\u001cB\u0013Z"), 0, "Horizontal", 0);
    private int spr_u2019_;
    public static final /* enum */ sprbwr spr_u00B6_;
    public static final /* enum */ sprbwr spr_u201C_;
    private static final /* synthetic */ sprbwr[] spr_u2018_;
    public static final /* enum */ sprbwr spr_u2020_;
    public static final /* enum */ sprbwr spr_u2026_;
    public static final /* enum */ sprbwr spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ sprbwr spr_u2031_;

    static {
        spr_u201C_ = new sprbwr(sprriq.spr_u2156__u201C_("Kw]bQw]\u007fOxQ`KdZ\u007fMwB"), 1, sprnnca.spr_u2156__u201C_("S3e&I\u0013e;w<I\u0004s b;u3z"), 1);
        spr_u203C_ = new sprbwr(sprriq.spr_u2156__u201C_("{AxIyB\u007fOxQ`KdZ\u007fMwB"), 2, sprnnca.spr_u2156__u201C_("\u001fy<q=z;w<I\u0004s b;u3z"), 2);
        spr_u2031_ = new sprbwr(sprriq.spr_u2156__u201C_("`KdZ\u007fMwB"), 3, "Vertical", 3);
        spr_u2026_ = new sprbwr(sprnnca.spr_u2156__u201C_("\u0004S\u0000B\u001bU\u0013Z\r$e&"), 4, sprriq.spr_u2156__u201C_("`kDz_mWbi<\u0001>"), 4);
        spr_u00B6_ = new sprbwr(sprnnca.spr_u2156__u201C_("A\u001dD\u0016I\u0013D\u0006I\u0004S\u0000B\u001bU\u0013Z"), 5, sprriq.spr_u2156__u201C_("YY|RQw|BQ`kDz_mWb"), 5);
        spr_u2020_ = new sprbwr(sprnnca.spr_u2156__u201C_("A\u001dD\u0016I\u0013D\u0006I\u0004S\u0000B\u001bU\u0013Z\rD\u001bQ\u001aB\rB\u001dI\u001eS\u0014B"), 6, sprriq.spr_u2156__u201C_("YY|RQw|BQ`kDz_mWbi\\_i^ziZYQzkPz"), 6);
        sprbwr[] sprbwrArray = new sprbwr[7];
        sprbwrArray[0] = spr_u00A9_;
        sprbwrArray[1] = spr_u201C_;
        sprbwrArray[2] = spr_u203C_;
        sprbwrArray[3] = spr_u2031_;
        sprbwrArray[4] = spr_u2026_;
        sprbwrArray[5] = spr_u00B6_;
        sprbwrArray[6] = spr_u2020_;
        spr_u2018_ = sprbwrArray;
    }

    public int spr_u2540_() {
        return this.spr_u2019_;
    }

    public static sprbwr[] values() {
        return (sprbwr[])spr_u2018_.clone();
    }

    private sprbwr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2019_ = value;
    }

    public static sprbwr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprbwr.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }
}

