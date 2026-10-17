/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprhzz
 *  com.spire.presentation.packages.sprvse
 */
package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprhzz;
import com.spire.presentation.packages.sprvse;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PatternFillType
extends recovery.build.EnumBase<PatternFillType> {
    public static final /* enum */ PatternFillType LARGE_CHECKER_BOARD;
    public static final /* enum */ PatternFillType SMALL_CHECKER_BOARD;
    public static final /* enum */ PatternFillType PERCENT_90;
    public static final /* enum */ PatternFillType ZIGZAG;
    public static final /* enum */ PatternFillType LARGE_GRID;
    public static final /* enum */ PatternFillType DIAGONAL_BRICK;
    private byte spr_u203C_;
    public static final /* enum */ PatternFillType PERCENT_80;
    public static final /* enum */ PatternFillType WIDE_UPWARD_DIAGONAL;
    public static final /* enum */ PatternFillType DOTTED_DIAMOND;
    public static final /* enum */ PatternFillType HORIZONTAL;
    public static final /* enum */ PatternFillType SMALL_CONFETTI;
    public static final /* enum */ PatternFillType PERCENT_70;
    public static final /* enum */ PatternFillType DIAGONAL_CROSS;
    public static final /* enum */ PatternFillType DASHED_UPWARD_DIAGONAL;
    public static final /* enum */ PatternFillType UPWARD_DIAGONAL;
    public static final /* enum */ PatternFillType LIGHT_VERTICAL;
    public static final /* enum */ PatternFillType LARGE_CONFETTI;
    public static final /* enum */ PatternFillType OUTLINED_DIAMOND;
    private static final /* synthetic */ PatternFillType[] spr_u201D_;
    public static final /* enum */ PatternFillType DASHED_HORIZONTAL;
    public static final /* enum */ PatternFillType PERCENT_30;
    public static final /* enum */ PatternFillType DARK_VERTICAL;
    public static final /* enum */ PatternFillType PERCENT_25;
    public static final /* enum */ PatternFillType DARK_HORIZONTAL;
    public static final /* enum */ PatternFillType TRELLIS;
    public static final /* enum */ PatternFillType PERCENT_50;
    public static final /* enum */ PatternFillType WIDE_DOWNWARD_DIAGONAL;
    public static final /* enum */ PatternFillType DIVOT;
    public static final /* enum */ PatternFillType LIGHT_HORIZONTAL;
    public static final /* enum */ PatternFillType NONE;
    public static final /* enum */ PatternFillType WAVE;
    public static final /* enum */ PatternFillType SPHERE;
    public static final /* enum */ PatternFillType SOLID_DIAMOND;
    public static final /* enum */ PatternFillType DASHED_DOWNWARD_DIAGONAL;
    public static final /* enum */ PatternFillType CROSS;
    public static final /* enum */ PatternFillType SMALL_GRID;
    public static final /* enum */ PatternFillType DOWNWARD_DIAGONAL;
    public static final /* enum */ PatternFillType NARROW_VERTICAL;
    public static final /* enum */ PatternFillType DARK_DOWNWARD_DIAGONAL;
    public static final /* enum */ PatternFillType LIGHT_UPWARD_DIAGONAL;
    public static final /* enum */ PatternFillType PERCENT_60;
    public static final /* enum */ PatternFillType UN_DEFINED;
    private String spr_u2031_;
    public static final /* enum */ PatternFillType PERCENT_10;
    public static final /* enum */ PatternFillType HORIZONTAL_BRICK;
    public static final /* enum */ PatternFillType PERCENT_20;
    public static final /* enum */ PatternFillType PERCENT_75;
    public static final /* enum */ PatternFillType DASHED_VERTICAL;
    public static final /* enum */ PatternFillType LIGHT_DOWNWARD_DIAGONAL;
    public static final /* enum */ PatternFillType DARK_UPWARD_DIAGONAL;
    public static final /* enum */ PatternFillType DOTTED_GRID;
    public static final /* enum */ PatternFillType PLAID;
    public static final /* enum */ PatternFillType PERCENT_05;
    public static final /* enum */ PatternFillType VERTICAL;
    public static final /* enum */ PatternFillType WEAVE;
    public static final /* enum */ PatternFillType SHINGLE;
    public static final /* enum */ PatternFillType PERCENT_40;
    public static final /* enum */ PatternFillType NARROW_HORIZONTAL;

    public byte getValue() {
        return this.spr_u203C_;
    }

    public static PatternFillType spr_u2523__u253A_(int value) {
        int a;
        PatternFillType[] a2 = PatternFillType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        return NONE;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static PatternFillType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PatternFillType.class, name);
    }

    static {
        UN_DEFINED = new PatternFillType(sprhzz.spr_u2156__u201C_("Jr@xZzVrZx"), 0, sprvse.spr_u2156__u201C_("xur_H}DuH\u007f"), (byte)-1);
        NONE = new PatternFillType(sprhzz.spr_u2156__u201C_("QsQy"), 1, sprvse.spr_u2156__u201C_("ctC~"), (byte)0);
        PERCENT_05 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc/\t"), 2, sprvse.spr_u2156__u201C_("}~_xHuYD\u001d."), (byte)1);
        PERCENT_10 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc.\f"), 3, sprvse.spr_u2156__u201C_("}~_xHuYD\u001c+"), (byte)2);
        PERCENT_20 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc-\f"), 4, sprvse.spr_u2156__u201C_("}~_xHuYD\u001f+"), (byte)3);
        PERCENT_25 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc-\t"), 5, sprvse.spr_u2156__u201C_("}~_xHuYD\u001f."), (byte)4);
        PERCENT_30 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc,\f"), 6, sprvse.spr_u2156__u201C_("}~_xHuYD\u001e+"), (byte)5);
        PERCENT_40 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc+\f"), 7, sprvse.spr_u2156__u201C_("}~_xHuYD\u0019+"), (byte)6);
        PERCENT_50 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc*\f"), 8, sprvse.spr_u2156__u201C_("}~_xHuYD\u0018+"), (byte)7);
        PERCENT_60 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc)\f"), 9, sprvse.spr_u2156__u201C_("}~_xHuYD\u001b+"), (byte)8);
        PERCENT_70 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc(\f"), 10, sprvse.spr_u2156__u201C_("}~_xHuYD\u001a+"), (byte)9);
        PERCENT_75 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc(\t"), 11, sprvse.spr_u2156__u201C_("}~_xHuYD\u001a."), (byte)10);
        PERCENT_80 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc'\f"), 12, sprvse.spr_u2156__u201C_("}~_xHuYD\u0015+"), (byte)11);
        PERCENT_90 = new PatternFillType(sprhzz.spr_u2156__u201C_("OyM\u007fZrKc&\f"), 13, sprvse.spr_u2156__u201C_("}~_xHuYD\u0014+"), (byte)12);
        DARK_HORIZONTAL = new PatternFillType(sprhzz.spr_u2156__u201C_("x^nTcWsMuEsQh^p"), 14, sprvse.spr_u2156__u201C_("_LiFDet_rWtCoLw"), (byte)13);
        DARK_VERTICAL = new PatternFillType(sprhzz.spr_u2156__u201C_("x^nTcIyMhV\u007f^p"), 15, sprvse.spr_u2156__u201C_("_LiFD{~_oDxLw"), (byte)14);
        DARK_DOWNWARD_DIAGONAL = new PatternFillType(sprhzz.spr_u2156__u201C_("[}Mw@xPkQk^n[c[u^{Pr^p"), 16, sprvse.spr_u2156__u201C_("iz_pr_BlClLiIDirL|BuLw"), (byte)15);
        DARK_UPWARD_DIAGONAL = new PatternFillType(sprhzz.spr_u2156__u201C_("[}Mw@iOk^n[c[u^{Pr^p"), 17, sprvse.spr_u2156__u201C_("iz_prN]lLiIDirL|BuLw"), (byte)16);
        SMALL_CHECKER_BOARD = new PatternFillType(sprhzz.spr_u2156__u201C_("oR}Sp@\u007fWy\\wZn@~P}Mx"), 18, sprvse.spr_u2156__u201C_("H@zAwrXE~NpHirYBz_\u007f"), (byte)17);
        TRELLIS = new PatternFillType(sprhzz.spr_u2156__u201C_("hMySpVo"), 19, sprvse.spr_u2156__u201C_("O_~AwDh"), (byte)18);
        LIGHT_HORIZONTAL = new PatternFillType(sprhzz.spr_u2156__u201C_("SuXtKcWsMuEsQh^p"), 20, sprvse.spr_u2156__u201C_("arJsYDet_rWtCoLw"), (byte)19);
        LIGHT_VERTICAL = new PatternFillType(sprhzz.spr_u2156__u201C_("SuXtKcIyMhV\u007f^p"), 21, sprvse.spr_u2156__u201C_("arJsYD{~_oDxLw"), (byte)20);
        LIGHT_DOWNWARD_DIAGONAL = new PatternFillType(sprhzz.spr_u2156__u201C_("pV{Wh@xPkQk^n[c[u^{Pr^p"), 22, sprvse.spr_u2156__u201C_("WD|Eor_BlClLiIDirL|BuLw"), (byte)21);
        LIGHT_UPWARD_DIAGONAL = new PatternFillType(sprhzz.spr_u2156__u201C_("pV{Wh@iOk^n[c[u^{Pr^p"), 23, sprvse.spr_u2156__u201C_("WD|EorN]lLiIDirL|BuLw"), (byte)22);
        SMALL_GRID = new PatternFillType(sprhzz.spr_u2156__u201C_("Lq^pScXnVx"), 24, sprvse.spr_u2156__u201C_("~vLwADjiD\u007f"), (byte)23);
        DOTTED_DIAMOND = new PatternFillType(sprhzz.spr_u2156__u201C_("[sKhZx@xV}RsQx"), 25, sprvse.spr_u2156__u201C_("itYoH\u007fr_Dz@tC\u007f"), (byte)24);
        WIDE_DOWNWARD_DIAGONAL = new PatternFillType(sprhzz.spr_u2156__u201C_("Hu[y@xPkQk^n[c[u^{Pr^p"), 26, sprvse.spr_u2156__u201C_("zrI~r_BlClLiIDirL|BuLw"), (byte)25);
        WIDE_UPWARD_DIAGONAL = new PatternFillType(sprhzz.spr_u2156__u201C_("Hu[y@iOk^n[c[u^{Pr^p"), 27, sprvse.spr_u2156__u201C_("zrI~rN]lLiIDirL|BuLw"), (byte)26);
        DASHED_UPWARD_DIAGONAL = new PatternFillType(sprhzz.spr_u2156__u201C_("[}LtZx@iOk^n[c[u^{Pr^p"), 28, sprvse.spr_u2156__u201C_("iz^sH\u007frN]lLiIDirL|BuLw"), (byte)27);
        DASHED_DOWNWARD_DIAGONAL = new PatternFillType(sprhzz.spr_u2156__u201C_("[}LtZx@xPkQk^n[c[u^{Pr^p"), 29, sprvse.spr_u2156__u201C_("iz^sH\u007fr_BlClLiIDirL|BuLw"), (byte)28);
        NARROW_VERTICAL = new PatternFillType(sprhzz.spr_u2156__u201C_("r^nMsHcIyMhV\u007f^p"), 30, sprvse.spr_u2156__u201C_("ULi_tZD{~_oDxLw"), (byte)29);
        NARROW_HORIZONTAL = new PatternFillType(sprhzz.spr_u2156__u201C_("r^nMsHcWsMuEsQh^p"), 31, sprvse.spr_u2156__u201C_("ULi_tZDet_rWtCoLw"), (byte)30);
        DASHED_VERTICAL = new PatternFillType(sprhzz.spr_u2156__u201C_("x^oWy[cIyMhV\u007f^p"), 32, sprvse.spr_u2156__u201C_("_LhE~ID{~_oDxLw"), (byte)31);
        DASHED_HORIZONTAL = new PatternFillType(sprhzz.spr_u2156__u201C_("x^oWy[cWsMuEsQh^p"), 33, sprvse.spr_u2156__u201C_("_LhE~IDet_rWtCoLw"), (byte)32);
        LARGE_CONFETTI = new PatternFillType(sprhzz.spr_u2156__u201C_("S}M{Zc\\sQzZhKu"), 34, sprvse.spr_u2156__u201C_("az_|HDntC}HoYr"), (byte)33);
        LARGE_GRID = new PatternFillType(sprhzz.spr_u2156__u201C_("S}M{ZcXnVx"), 35, sprvse.spr_u2156__u201C_("az_|HDjiD\u007f"), (byte)34);
        HORIZONTAL_BRICK = new PatternFillType(sprhzz.spr_u2156__u201C_("WsMuEsQh^p@~Mu\\w"), 36, sprvse.spr_u2156__u201C_("et_rWtCoLwrY_rNp"), (byte)35);
        LARGE_CHECKER_BOARD = new PatternFillType(sprhzz.spr_u2156__u201C_("p^nXy@\u007fWy\\wZn@~P}Mx"), 37, sprvse.spr_u2156__u201C_("WLiJ~rXE~NpHirYBz_\u007f"), (byte)36);
        SMALL_CONFETTI = new PatternFillType(sprhzz.spr_u2156__u201C_("Lq^pSc\\sQzZhKu"), 38, sprvse.spr_u2156__u201C_("~vLwADntC}HoYr"), (byte)37);
        ZIGZAG = new PatternFillType(sprhzz.spr_u2156__u201C_("EuXf^{"), 39, sprvse.spr_u2156__u201C_("wrJaL|"), (byte)38);
        SOLID_DIAMOND = new PatternFillType(sprhzz.spr_u2156__u201C_("oPpVx@xV}RsQx"), 40, sprvse.spr_u2156__u201C_("HBwD\u007fr_Dz@tC\u007f"), (byte)39);
        DIAGONAL_BRICK = new PatternFillType(sprhzz.spr_u2156__u201C_("[u^{Pr^p@~Mu\\w"), 41, sprvse.spr_u2156__u201C_("irL|BuLwrY_rNp"), (byte)40);
        OUTLINED_DIAMOND = new PatternFillType(sprhzz.spr_u2156__u201C_("PiKpVrZx@xV}RsQx"), 42, sprvse.spr_u2156__u201C_("bnYwDuH\u007fr_Dz@tC\u007f"), (byte)41);
        PLAID = new PatternFillType(sprhzz.spr_u2156__u201C_("lS}Vx"), 43, sprvse.spr_u2156__u201C_("KAzD\u007f"), (byte)42);
        SPHERE = new PatternFillType(sprhzz.spr_u2156__u201C_("LlWyMy"), 44, sprvse.spr_u2156__u201C_("~kE~_~"), (byte)43);
        WEAVE = new PatternFillType(sprhzz.spr_u2156__u201C_("kZ}Iy"), 45, sprvse.spr_u2156__u201C_("LHz[~"), (byte)44);
        DOTTED_GRID = new PatternFillType(sprhzz.spr_u2156__u201C_("xPhKy[cXnVx"), 46, sprvse.spr_u2156__u201C_("_BoY~IDjiD\u007f"), (byte)45);
        DIVOT = new PatternFillType(sprhzz.spr_u2156__u201C_("xVjPh"), 47, sprvse.spr_u2156__u201C_("_DmBo"), (byte)46);
        SHINGLE = new PatternFillType(sprhzz.spr_u2156__u201C_("oWuQ{Sy"), 48, sprvse.spr_u2156__u201C_("HErC|A~"), (byte)47);
        WAVE = new PatternFillType(sprhzz.spr_u2156__u201C_("H}Iy"), 49, sprvse.spr_u2156__u201C_("zz[~"), (byte)48);
        HORIZONTAL = new PatternFillType(sprhzz.spr_u2156__u201C_("WsMuEsQh^p"), 50, "Horizontal", (byte)49);
        VERTICAL = new PatternFillType(sprvse.spr_u2156__u201C_("{^\u007fOdXlW"), 51, "Vertical", (byte)50);
        CROSS = new PatternFillType(sprhzz.spr_u2156__u201C_("\u007fMsLo"), 52, sprvse.spr_u2156__u201C_("X_t^h"), (byte)51);
        DOWNWARD_DIAGONAL = new PatternFillType(sprhzz.spr_u2156__u201C_("xPkQk^n[c[u^{Pr^p"), 53, sprvse.spr_u2156__u201C_("_BlClLiIDirL|BuLw"), (byte)52);
        UPWARD_DIAGONAL = new PatternFillType(sprhzz.spr_u2156__u201C_("iOk^n[c[u^{Pr^p"), 54, sprvse.spr_u2156__u201C_("N]lLiIDirL|BuLw"), (byte)53);
        DIAGONAL_CROSS = new PatternFillType(sprhzz.spr_u2156__u201C_("[u^{Pr^p@\u007fMsLo"), 55, sprvse.spr_u2156__u201C_("irL|BuLwrX_t^h"), (byte)54);
        PatternFillType[] patternFillTypeArray = new PatternFillType[56];
        patternFillTypeArray[0] = UN_DEFINED;
        patternFillTypeArray[1] = NONE;
        patternFillTypeArray[2] = PERCENT_05;
        patternFillTypeArray[3] = PERCENT_10;
        patternFillTypeArray[4] = PERCENT_20;
        patternFillTypeArray[5] = PERCENT_25;
        patternFillTypeArray[6] = PERCENT_30;
        patternFillTypeArray[7] = PERCENT_40;
        patternFillTypeArray[8] = PERCENT_50;
        patternFillTypeArray[9] = PERCENT_60;
        patternFillTypeArray[10] = PERCENT_70;
        patternFillTypeArray[11] = PERCENT_75;
        patternFillTypeArray[12] = PERCENT_80;
        patternFillTypeArray[13] = PERCENT_90;
        patternFillTypeArray[14] = DARK_HORIZONTAL;
        patternFillTypeArray[15] = DARK_VERTICAL;
        patternFillTypeArray[16] = DARK_DOWNWARD_DIAGONAL;
        patternFillTypeArray[17] = DARK_UPWARD_DIAGONAL;
        patternFillTypeArray[18] = SMALL_CHECKER_BOARD;
        patternFillTypeArray[19] = TRELLIS;
        patternFillTypeArray[20] = LIGHT_HORIZONTAL;
        patternFillTypeArray[21] = LIGHT_VERTICAL;
        patternFillTypeArray[22] = LIGHT_DOWNWARD_DIAGONAL;
        patternFillTypeArray[23] = LIGHT_UPWARD_DIAGONAL;
        patternFillTypeArray[24] = SMALL_GRID;
        patternFillTypeArray[25] = DOTTED_DIAMOND;
        patternFillTypeArray[26] = WIDE_DOWNWARD_DIAGONAL;
        patternFillTypeArray[27] = WIDE_UPWARD_DIAGONAL;
        patternFillTypeArray[28] = DASHED_UPWARD_DIAGONAL;
        patternFillTypeArray[29] = DASHED_DOWNWARD_DIAGONAL;
        patternFillTypeArray[30] = NARROW_VERTICAL;
        patternFillTypeArray[31] = NARROW_HORIZONTAL;
        patternFillTypeArray[32] = DASHED_VERTICAL;
        patternFillTypeArray[33] = DASHED_HORIZONTAL;
        patternFillTypeArray[34] = LARGE_CONFETTI;
        patternFillTypeArray[35] = LARGE_GRID;
        patternFillTypeArray[36] = HORIZONTAL_BRICK;
        patternFillTypeArray[37] = LARGE_CHECKER_BOARD;
        patternFillTypeArray[38] = SMALL_CONFETTI;
        patternFillTypeArray[39] = ZIGZAG;
        patternFillTypeArray[40] = SOLID_DIAMOND;
        patternFillTypeArray[41] = DIAGONAL_BRICK;
        patternFillTypeArray[42] = OUTLINED_DIAMOND;
        patternFillTypeArray[43] = PLAID;
        patternFillTypeArray[44] = SPHERE;
        patternFillTypeArray[45] = WEAVE;
        patternFillTypeArray[46] = DOTTED_GRID;
        patternFillTypeArray[47] = DIVOT;
        patternFillTypeArray[48] = SHINGLE;
        patternFillTypeArray[49] = WAVE;
        patternFillTypeArray[50] = HORIZONTAL;
        patternFillTypeArray[51] = VERTICAL;
        patternFillTypeArray[52] = CROSS;
        patternFillTypeArray[53] = DOWNWARD_DIAGONAL;
        patternFillTypeArray[54] = UPWARD_DIAGONAL;
        patternFillTypeArray[55] = DIAGONAL_CROSS;
        spr_u201D_ = patternFillTypeArray;
    }

    public static PatternFillType getPatternFillTypeFromName(String value) {
        int a;
        PatternFillType[] a2 = PatternFillType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getName()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprhzz.spr_u2156__u201C_("QS?T~Jz\u001ckTvO?OkNvRx}sUxRrYqH"));
    }

    private PatternFillType(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public static PatternFillType[] values() {
        return (PatternFillType[])spr_u201D_.clone();
    }
}
