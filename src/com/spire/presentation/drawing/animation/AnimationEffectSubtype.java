/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdgb
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprehea
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdgb;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprehea;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AnimationEffectSubtype
extends recovery.build.EnumBase<AnimationEffectSubtype> {
    public static final /* enum */ AnimationEffectSubtype VERTICAL_IN;
    public static final /* enum */ AnimationEffectSubtype COUNTER_CLOCKWISE;
    public static final /* enum */ AnimationEffectSubtype DOWN_RIGHT;
    public static final /* enum */ AnimationEffectSubtype HORIZONTAL_OUT;
    public static final /* enum */ AnimationEffectSubtype HORIZONTAL;
    public static final /* enum */ AnimationEffectSubtype IN_CENTER;
    public static final /* enum */ AnimationEffectSubtype WHEEL_3;
    public static final /* enum */ AnimationEffectSubtype CLOCKWISE;
    public static final /* enum */ AnimationEffectSubtype DOWN_LEFT;
    public static final /* enum */ AnimationEffectSubtype FONT_ITALIC;
    public static final /* enum */ AnimationEffectSubtype DOWN;
    public static final /* enum */ AnimationEffectSubtype BOTTOM_RIGHT;
    public static final /* enum */ AnimationEffectSubtype GRADUAL;
    public static final /* enum */ AnimationEffectSubtype VERTICAL;
    public static final /* enum */ AnimationEffectSubtype TOP_RIGHT;
    public static final /* enum */ AnimationEffectSubtype SLIGHTLY;
    public static final /* enum */ AnimationEffectSubtype INSTANT;
    public static final /* enum */ AnimationEffectSubtype HORIZONTAL_IN;
    public static final /* enum */ AnimationEffectSubtype ACROSS;
    public static final /* enum */ AnimationEffectSubtype FONT_BOLD;
    public static final /* enum */ AnimationEffectSubtype VERTICAL_OUT;
    public static final /* enum */ AnimationEffectSubtype NONE;
    public static final /* enum */ AnimationEffectSubtype FONT_SHADOW;
    public static final /* enum */ AnimationEffectSubtype LEFT;
    public static final /* enum */ AnimationEffectSubtype TOP_LEFT;
    private String spr_u203C_;
    public static final /* enum */ AnimationEffectSubtype WHEEL_4;
    public static final /* enum */ AnimationEffectSubtype OUT;
    public static final /* enum */ AnimationEffectSubtype WHEEL_2;
    public static final /* enum */ AnimationEffectSubtype IN_BOTTOM;
    public static final /* enum */ AnimationEffectSubtype SLIDE_CENTER;
    public static final /* enum */ AnimationEffectSubtype FONT_STRIKETHROUGH;
    public static final /* enum */ AnimationEffectSubtype OUT_SLIGHTLY;
    private static final /* synthetic */ AnimationEffectSubtype[] spr_u201D_;
    public static final /* enum */ AnimationEffectSubtype BOTTOM_LEFT;
    public static final /* enum */ AnimationEffectSubtype UP_RIGHT;
    public static final /* enum */ AnimationEffectSubtype FONT_ALL_CAPS;
    public static final /* enum */ AnimationEffectSubtype UP_LEFT;
    public static final /* enum */ AnimationEffectSubtype OBJECT_CENTER;
    public static final /* enum */ AnimationEffectSubtype BOTTOM;
    public static final /* enum */ AnimationEffectSubtype TOP;
    public static final /* enum */ AnimationEffectSubtype RIGHT;
    public static final /* enum */ AnimationEffectSubtype UP;
    public static final /* enum */ AnimationEffectSubtype CENTER;
    private int spr_u2031_;
    public static final /* enum */ AnimationEffectSubtype GRADUAL_AND_CYCLE_COUNTER_CLOCKWISE;
    public static final /* enum */ AnimationEffectSubtype OUT_CENTER;
    public static final /* enum */ AnimationEffectSubtype IN_SLIGHTLY;
    public static final /* enum */ AnimationEffectSubtype GRADUAL_AND_CYCLE_CLOCKWISE;
    public static final /* enum */ AnimationEffectSubtype BOTH;
    public static final /* enum */ AnimationEffectSubtype FONT_UNDERLINE;
    public static final /* enum */ AnimationEffectSubtype WHEEL_8;
    public static final /* enum */ AnimationEffectSubtype IN;
    public static final /* enum */ AnimationEffectSubtype OUT_BOTTOM;
    public static final /* enum */ AnimationEffectSubtype ORDINAL_MASK;
    public static final /* enum */ AnimationEffectSubtype WHEEL_1;

    static {
        NONE = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("*G*M"), 0, sprdgb.spr_u2156__u201C_("rCrI"), 0);
        ACROSS = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("%K6G7["), 1, sprdgb.spr_u2156__u201C_("}OnCo_"), 1);
        BOTTOM = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("&G0\\+E"), 2, sprdgb.spr_u2156__u201C_("~ChXsA"), 2);
        BOTTOM_LEFT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("J+\\0G)W(M\"\\"), 3, sprdgb.spr_u2156__u201C_("NsXhCqSpIzX"), 3);
        BOTTOM_RIGHT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("&G0\\+E;Z-O,\\"), 4, sprdgb.spr_u2156__u201C_("~ChXsAc^uKtX"), 4);
        CENTER = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("'M*\\!Z"), 5, sprdgb.spr_u2156__u201C_("\u007fIrXy^"), 5);
        CLOCKWISE = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("K(G'C3A7M"), 6, sprdgb.spr_u2156__u201C_("OpC\u007fGkEoI"), 6);
        COUNTER_CLOCKWISE = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("K+]*\\!Z;K(G'C3A7M"), 7, sprdgb.spr_u2156__u201C_("OsYrXy^cOpC\u007fGkEoI"), 7);
        GRADUAL_AND_CYCLE_CLOCKWISE = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("O6I ]%D;I*L;K=K(M;K(G'C3A7M"), 8, sprdgb.spr_u2156__u201C_("KnMxY}@cMrHcOeOpIcOpC\u007fGkEoI"), 8);
        GRADUAL_AND_CYCLE_COUNTER_CLOCKWISE = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("O6I ]%D;I*L;K=K(M;K+]*\\!Z;K(G'C3A7M"), 9, sprdgb.spr_u2156__u201C_("KnMxY}@cMrHcOeOpIcOsYrXy^cOpC\u007fGkEoI"), 9);
        DOWN = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_(" G3F"), 10, sprdgb.spr_u2156__u201C_("xCkB"), 10);
        DOWN_LEFT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("L+_*W(M\"\\"), 11, sprdgb.spr_u2156__u201C_("Hs[rSpIzX"), 11);
        DOWN_RIGHT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_(" G3F;Z-O,\\"), 12, sprdgb.spr_u2156__u201C_("xCkBc^uKtX"), 12);
        FONT_ALL_CAPS = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("N+F0W%D(W'I4["), 13, sprdgb.spr_u2156__u201C_("JsBhS}@pS\u007fMl_"), 13);
        FONT_BOLD = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("N+F0W&G(L"), 14, sprdgb.spr_u2156__u201C_("JsBhS~CpH"), 14);
        FONT_ITALIC = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("N+F0W-\\%D-K"), 15, sprdgb.spr_u2156__u201C_("JsBhSuX}@uO"), 15);
        FONT_SHADOW = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("N+F0W7@%L+_"), 16, sprdgb.spr_u2156__u201C_("JsBhSoD}Hs["), 16);
        FONT_STRIKETHROUGH = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("\"G*\\;[0Z-C!\\,Z+]#@"), 17, sprdgb.spr_u2156__u201C_("zCrXc_h^uGyXt^sY{D"), 17);
        FONT_UNDERLINE = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("\"G*\\;]*L!Z(A*M"), 18, sprdgb.spr_u2156__u201C_("zCrXcYrHy^pErI"), 18);
        GRADUAL = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("O6I ]%D"), 19, sprdgb.spr_u2156__u201C_("KnMxY}@"), 19);
        HORIZONTAL = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_(",G6A>G*\\%D"), 20, sprdgb.spr_u2156__u201C_("tCnEfCrX}@"), 20);
        HORIZONTAL_IN = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("@+Z-R+F0I(W-F"), 21, sprdgb.spr_u2156__u201C_("Ds^uVsBhMpSuB"), 21);
        HORIZONTAL_OUT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_(",G6A>G*\\%D;G1\\"), 22, sprdgb.spr_u2156__u201C_("tCnEfCrX}@cCiX"), 22);
        IN = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("-F"), 23, sprdgb.spr_u2156__u201C_("uB"), 23);
        IN_BOTTOM = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("A*W&G0\\+E"), 24, sprdgb.spr_u2156__u201C_("ErS~ChXsA"), 24);
        IN_CENTER = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("A*W'M*\\!Z"), 25, sprdgb.spr_u2156__u201C_("ErS\u007fIrXy^"), 25);
        IN_SLIGHTLY = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("A*W7D-O,\\(Q"), 26, sprdgb.spr_u2156__u201C_("ErSo@uKtXpU"), 26);
        INSTANT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("A*[0I*\\"), 27, sprdgb.spr_u2156__u201C_("Er_hMrX"), 27);
        LEFT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("(M\"\\"), 28, sprdgb.spr_u2156__u201C_("pIzX"), 28);
        ORDINAL_MASK = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("+Z A*I(W)I7C"), 29, sprdgb.spr_u2156__u201C_("s^xErMpSqMoG"), 29);
        OUT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("G1\\"), 30, sprdgb.spr_u2156__u201C_("CiX"), 30);
        OUT_BOTTOM = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("+]0W&G0\\+E"), 31, sprdgb.spr_u2156__u201C_("sYhS~ChXsA"), 31);
        OUT_CENTER = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("+]0W'M*\\!Z"), 32, sprdgb.spr_u2156__u201C_("sYhS\u007fIrXy^"), 32);
        OUT_SLIGHTLY = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("+]0W7D-O,\\(Q"), 33, sprdgb.spr_u2156__u201C_("sYhSo@uKtXpU"), 33);
        RIGHT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("Z-O,\\"), 34, sprdgb.spr_u2156__u201C_("^uKtX"), 34);
        SLIGHTLY = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("7D-O,\\(Q"), 35, sprdgb.spr_u2156__u201C_("o@uKtXpU"), 35);
        TOP = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("\\+X"), 36, sprdgb.spr_u2156__u201C_("Xs\\"), 36);
        TOP_LEFT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("0G4W(M\"\\"), 37, sprdgb.spr_u2156__u201C_("hClSpIzX"), 37);
        TOP_RIGHT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("\\+X;Z-O,\\"), 38, sprdgb.spr_u2156__u201C_("Xs\\c^uKtX"), 38);
        UP = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("1X"), 39, sprdgb.spr_u2156__u201C_("i\\"), 39);
        UP_LEFT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("]4W(M\"\\"), 40, sprdgb.spr_u2156__u201C_("YlSpIzX"), 40);
        UP_RIGHT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("1X;Z-O,\\"), 41, sprdgb.spr_u2156__u201C_("i\\c^uKtX"), 41);
        VERTICAL = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("2M6\\-K%D"), 42, sprdgb.spr_u2156__u201C_("jInXuO}@"), 42);
        VERTICAL_IN = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("^!Z0A'I(W-F"), 43, sprdgb.spr_u2156__u201C_("Zy^hE\u007fMpSuB"), 43);
        VERTICAL_OUT = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("2M6\\-K%D;G1\\"), 44, sprdgb.spr_u2156__u201C_("jInXuO}@cCiX"), 44);
        WHEEL_1 = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("_,M!D;9"), 45, sprdgb.spr_u2156__u201C_("[tIy@c="), 45);
        WHEEL_2 = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("_,M!D;:"), 46, sprdgb.spr_u2156__u201C_("[tIy@c>"), 46);
        WHEEL_3 = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("_,M!D;;"), 47, sprdgb.spr_u2156__u201C_("[tIy@c?"), 47);
        WHEEL_4 = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("_,M!D;<"), 48, sprdgb.spr_u2156__u201C_("[tIy@c8"), 48);
        WHEEL_8 = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("_,M!D;0"), 49, sprdgb.spr_u2156__u201C_("[tIy@c4"), 49);
        BOTH = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("&G0@"), 50, sprdgb.spr_u2156__u201C_("~ChD"), 50);
        OBJECT_CENTER = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("G&B!K0W'M*\\!Z"), 51, sprdgb.spr_u2156__u201C_("C~FyOhS\u007fIrXy^"), 51);
        SLIDE_CENTER = new AnimationEffectSubtype(sprehea.spr_u2156__u201C_("7D-L!W'M*\\!Z"), 52, sprdgb.spr_u2156__u201C_("o@uHyS\u007fIrXy^"), 52);
        AnimationEffectSubtype[] animationEffectSubtypeArray = new AnimationEffectSubtype[53];
        animationEffectSubtypeArray[0] = NONE;
        animationEffectSubtypeArray[1] = ACROSS;
        animationEffectSubtypeArray[2] = BOTTOM;
        animationEffectSubtypeArray[3] = BOTTOM_LEFT;
        animationEffectSubtypeArray[4] = BOTTOM_RIGHT;
        animationEffectSubtypeArray[5] = CENTER;
        animationEffectSubtypeArray[6] = CLOCKWISE;
        animationEffectSubtypeArray[7] = COUNTER_CLOCKWISE;
        animationEffectSubtypeArray[8] = GRADUAL_AND_CYCLE_CLOCKWISE;
        animationEffectSubtypeArray[9] = GRADUAL_AND_CYCLE_COUNTER_CLOCKWISE;
        animationEffectSubtypeArray[10] = DOWN;
        animationEffectSubtypeArray[11] = DOWN_LEFT;
        animationEffectSubtypeArray[12] = DOWN_RIGHT;
        animationEffectSubtypeArray[13] = FONT_ALL_CAPS;
        animationEffectSubtypeArray[14] = FONT_BOLD;
        animationEffectSubtypeArray[15] = FONT_ITALIC;
        animationEffectSubtypeArray[16] = FONT_SHADOW;
        animationEffectSubtypeArray[17] = FONT_STRIKETHROUGH;
        animationEffectSubtypeArray[18] = FONT_UNDERLINE;
        animationEffectSubtypeArray[19] = GRADUAL;
        animationEffectSubtypeArray[20] = HORIZONTAL;
        animationEffectSubtypeArray[21] = HORIZONTAL_IN;
        animationEffectSubtypeArray[22] = HORIZONTAL_OUT;
        animationEffectSubtypeArray[23] = IN;
        animationEffectSubtypeArray[24] = IN_BOTTOM;
        animationEffectSubtypeArray[25] = IN_CENTER;
        animationEffectSubtypeArray[26] = IN_SLIGHTLY;
        animationEffectSubtypeArray[27] = INSTANT;
        animationEffectSubtypeArray[28] = LEFT;
        animationEffectSubtypeArray[29] = ORDINAL_MASK;
        animationEffectSubtypeArray[30] = OUT;
        animationEffectSubtypeArray[31] = OUT_BOTTOM;
        animationEffectSubtypeArray[32] = OUT_CENTER;
        animationEffectSubtypeArray[33] = OUT_SLIGHTLY;
        animationEffectSubtypeArray[34] = RIGHT;
        animationEffectSubtypeArray[35] = SLIGHTLY;
        animationEffectSubtypeArray[36] = TOP;
        animationEffectSubtypeArray[37] = TOP_LEFT;
        animationEffectSubtypeArray[38] = TOP_RIGHT;
        animationEffectSubtypeArray[39] = UP;
        animationEffectSubtypeArray[40] = UP_LEFT;
        animationEffectSubtypeArray[41] = UP_RIGHT;
        animationEffectSubtypeArray[42] = VERTICAL;
        animationEffectSubtypeArray[43] = VERTICAL_IN;
        animationEffectSubtypeArray[44] = VERTICAL_OUT;
        animationEffectSubtypeArray[45] = WHEEL_1;
        animationEffectSubtypeArray[46] = WHEEL_2;
        animationEffectSubtypeArray[47] = WHEEL_3;
        animationEffectSubtypeArray[48] = WHEEL_4;
        animationEffectSubtypeArray[49] = WHEEL_8;
        animationEffectSubtypeArray[50] = BOTH;
        animationEffectSubtypeArray[51] = OBJECT_CENTER;
        animationEffectSubtypeArray[52] = SLIDE_CENTER;
        spr_u201D_ = animationEffectSubtypeArray;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    private AnimationEffectSubtype(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static AnimationEffectSubtype[] values() {
        return (AnimationEffectSubtype[])spr_u201D_.clone();
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public static AnimationEffectSubtype getAnimationEffectSubtypeFromValue(long value) {
        int a;
        AnimationEffectSubtype[] a2 = AnimationEffectSubtype.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprehea.spr_u2156__u201C_("*gD`\u0005~\u0001(\u0010`\r{D{\u001de\u0006g\bg\u0003q0q\u0014m"));
    }

    public static AnimationEffectSubtype valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AnimationEffectSubtype.class, name);
    }
}

