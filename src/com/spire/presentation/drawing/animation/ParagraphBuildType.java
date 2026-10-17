/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprueaa
 *  com.spire.presentation.packages.spruzy
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprueaa;
import com.spire.presentation.packages.spruzy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ParagraphBuildType
extends recovery.build.EnumBase<ParagraphBuildType> {
    public static final /* enum */ ParagraphBuildType CUST;
    public static final /* enum */ ParagraphBuildType PARAGRAPHS_2;
    public static final /* enum */ ParagraphBuildType PARAGRAPHS_4;
    public static final /* enum */ ParagraphBuildType WHOLE;
    private int spr_u203C_;
    public static final /* enum */ ParagraphBuildType PARAGRAPHS_1;
    public static final /* enum */ ParagraphBuildType PARAGRAPHS_3;
    public static final /* enum */ ParagraphBuildType PARAGRAPHS_5;
    public static final /* enum */ ParagraphBuildType ALL_AT_ONCE;
    private String spr_u201D_;
    private static final /* synthetic */ ParagraphBuildType[] spr_u2031_;

    public static ParagraphBuildType[] values() {
        return (ParagraphBuildType[])spr_u2031_.clone();
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public static ParagraphBuildType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ParagraphBuildType.class, name);
    }

    static {
        WHOLE = new ParagraphBuildType(spruzy.spr_u2156__u201C_("\\-D)N"), 0, sprueaa.spr_u2156__u201C_("^$f l"), 0);
        ALL_AT_ONCE = new ParagraphBuildType(spruzy.spr_u2156__u201C_("J)G:J1T*E&N"), 1, sprueaa.spr_u2156__u201C_("H e\u0013H8V\u0003g/l"), 1);
        PARAGRAPHS_1 = new ParagraphBuildType(spruzy.spr_u2156__u201C_("5J7J\"Y$[-X::"), 2, sprueaa.spr_u2156__u201C_("\u001ch>h+{-y$z\u00138"), 2);
        PARAGRAPHS_2 = new ParagraphBuildType(spruzy.spr_u2156__u201C_("5J7J\"Y$[-X:9"), 3, sprueaa.spr_u2156__u201C_("\u001ch>h+{-y$z\u0013;"), 3);
        PARAGRAPHS_3 = new ParagraphBuildType(spruzy.spr_u2156__u201C_("5J7J\"Y$[-X:8"), 4, sprueaa.spr_u2156__u201C_("\u001ch>h+{-y$z\u0013:"), 4);
        PARAGRAPHS_4 = new ParagraphBuildType(spruzy.spr_u2156__u201C_("5J7J\"Y$[-X:?"), 5, sprueaa.spr_u2156__u201C_("\u001ch>h+{-y$z\u0013="), 5);
        PARAGRAPHS_5 = new ParagraphBuildType(spruzy.spr_u2156__u201C_("5J7J\"Y$[-X:>"), 6, sprueaa.spr_u2156__u201C_("\u001ch>h+{-y$z\u0013<"), 6);
        CUST = new ParagraphBuildType(spruzy.spr_u2156__u201C_("&^6_"), 7, "cust", 7);
        ParagraphBuildType[] paragraphBuildTypeArray = new ParagraphBuildType[8];
        paragraphBuildTypeArray[0] = WHOLE;
        paragraphBuildTypeArray[1] = ALL_AT_ONCE;
        paragraphBuildTypeArray[2] = PARAGRAPHS_1;
        paragraphBuildTypeArray[3] = PARAGRAPHS_2;
        paragraphBuildTypeArray[4] = PARAGRAPHS_3;
        paragraphBuildTypeArray[5] = PARAGRAPHS_4;
        paragraphBuildTypeArray[6] = PARAGRAPHS_5;
        paragraphBuildTypeArray[7] = CUST;
        spr_u2031_ = paragraphBuildTypeArray;
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    private ParagraphBuildType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }
}

