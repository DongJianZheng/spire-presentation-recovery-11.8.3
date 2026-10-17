/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.TextHighLightingOptions
 *  com.spire.presentation.packages.sprwsga
 */
package com.spire.presentation.packages;

import com.spire.presentation.TextHighLightingOptions;
import com.spire.presentation.packages.sprwsga;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprcjr
extends recovery.build.EnumBase<sprcjr> {
    public static final /* enum */ sprcjr spr_u2122_ = new sprcjr(TextHighLightingOptions.spr_u2156__u201C_("$(7>5. /38)(3.$\""), 0, sprwsga.spr_u2156__u201C_("\u001d .6,&9'*\u0010\u0010 *&=*"), 0);
    public static final /* enum */ sprcjr spr_u2021_;
    public static final /* enum */ sprcjr spr_u2022_;
    public static final /* enum */ sprcjr spr_u00AE_;
    public static final /* enum */ sprcjr spr_u00A9_;
    public static final /* enum */ sprcjr spr_u2019_;
    public static final /* enum */ sprcjr spr_u00B6_;
    public static final /* enum */ sprcjr spr_u201C_;
    public static final /* enum */ sprcjr spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprcjr spr_u2026_;
    public static final /* enum */ sprcjr spr_u203C_;
    private int spr_u201D_;
    private static final /* synthetic */ sprcjr[] spr_u2031_;

    static {
        spr_u2026_ = new sprcjr(TextHighLightingOptions.spr_u2156__u201C_("!&*.+>8)&*\""), 1, sprwsga.spr_u2156__u201C_("\t?\"7#'\u0010\u0010.3*"), 1);
        spr_u2019_ = new sprcjr(TextHighLightingOptions.spr_u2156__u201C_("42%8!&*.+>8)&*\""), 2, sprwsga.spr_u2156__u201C_("\u001c+-\u0001\t?\"7#'\u0010\u0010.3*"), 2);
        spr_u2018_ = new sprcjr(TextHighLightingOptions.spr_u2156__u201C_("!()38.#"), 3, sprwsga.spr_u2156__u201C_("\t1!*\u0010\u0017+"), 3);
        spr_u203C_ = new sprcjr(TextHighLightingOptions.spr_u2156__u201C_("!2++8!()38)&*\""), 4, sprwsga.spr_u2156__u201C_("\u0018:2#\u0001\t1!*\u0010\u0010.3*"), 4);
        spr_u00AE_ = new sprcjr(TextHighLightingOptions.spr_u2156__u201C_("1\"54.()"), 5, "Version", 5);
        spr_u201C_ = new sprcjr(sprwsga.spr_u2156__u201C_("\u001f\u0011\u001c\n\u0010\r\f\u0017\u001f\n\u0010\u0010\u000e\u0013\n"), 6, TextHighLightingOptions.spr_u2156__u201C_("7\b\u0014\u001384\u0004\u000e\u0017\u00138)\u0006\n\u0002"), 6);
        spr_u2022_ = new sprcjr(sprwsga.spr_u2156__u201C_("\u001b\f\u000e\u001a\n\u0013\u000e\f\u0004"), 7, TextHighLightingOptions.spr_u2156__u201C_("3\u0015\u0006\u0003\u0002\n\u0006\u0015\f"), 7);
        spr_u00B6_ = new sprcjr(sprwsga.spr_u2156__u201C_("\u0013\u000e\u0010\u001a\u0018\u000e\u001d\u001b\u000b\u001d\u001b\u001d"), 8, TextHighLightingOptions.spr_u2156__u201C_("*\u0006\t\u0012\u0001\u0006\u0004\u0013\u0012\u0015\u0002\u0015"), 8);
        spr_u2021_ = new sprcjr(sprwsga.spr_u2156__u201C_("\u001a\n\r\u0006\u0019\u0001\u001b\u000b"), 9, TextHighLightingOptions.spr_u2156__u201C_("#\u0002\u0014\u000e\u0000\t\u0002\u0003"), 9);
        spr_u00A9_ = new sprcjr(sprwsga.spr_u2156__u201C_("\u000b\u001b\u001c\u001d\u001d\u0017\u001f\n\u0006\u0011\u0001"), 10, "Description", 10);
        sprcjr[] sprcjrArray = new sprcjr[11];
        sprcjrArray[0] = spr_u2122_;
        sprcjrArray[1] = spr_u2026_;
        sprcjrArray[2] = spr_u2019_;
        sprcjrArray[3] = spr_u2018_;
        sprcjrArray[4] = spr_u203C_;
        sprcjrArray[5] = spr_u00AE_;
        sprcjrArray[6] = spr_u201C_;
        sprcjrArray[7] = spr_u2022_;
        sprcjrArray[8] = spr_u00B6_;
        sprcjrArray[9] = spr_u2021_;
        sprcjrArray[10] = spr_u00A9_;
        spr_u2031_ = sprcjrArray;
    }

    private sprcjr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201D_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprcjr[] values() {
        return (sprcjr[])spr_u2031_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprcjr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprcjr.class, name);
    }
}

