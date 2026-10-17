/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprloia
 *  com.spire.presentation.packages.sprnhl
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprloia;
import com.spire.presentation.packages.sprnhl;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprdts
extends recovery.build.EnumBase<sprdts> {
    private static final /* synthetic */ sprdts[] spr_u00B6_;
    public static final /* enum */ sprdts spr_u201C_ = new sprdts(sprnhl.spr_u2156__u201C_("\u001dy+s<v"), 0, sprloia.spr_u2156__u201C_("\u000ff9l.i"), 0);
    private int spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprdts spr_u2026_;
    public static final /* enum */ sprdts spr_u203C_;
    public static final /* enum */ sprdts spr_u201D_;
    public static final /* enum */ sprdts spr_u2031_;

    static {
        spr_u2031_ = new sprdts(sprnhl.spr_u2156__u201C_("T0\u007f1l<v"), 1, sprloia.spr_u2156__u201C_("K\"`#s.i"), 1);
        spr_u2026_ = new sprdts(sprnhl.spr_u2156__u201C_("\u0014m5l0h5a"), 2, sprloia.spr_u2156__u201C_("\u0006r's\"w'~"), 2);
        spr_u203C_ = new sprdts(sprnhl.spr_u2156__u201C_("W/}+t8a"), 3, sprloia.spr_u2156__u201C_("H=b9k*~"), 3);
        spr_u201D_ = new sprdts(sprnhl.spr_u2156__u201C_("\n{+}<v"), 4, sprloia.spr_u2156__u201C_("\u0018d9b.i"), 4);
        sprdts[] sprdtsArray = new sprdts[5];
        sprdtsArray[0] = spr_u201C_;
        sprdtsArray[1] = spr_u2031_;
        sprdtsArray[2] = spr_u2026_;
        sprdtsArray[3] = spr_u203C_;
        sprdtsArray[4] = spr_u201D_;
        spr_u00B6_ = sprdtsArray;
    }

    public static sprdts spr_u232B__u2557_(long value) {
        int a;
        sprdts[] a2 = sprdts.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprnhl.spr_u2156__u201C_("\u0017wyp8n<8-p0kyk u;w5w>a\ra)}"));
    }

    private sprdts(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2018_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprdts[] values() {
        return (sprdts[])spr_u00B6_.clone();
    }

    public static sprdts valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprdts.class, name);
    }
}

