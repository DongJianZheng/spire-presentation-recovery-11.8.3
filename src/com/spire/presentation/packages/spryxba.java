/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprgvda
 *  com.spire.presentation.packages.sprttc
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprgvda;
import com.spire.presentation.packages.sprttc;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spryxba
extends recovery.build.EnumBase<spryxba> {
    public static final /* enum */ spryxba spr_u2046_;
    private static final /* synthetic */ spryxba[] spr_u2122_;
    public static final /* enum */ spryxba spr_u2021_;
    public static final /* enum */ spryxba spr_u2022_;
    public static final /* enum */ spryxba spr_u00AE_;
    public static final /* enum */ spryxba spr_u00A9_;
    public static final /* enum */ spryxba spr_u2019_;
    public static final /* enum */ spryxba spr_u00B6_;
    public static final /* enum */ spryxba spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ spryxba spr_u2020_;
    public static final /* enum */ spryxba spr_u2026_;
    public static final /* enum */ spryxba spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ spryxba spr_u2031_;

    private spryxba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201D_ = value;
    }

    public static spryxba[] values() {
        return (spryxba[])spr_u2122_.clone();
    }

    static {
        spr_u2031_ = new spryxba(sprgvda.spr_u2156__u201C_("'W%Q(@9%"), 0, sprttc.spr_u2156__u201C_("))\u000b/\u0006>7{"), 0);
        spr_u2022_ = new spryxba(sprgvda.spr_u2156__u201C_("'W%Q(@9&"), 1, sprttc.spr_u2156__u201C_("))\u000b/\u0006>7x"), 1);
        spr_u201C_ = new spryxba(sprgvda.spr_u2156__u201C_("'W%Q(@9'"), 2, sprttc.spr_u2156__u201C_("))\u000b/\u0006>7y"), 2);
        spr_u2021_ = new spryxba(sprgvda.spr_u2156__u201C_("'W%Q(@9 "), 3, sprttc.spr_u2156__u201C_("))\u000b/\u0006>7~"), 3);
        spr_u203C_ = new spryxba(sprgvda.spr_u2156__u201C_("'W%Q(@9!"), 4, sprttc.spr_u2156__u201C_("))\u000b/\u0006>7\u007f"), 4);
        spr_u2019_ = new spryxba(sprgvda.spr_u2156__u201C_("'W%Q(@9\""), 5, sprttc.spr_u2156__u201C_("))\u000b/\u0006>7|"), 5);
        spr_u00AE_ = new spryxba(sprgvda.spr_u2156__u201C_("\"U4_9%"), 6, sprttc.spr_u2156__u201C_(",+\u001a!7{"), 6);
        spr_u2020_ = new spryxba(sprgvda.spr_u2156__u201C_("\"U4_9&"), 7, sprttc.spr_u2156__u201C_(",+\u001a!7x"), 7);
        spr_u2026_ = new spryxba(sprgvda.spr_u2156__u201C_(" [*X)C#P9\\?D#F*](_"), 8, sprttc.spr_u2156__u201C_(".%\u0004&\u0007=\r.7\u0002\u0011:\r8\u0004#\u0006!"), 8);
        spr_u2046_ = new spryxba(sprgvda.spr_u2156__u201C_("\\?D#F*](_"), 9, sprttc.spr_u2156__u201C_("\u0002\u0011:\r8\u0004#\u0006!"), 9);
        spr_u00B6_ = new spryxba(sprgvda.spr_u2156__u201C_("X/S.@9%"), 10, sprttc.spr_u2156__u201C_("\u0006\u0001-\u0000>7{"), 10);
        spr_u00A9_ = new spryxba(sprgvda.spr_u2156__u201C_("X/S.@9&"), 11, sprttc.spr_u2156__u201C_("\u0006\u0001-\u0000>7x"), 11);
        spryxba[] spryxbaArray = new spryxba[12];
        spryxbaArray[0] = spr_u2031_;
        spryxbaArray[1] = spr_u2022_;
        spryxbaArray[2] = spr_u201C_;
        spryxbaArray[3] = spr_u2021_;
        spryxbaArray[4] = spr_u203C_;
        spryxbaArray[5] = spr_u2019_;
        spryxbaArray[6] = spr_u00AE_;
        spryxbaArray[7] = spr_u2020_;
        spryxbaArray[8] = spr_u2026_;
        spryxbaArray[9] = spr_u2046_;
        spryxbaArray[10] = spr_u00B6_;
        spryxbaArray[11] = spr_u00A9_;
        spr_u2122_ = spryxbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static spryxba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spryxba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }
}

