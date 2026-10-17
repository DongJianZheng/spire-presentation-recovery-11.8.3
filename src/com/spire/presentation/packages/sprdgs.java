/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprpsd
 *  com.spire.presentation.packages.spryxg
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprpsd;
import com.spire.presentation.packages.spryxg;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprdgs
extends recovery.build.EnumBase<sprdgs> {
    public static final /* enum */ sprdgs spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ sprdgs spr_u2020_;
    public static final /* enum */ sprdgs spr_u2026_;
    private static final /* synthetic */ sprdgs[] spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprdgs spr_u2031_;

    public static sprdgs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprdgs.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static sprdgs[] values() {
        return (sprdgs[])spr_u203C_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    private sprdgs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        spr_u2031_ = new sprdgs(sprpsd.spr_u2156__u201C_("\u001a}\nv\u001d`\u0007s\u0007u\u001d}\u0015m\u001am\bz\u0001a"), 0, spryxg.spr_u2156__u201C_("M3}8j.P\u001dP\u001bj3b\u0003M\u0003_4v/"), 0);
        spr_u2020_ = new sprdgs(sprpsd.spr_u2156__u201C_("\u001a}\nv\u001d`\u0007p\u0007u\u001d}\u0015m\u0019m\bz\u0001a"), 1, spryxg.spr_u2156__u201C_("M3}8j.P\u001eP\u001bj3b\u0003N\u0003_4v/"), 1);
        spr_u2026_ = new sprdgs(sprpsd.spr_u2156__u201C_("\u001a}\nv\u001d`\u0007s\u001am\u001fw\u0017\u007f"), 2, spryxg.spr_u2156__u201C_("M3}8j.P\u001dM\u0003H9`1"), 2);
        spr_u201C_ = new sprdgs(sprpsd.spr_u2156__u201C_("p\u0017f\u0010m\u001a}\nv\u001d`\u0007b\u0010k\u000b{\u001ba"), 3, spryxg.spr_u2156__u201C_("\u001e`(g\u0003M3}8j.P\fg%|5l/"), 3);
        sprdgs[] sprdgsArray = new sprdgs[4];
        sprdgsArray[0] = spr_u2031_;
        sprdgsArray[1] = spr_u2020_;
        sprdgsArray[2] = spr_u2026_;
        sprdgsArray[3] = spr_u201C_;
        spr_u203C_ = sprdgsArray;
    }
}

