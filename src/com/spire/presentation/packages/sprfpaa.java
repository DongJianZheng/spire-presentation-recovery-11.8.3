/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdxba
 *  com.spire.presentation.packages.sprmip
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdxba;
import com.spire.presentation.packages.sprmip;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprfpaa
extends recovery.build.EnumBase<sprfpaa> {
    public static final /* enum */ sprfpaa spr_u2019_;
    public static final /* enum */ sprfpaa spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprfpaa spr_u2018_;
    public static final /* enum */ sprfpaa spr_u2020_;
    public static final /* enum */ sprfpaa spr_u2026_;
    public static final /* enum */ sprfpaa spr_u203C_;
    private static final /* synthetic */ sprfpaa[] spr_u201D_;
    private int spr_u2031_;

    private sprfpaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static sprfpaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprfpaa.class, name);
    }

    public static sprfpaa[] values() {
        return (sprfpaa[])spr_u201D_.clone();
    }

    static {
        spr_u2018_ = new sprfpaa(sprmip.spr_u2156__u201C_("\u0002.\u00043\u0012$\u000e'\u0018-\u0014>\u0012.\u00033\u00041\u0005(\u001e/"), 0, sprdxba.spr_u2156__u201C_("c\u0002E\u001fS\bo+Y\u0001U2s\u0002B\u001fE\u001dD\u0004_\u0003"), 0);
        spr_u2026_ = new sprfpaa(sprmip.spr_u2156__u201C_("%\u00105\u0010>\u001d.\u00022"), 1, sprdxba.spr_u2156__u201C_(")Q\u0019Q2|\u0002C\u001e"), 1);
        spr_u2020_ = new sprfpaa(sprmip.spr_u2156__u201C_(",\u0010+\u001e3\u000e'\u001e3\u001c \u00055\u0018/\u0016>\u001d.\u00022"), 2, sprdxba.spr_u2156__u201C_(" Q\u0007_\u001fo+_\u001f]\fD\u0019Y\u0003W2|\u0002C\u001e"), 2);
        spr_u00B6_ = new sprfpaa(sprmip.spr_u2156__u201C_(",\u0018/\u001e3\u000e'\u001e3\u001c \u00055\u0018/\u0016>\u001d.\u00022"), 3, sprdxba.spr_u2156__u201C_(" Y\u0003_\u001fo+_\u001f]\fD\u0019Y\u0003W2|\u0002C\u001e"), 3);
        spr_u203C_ = new sprfpaa(sprmip.spr_u2156__u201C_("\"\u001e,\u0001 \u0005(\u0013(\u001d(\u00058\u000e(\u00022\u0004$"), 4, sprdxba.spr_u2156__u201C_("._\u0000@\fD\u0004R\u0004\\\u0004D\u0014o$C\u001eE\b"), 4);
        spr_u2019_ = new sprfpaa(sprmip.spr_u2156__u201C_("\u0004/\u00149\u0001$\u00125\u0014%\u000e\"\u001e/\u0005$\u001f5"), 5, sprdxba.spr_u2156__u201C_("e\u0003U\u0015@\bS\u0019U\to._\u0003D\b^\u0019"), 99);
        sprfpaa[] sprfpaaArray = new sprfpaa[6];
        sprfpaaArray[0] = spr_u2018_;
        sprfpaaArray[1] = spr_u2026_;
        sprfpaaArray[2] = spr_u2020_;
        sprfpaaArray[3] = spr_u00B6_;
        sprfpaaArray[4] = spr_u203C_;
        sprfpaaArray[5] = spr_u2019_;
        spr_u201D_ = sprfpaaArray;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }
}

