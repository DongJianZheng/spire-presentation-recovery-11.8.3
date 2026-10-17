/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.data.table.DataColumn
 *  com.spire.presentation.packages.sprzye
 */
package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;
import com.spire.presentation.packages.sprzye;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprsir
extends recovery.build.EnumBase<sprsir> {
    private String spr_u2018_;
    public static final /* enum */ sprsir spr_u2020_;
    public static final /* enum */ sprsir spr_u2026_;
    private static final /* synthetic */ sprsir[] spr_u203C_;
    public static final /* enum */ sprsir spr_u201D_;
    private int spr_u2031_;

    static {
        spr_u201D_ = new sprsir(sprzye.spr_u2156__u201C_("\u0007}\rl\fz\u0005v\u0006`\u0001|\u0006"), 0, DataColumn.spr_u2156__u201C_("=\u001f\u0017.6\u0018\u001f\u0014\u001c\u0002\u001b\u001e\u001c"), 0);
        spr_u2026_ = new sprsir(sprzye.spr_u2156__u201C_("\u001cd\u0007l\fz\u0005v\u0006`\u0001|\u0006"), 1, DataColumn.spr_u2156__u201C_("&\u0006\u001d.6\u0018\u001f\u0014\u001c\u0002\u001b\u001e\u001c"), 1);
        spr_u2020_ = new sprsir(sprzye.spr_u2156__u201C_("p\u001d`\u001c|\u0005"), 2, DataColumn.spr_u2156__u201C_("2\u0007\u0002\u0006\u001e\u001f"), 2);
        sprsir[] sprsirArray = new sprsir[3];
        sprsirArray[0] = spr_u201D_;
        sprsirArray[1] = spr_u2026_;
        sprsirArray[2] = spr_u2020_;
        spr_u203C_ = sprsirArray;
    }

    private sprsir(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprsir[] values() {
        return (sprsir[])spr_u203C_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    public static sprsir valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprsir.class, name);
    }
}

