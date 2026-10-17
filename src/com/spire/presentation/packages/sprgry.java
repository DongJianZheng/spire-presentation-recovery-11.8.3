/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjmb
 *  com.spire.presentation.packages.sprzbr
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjmb;
import com.spire.presentation.packages.sprzbr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprgry
extends recovery.build.EnumBase<sprgry> {
    public static final /* enum */ sprgry spr_u2020_;
    private String spr_u2026_;
    private static final /* synthetic */ sprgry[] spr_u203C_;
    public static final /* enum */ sprgry spr_u201D_;
    private int spr_u2031_;

    public static sprgry valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprgry.class, name);
    }

    public static sprgry[] values() {
        return (sprgry[])spr_u203C_.clone();
    }

    static {
        spr_u201D_ = new sprgry(sprzbr.spr_u2156__u201C_(".h<p8\u007f)y-e"), 0, sprjmb.spr_u2156__u201C_("*\f\u0018\u0014\u001c;-\u001d\t\u0001"), 1);
        spr_u2020_ = new sprgry(sprzbr.spr_u2156__u201C_(".o(n9\u007f)y-e"), 1, sprjmb.spr_u2156__u201C_("*\u000b\f\n\u001d;-\u001d\t\u0001"), 2);
        sprgry[] sprgryArray = new sprgry[2];
        sprgryArray[0] = spr_u201D_;
        sprgryArray[1] = spr_u2020_;
        spr_u203C_ = sprgryArray;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    public static sprgry spr_u2120__u258D_(long value) {
        int a;
        sprgry[] a2 = sprgry.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprzbr.spr_u2156__u201C_("3O]H\u001cV\u0018\u0000\tH\u0014S]S\tR\u0014N\u001aa\u0011I\u001aN\u0010E\u0013T"));
    }

    private sprgry(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2031_ = value;
    }
}
