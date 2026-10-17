/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcmp
 *  com.spire.presentation.packages.sprsey
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcmp;
import com.spire.presentation.packages.sprsey;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprokba
extends recovery.build.EnumBase<sprokba> {
    private static final /* synthetic */ sprokba[] spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprokba spr_u2018_;
    public static final /* enum */ sprokba spr_u2020_;
    public static final /* enum */ sprokba spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprokba spr_u201D_;
    public static final /* enum */ sprokba spr_u2031_;

    static {
        spr_u2020_ = new sprokba(sprsey.spr_u2156__u201C_("m\u001d}\u001ca\u0005"), 0, sprcmp.spr_u2156__u201C_("\u0015s%r9k"), 0);
        spr_u201D_ = new sprokba(sprsey.spr_u2156__u201C_("\u000eg\u0010k\fq\u001eo\u0004{\r"), 1, sprcmp.spr_u2156__u201C_("@?~3b\tP7j#c"), 1);
        spr_u2018_ = new sprokba(sprsey.spr_u2156__u201C_("\u0018k\u001am\r`\u001c"), 2, sprcmp.spr_u2156__u201C_("V3t5c8r"), 2);
        spr_u2031_ = new sprokba(sprsey.spr_u2156__u201C_("}\u001cq\fk\u001e"), 3, sprcmp.spr_u2156__u201C_("\u0005r\tB3p"), 3);
        spr_u2026_ = new sprokba(sprsey.spr_u2156__u201C_("}\u001cq\r|\u001aa\u001a"), 4, sprcmp.spr_u2156__u201C_("\u0005r\tC$t9t"), 4);
        sprokba[] sprokbaArray = new sprokba[5];
        sprokbaArray[0] = spr_u2020_;
        sprokbaArray[1] = spr_u201D_;
        sprokbaArray[2] = spr_u2018_;
        sprokbaArray[3] = spr_u2031_;
        sprokbaArray[4] = spr_u2026_;
        spr_u00B6_ = sprokbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    public static sprokba[] values() {
        return (sprokba[])spr_u00B6_.clone();
    }

    public static sprokba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprokba.class, name);
    }

    private sprokba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u203C_ = value;
    }
}

