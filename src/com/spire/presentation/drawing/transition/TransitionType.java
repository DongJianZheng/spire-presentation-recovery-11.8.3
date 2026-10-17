/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjan
 *  com.spire.presentation.packages.sprqmk
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprjan;
import com.spire.presentation.packages.sprqmk;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionType
extends recovery.build.EnumBase<TransitionType> {
    public static final /* enum */ TransitionType VORTEX;
    public static final /* enum */ TransitionType CIRCLE;
    public static final /* enum */ TransitionType CUBE;
    public static final /* enum */ TransitionType ORBIT;
    public static final /* enum */ TransitionType STRIPS;
    public static final /* enum */ TransitionType ZOOM;
    public static final /* enum */ TransitionType WIND;
    public static final /* enum */ TransitionType CUT;
    private int spr_u203C_;
    public static final /* enum */ TransitionType GALLERY;
    public static final /* enum */ TransitionType PRESTIGE;
    public static final /* enum */ TransitionType CONVEYOR;
    public static final /* enum */ TransitionType CRUSH;
    public static final /* enum */ TransitionType AIRPLANE;
    public static final /* enum */ TransitionType PAN;
    public static final /* enum */ TransitionType BOX;
    public static final /* enum */ TransitionType PLUS;
    public static final /* enum */ TransitionType WHEEL;
    public static final /* enum */ TransitionType F_LASH;
    public static final /* enum */ TransitionType PULL;
    public static final /* enum */ TransitionType RIPPLE;
    public static final /* enum */ TransitionType DIAMOND;
    public static final /* enum */ TransitionType BLINDS;
    public static final /* enum */ TransitionType WINDOW;
    public static final /* enum */ TransitionType COVER;
    public static final /* enum */ TransitionType FLIP;
    public static final /* enum */ TransitionType WEDGE;
    public static final /* enum */ TransitionType FADE;
    public static final /* enum */ TransitionType SWITCH;
    public static final /* enum */ TransitionType SPLIT;
    public static final /* enum */ TransitionType WARP;
    public static final /* enum */ TransitionType NONE;
    public static final /* enum */ TransitionType SHRED;
    public static final /* enum */ TransitionType ORIGAMI;
    public static final /* enum */ TransitionType RANDOM_BAR;
    public static final /* enum */ TransitionType DISSOLVE;
    public static final /* enum */ TransitionType SOUND_ACTION;
    public static final /* enum */ TransitionType MORPH;
    public static final /* enum */ TransitionType FRACTURE;
    public static final /* enum */ TransitionType ROTATE;
    public static final /* enum */ TransitionType HONEYCOMB;
    public static final /* enum */ TransitionType NEWSFLASH;
    public static final /* enum */ TransitionType DRAPE;
    private static final /* synthetic */ TransitionType[] spr_u201D_;
    public static final /* enum */ TransitionType DOORS;
    public static final /* enum */ TransitionType GLITTER;
    public static final /* enum */ TransitionType COMB;
    public static final /* enum */ TransitionType CHECKER;
    public static final /* enum */ TransitionType PAGE_CURL_DOUBLE;
    public static final /* enum */ TransitionType RANDOM;
    public static final /* enum */ TransitionType PUSH;
    public static final /* enum */ TransitionType REVEAL;
    private String spr_u2031_;
    public static final /* enum */ TransitionType CURTAINS;
    public static final /* enum */ TransitionType FLYTHROUGH;
    public static final /* enum */ TransitionType PEEL_OFF;
    public static final /* enum */ TransitionType WIPE;
    public static final /* enum */ TransitionType FALL_OVER;
    public static final /* enum */ TransitionType FERRIS;

    private TransitionType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public static TransitionType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionType.class, name);
    }

    static {
        NONE = new TransitionType(sprqmk.spr_u2156__u201C_("z}zw"), 0, sprjan.spr_u2156__u201C_("L\u0014l\u001e"), 0);
        AIRPLANE = new TransitionType(sprqmk.spr_u2156__u201C_("u{fbxszw"), 1, sprjan.spr_u2156__u201C_("C\u0012p\u000bn\u001al\u001e"), 1);
        BLINDS = new TransitionType(sprqmk.spr_u2156__u201C_("v~}|pa"), 2, sprjan.spr_u2156__u201C_("@\u0017k\u0015f\b"), 2);
        BOX = new TransitionType(sprqmk.spr_u2156__u201C_("p{j"), 3, sprjan.spr_u2156__u201C_("9m\u0003"), 3);
        CHECKER = new TransitionType(sprqmk.spr_u2156__u201C_("q|wwyq`"), 4, sprjan.spr_u2156__u201C_("8j\u001ea\u0010g\t"), 4);
        CIRCLE = new TransitionType(sprqmk.spr_u2156__u201C_("w{fqxw"), 5, sprjan.spr_u2156__u201C_("A\u0012p\u0018n\u001e"), 5);
        COMB = new TransitionType(sprqmk.spr_u2156__u201C_("w}yp"), 6, sprjan.spr_u2156__u201C_("A\u0014o\u0019"), 6);
        CONVEYOR = new TransitionType(sprqmk.spr_u2156__u201C_("w}zdqk{`"), 7, sprjan.spr_u2156__u201C_("A\u0014l\rg\u0002m\t"), 7);
        COVER = new TransitionType(sprqmk.spr_u2156__u201C_("q{dq`"), 8, sprjan.spr_u2156__u201C_("8m\rg\t"), 8);
        CUT = new TransitionType(sprqmk.spr_u2156__u201C_("qaf"), 9, sprjan.spr_u2156__u201C_("8w\u000f"), 9);
        CUBE = new TransitionType(sprqmk.spr_u2156__u201C_("wgvw"), 10, sprjan.spr_u2156__u201C_("A\u000e`\u001e"), 10);
        CURTAINS = new TransitionType(sprqmk.spr_u2156__u201C_("wgffu{za"), 11, sprjan.spr_u2156__u201C_("A\u000ep\u000fc\u0012l\b"), 11);
        CRUSH = new TransitionType(sprqmk.spr_u2156__u201C_("qfggz"), 12, sprjan.spr_u2156__u201C_("8p\u000eq\u0013"), 12);
        DIAMOND = new TransitionType(sprqmk.spr_u2156__u201C_("v}sy}zv"), 13, sprjan.spr_u2156__u201C_("?k\u001ao\u0014l\u001f"), 13);
        DISSOLVE = new TransitionType(sprqmk.spr_u2156__u201C_("p{ga{~bw"), 14, sprjan.spr_u2156__u201C_("F\u0012q\bm\u0017t\u001e"), 14);
        DOORS = new TransitionType(sprqmk.spr_u2156__u201C_("v{}fa"), 15, sprjan.spr_u2156__u201C_("?m\u0014p\b"), 15);
        DRAPE = new TransitionType(sprqmk.spr_u2156__u201C_("vfsdw"), 16, sprjan.spr_u2156__u201C_("?p\u001ar\u001e"), 16);
        FADE = new TransitionType(sprqmk.spr_u2156__u201C_("rspw"), 17, sprjan.spr_u2156__u201C_("D\u001af\u001e"), 17);
        FERRIS = new TransitionType(sprqmk.spr_u2156__u201C_("rwf`}a"), 18, sprjan.spr_u2156__u201C_("D\u001ep\tk\b"), 18);
        F_LASH = new TransitionType(sprqmk.spr_u2156__u201C_("rmxsgz"), 19, sprjan.spr_u2156__u201C_("D$N\u001aq\u0013"), 19);
        FLIP = new TransitionType(sprqmk.spr_u2156__u201C_("r~}b"), 20, sprjan.spr_u2156__u201C_("D\u0017k\u000b"), 20);
        FLYTHROUGH = new TransitionType(sprqmk.spr_u2156__u201C_("r~mf|`{gsz"), 21, sprjan.spr_u2156__u201C_("D\u0017{\u000fj\tm\u000ee\u0013"), 21);
        FRACTURE = new TransitionType(sprqmk.spr_u2156__u201C_("r`uq`gfw"), 22, sprjan.spr_u2156__u201C_("D\tc\u0018v\u000ep\u001e"), 22);
        FALL_OVER = new TransitionType(sprqmk.spr_u2156__u201C_("tu~xm{dq`"), 23, sprjan.spr_u2156__u201C_("=c\u0017n$M\rg\t"), 23);
        GALLERY = new TransitionType(sprqmk.spr_u2156__u201C_("uu~xwfk"), 24, sprjan.spr_u2156__u201C_("<c\u0017n\u001ep\u0002"), 24);
        GLITTER = new TransitionType(sprqmk.spr_u2156__u201C_("ux{`fq`"), 25, sprjan.spr_u2156__u201C_("<n\u0012v\u000fg\t"), 25);
        HONEYCOMB = new TransitionType(sprqmk.spr_u2156__u201C_("z{|qkw}yp"), 26, sprjan.spr_u2156__u201C_("3m\u0015g\u0002a\u0014o\u0019"), 26);
        NEWSFLASH = new TransitionType(sprqmk.spr_u2156__u201C_("|qegtxsgz"), 27, sprjan.spr_u2156__u201C_("5g\fq\u001dn\u001aq\u0013"), 27);
        ORBIT = new TransitionType(sprqmk.spr_u2156__u201C_("}fp}f"), 28, sprjan.spr_u2156__u201C_("4p\u0019k\u000f"), 28);
        ORIGAMI = new TransitionType(sprqmk.spr_u2156__u201C_("}f{ssy{"), 29, sprjan.spr_u2156__u201C_("4p\u0012e\u001ao\u0012"), 29);
        PAGE_CURL_DOUBLE = new TransitionType(sprqmk.spr_u2156__u201C_("dsswkqa`xmp}apxw"), 30, sprjan.spr_u2156__u201C_("R\u001ae\u001e]8w\tn$F\u0014w\u0019n\u001e"), 30);
        PAN = new TransitionType(sprqmk.spr_u2156__u201C_("bu|"), 31, sprjan.spr_u2156__u201C_("+c\u0015"), 31);
        PEEL_OFF = new TransitionType(sprqmk.spr_u2156__u201C_("dwq~k}rt"), 32, sprjan.spr_u2156__u201C_("R\u001eg\u0017]4d\u001d"), 32);
        PLUS = new TransitionType(sprqmk.spr_u2156__u201C_("d~aa"), 33, sprjan.spr_u2156__u201C_("R\u0017w\b"), 33);
        PRESTIGE = new TransitionType(sprqmk.spr_u2156__u201C_("d`qa`{sw"), 34, sprjan.spr_u2156__u201C_("R\tg\bv\u0012e\u001e"), 34);
        PULL = new TransitionType(sprqmk.spr_u2156__u201C_("dgx~"), 35, sprjan.spr_u2156__u201C_("R\u000en\u0017"), 35);
        PUSH = new TransitionType(sprqmk.spr_u2156__u201C_("dggz"), 36, sprjan.spr_u2156__u201C_("R\u000eq\u0013"), 36);
        RANDOM = new TransitionType(sprqmk.spr_u2156__u201C_("fszv{\u007f"), 37, sprjan.spr_u2156__u201C_("P\u001al\u001fm\u0016"), 37);
        REVEAL = new TransitionType(sprqmk.spr_u2156__u201C_("fwbwu~"), 38, sprjan.spr_u2156__u201C_("P\u001et\u001ec\u0017"), 38);
        RANDOM_BAR = new TransitionType(sprqmk.spr_u2156__u201C_("fszv{\u007fkpu`"), 39, sprjan.spr_u2156__u201C_("P\u001al\u001fm\u0016]9c\t"), 39);
        RIPPLE = new TransitionType(sprqmk.spr_u2156__u201C_("f{dbxw"), 40, sprjan.spr_u2156__u201C_("P\u0012r\u000bn\u001e"), 40);
        ROTATE = new TransitionType(sprqmk.spr_u2156__u201C_("f}`s`w"), 41, sprjan.spr_u2156__u201C_("P\u0014v\u001av\u001e"), 41);
        SHRED = new TransitionType(sprqmk.spr_u2156__u201C_("a|`qv"), 42, sprjan.spr_u2156__u201C_("(j\tg\u001f"), 42);
        SOUND_ACTION = new TransitionType(sprqmk.spr_u2156__u201C_("g}a|pmuq`{{|"), 43, sprjan.spr_u2156__u201C_("Q\u0014w\u0015f$C\u0018v\u0012m\u0015"), 43);
        SPLIT = new TransitionType(sprqmk.spr_u2156__u201C_("ad~}f"), 44, sprjan.spr_u2156__u201C_("(r\u0017k\u000f"), 44);
        STRIPS = new TransitionType(sprqmk.spr_u2156__u201C_("gff{da"), 45, sprjan.spr_u2156__u201C_("Q\u000fp\u0012r\b"), 45);
        SWITCH = new TransitionType(sprqmk.spr_u2156__u201C_("ge}fwz"), 46, sprjan.spr_u2156__u201C_("Q\fk\u000fa\u0013"), 46);
        VORTEX = new TransitionType(sprqmk.spr_u2156__u201C_("b}ffqj"), 47, sprjan.spr_u2156__u201C_("T\u0014p\u000fg\u0003"), 47);
        WEDGE = new TransitionType(sprqmk.spr_u2156__u201C_("eqvsw"), 48, sprjan.spr_u2156__u201C_(",g\u001fe\u001e"), 48);
        WHEEL = new TransitionType(sprqmk.spr_u2156__u201C_("e|wq~"), 49, sprjan.spr_u2156__u201C_(",j\u001eg\u0017"), 49);
        WIPE = new TransitionType(sprqmk.spr_u2156__u201C_("c{dw"), 50, sprjan.spr_u2156__u201C_("U\u0012r\u001e"), 50);
        WINDOW = new TransitionType(sprqmk.spr_u2156__u201C_("c{zv{e"), 51, sprjan.spr_u2156__u201C_("U\u0012l\u001fm\f"), 51);
        WIND = new TransitionType(sprqmk.spr_u2156__u201C_("c{zv"), 52, sprjan.spr_u2156__u201C_("U\u0012l\u001f"), 52);
        WARP = new TransitionType(sprqmk.spr_u2156__u201C_("csfb"), 53, sprjan.spr_u2156__u201C_("U\u001ap\u000b"), 53);
        ZOOM = new TransitionType(sprqmk.spr_u2156__u201C_("n}{\u007f"), 54, sprjan.spr_u2156__u201C_("X\u0014m\u0016"), 54);
        MORPH = new TransitionType(sprqmk.spr_u2156__u201C_("\u007f{`dz"), 55, sprjan.spr_u2156__u201C_("6m\tr\u0013"), 55);
        TransitionType[] transitionTypeArray = new TransitionType[56];
        transitionTypeArray[0] = NONE;
        transitionTypeArray[1] = AIRPLANE;
        transitionTypeArray[2] = BLINDS;
        transitionTypeArray[3] = BOX;
        transitionTypeArray[4] = CHECKER;
        transitionTypeArray[5] = CIRCLE;
        transitionTypeArray[6] = COMB;
        transitionTypeArray[7] = CONVEYOR;
        transitionTypeArray[8] = COVER;
        transitionTypeArray[9] = CUT;
        transitionTypeArray[10] = CUBE;
        transitionTypeArray[11] = CURTAINS;
        transitionTypeArray[12] = CRUSH;
        transitionTypeArray[13] = DIAMOND;
        transitionTypeArray[14] = DISSOLVE;
        transitionTypeArray[15] = DOORS;
        transitionTypeArray[16] = DRAPE;
        transitionTypeArray[17] = FADE;
        transitionTypeArray[18] = FERRIS;
        transitionTypeArray[19] = F_LASH;
        transitionTypeArray[20] = FLIP;
        transitionTypeArray[21] = FLYTHROUGH;
        transitionTypeArray[22] = FRACTURE;
        transitionTypeArray[23] = FALL_OVER;
        transitionTypeArray[24] = GALLERY;
        transitionTypeArray[25] = GLITTER;
        transitionTypeArray[26] = HONEYCOMB;
        transitionTypeArray[27] = NEWSFLASH;
        transitionTypeArray[28] = ORBIT;
        transitionTypeArray[29] = ORIGAMI;
        transitionTypeArray[30] = PAGE_CURL_DOUBLE;
        transitionTypeArray[31] = PAN;
        transitionTypeArray[32] = PEEL_OFF;
        transitionTypeArray[33] = PLUS;
        transitionTypeArray[34] = PRESTIGE;
        transitionTypeArray[35] = PULL;
        transitionTypeArray[36] = PUSH;
        transitionTypeArray[37] = RANDOM;
        transitionTypeArray[38] = REVEAL;
        transitionTypeArray[39] = RANDOM_BAR;
        transitionTypeArray[40] = RIPPLE;
        transitionTypeArray[41] = ROTATE;
        transitionTypeArray[42] = SHRED;
        transitionTypeArray[43] = SOUND_ACTION;
        transitionTypeArray[44] = SPLIT;
        transitionTypeArray[45] = STRIPS;
        transitionTypeArray[46] = SWITCH;
        transitionTypeArray[47] = VORTEX;
        transitionTypeArray[48] = WEDGE;
        transitionTypeArray[49] = WHEEL;
        transitionTypeArray[50] = WIPE;
        transitionTypeArray[51] = WINDOW;
        transitionTypeArray[52] = WIND;
        transitionTypeArray[53] = WARP;
        transitionTypeArray[54] = ZOOM;
        transitionTypeArray[55] = MORPH;
        spr_u201D_ = transitionTypeArray;
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static TransitionType[] values() {
        return (TransitionType[])spr_u201D_.clone();
    }
}

