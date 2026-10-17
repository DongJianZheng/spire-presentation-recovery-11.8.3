/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprgny
 *  com.spire.presentation.packages.sprhjea
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprgny;
import com.spire.presentation.packages.sprhjea;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprueba
extends recovery.build.EnumBase<sprueba> {
    public static final /* enum */ sprueba spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprueba spr_u2020_;
    public static final /* enum */ sprueba spr_u2026_;
    public static final /* enum */ sprueba spr_u203C_;
    private String spr_u201D_;
    private static final /* synthetic */ sprueba[] spr_u2031_;

    public static sprueba spr_u2536__u322B__u20E1_(int value) {
        int a;
        sprueba[] a2 = sprueba.values();
        int a3 = a2.length;
        int n = a = 0;
        while (n < a3) {
            sprueba a4 = a2[a];
            if (value == a4.spr_u2540_()) {
                return a4;
            }
            n = ++a;
        }
        throw new sprdmia(sprgny.spr_u2156__u201C_("B\u0000,\u0007m\u0019iOx\u0007e\u001c,.y\u000be\u0000X\u0016|\n"));
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static sprueba[] values() {
        return (sprueba[])spr_u2031_.clone();
    }

    static {
        spr_u2020_ = new sprueba(sprhjea.spr_u2156__u201C_("\"\b \u0004/\u0013"), 0, sprgny.spr_u2156__u201C_("@\u0006b\nm\u001d"), 0);
        spr_u201C_ = new sprueba(sprhjea.spr_u2156__u201C_("\u0013+\u0002:\u0000 \u0006\"\u0004"), 1, sprgny.spr_u2156__u201C_("=i\fx\u000eb\b`\n"), 1);
        spr_u2026_ = new sprueba(sprhjea.spr_u2156__u201C_("<\u0000*\b/\r"), 2, sprgny.spr_u2156__u201C_("^\u000eh\u0006m\u0003"), 2);
        spr_u203C_ = new sprueba(sprhjea.spr_u2156__u201C_(">\u0000:\t"), 3, sprgny.spr_u2156__u201C_("\\\u000ex\u0007"), 3);
        sprueba[] spruebaArray = new sprueba[4];
        spruebaArray[0] = spr_u2020_;
        spruebaArray[1] = spr_u201C_;
        spruebaArray[2] = spr_u2026_;
        spruebaArray[3] = spr_u203C_;
        spr_u2031_ = spruebaArray;
    }

    private sprueba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2018_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprueba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprueba.class, name);
    }
}

