/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnjj
 *  com.spire.presentation.packages.sprqtp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprnjj;
import com.spire.presentation.packages.sprqtp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
final class sprtsaa
extends recovery.build.EnumBase<sprtsaa> {
    public static final /* enum */ sprtsaa spr_u00B6_;
    public static final /* enum */ sprtsaa spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprtsaa spr_u2020_;
    public static final /* enum */ sprtsaa spr_u2026_;
    private static final /* synthetic */ sprtsaa[] spr_u203C_;
    public static final /* enum */ sprtsaa spr_u201D_;
    private String spr_u2031_;

    public static sprtsaa[] values() {
        return (sprtsaa[])spr_u203C_.clone();
    }

    static {
        spr_u201C_ = new sprtsaa(sprqtp.spr_u2156__u201C_("'\u001d+\u0017:\u0010:\u0000"), 0, sprnjj.spr_u2156__u201C_(":\u0017\u0016\u001d\u0007\u001a\u0007\n"), 0);
        spr_u2020_ = new sprtsaa(sprqtp.spr_u2156__u201C_("\r<\u0018 \n\"\u0018:\u001c"), 1, sprnjj.spr_u2156__u201C_("'\u0001\u0012\u001d\u0000\u001f\u0012\u0007\u0016"), 1);
        spr_u201D_ = new sprtsaa(sprqtp.spr_u2156__u201C_("\n-\u0018\"\u001c"), 2, sprnjj.spr_u2156__u201C_(" \u0010\u0012\u001f\u0016"), 2);
        spr_u2026_ = new sprtsaa(sprqtp.spr_u2156__u201C_("<\u0016:\u0018:\u001c"), 3, sprnjj.spr_u2156__u201C_("!\u001c\u0007\u0012\u0007\u0016"), 3);
        spr_u00B6_ = new sprtsaa(sprqtp.spr_u2156__u201C_("(\u000b+\u001c1\r<\u0018 \n(\u0016<\u0014"), 4, sprnjj.spr_u2156__u201C_("5\u0001\u0016\u0016,'\u0001\u0012\u001d\u0000\u0015\u001c\u0001\u001e"), 4);
        sprtsaa[] sprtsaaArray = new sprtsaa[5];
        sprtsaaArray[0] = spr_u201C_;
        sprtsaaArray[1] = spr_u2020_;
        sprtsaaArray[2] = spr_u201D_;
        sprtsaaArray[3] = spr_u2026_;
        sprtsaaArray[4] = spr_u00B6_;
        spr_u203C_ = sprtsaaArray;
    }

    private sprtsaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprtsaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtsaa.class, name);
    }
}
