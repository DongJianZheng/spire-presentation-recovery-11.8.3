/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprimz
 *  com.spire.presentation.packages.sprvsq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprimz;
import com.spire.presentation.packages.sprvsq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprptx
extends recovery.build.EnumBase<sprptx> {
    private static final /* synthetic */ sprptx[] spr_u2018_;
    public static final /* enum */ sprptx spr_u2020_;
    public static final /* enum */ sprptx spr_u2026_;
    public static final /* enum */ sprptx spr_u203C_;
    private String spr_u201D_;
    private int spr_u2031_;

    private sprptx(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    static {
        spr_u2026_ = new sprptx(sprimz.spr_u2156__u201C_("B{\u007fi"), 0, sprvsq.spr_u2156__u201C_("'B\u001aP"), 0);
        spr_u203C_ = new sprptx(sprimz.spr_u2156__u201C_("Kuhnni"), 1, sprvsq.spr_u2156__u201C_(".L\rW\u000bP"), 1);
        spr_u2020_ = new sprptx(sprimz.spr_u2156__u201C_("Cc{ti"), 2, sprvsq.spr_u2156__u201C_("z\u0006B\u0011P"), 2);
        sprptx[] sprptxArray = new sprptx[3];
        sprptxArray[0] = spr_u2026_;
        sprptxArray[1] = spr_u203C_;
        sprptxArray[2] = spr_u2020_;
        spr_u2018_ = sprptxArray;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public static sprptx[] values() {
        return (sprptx[])spr_u2018_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprptx valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprptx.class, name);
    }
}

