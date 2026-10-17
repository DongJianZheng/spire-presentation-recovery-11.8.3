/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprctr
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprpdo
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprctr;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprpdo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spruiy
extends recovery.build.EnumBase<spruiy> {
    private int spr_u2018_;
    public static final /* enum */ spruiy spr_u2020_;
    public static final /* enum */ spruiy spr_u2026_;
    public static final /* enum */ spruiy spr_u203C_;
    private static final /* synthetic */ spruiy[] spr_u201D_;
    private String spr_u2031_;

    private spruiy(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2018_ = value;
    }

    public static spruiy valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spruiy.class, name);
    }

    public static spruiy[] values() {
        return (spruiy[])spr_u201D_.clone();
    }

    public void spr_u2503__u00AC_(String name) {
        this.spr_u2031_ = name;
    }

    static {
        spr_u203C_ = new spruiy(sprctr.spr_u2156__u201C_("(!*>,< \r\u000f=,<\u001a\u0010 $ >"), 0, sprpdo.spr_u2156__u201C_(".h,w*u&D\tt*u\u001cY&m&w"), 0);
        spr_u2020_ = new spruiy(sprctr.spr_u2156__u201C_("(!*>,< \r\u000f=,<\u001a\u001f,&  "), 1, sprpdo.spr_u2156__u201C_(".h,w*u&D\tt*u\u001cV*o&i"), 1);
        spr_u2026_ = new spruiy(sprctr.spr_u2156__u201C_("(!*>,< \r\u000f=,<\u001a\u0000*'+6"), 2, sprpdo.spr_u2156__u201C_(".h,w*u&D\tt*u\u001cI,n-\u007f"), 2);
        spruiy[] spruiyArray = new spruiy[3];
        spruiyArray[0] = spr_u203C_;
        spruiyArray[1] = spr_u2020_;
        spruiyArray[2] = spr_u2026_;
        spr_u201D_ = spruiyArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static spruiy spr_u215D__u2584_(int value) {
        int a;
        spruiy[] a2 = spruiy.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprctr.spr_u2156__u201C_("\u000b=e:$$ r1:,!e!<?'=)=\"+\u0011+57"));
    }

    public void spr_u224C__u252C_(int value) {
        this.spr_u2018_ = value;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }
}

