/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprauq
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjvo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprauq;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjvo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprejba
extends recovery.build.EnumBase<sprejba> {
    public static final /* enum */ sprejba spr_u2046_;
    public static final /* enum */ sprejba spr_u2122_;
    public static final /* enum */ sprejba spr_u2021_;
    public static final /* enum */ sprejba spr_u2022_;
    private String spr_u00AE_;
    private static final /* synthetic */ sprejba[] spr_u00A9_;
    public static final /* enum */ sprejba spr_u2019_;
    public static final /* enum */ sprejba spr_u00B6_;
    public static final /* enum */ sprejba spr_u201C_;
    public static final /* enum */ sprejba spr_u2018_;
    public static final /* enum */ sprejba spr_u2020_;
    public static final /* enum */ sprejba spr_u2026_;
    public static final /* enum */ sprejba spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprejba spr_u2031_;

    static {
        spr_u201C_ = new sprejba(sprauq.spr_u2156__u201C_("U\u0002U\b"), 0, sprjvo.spr_u2156__u201C_("\u0003\u0007#\r"), 0);
        spr_u2031_ = new sprejba(sprauq.spr_u2156__u201C_("\u001eT\u0001R\t"), 1, sprjvo.spr_u2156__u201C_(";\"\u0004$\f"), 0);
        spr_u2026_ = new sprejba(sprauq.spr_u2156__u201C_("_\fH\u0005"), 2, sprjvo.spr_u2156__u201C_("\t\t>\u0000"), 1);
        spr_u2021_ = new sprejba(sprauq.spr_u2156__u201C_("\tT\u0019"), 3, sprjvo.spr_u2156__u201C_(",\"\u001c"), 2);
        spr_u2019_ = new sprejba(sprauq.spr_u2156__u201C_("_\fH\u0005D\tT\u0019"), 4, sprjvo.spr_u2156__u201C_("\t\t>\u0000\u0012,\"\u001c"), 3);
        spr_u2122_ = new sprejba(sprauq.spr_u2156__u201C_("_\fH\u0005D\tT\u0019D\tT\u0019"), 5, sprjvo.spr_u2156__u201C_("\t\t>\u0000\u0012,\"\u001c\u0012,\"\u001c"), 4);
        spr_u2046_ = new sprejba(sprauq.spr_u2156__u201C_("W\u0002U\nD\tT\u0019"), 6, sprjvo.spr_u2156__u201C_("\u0001\u0007#\u000f\u0012,\"\u001c"), 5);
        spr_u00B6_ = new sprejba(sprauq.spr_u2156__u201C_("\u0001T\u0003\\\u0012_\fH\u0005"), 7, sprjvo.spr_u2156__u201C_("$\"\u0006*7\t\t>\u0000"), 6);
        spr_u2018_ = new sprejba(sprauq.spr_u2156__u201C_("M\bI\u0014D\u0001T\u0003\\\u0012_\fH\u0005"), 8, sprjvo.spr_u2156__u201C_("\u001b\r?\u0011\u0012$\"\u0006*7\t\t>\u0000"), 7);
        spr_u2022_ = new sprejba(sprauq.spr_u2156__u201C_("\u0001T\u0003\\\u0012_\fH\u0005D\tT\u0019"), 9, sprjvo.spr_u2156__u201C_("$\"\u0006*7\t\t>\u0000\u0012,\"\u001c"), 8);
        spr_u203C_ = new sprejba(sprauq.spr_u2156__u201C_("M\bI\u0014D\u0001T\u0003\\\u0012_\fH\u0005D\tT\u0019"), 10, sprjvo.spr_u2156__u201C_("\u001b\r?\u0011\u0012$\"\u0006*7\t\t>\u0000\u0012,\"\u001c"), 9);
        spr_u2020_ = new sprejba(sprauq.spr_u2156__u201C_("\u0001T\u0003\\\u0012_\fH\u0005D\tT\u0019D\tT\u0019"), 11, sprjvo.spr_u2156__u201C_("$\"\u0006*7\t\t>\u0000\u0012,\"\u001c\u0012,\"\u001c"), 10);
        sprejba[] sprejbaArray = new sprejba[12];
        sprejbaArray[0] = spr_u201C_;
        sprejbaArray[1] = spr_u2031_;
        sprejbaArray[2] = spr_u2026_;
        sprejbaArray[3] = spr_u2021_;
        sprejbaArray[4] = spr_u2019_;
        sprejbaArray[5] = spr_u2122_;
        sprejbaArray[6] = spr_u2046_;
        sprejbaArray[7] = spr_u00B6_;
        sprejbaArray[8] = spr_u2018_;
        sprejbaArray[9] = spr_u2022_;
        sprejbaArray[10] = spr_u203C_;
        sprejbaArray[11] = spr_u2020_;
        spr_u00A9_ = sprejbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00AE_;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    public static sprejba[] values() {
        return (sprejba[])spr_u00A9_.clone();
    }

    public static sprejba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprejba.class, name);
    }

    public static sprejba spr_u322C__u20DD__u322E__u20DE_(long value) {
        int a;
        sprejba[] a2 = sprejba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprauq.spr_u2156__u201C_("U\";%z;~mo%r>;>o?r#|\fw$|#v(u9"));
    }

    private sprejba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00AE_ = displayName;
        this.spr_u201D_ = value;
    }
}

