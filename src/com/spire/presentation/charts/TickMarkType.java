/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprali
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprmdj
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprali;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprmdj;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TickMarkType
extends recovery.build.EnumBase<TickMarkType> {
    private String spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ TickMarkType TICK_MARK_INSIDE;
    public static final /* enum */ TickMarkType TICK_MARK_NONE;
    public static final /* enum */ TickMarkType TICK_MARK_OUTSIDE;
    public static final /* enum */ TickMarkType TICK_MARK_CROSS;
    private static final /* synthetic */ TickMarkType[] spr_u2031_;

    public int getValue() {
        return this.spr_u201D_;
    }

    static {
        TICK_MARK_NONE = new TickMarkType(sprali.spr_u2156__u201C_("i$~&b |?v2s\"s("), 0, sprmdj.spr_u2156__u201C_("8\t\u000f\u000b3-\r\u0012\u0007?\"\u000f\u0002\u0005"), 0);
        TICK_MARK_CROSS = new TickMarkType(sprali.spr_u2156__u201C_("9t.v2p,o&b.o\"n>"), 1, sprmdj.spr_u2156__u201C_("4\u0005\u0003\u0007?!\u0001\u001e\u000b3#\u001e\u000f\u001f\u0013"), 1);
        TICK_MARK_INSIDE = new TickMarkType(sprali.spr_u2156__u201C_("i$~&b |?v2t#n$y("), 2, sprmdj.spr_u2156__u201C_("8\t\u000f\u000b3-\r\u0012\u0007?%\u000e\u001f\t\b\u0005"), 2);
        TICK_MARK_OUTSIDE = new TickMarkType(sprali.spr_u2156__u201C_("9t.v2p,o&b\"h9n$y("), 3, sprmdj.spr_u2156__u201C_("4\u0005\u0003\u0007?!\u0001\u001e\u000b3/\u0019\u0014\u001f\t\b\u0005"), 3);
        TickMarkType[] tickMarkTypeArray = new TickMarkType[4];
        tickMarkTypeArray[0] = TICK_MARK_NONE;
        tickMarkTypeArray[1] = TICK_MARK_CROSS;
        tickMarkTypeArray[2] = TICK_MARK_INSIDE;
        tickMarkTypeArray[3] = TICK_MARK_OUTSIDE;
        spr_u2031_ = tickMarkTypeArray;
    }

    private TickMarkType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public static TickMarkType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TickMarkType.class, name);
    }

    public static TickMarkType[] values() {
        return (TickMarkType[])spr_u2031_.clone();
    }

    public static TickMarkType getTickMarkTypeFromValue(long value) {
        int a;
        TickMarkType[] a2 = TickMarkType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprali.spr_u2156__u201C_("s\u0002\u001d\u0005\\\u001bXMI\u0005T\u001e\u001d\u001eI\u001fT\u0003Z,Q\u0004Z\u0003P\bS\u0019"));
    }

    public String getName() {
        return this.spr_u203C_;
    }
}

