/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdfp
 *  com.spire.presentation.packages.spronb
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdfp;
import com.spire.presentation.packages.spronb;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PlaceholderType
extends recovery.build.EnumBase<PlaceholderType> {
    private String spr_u203C_;
    private static final /* synthetic */ PlaceholderType[] spr_u201D_;
    public static final /* enum */ PlaceholderType OBJECT;
    public static final /* enum */ PlaceholderType FOOTER;
    public static final /* enum */ PlaceholderType CENTERED_TITLE;
    public static final /* enum */ PlaceholderType SUBTITLE;
    public static final /* enum */ PlaceholderType TABLE;
    public static final /* enum */ PlaceholderType SLIDE_IMAGE;
    public static final /* enum */ PlaceholderType DATE_AND_TIME;
    public static final /* enum */ PlaceholderType CHART;
    public static final /* enum */ PlaceholderType SLIDE_NUMBER;
    public static final /* enum */ PlaceholderType BODY;
    public static final /* enum */ PlaceholderType DIAGRAM;
    private byte spr_u2031_;
    public static final /* enum */ PlaceholderType MEDIA;
    public static final /* enum */ PlaceholderType PICTURE;
    public static final /* enum */ PlaceholderType CLIP_ART;
    public static final /* enum */ PlaceholderType HEADER;
    public static final /* enum */ PlaceholderType NONE;
    public static final /* enum */ PlaceholderType TITLE;

    public static PlaceholderType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PlaceholderType.class, name);
    }

    public byte getValue() {
        return this.spr_u2031_;
    }

    private PlaceholderType(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    static {
        TITLE = new PlaceholderType(sprdfp.spr_u2156__u201C_("gzg\u007fv"), (int)0, "Title", (byte)0);
        BODY = new PlaceholderType(spronb.spr_u2156__u201C_("'l!z"), (int)1, sprdfp.spr_u2156__u201C_("q\\WJ"), (byte)1);
        CENTERED_TITLE = new PlaceholderType(spronb.spr_u2156__u201C_("&f+w q g:w,w)f"), (int)2, sprdfp.spr_u2156__u201C_("pV]GVAVWlgZG_V"), (byte)2);
        SUBTITLE = new PlaceholderType(spronb.spr_u2156__u201C_("6v'w,w)f"), (int)3, sprdfp.spr_u2156__u201C_("`FQGZG_V"), (byte)3);
        DATE_AND_TIME = new PlaceholderType(spronb.spr_u2156__u201C_("g$w |$m!|1j(f"), (int)4, sprdfp.spr_u2156__u201C_("wRGVlr]WlgZ^V"), (byte)4);
        SLIDE_NUMBER = new PlaceholderType(spronb.spr_u2156__u201C_("6o,g |+v(a q"), (int)5, sprdfp.spr_u2156__u201C_("`_ZWVl}F^QVA"), (byte)5);
        FOOTER = new PlaceholderType(spronb.spr_u2156__u201C_("#l*w q"), (int)6, sprdfp.spr_u2156__u201C_("u\\\\GVA"), (byte)6);
        HEADER = new PlaceholderType(spronb.spr_u2156__u201C_("-f$g q"), (int)7, sprdfp.spr_u2156__u201C_("{VRWVA"), (byte)7);
        OBJECT = new PlaceholderType(spronb.spr_u2156__u201C_("*a/f&w"), (int)8, sprdfp.spr_u2156__u201C_("|QYVPG"), (byte)8);
        CHART = new PlaceholderType(spronb.spr_u2156__u201C_("`-b7w"), (int)9, sprdfp.spr_u2156__u201C_("p[RAG"), (byte)9);
        TABLE = new PlaceholderType(spronb.spr_u2156__u201C_("w$a)f"), (int)10, "Table", (byte)10);
        CLIP_ART = new PlaceholderType(sprdfp.spr_u2156__u201C_("p\u007fzclrag"), (int)11, spronb.spr_u2156__u201C_("&O\fS:b\u0017W"), (byte)11);
        DIAGRAM = new PlaceholderType(sprdfp.spr_u2156__u201C_("wzrtar~"), (int)12, spronb.spr_u2156__u201C_("g\fB\u0002Q\u0004N"), (byte)12);
        MEDIA = new PlaceholderType(sprdfp.spr_u2156__u201C_("~vwzr"), (int)13, spronb.spr_u2156__u201C_("n\u0000G\fB"), (byte)13);
        SLIDE_IMAGE = new PlaceholderType(sprdfp.spr_u2156__u201C_("`\u007fzwvlz~rtv"), (int)14, spronb.spr_u2156__u201C_("p\tJ\u0001F:j\bB\u0002F"), (byte)14);
        PICTURE = new PlaceholderType(sprdfp.spr_u2156__u201C_("czpgfav"), (int)15, spronb.spr_u2156__u201C_("s\f@\u0011V\u0017F"), (byte)15);
        NONE = new PlaceholderType(sprdfp.spr_u2156__u201C_("}|}v"), 16, spronb.spr_u2156__u201C_("+L\u000bF"), (byte)-1);
        PlaceholderType[] placeholderTypeArray = new PlaceholderType[17];
        placeholderTypeArray[0] = TITLE;
        placeholderTypeArray[1] = BODY;
        placeholderTypeArray[2] = CENTERED_TITLE;
        placeholderTypeArray[3] = SUBTITLE;
        placeholderTypeArray[4] = DATE_AND_TIME;
        placeholderTypeArray[5] = SLIDE_NUMBER;
        placeholderTypeArray[6] = FOOTER;
        placeholderTypeArray[7] = HEADER;
        placeholderTypeArray[8] = OBJECT;
        placeholderTypeArray[9] = CHART;
        placeholderTypeArray[10] = TABLE;
        placeholderTypeArray[11] = CLIP_ART;
        placeholderTypeArray[12] = DIAGRAM;
        placeholderTypeArray[13] = MEDIA;
        placeholderTypeArray[14] = SLIDE_IMAGE;
        placeholderTypeArray[15] = PICTURE;
        placeholderTypeArray[16] = NONE;
        spr_u201D_ = placeholderTypeArray;
    }

    public static PlaceholderType[] values() {
        return (PlaceholderType[])spr_u201D_.clone();
    }

    public static PlaceholderType getPlaceholderTypeFromValue(long value) {
        int a;
        PlaceholderType[] a2 = PlaceholderType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        return NONE;
    }

    public String getName() {
        return this.spr_u203C_;
    }
}
