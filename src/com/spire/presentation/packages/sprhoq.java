/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprlhz
 *  com.spire.presentation.packages.sprzkaa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprlhz;
import com.spire.presentation.packages.sprzkaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprhoq
extends recovery.build.EnumBase<sprhoq> {
    public static final /* enum */ sprhoq spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprhoq spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprhoq spr_u203C_;
    private static final /* synthetic */ sprhoq[] spr_u201D_;
    public static final /* enum */ sprhoq spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public static sprhoq[] values() {
        return (sprhoq[])spr_u201D_.clone();
    }

    static {
        spr_u2031_ = new sprhoq(sprzkaa.spr_u2156__u201C_("\u0001x0d%W\u0015f)k/l%"), 0, sprlhz.spr_u2156__u201C_("|+M7X\u0004h5T8R?X"), 0);
        spr_u201C_ = new sprhoq(sprzkaa.spr_u2156__u201C_("\ri#a.|/{("), 1, sprlhz.spr_u2156__u201C_("p:^2S/R(U"), 1);
        spr_u203C_ = new sprhoq(sprzkaa.spr_u2156__u201C_("\t[\u000f"), 2, sprlhz.spr_u2156__u201C_("t\br"), 2);
        spr_u2020_ = new sprhoq(sprzkaa.spr_u2156__u201C_("\ra#z/{/n4"), 3, sprlhz.spr_u2156__u201C_("p2^)R(R=I"), 3);
        sprhoq[] sprhoqArray = new sprhoq[4];
        sprhoqArray[0] = spr_u2031_;
        sprhoqArray[1] = spr_u201C_;
        sprhoqArray[2] = spr_u203C_;
        sprhoqArray[3] = spr_u2020_;
        spr_u201D_ = sprhoqArray;
    }

    private sprhoq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprhoq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhoq.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }
}
