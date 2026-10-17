/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprwvj
 *  com.spire.presentation.packages.sprywj
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprwvj;
import com.spire.presentation.packages.sprywj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spries
extends recovery.build.EnumBase<spries> {
    public static final /* enum */ spries spr_u2022_;
    public static final /* enum */ spries spr_u00AE_;
    public static final /* enum */ spries spr_u00A9_;
    public static final /* enum */ spries spr_u2019_;
    private static final /* synthetic */ spries[] spr_u00B6_;
    public static final /* enum */ spries spr_u201C_;
    private int spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ spries spr_u2026_;
    public static final /* enum */ spries spr_u203C_;
    public static final /* enum */ spries spr_u201D_;
    public static final /* enum */ spries spr_u2031_;

    static {
        spr_u2026_ = new spries(sprywj.spr_u2156__u201C_("H%L5P/Z>"), 0, sprwvj.spr_u2156__u201C_("\u0018\u0000<0\u0000\n*\u001b"), 0);
        spr_u203C_ = new spries(sprywj.spr_u2156__u201C_(">S:"), 1, "Top", 1);
        spr_u00A9_ = new spries(sprwvj.spr_u2156__u201C_(";\u0003?\u0013=\u0005(\u0004;"), 2, sprywj.spr_u2156__u201C_(">s\u001aC8u\rt\u001e"), 2);
        spr_u2022_ = new spries(sprwvj.spr_u2156__u201C_("\u0000*\n;"), 3, "Left", 3);
        spr_u201D_ = new spries(sprywj.spr_u2156__u201C_("_/R>Y8"), 4, sprwvj.spr_u2156__u201C_("\u000f\n\"\u001b)\u001d"), 4);
        spr_u2031_ = new spries(sprywj.spr_u2156__u201C_("8U-T>"), 5, "Right", 5);
        spr_u2019_ = new spries(sprwvj.spr_u2156__u201C_("-\u0003;\u0018 \u00010\u0000*\n;"), 6, sprywj.spr_u2156__u201C_("(s\u001eh\u0005q5P\u000fz\u001e"), 6);
        spr_u201C_ = new spries(sprwvj.spr_u2156__u201C_("\u000e \u0018;\u0003\""), 7, "Bottom", 7);
        spr_u00AE_ = new spries(sprywj.spr_u2156__u201C_("^%H>S'C8U-T>"), 8, sprwvj.spr_u2156__u201C_("\u000e\u00008\u001b#\u0002\u0013=%\b$\u001b"), 8);
        spries[] spriesArray = new spries[9];
        spriesArray[0] = spr_u2026_;
        spriesArray[1] = spr_u203C_;
        spriesArray[2] = spr_u00A9_;
        spriesArray[3] = spr_u2022_;
        spriesArray[4] = spr_u201D_;
        spriesArray[5] = spr_u2031_;
        spriesArray[6] = spr_u2019_;
        spriesArray[7] = spr_u201C_;
        spriesArray[8] = spr_u00AE_;
        spr_u00B6_ = spriesArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static spries[] values() {
        return (spries[])spr_u00B6_.clone();
    }

    private spries(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2018_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static spries valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spries.class, name);
    }

    public static spries spr_u233E__u2547_(long value) {
        int a;
        spries[] a2 = spries.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprywj.spr_u2156__u201C_("R\u0005<\u0002}\u001cyJh\u0002u\u0019<\u0019e\u0007~\u0005p\u0005{\u0013H\u0013l\u000f"));
    }
}

