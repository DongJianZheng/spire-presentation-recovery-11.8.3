/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprhna
 *  com.spire.presentation.packages.sprvly
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprhna;
import com.spire.presentation.packages.sprvly;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprxwba
extends recovery.build.EnumBase<sprxwba> {
    public static final /* enum */ sprxwba spr_u2018_ = new sprxwba(sprvly.spr_u2156__u201C_("\u0012^\u0010X\u0007U\u0016D\u0011O\u0003X\t^\u0006"), 0, sprhna.spr_u2156__u201C_("(v\np\u001d}\fL+g\u0019p\u0013v\u001c"), 0);
    private String spr_u2020_;
    public static final /* enum */ sprxwba spr_u2026_ = new sprxwba(sprvly.spr_u2156__u201C_("\u0011O\u0003X\t^\u0006"), 1, sprhna.spr_u2156__u201C_("+g\u0019p\u0013v\u001c"), 1);
    private int spr_u203C_;
    private static final /* synthetic */ sprxwba[] spr_u201D_;
    public static final /* enum */ sprxwba spr_u2031_ = new sprxwba(sprvly.spr_u2156__u201C_("H\u0016Z\f_\u0003I\u0006"), 2, sprhna.spr_u2156__u201C_("@\fr\u0016w\u0019a\u001c"), 2);

    public static sprxwba spr_u25A8__u3020_(long value) {
        int a;
        sprxwba[] a2 = sprxwba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprhna.spr_u2156__u201C_("]\u00173\u0010r\u000evXg\u0010z\u000b3\u000bg\nz\u0016t9\u007f\u0011t\u0016~\u001d}\f"));
    }

    public static sprxwba[] values() {
        return (sprxwba[])spr_u201D_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u203C_;
    }

    static {
        sprxwba[] sprxwbaArray = new sprxwba[3];
        sprxwbaArray[0] = spr_u2018_;
        sprxwbaArray[1] = spr_u2026_;
        sprxwbaArray[2] = spr_u2031_;
        spr_u201D_ = sprxwbaArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    private sprxwba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u203C_ = value;
    }

    public static sprxwba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprxwba.class, name);
    }
}

