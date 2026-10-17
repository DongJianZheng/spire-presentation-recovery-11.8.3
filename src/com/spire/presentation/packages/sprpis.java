/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spriqy
 *  com.spire.presentation.packages.spryae
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spriqy;
import com.spire.presentation.packages.spryae;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprpis
extends recovery.build.EnumBase<sprpis> {
    private String spr_u2019_;
    private int spr_u00B6_;
    public static final /* enum */ sprpis spr_u201C_;
    public static final /* enum */ sprpis spr_u2018_;
    public static final /* enum */ sprpis spr_u2020_;
    public static final /* enum */ sprpis spr_u2026_;
    public static final /* enum */ sprpis spr_u203C_;
    public static final /* enum */ sprpis spr_u201D_;
    private static final /* synthetic */ sprpis[] spr_u2031_;

    public static sprpis[] values() {
        return (sprpis[])spr_u2031_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2019_;
    }

    public static sprpis valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprpis.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u00B6_;
    }

    private sprpis(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2019_ = displayName;
        this.spr_u00B6_ = value;
    }

    static {
        spr_u2020_ = new sprpis(spryae.spr_u2156__u201C_("\f\u0016\u0010\u0014\u0003\u0015"), 0, "Normal", 0);
        spr_u203C_ = new sprpis(spriqy.spr_u2156__u201C_("i(\u007f\"h'"), 1, spryae.spr_u2156__u201C_("\u0006802'7"), 1);
        spr_u2018_ = new sprpis(spriqy.spr_u2156__u201C_("-l;f,c6a,~:"), 2, spryae.spr_u2156__u201C_("\u001d#+)<,\u0006\u000e<1*"), 2);
        spr_u201C_ = new sprpis(spriqy.spr_u2156__u201C_("%d.e=h'"), 3, spryae.spr_u2156__u201C_("\u0015+>*-'7"), 3);
        spr_u201D_ = new sprpis(spriqy.spr_u2156__u201C_("a j!y,c6a,~:"), 4, spryae.spr_u2156__u201C_("\u000e0%16<,\u0006\u000e<1*"), 4);
        spr_u2026_ = new sprpis(spriqy.spr_u2156__u201C_("c&c,"), 5, spryae.spr_u2156__u201C_("\f6,<"), 5);
        sprpis[] sprpisArray = new sprpis[6];
        sprpisArray[0] = spr_u2020_;
        sprpisArray[1] = spr_u203C_;
        sprpisArray[2] = spr_u2018_;
        sprpisArray[3] = spr_u201C_;
        sprpisArray[4] = spr_u201D_;
        sprpisArray[5] = spr_u2026_;
        spr_u2031_ = sprpisArray;
    }
}

