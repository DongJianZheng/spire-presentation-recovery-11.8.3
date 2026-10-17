/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprepy
 *  com.spire.presentation.packages.sprlps
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprepy;
import com.spire.presentation.packages.sprlps;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class SystemColorType
extends recovery.build.EnumBase<SystemColorType> {
    public static final /* enum */ SystemColorType BTN_SHADOW;
    public static final /* enum */ SystemColorType MENU_HIGHLIGHT;
    public static final /* enum */ SystemColorType WINDOW_TEXT;
    public static final /* enum */ SystemColorType MENU_BAR;
    public static final /* enum */ SystemColorType INFO_BK;
    public static final /* enum */ SystemColorType THREE_D_LIGHT;
    public static final /* enum */ SystemColorType BTN_FACE;
    public static final /* enum */ SystemColorType THREE_D_DK_SHADOW;
    public static final /* enum */ SystemColorType WINDOW_FRAME;
    public static final /* enum */ SystemColorType GRADIENT_ACTIVE_CAPTION;
    public static final /* enum */ SystemColorType INACTIVE_BORDER;
    public static final /* enum */ SystemColorType ACTIVE_BORDER;
    public static final /* enum */ SystemColorType MENU;
    public static final /* enum */ SystemColorType HOT_LIGHT;
    public static final /* enum */ SystemColorType INACTIVE_CAPTION_TEXT;
    public static final /* enum */ SystemColorType APP_WORKSPACE;
    public static final /* enum */ SystemColorType MENU_TEXT;
    private static final /* synthetic */ SystemColorType[] spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ SystemColorType NONE;
    public static final /* enum */ SystemColorType CAPTION_TEXT;
    public static final /* enum */ SystemColorType BTN_TEXT;
    public static final /* enum */ SystemColorType WINDOW;
    public static final /* enum */ SystemColorType INFO_TEXT;
    public static final /* enum */ SystemColorType GRADIENT_INACTIVE_CAPTION;
    public static final /* enum */ SystemColorType INACTIVE_CAPTION;
    public static final /* enum */ SystemColorType HIGHLIGHT;
    private int spr_u2031_;
    public static final /* enum */ SystemColorType BACKGROUND;
    public static final /* enum */ SystemColorType HIGHLIGHT_TEXT;
    public static final /* enum */ SystemColorType ACTIVE_CAPTION;
    public static final /* enum */ SystemColorType SCROLL_BAR;
    public static final /* enum */ SystemColorType GRAY_TEXT;
    public static final /* enum */ SystemColorType BTN_HIGHLIGHT;

    static {
        NONE = new SystemColorType(sprlps.spr_u2156__u201C_("|\u007f|u"), 0, sprepy.spr_u2156__u201C_("\u001aI:C"), -1);
        SCROLL_BAR = new SystemColorType(sprlps.spr_u2156__u201C_("as`\u007f~|mrsb"), 1, sprepy.spr_u2156__u201C_("\u0007E&I8J\u000bd5T"), 0);
        BACKGROUND = new SystemColorType(sprlps.spr_u2156__u201C_("pqq{ub}e|t"), 2, sprepy.spr_u2156__u201C_("\u0016G7M3T;S:B"), 1);
        ACTIVE_CAPTION = new SystemColorType(sprlps.spr_u2156__u201C_("ssfydumss`fy}~"), 3, sprepy.spr_u2156__u201C_("\u0015E O\"C\u000be5V O;H"), 2);
        INACTIVE_CAPTION = new SystemColorType(sprlps.spr_u2156__u201C_("{~ssfydumss`fy}~"), 4, sprepy.spr_u2156__u201C_("\u001dH5E O\"C\u000be5V O;H"), 3);
        MENU = new SystemColorType(sprlps.spr_u2156__u201C_("\u007fu|e"), 5, sprepy.spr_u2156__u201C_("\u0019C:S"), 4);
        WINDOW = new SystemColorType(sprlps.spr_u2156__u201C_("ey|t}g"), 6, sprepy.spr_u2156__u201C_("\u0003O:B;Q"), 5);
        WINDOW_FRAME = new SystemColorType(sprlps.spr_u2156__u201C_("ey|t}gmv`q\u007fu"), 7, sprepy.spr_u2156__u201C_("\u0003O:B;Q\u000b`&G9C"), 6);
        MENU_TEXT = new SystemColorType(sprlps.spr_u2156__u201C_("}w~gofujd"), 8, sprepy.spr_u2156__u201C_("k1H!y\u0000C,R"), 7);
        WINDOW_TEXT = new SystemColorType(sprlps.spr_u2156__u201C_("g{~v\u007feofujd"), 9, sprepy.spr_u2156__u201C_("q=H0I#y\u0000C,R"), 8);
        CAPTION_TEXT = new SystemColorType(sprlps.spr_u2156__u201C_("qqbd{\u007f|ofujd"), 10, sprepy.spr_u2156__u201C_("\u0017G$R=I:y\u0000C,R"), 9);
        ACTIVE_BORDER = new SystemColorType(sprlps.spr_u2156__u201C_("qqd{fwop\u007f`twb"), 11, sprepy.spr_u2156__u201C_("g7R=P1y\u0016I&B1T"), 10);
        INACTIVE_BORDER = new SystemColorType(sprlps.spr_u2156__u201C_("y|qqd{fwop\u007f`twb"), 12, sprepy.spr_u2156__u201C_("o:G7R=P1y\u0016I&B1T"), 11);
        APP_WORKSPACE = new SystemColorType(sprlps.spr_u2156__u201C_("qb`mg}bycbqqu"), 13, sprepy.spr_u2156__u201C_("g$V\u000bq;T?U$G7C"), 12);
        HIGHLIGHT = new SystemColorType(sprlps.spr_u2156__u201C_("x{wz|{wzd"), 14, sprepy.spr_u2156__u201C_("n=A<J=A<R"), 13);
        HIGHLIGHT_TEXT = new SystemColorType(sprlps.spr_u2156__u201C_("zyux~yuxfofujd"), 15, sprepy.spr_u2156__u201C_("\u001cO3N8O3N y\u0000C,R"), 14);
        BTN_FACE = new SystemColorType(sprlps.spr_u2156__u201C_("pd|otqqu"), 16, sprepy.spr_u2156__u201C_("\u0016R:y\u0012G7C"), 15);
        BTN_SHADOW = new SystemColorType(sprlps.spr_u2156__u201C_("pd|oaxst}g"), 17, sprepy.spr_u2156__u201C_("\u0016R:y\u0007N5B;Q"), 16);
        GRAY_TEXT = new SystemColorType(sprlps.spr_u2156__u201C_("w`qkofujd"), 18, sprepy.spr_u2156__u201C_("a&G-y\u0000C,R"), 17);
        BTN_TEXT = new SystemColorType(sprlps.spr_u2156__u201C_("pd|ofujd"), 19, sprepy.spr_u2156__u201C_("\u0016R:y\u0000C,R"), 18);
        INACTIVE_CAPTION_TEXT = new SystemColorType(sprlps.spr_u2156__u201C_("y|qqd{fwoqqbd{\u007f|ofujd"), 20, sprepy.spr_u2156__u201C_("o:G7R=P1y\u0017G$R=I:y\u0000C,R"), 19);
        BTN_HIGHLIGHT = new SystemColorType(sprlps.spr_u2156__u201C_("rf~mx{wz|{wzd"), 21, sprepy.spr_u2156__u201C_("d H\u000bn=A<J=A<R"), 20);
        THREE_D_DK_SHADOW = new SystemColorType(sprlps.spr_u2156__u201C_("dzbwumtmtyoaxst}g"), 22, sprepy.spr_u2156__u201C_("r<T1C\u000bb\u000bb?y\u0007N5B;Q"), 21);
        THREE_D_LIGHT = new SystemColorType(sprlps.spr_u2156__u201C_("dzbwumtm|{wzd"), 23, sprepy.spr_u2156__u201C_("r<T1C\u000bb\u000bj=A<R"), 22);
        INFO_TEXT = new SystemColorType(sprlps.spr_u2156__u201C_("y|v}ofujd"), 24, sprepy.spr_u2156__u201C_("o:@;y\u0000C,R"), 23);
        INFO_BK = new SystemColorType(sprlps.spr_u2156__u201C_("y|v}op{"), 25, sprepy.spr_u2156__u201C_("o:@;y\u0016M"), 24);
        HOT_LIGHT = new SystemColorType(sprlps.spr_u2156__u201C_("x}dm|{wzd"), 26, sprepy.spr_u2156__u201C_("n;R\u000bj=A<R"), 25);
        GRADIENT_ACTIVE_CAPTION = new SystemColorType(sprlps.spr_u2156__u201C_("w`qvyw~fossfydumss`fy}~"), 27, sprepy.spr_u2156__u201C_("a&G0O1H y\u0015E O\"C\u000be5V O;H"), 26);
        GRADIENT_INACTIVE_CAPTION = new SystemColorType(sprlps.spr_u2156__u201C_("w`qvyw~fo{~ssfydumss`fy}~"), 28, sprepy.spr_u2156__u201C_("a&G0O1H y\u001dH5E O\"C\u000be5V O;H"), 27);
        MENU_HIGHLIGHT = new SystemColorType(sprlps.spr_u2156__u201C_("\u007fu|emx{wz|{wzd"), 29, sprepy.spr_u2156__u201C_("\u0019C:S\u000bn=A<J=A<R"), 28);
        MENU_BAR = new SystemColorType(sprlps.spr_u2156__u201C_("\u007fu|emrsb"), 30, sprepy.spr_u2156__u201C_("\u0019C:S\u000bd5T"), 29);
        SystemColorType[] systemColorTypeArray = new SystemColorType[31];
        systemColorTypeArray[0] = NONE;
        systemColorTypeArray[1] = SCROLL_BAR;
        systemColorTypeArray[2] = BACKGROUND;
        systemColorTypeArray[3] = ACTIVE_CAPTION;
        systemColorTypeArray[4] = INACTIVE_CAPTION;
        systemColorTypeArray[5] = MENU;
        systemColorTypeArray[6] = WINDOW;
        systemColorTypeArray[7] = WINDOW_FRAME;
        systemColorTypeArray[8] = MENU_TEXT;
        systemColorTypeArray[9] = WINDOW_TEXT;
        systemColorTypeArray[10] = CAPTION_TEXT;
        systemColorTypeArray[11] = ACTIVE_BORDER;
        systemColorTypeArray[12] = INACTIVE_BORDER;
        systemColorTypeArray[13] = APP_WORKSPACE;
        systemColorTypeArray[14] = HIGHLIGHT;
        systemColorTypeArray[15] = HIGHLIGHT_TEXT;
        systemColorTypeArray[16] = BTN_FACE;
        systemColorTypeArray[17] = BTN_SHADOW;
        systemColorTypeArray[18] = GRAY_TEXT;
        systemColorTypeArray[19] = BTN_TEXT;
        systemColorTypeArray[20] = INACTIVE_CAPTION_TEXT;
        systemColorTypeArray[21] = BTN_HIGHLIGHT;
        systemColorTypeArray[22] = THREE_D_DK_SHADOW;
        systemColorTypeArray[23] = THREE_D_LIGHT;
        systemColorTypeArray[24] = INFO_TEXT;
        systemColorTypeArray[25] = INFO_BK;
        systemColorTypeArray[26] = HOT_LIGHT;
        systemColorTypeArray[27] = GRADIENT_ACTIVE_CAPTION;
        systemColorTypeArray[28] = GRADIENT_INACTIVE_CAPTION;
        systemColorTypeArray[29] = MENU_HIGHLIGHT;
        systemColorTypeArray[30] = MENU_BAR;
        spr_u203C_ = systemColorTypeArray;
    }

    public static SystemColorType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(SystemColorType.class, name);
    }

    public static SystemColorType[] values() {
        return (SystemColorType[])spr_u203C_.clone();
    }

    private SystemColorType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public static SystemColorType getSystemColorTypeFromValue(long value) {
        int a;
        SystemColorType[] a2 = SystemColorType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprlps.spr_u2156__u201C_("|_\u0012XSFW\u0010FX[C\u0012CFB[^Uq^YU^_U\\D"));
    }
}

