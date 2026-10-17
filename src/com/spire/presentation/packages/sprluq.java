/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprqad
 *  com.spire.presentation.packages.sprvoy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprqad;
import com.spire.presentation.packages.sprvoy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprluq
extends recovery.build.EnumBase<sprluq> {
    private String spr_u201C_;
    public static final /* enum */ sprluq spr_u2018_;
    private static final /* synthetic */ sprluq[] spr_u2020_;
    public static final /* enum */ sprluq spr_u2026_;
    public static final /* enum */ sprluq spr_u203C_;
    public static final /* enum */ sprluq spr_u201D_;
    private int spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    private sprluq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprluq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprluq.class, name);
    }

    public static sprluq[] values() {
        return (sprluq[])spr_u2020_.clone();
    }

    static {
        spr_u2026_ = new sprluq(sprqad.spr_u2156__u201C_("b#{5e4p\"v8b+e {#a!e2h3"), 0, sprvoy.spr_u2156__u201C_("\u001c\u0019\u0005\u000f\u001b\u000e\u000e\u0018\b\u0002\u001c\u0011\u001b\u001a\u0005\u0019\u001f\u001b\u001b\b\u0016\t"), 0);
        spr_u203C_ = new sprluq(sprqad.spr_u2156__u201C_("!`8v&w3a5{!h&c8e&"), 1, sprvoy.spr_u2156__u201C_("\u001b\u001e\u0002\b\u001c\t\t\u001f\u000f\u0005\u001b\u0016\u001c\u001d\u0002\u001b\u001c"), 1);
        spr_u2018_ = new sprluq(sprqad.spr_u2156__u201C_("!`8v&w3a5{!h&c8`.v\"g3"), 2, sprvoy.spr_u2156__u201C_("\u001b\u001e\u0002\b\u001c\t\t\u001f\u000f\u0005\u001b\u0016\u001c\u001d\u0002\u001e\u0014\b\u0018\u0019\t"), 2);
        spr_u201D_ = new sprluq(sprqad.spr_u2156__u201C_("!`8v&w3a5{!h&c8g+m7"), 3, sprvoy.spr_u2156__u201C_("\u001b\u001e\u0002\b\u001c\t\t\u001f\u000f\u0005\u001b\u0016\u001c\u001d\u0002\u0019\u0011\u0013\r"), 4);
        sprluq[] sprluqArray = new sprluq[4];
        sprluqArray[0] = spr_u2026_;
        sprluqArray[1] = spr_u203C_;
        sprluqArray[2] = spr_u2018_;
        sprluqArray[3] = spr_u201D_;
        spr_u2020_ = sprluqArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }
}

