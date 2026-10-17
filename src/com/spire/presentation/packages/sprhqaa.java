/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprklga
 *  com.spire.presentation.packages.sprltq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprklga;
import com.spire.presentation.packages.sprltq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhqaa
extends recovery.build.EnumBase<sprhqaa> {
    public static final /* enum */ sprhqaa spr_u2019_;
    public static final /* enum */ sprhqaa spr_u00B6_;
    public static final /* enum */ sprhqaa spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ sprhqaa spr_u2020_;
    public static final /* enum */ sprhqaa spr_u2026_;
    public static final /* enum */ sprhqaa spr_u203C_;
    private static final /* synthetic */ sprhqaa[] spr_u201D_;
    private int spr_u2031_;

    public static sprhqaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhqaa.class, name);
    }

    public static sprhqaa[] values() {
        return (sprhqaa[])spr_u201D_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    static {
        spr_u00B6_ = new sprhqaa(sprklga.spr_u2156__u201C_("~\u000fo"), 0, sprltq.spr_u2156__u201C_("4\f\u0005"), 534);
        spr_u201C_ = new sprhqaa(sprklga.spr_u2156__u201C_("l\u000fo"), 1, sprltq.spr_u2156__u201C_("&\f\u0005"), 980);
        spr_u203C_ = new sprhqaa(sprklga.spr_u2156__u201C_("\u0012`\u0001}"), 2, sprltq.spr_u2156__u201C_("1\n\u0002\u0017"), 1346);
        spr_u2019_ = new sprhqaa(sprklga.spr_u2156__u201C_("y\fn"), 3, sprltq.spr_u2156__u201C_("3\u000f\u0004"), 1760);
        spr_u2020_ = new sprhqaa(sprklga.spr_u2156__u201C_("\by\u0007n"), 4, sprltq.spr_u2156__u201C_("+\u0013\u0004\u0004"), 1130);
        spr_u2026_ = new sprhqaa(sprklga.spr_u2156__u201C_("m\u000bk"), 5, sprltq.spr_u2156__u201C_("'\b\u0001"), 1960);
        sprhqaa[] sprhqaaArray = new sprhqaa[6];
        sprhqaaArray[0] = spr_u00B6_;
        sprhqaaArray[1] = spr_u201C_;
        sprhqaaArray[2] = spr_u203C_;
        sprhqaaArray[3] = spr_u2019_;
        sprhqaaArray[4] = spr_u2020_;
        sprhqaaArray[5] = spr_u2026_;
        spr_u201D_ = sprhqaaArray;
    }

    private sprhqaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2031_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }
}

