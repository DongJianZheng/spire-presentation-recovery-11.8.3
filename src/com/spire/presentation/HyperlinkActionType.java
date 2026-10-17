/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprfke
 *  com.spire.presentation.packages.sprrzp
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprfke;
import com.spire.presentation.packages.sprrzp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class HyperlinkActionType
extends recovery.build.EnumBase<HyperlinkActionType> {
    public static final /* enum */ HyperlinkActionType HYPERLINK;
    public static final /* enum */ HyperlinkActionType START_PROGRAM;
    public static final /* enum */ HyperlinkActionType GOTO_SLIDE;
    public static final /* enum */ HyperlinkActionType NO_ACTION;
    public static final /* enum */ HyperlinkActionType GOTO_FIRST_SLIDE;
    public static final /* enum */ HyperlinkActionType OPEN_FILE;
    public static final /* enum */ HyperlinkActionType GOTO_END_SHOW;
    public static final /* enum */ HyperlinkActionType START_STOP_MEDIA;
    public static final /* enum */ HyperlinkActionType GOTO_LAST_SLIDE;
    public static final /* enum */ HyperlinkActionType START_MACRO;
    public static final /* enum */ HyperlinkActionType GOTO_PREV_SLIDE;
    private static final /* synthetic */ HyperlinkActionType[] spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ HyperlinkActionType OPEN_PRESENTATION;
    public static final /* enum */ HyperlinkActionType NONE;
    private String spr_u2031_;
    public static final /* enum */ HyperlinkActionType GOTO_NEXT_SLIDE;
    public static final /* enum */ HyperlinkActionType GOTO_LAST_VIEWED_SLIDE;
    public static final /* enum */ HyperlinkActionType START_CUSTOM_SLIDE_SHOW;

    public String getName() {
        return this.spr_u2031_;
    }

    static {
        NONE = new HyperlinkActionType(sprfke.spr_u2156__u201C_("t\u0004t\u000e"), 0, sprrzp.spr_u2156__u201C_("k[KQ"), -1);
        NO_ACTION = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\u0005u\u0014{\bn\u0002u\u0005"), 1, sprrzp.spr_u2156__u201C_("zJkdWQ]JZ"), 0);
        HYPERLINK = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\u0003c\u001b\u007f\u0019v\u0002t\u0000"), 2, sprrzp.spr_u2156__u201C_("|\\D@FI]K_"), 1);
        GOTO_FIRST_SLIDE = new HyperlinkActionType(sprfke.spr_u2156__u201C_("}\u0004n\u0004e\rs\u0019i\u001fe\u0018v\u0002~\u000e"), 3, sprrzp.spr_u2156__u201C_("b[Q[zrLFV@zgI]AQ"), 2);
        GOTO_PREV_SLIDE = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\fu\u001fu\u0014j\u0019\u007f\u001de\u0018v\u0002~\u000e"), 4, sprrzp.spr_u2156__u201C_("sJ@JkuF@BzgI]AQ"), 3);
        GOTO_NEXT_SLIDE = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\fu\u001fu\u0014t\u000eb\u001fe\u0018v\u0002~\u000e"), 5, sprrzp.spr_u2156__u201C_("sJ@JkkQ]@zgI]AQ"), 4);
        GOTO_LAST_SLIDE = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\fu\u001fu\u0014v\ni\u001fe\u0018v\u0002~\u000e"), 6, sprrzp.spr_u2156__u201C_("sJ@JkiUV@zgI]AQ"), 5);
        GOTO_END_SHOW = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\fu\u001fu\u0014\u007f\u0005~\u0014i\u0003u\u001c"), 7, sprrzp.spr_u2156__u201C_("sJ@Jk`ZAkv\\JC"), 6);
        GOTO_LAST_VIEWED_SLIDE = new HyperlinkActionType(sprfke.spr_u2156__u201C_("}\u0004n\u0004e\u0007{\u0018n\u0014l\u0002\u007f\u001c\u007f\u000fe\u0018v\u0002~\u000e"), 8, sprrzp.spr_u2156__u201C_("b[Q[zxDGQks]@C@PzgI]AQ"), 7);
        GOTO_SLIDE = new HyperlinkActionType(sprfke.spr_u2156__u201C_("}\u0004n\u0004e\u0018v\u0002~\u000e"), 9, sprrzp.spr_u2156__u201C_("b[Q[zgI]AQ"), 8);
        START_CUSTOM_SLIDE_SHOW = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\u0018n\nh\u001fe\bo\u0018n\u0004w\u0014i\u0007s\u000f\u007f\u0014i\u0003u\u001c"), 10, sprrzp.spr_u2156__u201C_("gQUW@zwPGQ[HkvXLP@kv\\JC"), 9);
        OPEN_FILE = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\u0004j\u000et\u0014|\u0002v\u000e"), 11, sprrzp.spr_u2156__u201C_("{UQKkc]IQ"), 10);
        OPEN_PRESENTATION = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\u0004j\u000et\u0014j\u0019\u007f\u0018\u007f\u0005n\nn\u0002u\u0005"), 12, sprrzp.spr_u2156__u201C_("{UQKkuF@G@ZQUQ]JZ"), 11);
        START_STOP_MEDIA = new HyperlinkActionType(sprfke.spr_u2156__u201C_("i\u001f{\u0019n\u0014i\u001fu\u001be\u0006\u007f\u000fs\n"), 13, sprrzp.spr_u2156__u201C_("v@DFQkv@JDzy@PLU"), 12);
        START_MACRO = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\u0018n\nh\u001fe\u0006{\bh\u0004"), 14, sprrzp.spr_u2156__u201C_("gQUW@zyDWW["), 13);
        START_PROGRAM = new HyperlinkActionType(sprfke.spr_u2156__u201C_("\u0018n\nh\u001fe\u001bh\u0004}\u0019{\u0006"), 15, sprrzp.spr_u2156__u201C_("gQUW@zdW[BFDY"), 14);
        HyperlinkActionType[] hyperlinkActionTypeArray = new HyperlinkActionType[16];
        hyperlinkActionTypeArray[0] = NONE;
        hyperlinkActionTypeArray[1] = NO_ACTION;
        hyperlinkActionTypeArray[2] = HYPERLINK;
        hyperlinkActionTypeArray[3] = GOTO_FIRST_SLIDE;
        hyperlinkActionTypeArray[4] = GOTO_PREV_SLIDE;
        hyperlinkActionTypeArray[5] = GOTO_NEXT_SLIDE;
        hyperlinkActionTypeArray[6] = GOTO_LAST_SLIDE;
        hyperlinkActionTypeArray[7] = GOTO_END_SHOW;
        hyperlinkActionTypeArray[8] = GOTO_LAST_VIEWED_SLIDE;
        hyperlinkActionTypeArray[9] = GOTO_SLIDE;
        hyperlinkActionTypeArray[10] = START_CUSTOM_SLIDE_SHOW;
        hyperlinkActionTypeArray[11] = OPEN_FILE;
        hyperlinkActionTypeArray[12] = OPEN_PRESENTATION;
        hyperlinkActionTypeArray[13] = START_STOP_MEDIA;
        hyperlinkActionTypeArray[14] = START_MACRO;
        hyperlinkActionTypeArray[15] = START_PROGRAM;
        spr_u203C_ = hyperlinkActionTypeArray;
    }

    public static HyperlinkActionType[] values() {
        return (HyperlinkActionType[])spr_u203C_.clone();
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    private HyperlinkActionType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static HyperlinkActionType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(HyperlinkActionType.class, name);
    }
}

