/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprilaa
 *  com.spire.presentation.packages.sprqzfa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprilaa;
import com.spire.presentation.packages.sprqzfa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprqqq
extends recovery.build.EnumBase<sprqqq> {
    private static final /* synthetic */ sprqqq[] spr_u201C_;
    public static final /* enum */ sprqqq spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprqqq spr_u2026_;
    public static final /* enum */ sprqqq spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprqqq spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprqqq[] values() {
        return (sprqqq[])spr_u201C_.clone();
    }

    private sprqqq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        spr_u2026_ = new sprqqq("Default", 0, "Default", 0);
        spr_u203C_ = new sprqqq(sprqzfa.spr_u2156__u201C_("\u0014:0,+0,\u0000s\u0000s"), 1, sprilaa.spr_u2156__u201C_("$\u001e\u0000\b\u001b\u0014\u001c$C$C"), 1);
        spr_u2031_ = new sprqqq(sprqzfa.spr_u2156__u201C_("\u0016\u0011\u0010\u001dnrivi\u001dn{fq"), 2, sprilaa.spr_u2156__u201C_("2!4-JBMFM-JKBA"), 2);
        spr_u2018_ = new sprqqq(sprqzfa.spr_u2156__u201C_("\u00171+<-;'\u0000p\u0000r"), 3, sprilaa.spr_u2156__u201C_("'\u0015\u001b\u0018\u001d\u001f\u0017$@$B"), 3);
        sprqqq[] sprqqqArray = new sprqqq[4];
        sprqqqArray[0] = spr_u2026_;
        sprqqqArray[1] = spr_u203C_;
        sprqqqArray[2] = spr_u2031_;
        sprqqqArray[3] = spr_u2018_;
        spr_u201C_ = sprqqqArray;
    }

    public static sprqqq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprqqq.class, name);
    }
}
