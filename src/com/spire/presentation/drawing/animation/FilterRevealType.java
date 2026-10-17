/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprknf
 *  com.spire.presentation.packages.sprycga
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprknf;
import com.spire.presentation.packages.sprycga;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class FilterRevealType
extends recovery.build.EnumBase<FilterRevealType> {
    private static final /* synthetic */ FilterRevealType[] spr_u203C_;
    public static final /* enum */ FilterRevealType NONE;
    public static final /* enum */ FilterRevealType IN;
    private int spr_u201D_;
    public static final /* enum */ FilterRevealType UN_DEFINED;
    private String spr_u2031_;
    public static final /* enum */ FilterRevealType OUT;

    public String getName() {
        return this.spr_u2031_;
    }

    static {
        UN_DEFINED = new FilterRevealType(sprycga.spr_u2156__u201C_("i;c1y3u;y1"), 0, sprknf.spr_u2156__u201C_("a\u0015k?Q\u001d]\u0015Q\u001f"), -1);
        NONE = new FilterRevealType(sprycga.spr_u2156__u201C_("r:r0"), 1, sprknf.spr_u2156__u201C_("z\u0014Z\u001e"), 0);
        IN = new FilterRevealType(sprycga.spr_u2156__u201C_("u;"), 2, sprknf.spr_u2156__u201C_("}\u0015"), 1);
        OUT = new FilterRevealType(sprycga.spr_u2156__u201C_(":i!"), 3, sprknf.spr_u2156__u201C_("4A\u000f"), 2);
        FilterRevealType[] filterRevealTypeArray = new FilterRevealType[4];
        filterRevealTypeArray[0] = UN_DEFINED;
        filterRevealTypeArray[1] = NONE;
        filterRevealTypeArray[2] = IN;
        filterRevealTypeArray[3] = OUT;
        spr_u203C_ = filterRevealTypeArray;
    }

    public static FilterRevealType getFilterRevealTypeFromValue(long value) {
        int a;
        FilterRevealType[] a2 = FilterRevealType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprycga.spr_u2156__u201C_("r\u001a\u001c\u001d]\u0003YUH\u001dU\u0006\u001c\u0006E\u0018^\u001aP\u001a[\fh\fL\u0010"));
    }

    public static FilterRevealType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(FilterRevealType.class, name);
    }

    private FilterRevealType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static FilterRevealType[] values() {
        return (FilterRevealType[])spr_u203C_.clone();
    }
}

