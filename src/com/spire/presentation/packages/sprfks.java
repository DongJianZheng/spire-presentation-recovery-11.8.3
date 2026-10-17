/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spraqy
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprgjd
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spraqy;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprgjd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprfks
extends recovery.build.EnumBase<sprfks> {
    private static final /* synthetic */ sprfks[] spr_u201C_;
    public static final /* enum */ sprfks spr_u2018_;
    private String spr_u2020_;
    private int spr_u2026_;
    public static final /* enum */ sprfks spr_u203C_;
    public static final /* enum */ sprfks spr_u201D_;
    public static final /* enum */ sprfks spr_u2031_;

    public static sprfks spr_u2544__u2547_(long value) {
        int a;
        sprfks[] a2 = sprfks.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprgjd.spr_u2156__u201C_("b\u001c\f\u001bM\u0005ISX\u001bE\u0000\f\u0000U\u001eN\u001c@\u001cK\nx\n\\\u0016"));
    }

    static {
        spr_u203C_ = new sprfks(spraqy.spr_u2156__u201C_("\u0017|\u0015x\u0006u\u0007"), 0, "Default", -1);
        spr_u2018_ = new sprfks(sprgjd.spr_u2156__u201C_("!c&b7"), 1, spraqy.spr_u2156__u201C_("\u0001V&W7"), 0);
        spr_u2031_ = new sprfks(sprgjd.spr_u2156__u201C_("\u007f\"y2~6"), 2, spraqy.spr_u2156__u201C_("j\"L2K6"), 1);
        spr_u201D_ = new sprfks(sprgjd.spr_u2156__u201C_("j?m'"), 3, spraqy.spr_u2156__u201C_("\u007f?X'"), 2);
        sprfks[] sprfksArray = new sprfks[4];
        sprfksArray[0] = spr_u203C_;
        sprfksArray[1] = spr_u2018_;
        sprfksArray[2] = spr_u2031_;
        sprfksArray[3] = spr_u201D_;
        spr_u201C_ = sprfksArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public int spr_u2540_() {
        return this.spr_u2026_;
    }

    private sprfks(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2026_ = value;
    }

    public static sprfks valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprfks.class, name);
    }

    public static sprfks[] values() {
        return (sprfks[])spr_u201C_.clone();
    }
}

