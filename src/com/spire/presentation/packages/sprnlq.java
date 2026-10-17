/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnjp
 *  com.spire.presentation.packages.sprxyy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprnjp;
import com.spire.presentation.packages.sprxyy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprnlq
extends recovery.build.EnumBase<sprnlq> {
    private String spr_u00B6_;
    public static final /* enum */ sprnlq spr_u201C_;
    public static final /* enum */ sprnlq spr_u2018_;
    public static final /* enum */ sprnlq spr_u2020_;
    public static final /* enum */ sprnlq spr_u2026_;
    private int spr_u203C_;
    private static final /* synthetic */ sprnlq[] spr_u201D_;
    public static final /* enum */ sprnlq spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static sprnlq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprnlq.class, name);
    }

    public static sprnlq[] values() {
        return (sprnlq[])spr_u201D_.clone();
    }

    private sprnlq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        spr_u2031_ = new sprnlq(sprnjp.spr_u2156__u201C_("\u0016k\u000fh\u001cv\u0000g\u000fi\u001f}\u001dn\u0004p\u001e`\u001ej"), 0, sprxyy.spr_u2156__u201C_("et|woisx|vlbnqwom\u007fmu"), 0);
        spr_u2018_ = new sprnlq(sprnjp.spr_u2156__u201C_("i\u0014p\u0017c\t\u007f\u0018p\u0016`\u0002b\u0011{\u000fl\u001fb\u0000`\u0003f\u0004j"), 1, sprxyy.spr_u2156__u201C_("vgod|z`koe\u007fq}bd|sl}s\u007fpywu"), 1668246896);
        spr_u2020_ = new sprnlq(sprnjp.spr_u2156__u201C_("\u0016k\u000fh\u001cv\u0000g\u000fi\u001f}\u001dn\u0004p\u0012f\u0004b\u0011\u007f"), 2, sprxyy.spr_u2156__u201C_("et|woisx|vlbnqwoayw}b`"), 1651078259);
        spr_u201C_ = new sprnlq(sprnjp.spr_u2156__u201C_("i\u0014p\u0017c\t\u007f\u0018p\u0016`\u0002b\u0011{\u000f`\u0005{\u001cf\u001ej"), 3, sprxyy.spr_u2156__u201C_("vgod|z`koe\u007fq}bd|\u007fvdoymu"), 1869968492);
        spr_u2026_ = new sprnlq(sprnjp.spr_u2156__u201C_("i\u0014p\u0017c\t\u007f\u0018p\u0016`\u0002b\u0011{\u000f\u007f\u001c`\u0004{\u0015}"), 4, sprxyy.spr_u2156__u201C_("vgod|z`koe\u007fq}bd|`o\u007fwdfb"), 1886154612);
        sprnlq[] sprnlqArray = new sprnlq[5];
        sprnlqArray[0] = spr_u2031_;
        sprnlqArray[1] = spr_u2018_;
        sprnlqArray[2] = spr_u2020_;
        sprnlqArray[3] = spr_u201C_;
        sprnlqArray[4] = spr_u2026_;
        spr_u201D_ = sprnlqArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }
}

