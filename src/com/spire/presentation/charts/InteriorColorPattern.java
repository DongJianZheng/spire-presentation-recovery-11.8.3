/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjry
 *  com.spire.presentation.packages.sprkxb
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprjry;
import com.spire.presentation.packages.sprkxb;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class InteriorColorPattern
extends recovery.build.EnumBase<InteriorColorPattern> {
    public static final /* enum */ InteriorColorPattern VERTICAL;
    public static final /* enum */ InteriorColorPattern UP;
    public static final /* enum */ InteriorColorPattern LIGHT_UP;
    public static final /* enum */ InteriorColorPattern GRAY_8;
    public static final /* enum */ InteriorColorPattern GRAY_16;
    public static final /* enum */ InteriorColorPattern HORIZONTAL;
    public static final /* enum */ InteriorColorPattern GRID;
    private int spr_u203C_;
    public static final /* enum */ InteriorColorPattern LIGHT_HORIZONTAL;
    public static final /* enum */ InteriorColorPattern DOWN;
    public static final /* enum */ InteriorColorPattern LIGHT_DOWN;
    public static final /* enum */ InteriorColorPattern SEMI_GRAY_75;
    public static final /* enum */ InteriorColorPattern LIGHT_VERTICAL;
    public static final /* enum */ InteriorColorPattern NONE;
    public static final /* enum */ InteriorColorPattern GRAY_75;
    private static final /* synthetic */ InteriorColorPattern[] spr_u201D_;
    public static final /* enum */ InteriorColorPattern CHECKER;
    public static final /* enum */ InteriorColorPattern LINEAR_GRADIENT;
    public static final /* enum */ InteriorColorPattern SOLID;
    public static final /* enum */ InteriorColorPattern CRISS_CROSS;
    private String spr_u2031_;
    public static final /* enum */ InteriorColorPattern RECTANGULAR_GRADIENT;
    public static final /* enum */ InteriorColorPattern GRAY_25;
    public static final /* enum */ InteriorColorPattern GRAY_50;
    public static final /* enum */ InteriorColorPattern AUTO;

    private InteriorColorPattern(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    public static InteriorColorPattern valueOf(String name) {
        return recovery.build.EnumBase.valueOf(InteriorColorPattern.class, name);
    }

    static {
        AUTO = new InteriorColorPattern(sprjry.spr_u2156__u201C_("_4J."), 0, sprkxb.spr_u2156__u201C_("z#O9"), 0);
        CHECKER = new InteriorColorPattern(sprjry.spr_u2156__u201C_("\"V$]*[3"), 1, sprkxb.spr_u2156__u201C_("\u0015S3X=^$"), 1);
        CRISS_CROSS = new InteriorColorPattern(sprjry.spr_u2156__u201C_("\"L(M2A\"L.M2"), 2, sprkxb.spr_u2156__u201C_("\u0015I?H%d\u0015I9H%"), 2);
        DOWN = new InteriorColorPattern(sprjry.spr_u2156__u201C_("Z.I/"), 3, sprkxb.spr_u2156__u201C_("\u007f9L8"), 3);
        GRAY_16 = new InteriorColorPattern(sprjry.spr_u2156__u201C_("&L G>/W"), 4, sprkxb.spr_u2156__u201C_("\u0011I7B\t\n`"), 4);
        GRAY_25 = new InteriorColorPattern(sprjry.spr_u2156__u201C_("&L G>,T"), 5, sprkxb.spr_u2156__u201C_("\u0011I7B\t\tc"), 5);
        GRAY_50 = new InteriorColorPattern(sprjry.spr_u2156__u201C_("&L G>+Q"), 6, sprkxb.spr_u2156__u201C_("\u0011I7B\t\u000ef"), 6);
        GRAY_75 = new InteriorColorPattern(sprjry.spr_u2156__u201C_("&L G>)T"), 7, sprkxb.spr_u2156__u201C_("\u0011I7B\t\fc"), 7);
        GRAY_8 = new InteriorColorPattern(sprjry.spr_u2156__u201C_("Y3_8AY"), 8, sprkxb.spr_u2156__u201C_("|$Z/dn"), 8);
        GRID = new InteriorColorPattern(sprjry.spr_u2156__u201C_("Y3W%"), 9, sprkxb.spr_u2156__u201C_("|$R2"), 9);
        HORIZONTAL = new InteriorColorPattern(sprjry.spr_u2156__u201C_("V.L(D.P5_-"), 10, "Horizontal", 10);
        LIGHT_DOWN = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("w\u001f|\u001eo\t\u007f\u0019l\u0018"), 11, sprjry.spr_u2156__u201C_("R\by\tj>Z\u000ei\u000f"), 11);
        LIGHT_HORIZONTAL = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("w\u001f|\u001eo\ts\u0019i\u001fa\u0019u\u0002z\u001a"), 12, sprjry.spr_u2156__u201C_("R\by\tj>V\u000el\bd\u000ep\u0015\u007f\r"), 12);
        LIGHT_UP = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("w\u001f|\u001eo\tn\u0006"), 13, sprjry.spr_u2156__u201C_("R\by\tj>K\u0011"), 13);
        LIGHT_VERTICAL = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("w\u001f|\u001eo\tm\u0013i\u0002r\u0015z\u001a"), 14, sprjry.spr_u2156__u201C_("R\by\tj>H\u0004l\u0015w\u0002\u007f\r"), 14);
        LINEAR_GRADIENT = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("\u001ar\u0018~\u0017i\t|\u0004z\u0012r\u0013u\u0002"), 15, sprjry.spr_u2156__u201C_("-w\u000f{\u0000l>Y\u0013\u007f\u0005w\u0004p\u0015"), 15);
        NONE = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("u\u0019u\u0013"), 16, sprjry.spr_u2156__u201C_("P\u000ep\u0004"), 16);
        RECTANGULAR_GRADIENT = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("i\u0013x\u0002z\u0018|\u0003w\u0017i\t|\u0004z\u0012r\u0013u\u0002"), 17, sprjry.spr_u2156__u201C_("L\u0004}\u0015\u007f\u000fy\u0014r\u0000l>Y\u0013\u007f\u0005w\u0004p\u0015"), 17);
        SEMI_GRAY_75 = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("h\u0013v\u001fd\u0011i\u0017b\t\fc"), 18, sprjry.spr_u2156__u201C_("M\u0004s\bA&l\u0000g>)T"), 18);
        SOLID = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("\u0005t\u001ar\u0012"), 19, sprjry.spr_u2156__u201C_("2q\rw\u0005"), 19);
        UP = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("n\u0006"), 20, sprjry.spr_u2156__u201C_("K\u0011"), 20);
        VERTICAL = new InteriorColorPattern(sprkxb.spr_u2156__u201C_("m\u0013i\u0002r\u0015z\u001a"), 21, "Vertical", 21);
        InteriorColorPattern[] interiorColorPatternArray = new InteriorColorPattern[22];
        interiorColorPatternArray[0] = AUTO;
        interiorColorPatternArray[1] = CHECKER;
        interiorColorPatternArray[2] = CRISS_CROSS;
        interiorColorPatternArray[3] = DOWN;
        interiorColorPatternArray[4] = GRAY_16;
        interiorColorPatternArray[5] = GRAY_25;
        interiorColorPatternArray[6] = GRAY_50;
        interiorColorPatternArray[7] = GRAY_75;
        interiorColorPatternArray[8] = GRAY_8;
        interiorColorPatternArray[9] = GRID;
        interiorColorPatternArray[10] = HORIZONTAL;
        interiorColorPatternArray[11] = LIGHT_DOWN;
        interiorColorPatternArray[12] = LIGHT_HORIZONTAL;
        interiorColorPatternArray[13] = LIGHT_UP;
        interiorColorPatternArray[14] = LIGHT_VERTICAL;
        interiorColorPatternArray[15] = LINEAR_GRADIENT;
        interiorColorPatternArray[16] = NONE;
        interiorColorPatternArray[17] = RECTANGULAR_GRADIENT;
        interiorColorPatternArray[18] = SEMI_GRAY_75;
        interiorColorPatternArray[19] = SOLID;
        interiorColorPatternArray[20] = UP;
        interiorColorPatternArray[21] = VERTICAL;
        spr_u201D_ = interiorColorPatternArray;
    }

    public static InteriorColorPattern[] values() {
        return (InteriorColorPattern[])spr_u201D_.clone();
    }
}

