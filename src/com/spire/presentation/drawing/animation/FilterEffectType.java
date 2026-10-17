/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbyfa
 *  com.spire.presentation.packages.sprpefa
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprbyfa;
import com.spire.presentation.packages.sprpefa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class FilterEffectType
extends recovery.build.EnumBase<FilterEffectType> {
    public static final /* enum */ FilterEffectType NONE = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u0003\u001d\u0003\u0017"), 0, sprpefa.spr_u2156__u201C_("\u001a\b:\u0002"), 0);
    public static final /* enum */ FilterEffectType CHECKERBOARD;
    public static final /* enum */ FilterEffectType BARN;
    private int spr_u203C_;
    public static final /* enum */ FilterEffectType WIPE;
    public static final /* enum */ FilterEffectType DIAMOND;
    public static final /* enum */ FilterEffectType DISSOLVE;
    public static final /* enum */ FilterEffectType BLINDS;
    public static final /* enum */ FilterEffectType IMAGE;
    private String spr_u201D_;
    private static final /* synthetic */ FilterEffectType[] spr_u2031_;
    public static final /* enum */ FilterEffectType RANDOM_BAR;
    public static final /* enum */ FilterEffectType PIXELATE;
    public static final /* enum */ FilterEffectType SLIDE;
    public static final /* enum */ FilterEffectType WHEEL;
    public static final /* enum */ FilterEffectType STRETCH;
    public static final /* enum */ FilterEffectType CIRCLE;
    public static final /* enum */ FilterEffectType BOX;
    public static final /* enum */ FilterEffectType WEDGE;
    public static final /* enum */ FilterEffectType FADE;
    public static final /* enum */ FilterEffectType STRIPS;
    public static final /* enum */ FilterEffectType PLUS;

    public int getValue() {
        return this.spr_u203C_;
    }

    public static FilterEffectType[] values() {
        return (FilterEffectType[])spr_u2031_.clone();
    }

    private FilterEffectType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        BARN = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u000f\u0013\u001f\u001c"), 1, sprpefa.spr_u2156__u201C_("\u0016\u0006&\t"), 1);
        BLINDS = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u000f\u001e\u0004\u001c\t\u0001"), 2, sprpefa.spr_u2156__u201C_("\u0016\u000b=\t0\u0014"), 2);
        BOX = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u0010\u0002\n"), 3, sprpefa.spr_u2156__u201C_("%;\u001f"), 3);
        CHECKERBOARD = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u000e\u001a\b\u0011\u0006\u0017\u001f\u0010\u0002\u0013\u001f\u0016"), 4, sprpefa.spr_u2156__u201C_("\u0017\u000f1\u0004?\u0002&\u0005;\u0006&\u0003"), 4);
        CIRCLE = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u000e\u001b\u001f\u0011\u0001\u0017"), 5, sprpefa.spr_u2156__u201C_("\u0017\u000e&\u00048\u0002"), 5);
        DIAMOND = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u0016\u0004\u0013\u0000\u001d\u0003\u0016"), 6, sprpefa.spr_u2156__u201C_("#=\u00069\b:\u0003"), 6);
        DISSOLVE = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\t\u001b\u001e\u0001\u0002\u001e\u001b\u0017"), 7, sprpefa.spr_u2156__u201C_("\u0010\u000e'\u0014;\u000b\"\u0002"), 7);
        FADE = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u000b\u0013\t\u0017"), 8, sprpefa.spr_u2156__u201C_("\u0012\u00060\u0002"), 8);
        IMAGE = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u001b\u0000\u0013\n\u0017"), 9, sprpefa.spr_u2156__u201C_(".9\u00063\u0002"), 9);
        PIXELATE = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u001d\u001b\u0015\u0017\u0001\u0013\u0019\u0017"), 10, sprpefa.spr_u2156__u201C_("\u0004\u000e,\u00028\u0006 \u0002"), 10);
        PLUS = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u001d\u001e\u0018\u0001"), 11, sprpefa.spr_u2156__u201C_("\u0004\u000b!\u0014"), 11);
        RANDOM_BAR = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u001f\u0013\u0003\u0016\u0002\u001f\u0012\u0010\f\u0000"), 12, sprpefa.spr_u2156__u201C_("\u0006\u0006:\u0003;\n\u000b%5\u0015"), 12);
        SLIDE = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u0001\u0001\u001b\t\u0017"), 13, sprpefa.spr_u2156__u201C_("48\u000e0\u0002"), 13);
        STRETCH = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u0001\u0019\u0000\b\u0006\u000e\u001a"), 14, sprpefa.spr_u2156__u201C_("4 \u00151\u00137\u000f"), 14);
        STRIPS = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u001e\u0006\u001f\u001b\u001d\u0001"), 15, sprpefa.spr_u2156__u201C_("\u0007\u0013&\u000e$\u0014"), 15);
        WEDGE = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u0005\b\u0016\n\u0017"), 16, sprpefa.spr_u2156__u201C_("01\u00033\u0002"), 16);
        WHEEL = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u0005\u0005\u0017\b\u001e"), 17, sprpefa.spr_u2156__u201C_("0<\u00021\u000b"), 17);
        WIPE = new FilterEffectType(sprbyfa.spr_u2156__u201C_("\u001a\u001b\u001d\u0017"), 18, sprpefa.spr_u2156__u201C_("\u0003\u000e$\u0002"), 18);
        FilterEffectType[] filterEffectTypeArray = new FilterEffectType[19];
        filterEffectTypeArray[0] = NONE;
        filterEffectTypeArray[1] = BARN;
        filterEffectTypeArray[2] = BLINDS;
        filterEffectTypeArray[3] = BOX;
        filterEffectTypeArray[4] = CHECKERBOARD;
        filterEffectTypeArray[5] = CIRCLE;
        filterEffectTypeArray[6] = DIAMOND;
        filterEffectTypeArray[7] = DISSOLVE;
        filterEffectTypeArray[8] = FADE;
        filterEffectTypeArray[9] = IMAGE;
        filterEffectTypeArray[10] = PIXELATE;
        filterEffectTypeArray[11] = PLUS;
        filterEffectTypeArray[12] = RANDOM_BAR;
        filterEffectTypeArray[13] = SLIDE;
        filterEffectTypeArray[14] = STRETCH;
        filterEffectTypeArray[15] = STRIPS;
        filterEffectTypeArray[16] = WEDGE;
        filterEffectTypeArray[17] = WHEEL;
        filterEffectTypeArray[18] = WIPE;
        spr_u2031_ = filterEffectTypeArray;
    }

    public static FilterEffectType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(FilterEffectType.class, name);
    }

    public String getName() {
        return this.spr_u201D_;
    }
}

