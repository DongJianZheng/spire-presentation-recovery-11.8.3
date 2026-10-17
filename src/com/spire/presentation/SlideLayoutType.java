/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbnq
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprzofa
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprbnq;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprzofa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class SlideLayoutType
extends recovery.build.EnumBase<SlideLayoutType> {
    public static final /* enum */ SlideLayoutType DIAGRAM;
    public static final /* enum */ SlideLayoutType OBJECT_AND_TEXT;
    public static final /* enum */ SlideLayoutType TITLE;
    public static final /* enum */ SlideLayoutType TITLE_AND_OBJECT;
    public static final /* enum */ SlideLayoutType TITLE_ONLY;
    public static final /* enum */ SlideLayoutType TEXT_OVER_OBJECT;
    public static final /* enum */ SlideLayoutType VERTICAL_TITLE_AND_TEXT_OVER_CHART;
    public static final /* enum */ SlideLayoutType CUSTOM;
    public static final /* enum */ SlideLayoutType CLIP_ART_AND_VERTICAL_TEXT;
    public static final /* enum */ SlideLayoutType CHART_AND_TEXT;
    public static final /* enum */ SlideLayoutType TWO_OBJECTS_OVER_TEXT;
    public static final /* enum */ SlideLayoutType TWO_OBJECTS;
    public static final /* enum */ SlideLayoutType TWO_OBJECTS_AND_TEXT;
    public static final /* enum */ SlideLayoutType OBJECT;
    public static final /* enum */ SlideLayoutType OBJECT_OVER_TEXT;
    private static final /* synthetic */ SlideLayoutType[] spr_u203C_;
    public static final /* enum */ SlideLayoutType BLANK;
    public static final /* enum */ SlideLayoutType FOUR_OBJECTS;
    public static final /* enum */ SlideLayoutType TWO_COLUMN_TEXT;
    public static final /* enum */ SlideLayoutType TEXT_AND_OBJECT;
    public static final /* enum */ SlideLayoutType TWO_TEXT_AND_TWO_OBJECTS;
    public static final /* enum */ SlideLayoutType MEDIA_AND_TEXT;
    public static final /* enum */ SlideLayoutType CLIP_ART_AND_TEXT;
    public static final /* enum */ SlideLayoutType VERTICAL_TITLE_AND_TEXT;
    public static final /* enum */ SlideLayoutType TEXT;
    public static final /* enum */ SlideLayoutType TABLE;
    public static final /* enum */ SlideLayoutType TEXT_AND_TWO_OBJECTS;
    private byte spr_u201D_;
    public static final /* enum */ SlideLayoutType TEXT_AND_MEDIA;
    private String spr_u2031_;
    public static final /* enum */ SlideLayoutType TEXT_AND_CLIP_ART;
    public static final /* enum */ SlideLayoutType PICTURE_AND_CAPTION;
    public static final /* enum */ SlideLayoutType OBJECT_AND_TWO_OBJECT;
    public static final /* enum */ SlideLayoutType SECTION_HEADER;
    public static final /* enum */ SlideLayoutType TEXT_AND_CHART;
    public static final /* enum */ SlideLayoutType TWO_OBJECTS_AND_OBJECT;
    public static final /* enum */ SlideLayoutType VERTICAL_TEXT;
    public static final /* enum */ SlideLayoutType CHART;
    public static final /* enum */ SlideLayoutType TITLE_OBJECT_AND_CAPTION;

    public static SlideLayoutType getPdfTextStyleFromValue(long value) {
        int a;
        SlideLayoutType[] a2 = SlideLayoutType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprbnq.spr_u2156__u201C_("Ms#tbjf<wtjo#ozqasosdeWesy"));
    }

    private SlideLayoutType(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public byte getValue() {
        return this.spr_u201D_;
    }

    public static SlideLayoutType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(SlideLayoutType.class, name);
    }

    static {
        CUSTOM = new SlideLayoutType(sprzofa.spr_u2156__u201C_("1D!E=\\"), 0, sprbnq.spr_u2156__u201C_("@iphlq"), (byte)-1);
        TITLE = new SlideLayoutType(sprzofa.spr_u2156__u201C_("E;E>T"), 1, "Title", (byte)0);
        TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WY[H"), 2, "Text", (byte)1);
        TWO_COLUMN_TEXT = new SlideLayoutType(sprzofa.spr_u2156__u201C_("E%^-R=]'\\<N&T*E"), 3, sprbnq.spr_u2156__u201C_("Hts\\_lpvqmCWy{h"), (byte)2);
        TABLE = new SlideLayoutType(sprzofa.spr_u2156__u201C_("E3S>T"), 4, "Table", (byte)3);
        TEXT_AND_CHART = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WY[H\\]MX\\_K]QH"), 5, sprzofa.spr_u2156__u201C_("&t\ne-P\u001cu-R\u001ap\u0000e"), (byte)4);
        CHART_AND_TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("@TBNWCBRGCWY[H"), 6, sprzofa.spr_u2156__u201C_("1y\u0013c\u0006N3\u007f\u0016N&t\ne"), (byte)5);
        DIAGRAM = new SlideLayoutType(sprbnq.spr_u2156__u201C_("XJ]DNBQ"), 7, sprzofa.spr_u2156__u201C_("U\u001bp\u0015c\u0013|"), (byte)6);
        CHART = new SlideLayoutType(sprbnq.spr_u2156__u201C_("_K]QH"), 8, sprzofa.spr_u2156__u201C_("R\u001ap\u0000e"), (byte)7);
        TEXT_AND_CLIP_ART = new SlideLayoutType(sprbnq.spr_u2156__u201C_("HFDWCBRGC@PJL\\]QH"), 9, sprzofa.spr_u2156__u201C_("E\u0017i\u0006N3\u007f\u0016N1}\u001ba-P\u0000e"), (byte)8);
        CLIP_ART_AND_TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("_OUSCBNWCBRGCWY[H"), 10, sprzofa.spr_u2156__u201C_("R\u001ex\u0002N3c\u0006N3\u007f\u0016N&t\ne"), (byte)9);
        TITLE_ONLY = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WUWPFCLROE"), 11, sprzofa.spr_u2156__u201C_("&x\u0006}\u0017N=\u007f\u001eh"), (byte)10);
        BLANK = new SlideLayoutType(sprbnq.spr_u2156__u201C_("^O]MW"), 12, sprzofa.spr_u2156__u201C_("S\u001ep\u001cz"), (byte)11);
        TEXT_AND_OBJECT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("HFDWCBRGCL^IY@H"), 13, sprzofa.spr_u2156__u201C_("E\u0017i\u0006N3\u007f\u0016N=s\u0018t\u0011e"), (byte)12);
        OBJECT_AND_TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("SAVF_WCBRGCWY[H"), 14, sprzofa.spr_u2156__u201C_("^\u0010{\u0017r\u0006N3\u007f\u0016N&t\ne"), (byte)13);
        OBJECT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("L^IY@H"), 15, sprzofa.spr_u2156__u201C_("=s\u0018t\u0011e"), (byte)14);
        TITLE_AND_OBJECT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WUWPFCBRGCL^IY@H"), 16, sprzofa.spr_u2156__u201C_("&x\u0006}\u0017N3\u007f\u0016N=s\u0018t\u0011e"), (byte)15);
        TEXT_AND_MEDIA = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WY[H\\]MX\\QFXJ]"), 17, sprzofa.spr_u2156__u201C_("&t\ne-P\u001cu-\\\u0017u\u001bp"), (byte)16);
        MEDIA_AND_TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("NYGUBCBRGCWY[H"), 18, sprzofa.spr_u2156__u201C_("?t\u0016x\u0013N3\u007f\u0016N&t\ne"), (byte)17);
        OBJECT_OVER_TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("L^IY@H\\SUYQCWY[H"), 19, sprzofa.spr_u2156__u201C_("=s\u0018t\u0011e-^\u0004t\u0000N&t\ne"), (byte)18);
        TEXT_OVER_OBJECT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WY[H\\SUYQCL^IY@H"), 20, sprzofa.spr_u2156__u201C_("&t\ne-^\u0004t\u0000N=s\u0018t\u0011e"), (byte)19);
        TEXT_AND_TWO_OBJECTS = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WY[H\\]MX\\HTS\\SAVF_WO"), 21, sprzofa.spr_u2156__u201C_("&t\ne-P\u001cu-E\u0005~-^\u0010{\u0017r\u0006b"), (byte)20);
        TWO_OBJECTS_AND_TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WKLCL^IY@HPCBRGCWY[H"), 22, sprzofa.spr_u2156__u201C_("&f\u001dN=s\u0018t\u0011e\u0001N3\u007f\u0016N&t\ne"), (byte)21);
        TWO_OBJECTS_OVER_TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("HTS\\SAVF_WO\\SUYQCWY[H"), 23, sprzofa.spr_u2156__u201C_("E\u0005~-^\u0010{\u0017r\u0006b-^\u0004t\u0000N&t\ne"), (byte)22);
        FOUR_OBJECTS = new SlideLayoutType(sprbnq.spr_u2156__u201C_("ESVN\\SAVF_WO"), 24, sprzofa.spr_u2156__u201C_("4~\u0007c-^\u0010{\u0017r\u0006b"), (byte)23);
        VERTICAL_TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("JFNWU@]OCWY[H"), 25, sprzofa.spr_u2156__u201C_("G\u0017c\u0006x\u0011p\u001eN&t\ne"), (byte)24);
        CLIP_ART_AND_VERTICAL_TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("@PJL\\]QH\\]MX\\JFNWU@]OCWY[H"), 26, sprzofa.spr_u2156__u201C_("1}\u001ba-P\u0000e-P\u001cu-G\u0017c\u0006x\u0011p\u001eN&t\ne"), (byte)25);
        VERTICAL_TITLE_AND_TEXT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("JFNWU@]OCWUWPFCBRGCWY[H"), 27, sprzofa.spr_u2156__u201C_("G\u0017c\u0006x\u0011p\u001eN&x\u0006}\u0017N3\u007f\u0016N&t\ne"), (byte)26);
        VERTICAL_TITLE_AND_TEXT_OVER_CHART = new SlideLayoutType(sprbnq.spr_u2156__u201C_("UYQHJ_BP\\HJHOY\\]MX\\HFDWCLJFN\\_K]QH"), 28, sprzofa.spr_u2156__u201C_("$t\u0000e\u001br\u0013}-E\u001be\u001et-P\u001cu-E\u0017i\u0006N=g\u0017c-R\u001ap\u0000e"), (byte)27);
        TWO_OBJECTS = new SlideLayoutType(sprbnq.spr_u2156__u201C_("HTS\\SAVF_WO"), 29, sprzofa.spr_u2156__u201C_("E\u0005~-^\u0010{\u0017r\u0006b"), (byte)28);
        OBJECT_AND_TWO_OBJECT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("SAVF_WCBRGCWKLCL^IY@H"), 30, sprzofa.spr_u2156__u201C_("^\u0010{\u0017r\u0006N3\u007f\u0016N&f\u001dN=s\u0018t\u0011e"), (byte)29);
        TWO_OBJECTS_AND_OBJECT = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WKLCL^IY@HPCBRGCL^IY@H"), 31, sprzofa.spr_u2156__u201C_("&f\u001dN=s\u0018t\u0011e\u0001N3\u007f\u0016N=s\u0018t\u0011e"), (byte)30);
        SECTION_HEADER = new SlideLayoutType(sprbnq.spr_u2156__u201C_("PY@HJSMCKYBXFN"), 32, sprzofa.spr_u2156__u201C_("!t\u0011e\u001b~\u001cN:t\u0013u\u0017c"), (byte)31);
        TWO_TEXT_AND_TWO_OBJECTS = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WKLCWY[H\\]MX\\HTS\\SAVF_WO"), 33, sprzofa.spr_u2156__u201C_("&f\u001dN&t\ne-P\u001cu-E\u0005~-^\u0010{\u0017r\u0006b"), (byte)32);
        TITLE_OBJECT_AND_CAPTION = new SlideLayoutType(sprbnq.spr_u2156__u201C_("WUWPFCL^IY@H\\]MX\\_BLWULR"), 34, sprzofa.spr_u2156__u201C_("&x\u0006}\u0017N=s\u0018t\u0011e-P\u001cu-R\u0013a\u0006x\u001d\u007f"), (byte)33);
        PICTURE_AND_CAPTION = new SlideLayoutType(sprbnq.spr_u2156__u201C_("LJ_WIQY\\]MX\\_BLWULR"), 35, sprzofa.spr_u2156__u201C_("A\u001br\u0006d\u0000t-P\u001cu-R\u0013a\u0006x\u001d\u007f"), (byte)34);
        SlideLayoutType[] slideLayoutTypeArray = new SlideLayoutType[36];
        slideLayoutTypeArray[0] = CUSTOM;
        slideLayoutTypeArray[1] = TITLE;
        slideLayoutTypeArray[2] = TEXT;
        slideLayoutTypeArray[3] = TWO_COLUMN_TEXT;
        slideLayoutTypeArray[4] = TABLE;
        slideLayoutTypeArray[5] = TEXT_AND_CHART;
        slideLayoutTypeArray[6] = CHART_AND_TEXT;
        slideLayoutTypeArray[7] = DIAGRAM;
        slideLayoutTypeArray[8] = CHART;
        slideLayoutTypeArray[9] = TEXT_AND_CLIP_ART;
        slideLayoutTypeArray[10] = CLIP_ART_AND_TEXT;
        slideLayoutTypeArray[11] = TITLE_ONLY;
        slideLayoutTypeArray[12] = BLANK;
        slideLayoutTypeArray[13] = TEXT_AND_OBJECT;
        slideLayoutTypeArray[14] = OBJECT_AND_TEXT;
        slideLayoutTypeArray[15] = OBJECT;
        slideLayoutTypeArray[16] = TITLE_AND_OBJECT;
        slideLayoutTypeArray[17] = TEXT_AND_MEDIA;
        slideLayoutTypeArray[18] = MEDIA_AND_TEXT;
        slideLayoutTypeArray[19] = OBJECT_OVER_TEXT;
        slideLayoutTypeArray[20] = TEXT_OVER_OBJECT;
        slideLayoutTypeArray[21] = TEXT_AND_TWO_OBJECTS;
        slideLayoutTypeArray[22] = TWO_OBJECTS_AND_TEXT;
        slideLayoutTypeArray[23] = TWO_OBJECTS_OVER_TEXT;
        slideLayoutTypeArray[24] = FOUR_OBJECTS;
        slideLayoutTypeArray[25] = VERTICAL_TEXT;
        slideLayoutTypeArray[26] = CLIP_ART_AND_VERTICAL_TEXT;
        slideLayoutTypeArray[27] = VERTICAL_TITLE_AND_TEXT;
        slideLayoutTypeArray[28] = VERTICAL_TITLE_AND_TEXT_OVER_CHART;
        slideLayoutTypeArray[29] = TWO_OBJECTS;
        slideLayoutTypeArray[30] = OBJECT_AND_TWO_OBJECT;
        slideLayoutTypeArray[31] = TWO_OBJECTS_AND_OBJECT;
        slideLayoutTypeArray[32] = SECTION_HEADER;
        slideLayoutTypeArray[33] = TWO_TEXT_AND_TWO_OBJECTS;
        slideLayoutTypeArray[34] = TITLE_OBJECT_AND_CAPTION;
        slideLayoutTypeArray[35] = PICTURE_AND_CAPTION;
        spr_u203C_ = slideLayoutTypeArray;
    }

    public static SlideLayoutType[] values() {
        return (SlideLayoutType[])spr_u203C_.clone();
    }
}
