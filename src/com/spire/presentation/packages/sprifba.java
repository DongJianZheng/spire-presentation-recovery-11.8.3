/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnraa
 *  com.spire.presentation.packages.sprtkfa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprnraa;
import com.spire.presentation.packages.sprtkfa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprifba
extends recovery.build.EnumBase<sprifba> {
    public static final /* enum */ sprifba spr_u2019_;
    private static final /* synthetic */ sprifba[] spr_u00B6_;
    public static final /* enum */ sprifba spr_u201C_;
    public static final /* enum */ sprifba spr_u2018_;
    private int spr_u2020_;
    public static final /* enum */ sprifba spr_u2026_;
    public static final /* enum */ sprifba spr_u203C_;
    public static final /* enum */ sprifba spr_u201D_;
    private String spr_u2031_;

    private sprifba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2020_ = value;
    }

    public static sprifba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprifba.class, name);
    }

    public static sprifba[] values() {
        return (sprifba[])spr_u00B6_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    static {
        spr_u201C_ = new sprifba(sprtkfa.spr_u2156__u201C_("@7B3Q>P-U'E>M&]"), 0, sprnraa.spr_u2156__u201C_("\u001a{\u0018\u007f\u000br\na\u000fk\u001fr\u0017j\u0007"), 0);
        spr_u201D_ = new sprifba(sprtkfa.spr_u2156__u201C_("@ E4P-U'E>M&]"), 1, sprnraa.spr_u2156__u201C_("\u001al\u001fx\na\u000fk\u001fr\u0017j\u0007"), 1);
        spr_u2019_ = new sprifba(sprtkfa.spr_u2156__u201C_("T K=B-U'E>M&]"), 2, sprnraa.spr_u2156__u201C_("\u000el\u0011q\u0018a\u000fk\u001fr\u0017j\u0007"), 2);
        spr_u2018_ = new sprifba(sprtkfa.spr_u2156__u201C_("<K<E<P;E>M3W7@-U'E>M&]"), 3, sprnraa.spr_u2156__u201C_("p\u0011p\u001fp\nw\u001fr\u0017\u007f\r{\u001aa\u000fk\u001fr\u0017j\u0007"), 3);
        spr_u2026_ = new sprifba(sprtkfa.spr_u2156__u201C_("E<P;E>M3W7@-U'E>M&]"), 4, sprnraa.spr_u2156__u201C_("\u001fp\nw\u001fr\u0017\u007f\r{\u001aa\u000fk\u001fr\u0017j\u0007"), 4);
        spr_u203C_ = new sprifba(sprtkfa.spr_u2156__u201C_("G>A3V&]\"A-U'E>M&]"), 5, sprnraa.spr_u2156__u201C_("\u001dr\u001b\u007f\fj\u0007n\u001ba\u000fk\u001fr\u0017j\u0007"), 5);
        sprifba[] sprifbaArray = new sprifba[6];
        sprifbaArray[0] = spr_u201C_;
        sprifbaArray[1] = spr_u201D_;
        sprifbaArray[2] = spr_u2019_;
        sprifbaArray[3] = spr_u2018_;
        sprifbaArray[4] = spr_u2026_;
        sprifbaArray[5] = spr_u203C_;
        spr_u00B6_ = sprifbaArray;
    }
}

