/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprope
 *  com.spire.presentation.packages.sprzuo
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprope;
import com.spire.presentation.packages.sprzuo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class FilterEffectSubtype
extends recovery.build.EnumBase<FilterEffectSubtype> {
    private String spr_u203C_;
    public static final /* enum */ FilterEffectSubtype SPOKES_4;
    public static final /* enum */ FilterEffectSubtype SPOKES_2;
    public static final /* enum */ FilterEffectSubtype SPOKES_1;
    public static final /* enum */ FilterEffectSubtype ACROSS;
    public static final /* enum */ FilterEffectSubtype FROM_TOP;
    public static final /* enum */ FilterEffectSubtype VERTICAL;
    public static final /* enum */ FilterEffectSubtype FROM_LEFT;
    public static final /* enum */ FilterEffectSubtype NONE;
    public static final /* enum */ FilterEffectSubtype RIGHT;
    public static final /* enum */ FilterEffectSubtype FROM_RIGHT;
    public static final /* enum */ FilterEffectSubtype OUT_HORIZONTAL;
    public static final /* enum */ FilterEffectSubtype UP_LEFT;
    public static final /* enum */ FilterEffectSubtype DOWN;
    public static final /* enum */ FilterEffectSubtype LEFT;
    public static final /* enum */ FilterEffectSubtype UP_RIGHT;
    public static final /* enum */ FilterEffectSubtype HORIZONTAL;
    public static final /* enum */ FilterEffectSubtype DOWN_RIGHT;
    private int spr_u201D_;
    public static final /* enum */ FilterEffectSubtype DOWN_LEFT;
    public static final /* enum */ FilterEffectSubtype UP;
    public static final /* enum */ FilterEffectSubtype IN;
    public static final /* enum */ FilterEffectSubtype SPOKES_8;
    private static final /* synthetic */ FilterEffectSubtype[] spr_u2031_;
    public static final /* enum */ FilterEffectSubtype IN_HORIZONTAL;
    public static final /* enum */ FilterEffectSubtype FROM_BOTTOM;
    public static final /* enum */ FilterEffectSubtype SPOKES_3;
    public static final /* enum */ FilterEffectSubtype IN_VERTICAL;
    public static final /* enum */ FilterEffectSubtype OUT;
    public static final /* enum */ FilterEffectSubtype OUT_VERTICAL;

    public int getValue() {
        return this.spr_u201D_;
    }

    public static FilterEffectSubtype[] values() {
        return (FilterEffectSubtype[])spr_u2031_.clone();
    }

    private FilterEffectSubtype(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    static {
        NONE = new FilterEffectSubtype(sprope.spr_u2156__u201C_("\u000e:\u000e0"), 0, sprzuo.spr_u2156__u201C_("\u001e\u0001>\u000b"), 0);
        ACROSS = new FilterEffectSubtype(sprope.spr_u2156__u201C_("\u00016\u0012:\u0013&"), 1, sprzuo.spr_u2156__u201C_("\u0011\r\"\u0001#\u001d"), 1);
        DOWN = new FilterEffectSubtype(sprope.spr_u2156__u201C_("\u0004:\u0017;"), 2, sprzuo.spr_u2156__u201C_("\u0014\u0001'\u0000"), 2);
        DOWN_LEFT = new FilterEffectSubtype(sprope.spr_u2156__u201C_("1\u000f\"\u000e*\f0\u0006!"), 3, sprzuo.spr_u2156__u201C_("*?\u0019>1\u001c\u000b6\u001a"), 3);
        DOWN_RIGHT = new FilterEffectSubtype(sprope.spr_u2156__u201C_("\u0004:\u0017;\u001f'\t2\b!"), 4, sprzuo.spr_u2156__u201C_("\u0014\u0001'\u0000\u000f<9\t8\u001a"), 4);
        FROM_BOTTOM = new FilterEffectSubtype(sprope.spr_u2156__u201C_("3\u0012:\r*\u0002:\u0014!\u000f8"), 5, sprzuo.spr_u2156__u201C_("(\"\u0001=1\u0012\u0001$\u001a?\u0003"), 5);
        FROM_LEFT = new FilterEffectSubtype(sprope.spr_u2156__u201C_("3\u0012:\r*\f0\u0006!"), 6, sprzuo.spr_u2156__u201C_("(\"\u0001=1\u001c\u000b6\u001a"), 6);
        FROM_RIGHT = new FilterEffectSubtype(sprope.spr_u2156__u201C_("\u0006'\u000f8\u001f'\t2\b!"), 7, sprzuo.spr_u2156__u201C_("\u0016\u001c?\u0003\u000f<9\t8\u001a"), 7);
        FROM_TOP = new FilterEffectSubtype(sprope.spr_u2156__u201C_("\u0006'\u000f8\u001f!\u000f%"), 8, sprzuo.spr_u2156__u201C_("\u0016\u001c?\u0003\u000f:?\u001e"), 8);
        HORIZONTAL = new FilterEffectSubtype(sprope.spr_u2156__u201C_("\b:\u0012<\u001a:\u000e!\u00019"), 9, "Horizontal", 9);
        IN = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("\u0019 "), 10, sprope.spr_u2156__u201C_("\t\u001b"), 10);
        IN_HORIZONTAL = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("'\u001e1\u0018!\u0002'\n!\u001e:\u0011\""), 11, sprope.spr_u2156__u201C_("<.*\b\u001a2\u001c:\u001a.\u0001!\u0019"), 11);
        IN_VERTICAL = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("'\u001e1\u0006+\u0002:\u0019-\u0011\""), 12, sprope.spr_u2156__u201C_("<.*\u0016\u00102\u0001)\u0016!\u0019"), 12);
        LEFT = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("\u001c+\u0016:"), 13, "Left", 13);
        OUT = new FilterEffectSubtype(sprope.spr_u2156__u201C_(":\u0015!"), 14, sprzuo.spr_u2156__u201C_("!%\u001a"), 14);
        OUT_HORIZONTAL = new FilterEffectSubtype(sprope.spr_u2156__u201C_("\u000f \u0014*\b:\u0012<\u001a:\u000e!\u00019"), 15, sprzuo.spr_u2156__u201C_("\u001f\u001b$1\u0018\u0001\"\u0007*\u0001>\u001a1\u0002"), 15);
        OUT_VERTICAL = new FilterEffectSubtype(sprope.spr_u2156__u201C_("\u000f \u0014*\u00160\u0012!\t6\u00019"), 16, sprzuo.spr_u2156__u201C_("\u001f\u001b$1\u0006\u000b\"\u001a9\r1\u0002"), 16);
        RIGHT = new FilterEffectSubtype(sprope.spr_u2156__u201C_("'\t2\b!"), 17, "Right", 17);
        SPOKES_1 = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("\u0003>\u001f%\u0015=\u000f_"), 18, sprope.spr_u2156__u201C_("\u0013\u0005/\u001e%\u0006\u001fD"), 18);
        SPOKES_2 = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("\u0003>\u001f%\u0015=\u000f\\"), 19, sprope.spr_u2156__u201C_("\u0013\u0005/\u001e%\u0006\u001fG"), 19);
        SPOKES_3 = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("\u0003>\u001f%\u0015=\u000f]"), 20, sprope.spr_u2156__u201C_("\u0013\u0005/\u001e%\u0006\u001fF"), 20);
        SPOKES_4 = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("\u0003>\u001f%\u0015=\u000fZ"), 21, sprope.spr_u2156__u201C_("\u0013\u0005/\u001e%\u0006\u001fA"), 21);
        SPOKES_8 = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("\u0003>\u001f%\u0015=\u000fV"), 22, sprope.spr_u2156__u201C_("\u0013\u0005/\u001e%\u0006\u001fM"), 22);
        UP = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("\u0005>"), 23, sprope.spr_u2156__u201C_("\u0015\u0005"), 23);
        UP_LEFT = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_(";\u00001\u001c+\u0016:"), 24, sprope.spr_u2156__u201C_(" 0*\f\u0010&\u0001"), 24);
        UP_RIGHT = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("\u0005>\u000f<\u0019)\u0018:"), 25, sprope.spr_u2156__u201C_("\u0015\u0005\u001f')\u0012(\u0001"), 25);
        VERTICAL = new FilterEffectSubtype(sprzuo.spr_u2156__u201C_("\u0006+\u0002:\u0019-\u0011\""), 26, "Vertical", 26);
        FilterEffectSubtype[] filterEffectSubtypeArray = new FilterEffectSubtype[27];
        filterEffectSubtypeArray[0] = NONE;
        filterEffectSubtypeArray[1] = ACROSS;
        filterEffectSubtypeArray[2] = DOWN;
        filterEffectSubtypeArray[3] = DOWN_LEFT;
        filterEffectSubtypeArray[4] = DOWN_RIGHT;
        filterEffectSubtypeArray[5] = FROM_BOTTOM;
        filterEffectSubtypeArray[6] = FROM_LEFT;
        filterEffectSubtypeArray[7] = FROM_RIGHT;
        filterEffectSubtypeArray[8] = FROM_TOP;
        filterEffectSubtypeArray[9] = HORIZONTAL;
        filterEffectSubtypeArray[10] = IN;
        filterEffectSubtypeArray[11] = IN_HORIZONTAL;
        filterEffectSubtypeArray[12] = IN_VERTICAL;
        filterEffectSubtypeArray[13] = LEFT;
        filterEffectSubtypeArray[14] = OUT;
        filterEffectSubtypeArray[15] = OUT_HORIZONTAL;
        filterEffectSubtypeArray[16] = OUT_VERTICAL;
        filterEffectSubtypeArray[17] = RIGHT;
        filterEffectSubtypeArray[18] = SPOKES_1;
        filterEffectSubtypeArray[19] = SPOKES_2;
        filterEffectSubtypeArray[20] = SPOKES_3;
        filterEffectSubtypeArray[21] = SPOKES_4;
        filterEffectSubtypeArray[22] = SPOKES_8;
        filterEffectSubtypeArray[23] = UP;
        filterEffectSubtypeArray[24] = UP_LEFT;
        filterEffectSubtypeArray[25] = UP_RIGHT;
        filterEffectSubtypeArray[26] = VERTICAL;
        spr_u2031_ = filterEffectSubtypeArray;
    }

    public static FilterEffectSubtype valueOf(String name) {
        return recovery.build.EnumBase.valueOf(FilterEffectSubtype.class, name);
    }

    public String getName() {
        return this.spr_u203C_;
    }
}

