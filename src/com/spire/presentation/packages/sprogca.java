/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprpaf
 *  com.spire.presentation.packages.sprukz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprpaf;
import com.spire.presentation.packages.sprukz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
final class sprogca
extends recovery.build.EnumBase<sprogca> {
    public static final /* enum */ sprogca spr_u00B6_;
    public static final /* enum */ sprogca spr_u201C_;
    public static final /* enum */ sprogca spr_u2018_;
    public static final /* enum */ sprogca spr_u2020_;
    private static final /* synthetic */ sprogca[] spr_u2026_;
    public static final /* enum */ sprogca spr_u203C_;
    private int spr_u201D_;
    private String spr_u2031_;

    private sprogca(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    static {
        spr_u2020_ = new sprogca(sprukz.spr_u2156__u201C_("\u0018h\u0012y"), 0, "Left", 0);
        spr_u00B6_ = new sprogca(sprpaf.spr_u2156__u201C_("eMa"), 1, "Top", 1);
        spr_u201C_ = new sprogca(sprukz.spr_u2156__u201C_("\u0000b\u0004r\u0018h\u0012y\u000by\u001br\u0016b\u0000y\u001b`\u000b\u007f\u001dj\u001cy"), 2, sprpaf.spr_u2156__u201C_("V^rnNTdE]emn@^vEm\\]ckVjE"), 2);
        spr_u2018_ = new sprogca(sprukz.spr_u2156__u201C_("\u0000b\u0004r\u0006d\u0013e\u0000r\u0000b\u000bo\u001by\u0000b\u0019r\u0018h\u0012y"), 3, sprpaf.spr_u2156__u201C_("V^rnPXeYvnV^]smEv^onNTdE"), 3);
        spr_u203C_ = new sprogca(sprukz.spr_u2156__u201C_("h\u001ai"), 4, "End", 4);
        sprogca[] sprogcaArray = new sprogca[5];
        sprogcaArray[0] = spr_u2020_;
        sprogcaArray[1] = spr_u00B6_;
        sprogcaArray[2] = spr_u201C_;
        sprogcaArray[3] = spr_u2018_;
        sprogcaArray[4] = spr_u203C_;
        spr_u2026_ = sprogcaArray;
    }

    public static sprogca valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprogca.class, name);
    }

    public static sprogca[] values() {
        return (sprogca[])spr_u2026_.clone();
    }
}
