/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbva
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjnn
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprbva;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjnn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprqkba
extends recovery.build.EnumBase<sprqkba> {
    public static final /* enum */ sprqkba spr_u2019_ = new sprqkba(sprjnn.spr_u2156__u201C_("\u00115\u0011?"), 0, sprbva.spr_u2156__u201C_("l|Lv"), 0);
    public static final /* enum */ sprqkba spr_u00B6_;
    public static final /* enum */ sprqkba spr_u201C_;
    private static final /* synthetic */ sprqkba[] spr_u2018_;
    public static final /* enum */ sprqkba spr_u2020_;
    public static final /* enum */ sprqkba spr_u2026_;
    private String spr_u203C_;
    public static final /* enum */ sprqkba spr_u201D_;
    private int spr_u2031_;

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprqkba[] values() {
        return (sprqkba[])spr_u2018_.clone();
    }

    public static sprqkba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprqkba.class, name);
    }

    public static sprqkba spr_u2538__u2593_(long value) {
        int a;
        sprqkba[] a2 = sprqkba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprbva.spr_u2156__u201C_("l|\u0002{CeG3V{K`\u0002`VaK}ERNzE}OvLg"));
    }

    private sprqkba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    static {
        spr_u201D_ = new sprqkba(sprjnn.spr_u2156__u201C_("\f3\u0011=\u0013?"), 1, sprbva.spr_u2156__u201C_("qzLtNv"), 0);
        spr_u2020_ = new sprqkba(sprjnn.spr_u2156__u201C_(".\u00173\u0011%\u000b2\u00164"), 2, sprbva.spr_u2156__u201C_("GJzLLv{K}"), 1);
        spr_u201C_ = new sprqkba(sprjnn.spr_u2156__u201C_("\u000b2\u00164\u0000.\u00173\u001c1"), 3, sprbva.spr_u2156__u201C_("v{K}}GJzAx"), 2);
        spr_u2026_ = new sprqkba(sprjnn.spr_u2156__u201C_("\u000b2\u00169\u0014%\u000b2\u00164"), 4, sprbva.spr_u2156__u201C_("v{KpILv{K}"), 3);
        spr_u00B6_ = new sprqkba(sprjnn.spr_u2156__u201C_("\u000b2\u00169\u0014%\u001d?\u000b-\u001a?\u0011%\u000b2\u00164"), 5, sprbva.spr_u2156__u201C_("v{KpIL`vVdGvLLv{K}"), 4);
        sprqkba[] sprqkbaArray = new sprqkba[6];
        sprqkbaArray[0] = spr_u2019_;
        sprqkbaArray[1] = spr_u201D_;
        sprqkbaArray[2] = spr_u2020_;
        sprqkbaArray[3] = spr_u201C_;
        sprqkbaArray[4] = spr_u2026_;
        sprqkbaArray[5] = spr_u00B6_;
        spr_u2018_ = sprqkbaArray;
    }
}

