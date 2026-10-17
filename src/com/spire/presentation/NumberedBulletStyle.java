/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbio
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprhur
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprbio;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprhur;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class NumberedBulletStyle
extends recovery.build.EnumBase<NumberedBulletStyle> {
    public static final /* enum */ NumberedBulletStyle BULLET_ROMAN_LC_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_HINDI_ALPHA_PERIOD;
    private String spr_u203C_;
    public static final /* enum */ NumberedBulletStyle BULLET_ARABIC_DB_PLAIN;
    private static final /* synthetic */ NumberedBulletStyle[] spr_u201D_;
    public static final /* enum */ NumberedBulletStyle BULLET_ALPHA_LC_PAREN_BOTH;
    public static final /* enum */ NumberedBulletStyle BULLET_THAI_ALPHA_PAREN_RIGHT;
    public static final /* enum */ NumberedBulletStyle BULLET_ARABIC_ABJAD_DASH;
    public static final /* enum */ NumberedBulletStyle BULLET_ROMAN_UC_PAREN_BOTH;
    public static final /* enum */ NumberedBulletStyle BULLET_ARABIC_DB_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_CIRCLE_NUM_DB_PLAIN;
    public static final /* enum */ NumberedBulletStyle BULLET_SIMP_CHIN_PLAIN;
    public static final /* enum */ NumberedBulletStyle BULLET_KANJI_KOREAN_PERIOD;
    private byte spr_u2031_;
    public static final /* enum */ NumberedBulletStyle BULLET_HEBREW_ALPHA_DASH;
    public static final /* enum */ NumberedBulletStyle BULLET_KANJI_SIMP_CHIN_DB_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_ARABIC_PLAIN;
    public static final /* enum */ NumberedBulletStyle BULLET_ROMAN_UC_PAREN_RIGHT;
    public static final /* enum */ NumberedBulletStyle BULLET_ALPHA_LC_PAREN_RIGHT;
    public static final /* enum */ NumberedBulletStyle BULLET_THAI_ALPHA_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_HINDI_ALPHA_1_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_ROMAN_LC_PAREN_RIGHT;
    public static final /* enum */ NumberedBulletStyle BULLET_CIRCLE_NUM_WD_BLACK_PLAIN;
    public static final /* enum */ NumberedBulletStyle BULLET_ROMAN_LC_PAREN_BOTH;
    public static final /* enum */ NumberedBulletStyle BULLET_ARABIC_PAREN_RIGHT;
    public static final /* enum */ NumberedBulletStyle BULLET_THAI_NUM_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_CIRCLE_NUM_WD_WHITE_PLAIN;
    public static final /* enum */ NumberedBulletStyle BULLET_ARABIC_PAREN_BOTH;
    public static final /* enum */ NumberedBulletStyle BULLET_HINDI_NUM_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_ALPHA_UC_PAREN_BOTH;
    public static final /* enum */ NumberedBulletStyle BULLET_ALPHA_UC_PAREN_RIGHT;
    public static final /* enum */ NumberedBulletStyle BULLET_ROMAN_UC_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_TRAD_CHIN_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_HINDI_NUM_PAREN_RIGHT;
    public static final /* enum */ NumberedBulletStyle BULLET_THAI_NUM_PAREN_RIGHT;
    public static final /* enum */ NumberedBulletStyle BULLET_SIMP_CHIN_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_ALPHA_UC_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_ARABIC_ALPHA_DASH;
    public static final /* enum */ NumberedBulletStyle BULLET_THAI_NUM_PAREN_BOTH;
    public static final /* enum */ NumberedBulletStyle BULLET_ALPHA_LC_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_TRAD_CHIN_PLAIN;
    public static final /* enum */ NumberedBulletStyle BULLET_ARABIC_PERIOD;
    public static final /* enum */ NumberedBulletStyle BULLET_KANJI_KOREAN_PLAIN;
    public static final /* enum */ NumberedBulletStyle BULLET_THAI_ALPHA_PAREN_BOTH;
    public static final /* enum */ NumberedBulletStyle NONE;

    public static NumberedBulletStyle[] values() {
        return (NumberedBulletStyle[])spr_u201D_.clone();
    }

    private NumberedBulletStyle(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static NumberedBulletStyle getNumberedBulletStyleFromValue(long value) {
        int a;
        NumberedBulletStyle[] a2 = NumberedBulletStyle.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprbio.spr_u2156__u201C_("L\u000f\"\bc\u0016g@v\bk\u0013\"\u0013v\u0012k\u000ee!n\te\u000eo\u0005l\u0014"));
    }

    public byte getValue() {
        return this.spr_u2031_;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    static {
        NONE = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u001eC\u001eI"), 0, sprbio.spr_u2156__u201C_("L\u000fl\u0005"), (byte)-1);
        BULLET_ALPHA_LC_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fM\u001c\\\u0018M\u000f@\u0013S\u0000I\u0002E\u001fH"), 1, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]!n\u0010j\u0001],A?R\u0005p\tm\u0004"), (byte)0);
        BULLET_ALPHA_UC_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fM\u001c\\\u0018M\u000fY\u0013S\u0000I\u0002E\u001fH"), 2, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]!n\u0010j\u0001]5A?R\u0005p\tm\u0004"), (byte)1);
        BULLET_ARABIC_PAREN_RIGHT = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0011^\u0011N\u0019O\u000f\\\u0011^\u0015B\u000f^\u0019K\u0018X"), 3, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?C\u0012c\u0002k\u0003]0c\u0012g\u000e]2k\u0007j\u0014"), (byte)2);
        BULLET_ARABIC_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fM\u0002M\u0012E\u0013S\u0000I\u0002E\u001fH"), 4, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]!p\u0001`\ta?R\u0005p\tm\u0004"), (byte)3);
        BULLET_ROMAN_LC_PAREN_BOTH = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000f^\u001fA\u0011B\u000f@\u0013S\u0000M\u0002I\u001eS\u0012C\u0004D"), 5, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]2m\rc\u000e],A?R\u0001p\u0005l?@\u000fv\b"), (byte)4);
        BULLET_ROMAN_LC_PAREN_RIGHT = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0002C\u001dM\u001eS\u001cO\u000f\\\u0011^\u0015B\u000f^\u0019K\u0018X"), 6, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?P\u000fo\u0001l?N#]0c\u0012g\u000e]2k\u0007j\u0014"), (byte)5);
        BULLET_ROMAN_LC_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000f^\u001fA\u0011B\u000f@\u0013S\u0000I\u0002E\u001fH"), 7, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]2m\rc\u000e],A?R\u0005p\tm\u0004"), (byte)6);
        BULLET_ROMAN_UC_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000f^\u001fA\u0011B\u000fY\u0013S\u0000I\u0002E\u001fH"), 8, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]2m\rc\u000e]5A?R\u0005p\tm\u0004"), (byte)7);
        BULLET_ALPHA_LC_PAREN_BOTH = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fM\u001c\\\u0018M\u000f@\u0013S\u0000M\u0002I\u001eS\u0012C\u0004D"), 9, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]!n\u0010j\u0001],A?R\u0001p\u0005l?@\u000fv\b"), (byte)8);
        BULLET_ALPHA_LC_PAREN_RIGHT = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0011@\u0000D\u0011S\u001cO\u000f\\\u0011^\u0015B\u000f^\u0019K\u0018X"), 10, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?C\fr\bc?N#]0c\u0012g\u000e]2k\u0007j\u0014"), (byte)9);
        BULLET_ALPHA_UC_PAREN_BOTH = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fM\u001c\\\u0018M\u000fY\u0013S\u0000M\u0002I\u001eS\u0012C\u0004D"), 11, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]!n\u0010j\u0001]5A?R\u0001p\u0005l?@\u000fv\b"), (byte)10);
        BULLET_ALPHA_UC_PAREN_RIGHT = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0011@\u0000D\u0011S\u0005O\u000f\\\u0011^\u0015B\u000f^\u0019K\u0018X"), 12, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?C\fr\bc?W#]0c\u0012g\u000e]2k\u0007j\u0014"), (byte)11);
        BULLET_ARABIC_PAREN_BOTH = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fM\u0002M\u0012E\u0013S\u0000M\u0002I\u001eS\u0012C\u0004D"), 13, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]!p\u0001`\ta?R\u0001p\u0005l?@\u000fv\b"), (byte)12);
        BULLET_ARABIC_PLAIN = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0011^\u0011N\u0019O\u000f\\\u001cM\u0019B"), 14, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?C\u0012c\u0002k\u0003]0n\u0001k\u000e"), (byte)13);
        BULLET_ROMAN_UC_PAREN_BOTH = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000f^\u001fA\u0011B\u000fY\u0013S\u0000M\u0002I\u001eS\u0012C\u0004D"), 15, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]2m\rc\u000e]5A?R\u0001p\u0005l?@\u000fv\b"), (byte)14);
        BULLET_ROMAN_UC_PAREN_RIGHT = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0002C\u001dM\u001eS\u0005O\u000f\\\u0011^\u0015B\u000f^\u0019K\u0018X"), 16, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?P\u000fo\u0001l?W#]0c\u0012g\u000e]2k\u0007j\u0014"), (byte)15);
        BULLET_SIMP_CHIN_PLAIN = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000f_\u0019A\u0000S\u0013D\u0019B\u000f\\\u001cM\u0019B"), 17, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]3k\rr?A\bk\u000e]0n\u0001k\u000e"), (byte)16);
        BULLET_SIMP_CHIN_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0003E\u001d\\\u000fO\u0018E\u001eS\u0000I\u0002E\u001fH"), 18, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?Q\to\u0010]#j\tl?R\u0005p\tm\u0004"), (byte)17);
        BULLET_CIRCLE_NUM_DB_PLAIN = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fO\u0019^\u0013@\u0015S\u001eY\u001dS\u0014N\u000f\\\u001cM\u0019B"), 19, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]#k\u0012a\fg?L\u0015o?F\"]0n\u0001k\u000e"), (byte)18);
        BULLET_CIRCLE_NUM_WD_WHITE_PLAIN = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fO\u0019^\u0013@\u0015S\u001eY\u001dS\u0007H\u000f[\u0018E\u0004I\u000f\\\u001cM\u0019B"), 20, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]#k\u0012a\fg?L\u0015o?U$]7j\tv\u0005]0n\u0001k\u000e"), (byte)19);
        BULLET_CIRCLE_NUM_WD_BLACK_PLAIN = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fO\u0019^\u0013@\u0015S\u001eY\u001dS\u0007H\u000fN\u001cM\u0013G\u000f\\\u001cM\u0019B"), 21, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]#k\u0012a\fg?L\u0015o?U$]\"n\u0001a\u000b]0n\u0001k\u000e"), (byte)20);
        BULLET_TRAD_CHIN_PLAIN = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fX\u0002M\u0014S\u0013D\u0019B\u000f\\\u001cM\u0019B"), 22, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]4p\u0001f?A\bk\u000e]0n\u0001k\u000e"), (byte)21);
        BULLET_TRAD_CHIN_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0004^\u0011H\u000fO\u0018E\u001eS\u0000I\u0002E\u001fH"), 23, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?V\u0012c\u0004]#j\tl?R\u0005p\tm\u0004"), (byte)22);
        BULLET_ARABIC_ALPHA_DASH = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fM\u0002M\u0012E\u0013S\u0011@\u0000D\u0011S\u0014M\u0003D"), 24, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]!p\u0001`\ta?C\fr\bc?F\u0001q\b"), (byte)23);
        BULLET_ARABIC_ABJAD_DASH = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fM\u0002M\u0012E\u0013S\u0011N\u001aM\u0014S\u0014M\u0003D"), 25, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]!p\u0001`\ta?C\u0002h\u0001f?F\u0001q\b"), (byte)24);
        BULLET_HEBREW_ALPHA_DASH = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fD\u0015N\u0002I\u0007S\u0011@\u0000D\u0011S\u0014M\u0003D"), 26, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014](g\u0002p\u0005u?C\fr\bc?F\u0001q\b"), (byte)25);
        BULLET_KANJI_KOREAN_PLAIN = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u001bM\u001eF\u0019S\u001bC\u0002I\u0011B\u000f\\\u001cM\u0019B"), 27, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?I\u0001l\nk?I\u000fp\u0005c\u000e]0n\u0001k\u000e"), (byte)26);
        BULLET_KANJI_KOREAN_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fG\u0011B\u001aE\u000fG\u001f^\u0015M\u001eS\u0000I\u0002E\u001fH"), 28, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]+c\u000eh\t]+m\u0012g\u0001l?R\u0005p\tm\u0004"), (byte)27);
        BULLET_ARABIC_DB_PLAIN = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fM\u0002M\u0012E\u0013S\u0014N\u000f\\\u001cM\u0019B"), 29, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]!p\u0001`\ta?F\"]0n\u0001k\u000e"), (byte)28);
        BULLET_ARABIC_DB_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0011^\u0011N\u0019O\u000fH\u0012S\u0000I\u0002E\u001fH"), 30, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?C\u0012c\u0002k\u0003]$@?R\u0005p\tm\u0004"), (byte)29);
        BULLET_THAI_ALPHA_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fX\u0018M\u0019S\u0011@\u0000D\u0011S\u0000I\u0002E\u001fH"), 31, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]4j\u0001k?C\fr\bc?R\u0005p\tm\u0004"), (byte)30);
        BULLET_THAI_ALPHA_PAREN_RIGHT = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0004D\u0011E\u000fM\u001c\\\u0018M\u000f\\\u0011^\u0015B\u000f^\u0019K\u0018X"), 32, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?V\bc\t]!n\u0010j\u0001]0c\u0012g\u000e]2k\u0007j\u0014"), (byte)31);
        BULLET_THAI_ALPHA_PAREN_BOTH = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fX\u0018M\u0019S\u0011@\u0000D\u0011S\u0000M\u0002I\u001eS\u0012C\u0004D"), 33, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]4j\u0001k?C\fr\bc?R\u0001p\u0005l?@\u000fv\b"), (byte)32);
        BULLET_THAI_NUM_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fX\u0018M\u0019S\u001eY\u001dS\u0000I\u0002E\u001fH"), 34, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]4j\u0001k?L\u0015o?R\u0005p\tm\u0004"), (byte)33);
        BULLET_THAI_NUM_PAREN_RIGHT = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0004D\u0011E\u000fB\u0005A\u000f\\\u0011^\u0015B\u000f^\u0019K\u0018X"), 35, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?V\bc\t].w\r]0c\u0012g\u000e]2k\u0007j\u0014"), (byte)34);
        BULLET_THAI_NUM_PAREN_BOTH = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fX\u0018M\u0019S\u001eY\u001dS\u0000M\u0002I\u001eS\u0012C\u0004D"), 36, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]4j\u0001k?L\u0015o?R\u0001p\u0005l?@\u000fv\b"), (byte)35);
        BULLET_HINDI_ALPHA_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0018E\u001eH\u0019S\u0011@\u0000D\u0011S\u0000I\u0002E\u001fH"), 37, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?J\tl\u0004k?C\fr\bc?R\u0005p\tm\u0004"), (byte)36);
        BULLET_HINDI_NUM_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0018E\u001eH\u0019S\u001eY\u001dS\u0000I\u0002E\u001fH"), 38, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?J\tl\u0004k?L\u0015o?R\u0005p\tm\u0004"), (byte)37);
        BULLET_KANJI_SIMP_CHIN_DB_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fG\u0011B\u001aE\u000f_\u0019A\u0000S\u0013D\u0019B\u000fH\u0012S\u0000I\u0002E\u001fH"), 39, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014]+c\u000eh\t]3k\rr?A\bk\u000e]$@?R\u0005p\tm\u0004"), (byte)38);
        BULLET_HINDI_NUM_PAREN_RIGHT = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("\u0012Y\u001c@\u0015X\u000fD\u0019B\u0014E\u000fB\u0005A\u000f\\\u0011^\u0015B\u000f^\u0019K\u0018X"), 40, sprbio.spr_u2156__u201C_("@\u0015n\fg\u0014](k\u000ef\t].w\r]0c\u0012g\u000e]2k\u0007j\u0014"), (byte)39);
        BULLET_HINDI_ALPHA_1_PERIOD = new NumberedBulletStyle(sprhur.spr_u2156__u201C_("N\u0005@\u001cI\u0004S\u0018E\u001eH\u0019S\u0011@\u0000D\u0011SaS\u0000I\u0002E\u001fH"), 41, sprbio.spr_u2156__u201C_("\"w\fn\u0005v?J\tl\u0004k?C\fr\bc?3?R\u0005p\tm\u0004"), (byte)40);
        NumberedBulletStyle[] numberedBulletStyleArray = new NumberedBulletStyle[42];
        numberedBulletStyleArray[0] = NONE;
        numberedBulletStyleArray[1] = BULLET_ALPHA_LC_PERIOD;
        numberedBulletStyleArray[2] = BULLET_ALPHA_UC_PERIOD;
        numberedBulletStyleArray[3] = BULLET_ARABIC_PAREN_RIGHT;
        numberedBulletStyleArray[4] = BULLET_ARABIC_PERIOD;
        numberedBulletStyleArray[5] = BULLET_ROMAN_LC_PAREN_BOTH;
        numberedBulletStyleArray[6] = BULLET_ROMAN_LC_PAREN_RIGHT;
        numberedBulletStyleArray[7] = BULLET_ROMAN_LC_PERIOD;
        numberedBulletStyleArray[8] = BULLET_ROMAN_UC_PERIOD;
        numberedBulletStyleArray[9] = BULLET_ALPHA_LC_PAREN_BOTH;
        numberedBulletStyleArray[10] = BULLET_ALPHA_LC_PAREN_RIGHT;
        numberedBulletStyleArray[11] = BULLET_ALPHA_UC_PAREN_BOTH;
        numberedBulletStyleArray[12] = BULLET_ALPHA_UC_PAREN_RIGHT;
        numberedBulletStyleArray[13] = BULLET_ARABIC_PAREN_BOTH;
        numberedBulletStyleArray[14] = BULLET_ARABIC_PLAIN;
        numberedBulletStyleArray[15] = BULLET_ROMAN_UC_PAREN_BOTH;
        numberedBulletStyleArray[16] = BULLET_ROMAN_UC_PAREN_RIGHT;
        numberedBulletStyleArray[17] = BULLET_SIMP_CHIN_PLAIN;
        numberedBulletStyleArray[18] = BULLET_SIMP_CHIN_PERIOD;
        numberedBulletStyleArray[19] = BULLET_CIRCLE_NUM_DB_PLAIN;
        numberedBulletStyleArray[20] = BULLET_CIRCLE_NUM_WD_WHITE_PLAIN;
        numberedBulletStyleArray[21] = BULLET_CIRCLE_NUM_WD_BLACK_PLAIN;
        numberedBulletStyleArray[22] = BULLET_TRAD_CHIN_PLAIN;
        numberedBulletStyleArray[23] = BULLET_TRAD_CHIN_PERIOD;
        numberedBulletStyleArray[24] = BULLET_ARABIC_ALPHA_DASH;
        numberedBulletStyleArray[25] = BULLET_ARABIC_ABJAD_DASH;
        numberedBulletStyleArray[26] = BULLET_HEBREW_ALPHA_DASH;
        numberedBulletStyleArray[27] = BULLET_KANJI_KOREAN_PLAIN;
        numberedBulletStyleArray[28] = BULLET_KANJI_KOREAN_PERIOD;
        numberedBulletStyleArray[29] = BULLET_ARABIC_DB_PLAIN;
        numberedBulletStyleArray[30] = BULLET_ARABIC_DB_PERIOD;
        numberedBulletStyleArray[31] = BULLET_THAI_ALPHA_PERIOD;
        numberedBulletStyleArray[32] = BULLET_THAI_ALPHA_PAREN_RIGHT;
        numberedBulletStyleArray[33] = BULLET_THAI_ALPHA_PAREN_BOTH;
        numberedBulletStyleArray[34] = BULLET_THAI_NUM_PERIOD;
        numberedBulletStyleArray[35] = BULLET_THAI_NUM_PAREN_RIGHT;
        numberedBulletStyleArray[36] = BULLET_THAI_NUM_PAREN_BOTH;
        numberedBulletStyleArray[37] = BULLET_HINDI_ALPHA_PERIOD;
        numberedBulletStyleArray[38] = BULLET_HINDI_NUM_PERIOD;
        numberedBulletStyleArray[39] = BULLET_KANJI_SIMP_CHIN_DB_PERIOD;
        numberedBulletStyleArray[40] = BULLET_HINDI_NUM_PAREN_RIGHT;
        numberedBulletStyleArray[41] = BULLET_HINDI_ALPHA_1_PERIOD;
        spr_u201D_ = numberedBulletStyleArray;
    }

    public static NumberedBulletStyle valueOf(String name) {
        return recovery.build.EnumBase.valueOf(NumberedBulletStyle.class, name);
    }
}
