/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sproeb
 *  com.spire.presentation.packages.sprtoba
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sproeb;
import com.spire.presentation.packages.sprtoba;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TickLabelPositionType
extends recovery.build.EnumBase<TickLabelPositionType> {
    private int spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ TickLabelPositionType TICK_LABEL_POSITION_LOW;
    public static final /* enum */ TickLabelPositionType TICK_LABEL_POSITION_HIGH;
    public static final /* enum */ TickLabelPositionType TICK_LABEL_POSITION_NONE;
    private static final /* synthetic */ TickLabelPositionType[] spr_u2031_;
    public static final /* enum */ TickLabelPositionType TICK_LABEL_POSITION_NEXT_TO_AXIS;

    public static TickLabelPositionType[] values() {
        return (TickLabelPositionType[])spr_u2031_.clone();
    }

    public static TickLabelPositionType getTickLabelPositionTypeFromValue(long value) {
        int a;
        TickLabelPositionType[] a2 = TickLabelPositionType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sproeb.spr_u2156__u201C_("\bpfw'i#?2w/lfl2m/q!^*v!q+z(k"));
    }

    static {
        TICK_LABEL_POSITION_HIGH = new TickLabelPositionType(sprtoba.spr_u2156__u201C_("[\u001dL\u001fP\u0018N\u0016J\u0018P\u0004@\u0007F\u0000F\u001bA\u000bG\u001dH\u001c"), 0, sproeb.spr_u2156__u201C_("\u0012v%t\u0019S'}#s\u0019O)l/k/p(@\u000ev!w"), 0);
        TICK_LABEL_POSITION_LOW = new TickLabelPositionType(sprtoba.spr_u2156__u201C_("\u0000F\u0017D\u000bC\u0015M\u0011C\u000b_\u001b\\\u001d[\u001d@\u001aP\u0018@\u0003"), 1, sproeb.spr_u2156__u201C_("K/|-@\n~$z*@\u0016p5v2v)q\u0019S)h"), 1);
        TICK_LABEL_POSITION_NEXT_TO_AXIS = new TickLabelPositionType(sprtoba.spr_u2156__u201C_("[\u001dL\u001fP\u0018N\u0016J\u0018P\u0004@\u0007F\u0000F\u001bA\u000bA\u0011W\u0000P\u0000@\u000bN\fF\u0007"), 2, sproeb.spr_u2156__u201C_("\u0012v%t\u0019S'}#s\u0019O)l/k/p(@\bz>k\u0019K)@\u0007g/l"), 2);
        TICK_LABEL_POSITION_NONE = new TickLabelPositionType(sprtoba.spr_u2156__u201C_("[\u001dL\u001fP\u0018N\u0016J\u0018P\u0004@\u0007F\u0000F\u001bA\u000bA\u001bA\u0011"), 3, sproeb.spr_u2156__u201C_("\u0012v%t\u0019S'}#s\u0019O)l/k/p(@\bp(z"), 3);
        TickLabelPositionType[] tickLabelPositionTypeArray = new TickLabelPositionType[4];
        tickLabelPositionTypeArray[0] = TICK_LABEL_POSITION_HIGH;
        tickLabelPositionTypeArray[1] = TICK_LABEL_POSITION_LOW;
        tickLabelPositionTypeArray[2] = TICK_LABEL_POSITION_NEXT_TO_AXIS;
        tickLabelPositionTypeArray[3] = TICK_LABEL_POSITION_NONE;
        spr_u2031_ = tickLabelPositionTypeArray;
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    public String getName() {
        return this.spr_u201D_;
    }

    private TickLabelPositionType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public static TickLabelPositionType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TickLabelPositionType.class, name);
    }
}

