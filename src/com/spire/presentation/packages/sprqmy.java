/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprfoo
 *  com.spire.presentation.packages.sprxwg
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprfoo;
import com.spire.presentation.packages.sprxwg;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprqmy
extends recovery.build.EnumBase<sprqmy> {
    public static final /* enum */ sprqmy spr_u00AE_;
    public static final /* enum */ sprqmy spr_u00A9_;
    public static final /* enum */ sprqmy spr_u2019_;
    private String spr_u00B6_;
    private int spr_u201C_;
    public static final /* enum */ sprqmy spr_u2018_;
    public static final /* enum */ sprqmy spr_u2020_;
    private static final /* synthetic */ sprqmy[] spr_u2026_;
    public static final /* enum */ sprqmy spr_u203C_;
    public static final /* enum */ sprqmy spr_u201D_;
    public static final /* enum */ sprqmy spr_u2031_;

    public static sprqmy[] values() {
        return (sprqmy[])spr_u2026_.clone();
    }

    static {
        spr_u2031_ = new sprqmy(sprfoo.spr_u2156__u201C_("z<h$l"), 0, sprxwg.spr_u2156__u201C_("Kvyn}"), 0);
        spr_u00A9_ = new sprqmy(sprfoo.spr_u2156__u201C_("$h3l"), 1, sprxwg.spr_u2156__u201C_("Nyy}"), 1);
        spr_u2019_ = new sprqmy(sprfoo.spr_u2156__u201C_(" l,}+{5g3l"), 2, sprxwg.spr_u2156__u201C_("J}flAJ\u007fvy}"), 2);
        spr_u201D_ = new sprqmy(sprfoo.spr_u2156__u201C_("h!m=f"), 3, sprxwg.spr_u2156__u201C_("Yk|ww"), 3);
        spr_u203C_ = new sprqmy(sprfoo.spr_u2156__u201C_("\u007f=m1f"), 4, sprxwg.spr_u2156__u201C_("Nw|{w"), 4);
        spr_u2018_ = new sprqmy(sprfoo.spr_u2156__u201C_("j<h&}+l8l9l:}"), 5, sprxwg.spr_u2156__u201C_("[vyllA]r}s}pl"), 5);
        spr_u00AE_ = new sprqmy(sprfoo.spr_u2156__u201C_("'a5y1v;g8p"), 6, sprxwg.spr_u2156__u201C_("Mp\u007fh{GQvra"), 6);
        spr_u2020_ = new sprqmy(sprfoo.spr_u2156__u201C_("5e8v l,}+{5g3l"), 7, sprxwg.spr_u2156__u201C_("_trGJ}flAJ\u007fvy}"), 8);
        sprqmy[] sprqmyArray = new sprqmy[8];
        sprqmyArray[0] = spr_u2031_;
        sprqmyArray[1] = spr_u00A9_;
        sprqmyArray[2] = spr_u2019_;
        sprqmyArray[3] = spr_u201D_;
        sprqmyArray[4] = spr_u203C_;
        sprqmyArray[5] = spr_u2018_;
        sprqmyArray[6] = spr_u00AE_;
        sprqmyArray[7] = spr_u2020_;
        spr_u2026_ = sprqmyArray;
    }

    private sprqmy(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u201C_ = value;
    }

    public static sprqmy spr_u25A0__u258E_(int value) {
        int a;
        sprqmy[] a2 = sprqmy.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprfoo.spr_u2156__u201C_(":FTA\u0015_\u0011\t\u0000A\u001dZTZ\u0000[\u001dG\u0013h\u0018@\u0013G\u0019L\u001a]"));
    }

    public static sprqmy valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprqmy.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }
}

