/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbme
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprpdp
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprbme;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprpdp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TimeNodePresetClassType
extends recovery.build.EnumBase<TimeNodePresetClassType> {
    public static final /* enum */ TimeNodePresetClassType PATH;
    private String spr_u203C_;
    public static final /* enum */ TimeNodePresetClassType EMPHASIS;
    public static final /* enum */ TimeNodePresetClassType EXIT;
    private int spr_u201D_;
    public static final /* enum */ TimeNodePresetClassType ENTRANCE;
    public static final /* enum */ TimeNodePresetClassType MEDIA_CALL;
    private static final /* synthetic */ TimeNodePresetClassType[] spr_u2031_;
    public static final /* enum */ TimeNodePresetClassType NONE;
    public static final /* enum */ TimeNodePresetClassType VERB;

    static {
        NONE = new TimeNodePresetClassType(sprbme.spr_u2156__u201C_("!\u0005!\u000f"), 0, sprpdp.spr_u2156__u201C_("H h*"), 0);
        ENTRANCE = new TimeNodePresetClassType(sprbme.spr_u2156__u201C_("*\u0004;\u0018.\u0004,\u000f"), 1, sprpdp.spr_u2156__u201C_("C!r=g!e*"), 1);
        EXIT = new TimeNodePresetClassType(sprbme.spr_u2156__u201C_("*\u0012&\u001e"), 2, sprpdp.spr_u2156__u201C_("C7o;"), 2);
        EMPHASIS = new TimeNodePresetClassType(sprbme.spr_u2156__u201C_("*\u0007?\u0002.\u0019&\u0019"), 3, sprpdp.spr_u2156__u201C_("C\"v'g<o<"), 3);
        PATH = new TimeNodePresetClassType(sprbme.spr_u2156__u201C_("?\u000b;\u0002"), 4, sprpdp.spr_u2156__u201C_("V.r'"), 4);
        VERB = new TimeNodePresetClassType(sprbme.spr_u2156__u201C_("9\u000f=\b"), 5, sprpdp.spr_u2156__u201C_("P*t-"), 5);
        MEDIA_CALL = new TimeNodePresetClassType(sprbme.spr_u2156__u201C_("\"\u000f+\u0003.\u0015,\u000b#\u0006"), 6, sprpdp.spr_u2156__u201C_("K*b&g\u0010E.j#"), 6);
        TimeNodePresetClassType[] timeNodePresetClassTypeArray = new TimeNodePresetClassType[7];
        timeNodePresetClassTypeArray[0] = NONE;
        timeNodePresetClassTypeArray[1] = ENTRANCE;
        timeNodePresetClassTypeArray[2] = EXIT;
        timeNodePresetClassTypeArray[3] = EMPHASIS;
        timeNodePresetClassTypeArray[4] = PATH;
        timeNodePresetClassTypeArray[5] = VERB;
        timeNodePresetClassTypeArray[6] = MEDIA_CALL;
        spr_u2031_ = timeNodePresetClassTypeArray;
    }

    public static TimeNodePresetClassType[] values() {
        return (TimeNodePresetClassType[])spr_u2031_.clone();
    }

    private TimeNodePresetClassType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public static TimeNodePresetClassType getStringAlignmentFromValue(int value) {
        int a;
        TimeNodePresetClassType[] a2 = TimeNodePresetClassType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprbme.spr_u2156__u201C_("!%O\"\u000e<\nj\u001b\"\u00069O9\u001b8\u0006$\b\u000b\u0003#\b$\u0002/\u0001>"));
    }

    public static TimeNodePresetClassType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TimeNodePresetClassType.class, name);
    }
}

