/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprmuaa
 *  com.spire.presentation.packages.sprxhj
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprmuaa;
import com.spire.presentation.packages.sprxhj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprjxaa
extends recovery.build.EnumBase<sprjxaa> {
    private int spr_u2018_;
    public static final /* enum */ sprjxaa spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprjxaa spr_u203C_;
    public static final /* enum */ sprjxaa spr_u201D_;
    private static final /* synthetic */ sprjxaa[] spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprjxaa[] values() {
        return (sprjxaa[])spr_u2031_.clone();
    }

    private sprjxaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprjxaa spr_u21A0__u3181_(long value) {
        int a;
        sprjxaa[] a2 = sprjxaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprxhj.spr_u2156__u201C_("\u0001\u001do\u001a.\u0004*R;\u001a&\u0001o\u0001;\u0000&\u001c(3#\u001b(\u001c\"\u0017!\u0006"));
    }

    static {
        spr_u201D_ = new sprjxaa(sprmuaa.spr_u2156__u201C_("m4q/"), 0, sprxhj.spr_u2156__u201C_("\u001c\u001e \u0005"), 0);
        spr_u2020_ = new sprjxaa(sprmuaa.spr_u2156__u201C_("s=z1k5"), 1, sprxhj.spr_u2156__u201C_("\u0002\u0017+\u001b:\u001f"), 1);
        spr_u203C_ = new sprjxaa(sprmuaa.spr_u2156__u201C_("x9m,"), 2, sprxhj.spr_u2156__u201C_("\t\u0013<\u0006"), 2);
        sprjxaa[] sprjxaaArray = new sprjxaa[3];
        sprjxaaArray[0] = spr_u201D_;
        sprjxaaArray[1] = spr_u2020_;
        sprjxaaArray[2] = spr_u203C_;
        spr_u2031_ = sprjxaaArray;
    }

    public static sprjxaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprjxaa.class, name);
    }
}

