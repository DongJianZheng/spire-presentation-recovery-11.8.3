/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcrh
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprhfp
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprcrh;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprhfp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PresetCameraType
extends recovery.build.EnumBase<PresetCameraType> {
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_4_RIGHT;
    public static final /* enum */ PresetCameraType ISOMETRIC_LEFT_DOWN;
    public static final /* enum */ PresetCameraType LEGACY_OBLIQUE_LEFT;
    public static final /* enum */ PresetCameraType LEGACY_PERSPECTIVE_LEFT;
    public static final /* enum */ PresetCameraType OBLIQUE_TOP_LEFT;
    public static final /* enum */ PresetCameraType ISOMETRIC_TOP_UP;
    public static final /* enum */ PresetCameraType NONE;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_1_TOP;
    public static final /* enum */ PresetCameraType PERSPECTIVE_LEFT;
    public static final /* enum */ PresetCameraType PERSPECTIVE_HEROIC_LEFT_FACING;
    public static final /* enum */ PresetCameraType PERSPECTIVE_RELAXED;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_2_RIGHT;
    public static final /* enum */ PresetCameraType ORTHOGRAPHIC_FRONT;
    public static final /* enum */ PresetCameraType LEGACY_PERSPECTIVE_TOP_LEFT;
    public static final /* enum */ PresetCameraType LEGACY_PERSPECTIVE_BOTTOM;
    public static final /* enum */ PresetCameraType OBLIQUE_BOTTOM_RIGHT;
    public static final /* enum */ PresetCameraType OBLIQUE_BOTTOM_LEFT;
    public static final /* enum */ PresetCameraType ISOMETRIC_TOP_DOWN;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_3_BOTTOM;
    public static final /* enum */ PresetCameraType PERSPECTIVE_CONTRASTING_LEFT_FACING;
    public static final /* enum */ PresetCameraType LEGACY_OBLIQUE_TOP_LEFT;
    public static final /* enum */ PresetCameraType PERSPECTIVE_FRONT;
    public static final /* enum */ PresetCameraType PERSPECTIVE_HEROIC_RIGHT_FACING;
    public static final /* enum */ PresetCameraType LEGACY_OBLIQUE_BOTTOM;
    public static final /* enum */ PresetCameraType PERSPECTIVE_HEROIC_EXTREME_RIGHT_FACING;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_4_BOTTOM;
    private String spr_u203C_;
    public static final /* enum */ PresetCameraType LEGACY_PERSPECTIVE_FRONT;
    public static final /* enum */ PresetCameraType ISOMETRIC_RIGHT_DOWN;
    public static final /* enum */ PresetCameraType OBLIQUE_LEFT;
    private static final /* synthetic */ PresetCameraType[] spr_u201D_;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_3_RIGHT;
    public static final /* enum */ PresetCameraType LEGACY_OBLIQUE_TOP_RIGHT;
    public static final /* enum */ PresetCameraType LEGACY_OBLIQUE_TOP;
    public static final /* enum */ PresetCameraType LEGACY_OBLIQUE_BOTTOM_RIGHT;
    public static final /* enum */ PresetCameraType PERSPECTIVE_ABOVE_RIGHT_FACING;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_2_LEFT;
    public static final /* enum */ PresetCameraType LEGACY_PERSPECTIVE_TOP_RIGHT;
    public static final /* enum */ PresetCameraType PERSPECTIVE_HEROIC_EXTREME_LEFT_FACING;
    public static final /* enum */ PresetCameraType LEGACY_PERSPECTIVE_BOTTOM_RIGHT;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_2_TOP;
    public static final /* enum */ PresetCameraType OBLIQUE_BOTTOM;
    private int spr_u2031_;
    public static final /* enum */ PresetCameraType LEGACY_OBLIQUE_RIGHT;
    public static final /* enum */ PresetCameraType LEGACY_PERSPECTIVE_TOP;
    public static final /* enum */ PresetCameraType ISOMETRIC_BOTTOM_DOWN;
    public static final /* enum */ PresetCameraType OBLIQUE_RIGHT;
    public static final /* enum */ PresetCameraType OBLIQUE_TOP;
    public static final /* enum */ PresetCameraType PERSPECTIVE_CONTRASTING_RIGHT_FACING;
    public static final /* enum */ PresetCameraType PERSPECTIVE_BELOW;
    public static final /* enum */ PresetCameraType ISOMETRIC_LEFT_UP;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_1_RIGHT;
    public static final /* enum */ PresetCameraType LEGACY_OBLIQUE_BOTTOM_LEFT;
    public static final /* enum */ PresetCameraType OBLIQUE_TOP_RIGHT;
    public static final /* enum */ PresetCameraType PERSPECTIVE_ABOVE;
    public static final /* enum */ PresetCameraType PERSPECTIVE_ABOVE_LEFT_FACING;
    public static final /* enum */ PresetCameraType LEGACY_OBLIQUE_FRONT;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_3_LEFT;
    public static final /* enum */ PresetCameraType PERSPECTIVE_RELAXED_MODERATELY;
    public static final /* enum */ PresetCameraType ISOMETRIC_RIGHT_UP;
    public static final /* enum */ PresetCameraType PERSPECTIVE_RIGHT;
    public static final /* enum */ PresetCameraType LEGACY_PERSPECTIVE_BOTTOM_LEFT;
    public static final /* enum */ PresetCameraType LEGACY_PERSPECTIVE_RIGHT;
    public static final /* enum */ PresetCameraType ISOMETRIC_BOTTOM_UP;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_1_LEFT;
    public static final /* enum */ PresetCameraType ISOMETRIC_OFF_AXIS_4_LEFT;

    public static PresetCameraType[] values() {
        return (PresetCameraType[])spr_u201D_.clone();
    }

    public static PresetCameraType getBarCodeTypeFromValue(long value) {
        int a;
        PresetCameraType[] a2 = PresetCameraType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprhfp.spr_u2156__u201C_("\u000b[e\\$B \u00141\\,GeG<Y'[)[\"M\u0011M5Q"));
    }

    private PresetCameraType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    static {
        NONE = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u00004\u0000>"), 0, sprhfp.spr_u2156__u201C_("\u000b[+Q"), -1);
        ISOMETRIC_BOTTOM_DOWN = new PresetCameraType(sprcrh.spr_u2156__u201C_("2\u001d4\u0003>\u001a)\u00078\u00119\u0001/\u001a4\u0003$\n4\u00195"), 1, sprhfp.spr_u2156__u201C_("}6[(Q1F,W\u001av*@1[(k\u0001[2Z"), 0);
        ISOMETRIC_BOTTOM_UP = new PresetCameraType(sprcrh.spr_u2156__u201C_("2\u001d4\u0003>\u001a)\u00078\u00119\u0001/\u001a4\u0003$\u001b+"), 2, sprhfp.spr_u2156__u201C_("}6[(Q1F,W\u001av*@1[(k\u0010D"), 1);
        ISOMETRIC_LEFT_DOWN = new PresetCameraType(sprcrh.spr_u2156__u201C_("2\u001d4\u0003>\u001a)\u00078\u00117\u000b=\u001a$\n4\u00195"), 3, sprhfp.spr_u2156__u201C_("}6[(Q1F,W\u001ax R1k\u0001[2Z"), 2);
        ISOMETRIC_LEFT_UP = new PresetCameraType(sprcrh.spr_u2156__u201C_("2\u001d4\u0003>\u001a)\u00078\u00117\u000b=\u001a$\u001b+"), 4, sprhfp.spr_u2156__u201C_("}6[(Q1F,W\u001ax R1k\u0010D"), 3);
        ISOMETRIC_OFF_AXIS_1_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("2\u001d4\u0003>\u001a)\u00078\u00114\b=\u0011:\u00162\u001d$\u007f$\u0002>\b/"), 5, sprhfp.spr_u2156__u201C_("}6[(Q1F,W\u001a{#R\u001au=]6ktk\tQ#@"), 4);
        ISOMETRIC_OFF_AXIS_1_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0007(\u00016\u000b/\u001c2\r$\u0001=\b$\u000f#\u0007(\u0011J\u0011)\u0007<\u0006/"), 6, sprhfp.spr_u2156__u201C_("\fG*Y @7]&k\nR#k\u0004L,G\u001a\u0005\u001af,S-@"), 5);
        ISOMETRIC_OFF_AXIS_1_TOP = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0007(\u00016\u000b/\u001c2\r$\u0001=\b$\u000f#\u0007(\u0011J\u0011/\u0001+"), 7, sprhfp.spr_u2156__u201C_("\fG*Y @7]&k\nR#k\u0004L,G\u001a\u0005\u001a`*D"), 6);
        ISOMETRIC_OFF_AXIS_2_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("2\u001d4\u0003>\u001a)\u00078\u00114\b=\u0011:\u00162\u001d$|$\u0002>\b/"), 8, sprhfp.spr_u2156__u201C_("}6[(Q1F,W\u001a{#R\u001au=]6kwk\tQ#@"), 7);
        ISOMETRIC_OFF_AXIS_2_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0007(\u00016\u000b/\u001c2\r$\u0001=\b$\u000f#\u0007(\u0011I\u0011)\u0007<\u0006/"), 9, sprhfp.spr_u2156__u201C_("\fG*Y @7]&k\nR#k\u0004L,G\u001a\u0006\u001af,S-@"), 8);
        ISOMETRIC_OFF_AXIS_2_TOP = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0007(\u00016\u000b/\u001c2\r$\u0001=\b$\u000f#\u0007(\u0011I\u0011/\u0001+"), 10, sprhfp.spr_u2156__u201C_("\fG*Y @7]&k\nR#k\u0004L,G\u001a\u0006\u001a`*D"), 9);
        ISOMETRIC_OFF_AXIS_3_BOTTOM = new PresetCameraType(sprcrh.spr_u2156__u201C_("2\u001d4\u0003>\u001a)\u00078\u00114\b=\u0011:\u00162\u001d$}$\f4\u001a/\u00016"), 11, sprhfp.spr_u2156__u201C_("}6[(Q1F,W\u001a{#R\u001au=]6kvk\u0007[1@*Y"), 10);
        ISOMETRIC_OFF_AXIS_3_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("2\u001d4\u0003>\u001a)\u00078\u00114\b=\u0011:\u00162\u001d$}$\u0002>\b/"), 12, sprhfp.spr_u2156__u201C_("}6[(Q1F,W\u001a{#R\u001au=]6kvk\tQ#@"), 11);
        ISOMETRIC_OFF_AXIS_3_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0007(\u00016\u000b/\u001c2\r$\u0001=\b$\u000f#\u0007(\u0011H\u0011)\u0007<\u0006/"), 13, sprhfp.spr_u2156__u201C_("\fG*Y @7]&k\nR#k\u0004L,G\u001a\u0007\u001af,S-@"), 12);
        ISOMETRIC_OFF_AXIS_4_BOTTOM = new PresetCameraType(sprcrh.spr_u2156__u201C_("2\u001d4\u0003>\u001a)\u00078\u00114\b=\u0011:\u00162\u001d$z$\f4\u001a/\u00016"), 14, sprhfp.spr_u2156__u201C_("}6[(Q1F,W\u001a{#R\u001au=]6kqk\u0007[1@*Y"), 13);
        ISOMETRIC_OFF_AXIS_4_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("2\u001d4\u0003>\u001a)\u00078\u00114\b=\u0011:\u00162\u001d$z$\u0002>\b/"), 15, sprhfp.spr_u2156__u201C_("}6[(Q1F,W\u001a{#R\u001au=]6kqk\tQ#@"), 14);
        ISOMETRIC_OFF_AXIS_4_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0007(\u00016\u000b/\u001c2\r$\u0001=\b$\u000f#\u0007(\u0011O\u0011)\u0007<\u0006/"), 16, sprhfp.spr_u2156__u201C_("\fG*Y @7]&k\nR#k\u0004L,G\u001a\u0000\u001af,S-@"), 15);
        ISOMETRIC_RIGHT_DOWN = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0007(\u00016\u000b/\u001c2\r$\u001c2\t3\u001a$\n4\u00195"), 17, sprhfp.spr_u2156__u201C_("\fG*Y @7]&k\u0017]\"\\1k\u0001[2Z"), 16);
        ISOMETRIC_RIGHT_UP = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0007(\u00016\u000b/\u001c2\r$\u001c2\t3\u001a$\u001b+"), 18, sprhfp.spr_u2156__u201C_("\fG*Y @7]&k\u0017]\"\\1k\u0010D"), 17);
        ISOMETRIC_TOP_DOWN = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0007(\u00016\u000b/\u001c2\r$\u001a4\u001e$\n4\u00195"), 19, sprhfp.spr_u2156__u201C_("\fG*Y @7]&k\u0011[5k\u0001[2Z"), 18);
        ISOMETRIC_TOP_UP = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0007(\u00016\u000b/\u001c2\r$\u001a4\u001e$\u001b+"), 20, sprhfp.spr_u2156__u201C_("\fG*Y @7]&k\u0011[5k\u0010D"), 19);
        LEGACY_OBLIQUE_BOTTOM = new PresetCameraType(sprcrh.spr_u2156__u201C_("7\u000b<\u000f8\u0017$\u00019\u00022\u001f.\u000b$\f4\u001a/\u00016"), 21, sprhfp.spr_u2156__u201C_("x S$W<k\nV)]4A k\u0007[1@*Y"), 20);
        LEGACY_OBLIQUE_BOTTOM_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0002>\t:\r\"\u00114\f7\u0007*\u001b>\u00119\u0001/\u001a4\u0003$\u0002>\b/"), 22, sprhfp.spr_u2156__u201C_("\tQ\"U&M\u001a{'X,E0Q\u001av*@1[(k\tQ#@"), 21);
        LEGACY_OBLIQUE_BOTTOM_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("7\u000b<\u000f8\u0017$\u00019\u00022\u001f.\u000b$\f4\u001a/\u00016\u0011)\u0007<\u0006/"), 23, sprhfp.spr_u2156__u201C_("x S$W<k\nV)]4A k\u0007[1@*Y\u001af,S-@"), 22);
        LEGACY_OBLIQUE_FRONT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0002>\t:\r\"\u00114\f7\u0007*\u001b>\u0011=\u001c4\u0000/"), 24, sprhfp.spr_u2156__u201C_("\tQ\"U&M\u001a{'X,E0Q\u001ar7[+@"), 23);
        LEGACY_OBLIQUE_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("7\u000b<\u000f8\u0017$\u00019\u00022\u001f.\u000b$\u0002>\b/"), 25, sprhfp.spr_u2156__u201C_("x S$W<k\nV)]4A k\tQ#@"), 24);
        LEGACY_OBLIQUE_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0002>\t:\r\"\u00114\f7\u0007*\u001b>\u0011)\u0007<\u0006/"), 26, sprhfp.spr_u2156__u201C_("\tQ\"U&M\u001a{'X,E0Q\u001af,S-@"), 25);
        LEGACY_OBLIQUE_TOP = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0002>\t:\r\"\u00114\f7\u0007*\u001b>\u0011/\u0001+"), 27, sprhfp.spr_u2156__u201C_("\tQ\"U&M\u001a{'X,E0Q\u001a`*D"), 26);
        LEGACY_OBLIQUE_TOP_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("7\u000b<\u000f8\u0017$\u00019\u00022\u001f.\u000b$\u001a4\u001e$\u0002>\b/"), 28, sprhfp.spr_u2156__u201C_("x S$W<k\nV)]4A k\u0011[5k\tQ#@"), 27);
        LEGACY_OBLIQUE_TOP_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0002>\t:\r\"\u00114\f7\u0007*\u001b>\u0011/\u0001+\u0011)\u0007<\u0006/"), 29, sprhfp.spr_u2156__u201C_("\tQ\"U&M\u001a{'X,E0Q\u001a`*D\u001af,S-@"), 28);
        LEGACY_PERSPECTIVE_BOTTOM = new PresetCameraType(sprcrh.spr_u2156__u201C_("7\u000b<\u000f8\u0017$\u001e>\u001c(\u001e>\r/\u0007-\u000b$\f4\u001a/\u00016"), 30, sprhfp.spr_u2156__u201C_("x S$W<k\u0015Q7G5Q&@,B k\u0007[1@*Y"), 29);
        LEGACY_PERSPECTIVE_BOTTOM_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0002>\t:\r\"\u0011+\u000b)\u001d+\u000b8\u001a2\u0018>\u00119\u0001/\u001a4\u0003$\u0002>\b/"), 31, sprhfp.spr_u2156__u201C_("\tQ\"U&M\u001ad F6D W1]3Q\u001av*@1[(k\tQ#@"), 30);
        LEGACY_PERSPECTIVE_BOTTOM_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("7\u000b<\u000f8\u0017$\u001e>\u001c(\u001e>\r/\u0007-\u000b$\f4\u001a/\u00016\u0011)\u0007<\u0006/"), 32, sprhfp.spr_u2156__u201C_("x S$W<k\u0015Q7G5Q&@,B k\u0007[1@*Y\u001af,S-@"), 31);
        LEGACY_PERSPECTIVE_FRONT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0002>\t:\r\"\u0011+\u000b)\u001d+\u000b8\u001a2\u0018>\u0011=\u001c4\u0000/"), 33, sprhfp.spr_u2156__u201C_("\tQ\"U&M\u001ad F6D W1]3Q\u001ar7[+@"), 32);
        LEGACY_PERSPECTIVE_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("7\u000b<\u000f8\u0017$\u001e>\u001c(\u001e>\r/\u0007-\u000b$\u0002>\b/"), 34, sprhfp.spr_u2156__u201C_("x S$W<k\u0015Q7G5Q&@,B k\tQ#@"), 33);
        LEGACY_PERSPECTIVE_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0002>\t:\r\"\u0011+\u000b)\u001d+\u000b8\u001a2\u0018>\u0011)\u0007<\u0006/"), 35, sprhfp.spr_u2156__u201C_("\tQ\"U&M\u001ad F6D W1]3Q\u001af,S-@"), 34);
        LEGACY_PERSPECTIVE_TOP = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0002>\t:\r\"\u0011+\u000b)\u001d+\u000b8\u001a2\u0018>\u0011/\u0001+"), 36, sprhfp.spr_u2156__u201C_("\tQ\"U&M\u001ad F6D W1]3Q\u001a`*D"), 35);
        LEGACY_PERSPECTIVE_TOP_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("7\u000b<\u000f8\u0017$\u001e>\u001c(\u001e>\r/\u0007-\u000b$\u001a4\u001e$\u0002>\b/"), 37, sprhfp.spr_u2156__u201C_("x S$W<k\u0015Q7G5Q&@,B k\u0011[5k\tQ#@"), 36);
        LEGACY_PERSPECTIVE_TOP_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0002>\t:\r\"\u0011+\u000b)\u001d+\u000b8\u001a2\u0018>\u0011/\u0001+\u0011)\u0007<\u0006/"), 38, sprhfp.spr_u2156__u201C_("\tQ\"U&M\u001ad F6D W1]3Q\u001a`*D\u001af,S-@"), 37);
        OBLIQUE_BOTTOM = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u00019\u00022\u001f.\u000b$\f4\u001a/\u00016"), 39, sprhfp.spr_u2156__u201C_("\nV)]4A k\u0007[1@*Y"), 38);
        OBLIQUE_BOTTOM_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("4\f7\u0007*\u001b>\u00119\u0001/\u001a4\u0003$\u0002>\b/"), 40, sprhfp.spr_u2156__u201C_("{'X,E0Q\u001av*@1[(k\tQ#@"), 39);
        OBLIQUE_BOTTOM_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u00019\u00022\u001f.\u000b$\f4\u001a/\u00016\u0011)\u0007<\u0006/"), 41, sprhfp.spr_u2156__u201C_("\nV)]4A k\u0007[1@*Y\u001af,S-@"), 40);
        OBLIQUE_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u00019\u00022\u001f.\u000b$\u0002>\b/"), 42, sprhfp.spr_u2156__u201C_("\nV)]4A k\tQ#@"), 41);
        OBLIQUE_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("4\f7\u0007*\u001b>\u0011)\u0007<\u0006/"), 43, sprhfp.spr_u2156__u201C_("{'X,E0Q\u001af,S-@"), 42);
        OBLIQUE_TOP = new PresetCameraType(sprcrh.spr_u2156__u201C_("4\f7\u0007*\u001b>\u0011/\u0001+"), 44, sprhfp.spr_u2156__u201C_("{'X,E0Q\u001a`*D"), 43);
        OBLIQUE_TOP_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u00019\u00022\u001f.\u000b$\u001a4\u001e$\u0002>\b/"), 45, sprhfp.spr_u2156__u201C_("\nV)]4A k\u0011[5k\tQ#@"), 44);
        OBLIQUE_TOP_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("4\f7\u0007*\u001b>\u0011/\u0001+\u0011)\u0007<\u0006/"), 46, sprhfp.spr_u2156__u201C_("{'X,E0Q\u001a`*D\u001af,S-@"), 45);
        ORTHOGRAPHIC_FRONT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u0001)\u001a3\u0001<\u001c:\u001e3\u00078\u0011=\u001c4\u0000/"), 47, sprhfp.spr_u2156__u201C_("\nF1\\*S7U5\\,W\u001ar7[+@"), 46);
        PERSPECTIVE_ABOVE = new PresetCameraType(sprcrh.spr_u2156__u201C_("+\u000b)\u001d+\u000b8\u001a2\u0018>\u0011:\f4\u0018>"), 48, sprhfp.spr_u2156__u201C_("d F6D W1]3Q\u001au'[3Q"), 47);
        PERSPECTIVE_ABOVE_LEFT_FACING = new PresetCameraType(sprcrh.spr_u2156__u201C_("+\u000b)\u001d+\u000b8\u001a2\u0018>\u0011:\f4\u0018>\u00117\u000b=\u001a$\b:\r2\u0000<"), 49, sprhfp.spr_u2156__u201C_("d F6D W1]3Q\u001au'[3Q\u001ax R1k\u0003U&]+S"), 48);
        PERSPECTIVE_ABOVE_RIGHT_FACING = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u001e>\u001c(\u001e>\r/\u0007-\u000b$\u000f9\u0001-\u000b$\u001c2\t3\u001a$\b:\r2\u0000<"), 50, sprhfp.spr_u2156__u201C_("\u0015Q7G5Q&@,B k\u0004V*B k\u0017]\"\\1k\u0003U&]+S"), 49);
        PERSPECTIVE_BELOW = new PresetCameraType(sprcrh.spr_u2156__u201C_("+\u000b)\u001d+\u000b8\u001a2\u0018>\u00119\u000b7\u0001,"), 51, sprhfp.spr_u2156__u201C_("d F6D W1]3Q\u001av X*C"), 50);
        PERSPECTIVE_CONTRASTING_LEFT_FACING = new PresetCameraType(sprcrh.spr_u2156__u201C_("+\u000b)\u001d+\u000b8\u001a2\u0018>\u00118\u00015\u001a)\u000f(\u001a2\u0000<\u00117\u000b=\u001a$\b:\r2\u0000<"), 52, sprhfp.spr_u2156__u201C_("d F6D W1]3Q\u001aw*Z1F$G1]+S\u001ax R1k\u0003U&]+S"), 51);
        PERSPECTIVE_CONTRASTING_RIGHT_FACING = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u001e>\u001c(\u001e>\r/\u0007-\u000b$\r4\u0000/\u001c:\u001d/\u00075\t$\u001c2\t3\u001a$\b:\r2\u0000<"), 53, sprhfp.spr_u2156__u201C_("\u0015Q7G5Q&@,B k\u0006[+@7U6@,Z\"k\u0017]\"\\1k\u0003U&]+S"), 52);
        PERSPECTIVE_FRONT = new PresetCameraType(sprcrh.spr_u2156__u201C_("+\u000b)\u001d+\u000b8\u001a2\u0018>\u0011=\u001c4\u0000/"), 54, sprhfp.spr_u2156__u201C_("d F6D W1]3Q\u001ar7[+@"), 53);
        PERSPECTIVE_HEROIC_EXTREME_LEFT_FACING = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u001e>\u001c(\u001e>\r/\u0007-\u000b$\u0006>\u001c4\u00078\u0011>\u0016/\u001c>\u0003>\u00117\u000b=\u001a$\b:\r2\u0000<"), 55, sprhfp.spr_u2156__u201C_("\u0015Q7G5Q&@,B k\rQ7[,W\u001aq=@7Q(Q\u001ax R1k\u0003U&]+S"), 54);
        PERSPECTIVE_HEROIC_EXTREME_RIGHT_FACING = new PresetCameraType(sprcrh.spr_u2156__u201C_("+\u000b)\u001d+\u000b8\u001a2\u0018>\u00113\u000b)\u00012\r$\u000b#\u001a)\u000b6\u000b$\u001c2\t3\u001a$\b:\r2\u0000<"), 56, sprhfp.spr_u2156__u201C_("d F6D W1]3Q\u001a| F*]&k\u0000L1F Y k\u0017]\"\\1k\u0003U&]+S"), 55);
        PERSPECTIVE_HEROIC_LEFT_FACING = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u001e>\u001c(\u001e>\r/\u0007-\u000b$\u0006>\u001c4\u00078\u00117\u000b=\u001a$\b:\r2\u0000<"), 57, sprhfp.spr_u2156__u201C_("\u0015Q7G5Q&@,B k\rQ7[,W\u001ax R1k\u0003U&]+S"), 56);
        PERSPECTIVE_HEROIC_RIGHT_FACING = new PresetCameraType(sprcrh.spr_u2156__u201C_("+\u000b)\u001d+\u000b8\u001a2\u0018>\u00113\u000b)\u00012\r$\u001c2\t3\u001a$\b:\r2\u0000<"), 58, sprhfp.spr_u2156__u201C_("d F6D W1]3Q\u001a| F*]&k\u0017]\"\\1k\u0003U&]+S"), 57);
        PERSPECTIVE_LEFT = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u001e>\u001c(\u001e>\r/\u0007-\u000b$\u0002>\b/"), 59, sprhfp.spr_u2156__u201C_("\u0015Q7G5Q&@,B k\tQ#@"), 58);
        PERSPECTIVE_RELAXED = new PresetCameraType(sprcrh.spr_u2156__u201C_("+\u000b)\u001d+\u000b8\u001a2\u0018>\u0011)\u000b7\u000f#\u000b?"), 60, sprhfp.spr_u2156__u201C_("d F6D W1]3Q\u001af X$L P"), 59);
        PERSPECTIVE_RELAXED_MODERATELY = new PresetCameraType(sprcrh.spr_u2156__u201C_("\u001e>\u001c(\u001e>\r/\u0007-\u000b$\u001c>\u0002:\u0016>\n$\u00034\n>\u001c:\u001a>\u0002\""), 61, sprhfp.spr_u2156__u201C_("\u0015Q7G5Q&@,B k\u0017Q)U=Q!k\b[!Q7U1Q)M"), 60);
        PERSPECTIVE_RIGHT = new PresetCameraType(sprcrh.spr_u2156__u201C_("+\u000b)\u001d+\u000b8\u001a2\u0018>\u0011)\u0007<\u0006/"), 62, sprhfp.spr_u2156__u201C_("d F6D W1]3Q\u001af,S-@"), 61);
        PresetCameraType[] presetCameraTypeArray = new PresetCameraType[63];
        presetCameraTypeArray[0] = NONE;
        presetCameraTypeArray[1] = ISOMETRIC_BOTTOM_DOWN;
        presetCameraTypeArray[2] = ISOMETRIC_BOTTOM_UP;
        presetCameraTypeArray[3] = ISOMETRIC_LEFT_DOWN;
        presetCameraTypeArray[4] = ISOMETRIC_LEFT_UP;
        presetCameraTypeArray[5] = ISOMETRIC_OFF_AXIS_1_LEFT;
        presetCameraTypeArray[6] = ISOMETRIC_OFF_AXIS_1_RIGHT;
        presetCameraTypeArray[7] = ISOMETRIC_OFF_AXIS_1_TOP;
        presetCameraTypeArray[8] = ISOMETRIC_OFF_AXIS_2_LEFT;
        presetCameraTypeArray[9] = ISOMETRIC_OFF_AXIS_2_RIGHT;
        presetCameraTypeArray[10] = ISOMETRIC_OFF_AXIS_2_TOP;
        presetCameraTypeArray[11] = ISOMETRIC_OFF_AXIS_3_BOTTOM;
        presetCameraTypeArray[12] = ISOMETRIC_OFF_AXIS_3_LEFT;
        presetCameraTypeArray[13] = ISOMETRIC_OFF_AXIS_3_RIGHT;
        presetCameraTypeArray[14] = ISOMETRIC_OFF_AXIS_4_BOTTOM;
        presetCameraTypeArray[15] = ISOMETRIC_OFF_AXIS_4_LEFT;
        presetCameraTypeArray[16] = ISOMETRIC_OFF_AXIS_4_RIGHT;
        presetCameraTypeArray[17] = ISOMETRIC_RIGHT_DOWN;
        presetCameraTypeArray[18] = ISOMETRIC_RIGHT_UP;
        presetCameraTypeArray[19] = ISOMETRIC_TOP_DOWN;
        presetCameraTypeArray[20] = ISOMETRIC_TOP_UP;
        presetCameraTypeArray[21] = LEGACY_OBLIQUE_BOTTOM;
        presetCameraTypeArray[22] = LEGACY_OBLIQUE_BOTTOM_LEFT;
        presetCameraTypeArray[23] = LEGACY_OBLIQUE_BOTTOM_RIGHT;
        presetCameraTypeArray[24] = LEGACY_OBLIQUE_FRONT;
        presetCameraTypeArray[25] = LEGACY_OBLIQUE_LEFT;
        presetCameraTypeArray[26] = LEGACY_OBLIQUE_RIGHT;
        presetCameraTypeArray[27] = LEGACY_OBLIQUE_TOP;
        presetCameraTypeArray[28] = LEGACY_OBLIQUE_TOP_LEFT;
        presetCameraTypeArray[29] = LEGACY_OBLIQUE_TOP_RIGHT;
        presetCameraTypeArray[30] = LEGACY_PERSPECTIVE_BOTTOM;
        presetCameraTypeArray[31] = LEGACY_PERSPECTIVE_BOTTOM_LEFT;
        presetCameraTypeArray[32] = LEGACY_PERSPECTIVE_BOTTOM_RIGHT;
        presetCameraTypeArray[33] = LEGACY_PERSPECTIVE_FRONT;
        presetCameraTypeArray[34] = LEGACY_PERSPECTIVE_LEFT;
        presetCameraTypeArray[35] = LEGACY_PERSPECTIVE_RIGHT;
        presetCameraTypeArray[36] = LEGACY_PERSPECTIVE_TOP;
        presetCameraTypeArray[37] = LEGACY_PERSPECTIVE_TOP_LEFT;
        presetCameraTypeArray[38] = LEGACY_PERSPECTIVE_TOP_RIGHT;
        presetCameraTypeArray[39] = OBLIQUE_BOTTOM;
        presetCameraTypeArray[40] = OBLIQUE_BOTTOM_LEFT;
        presetCameraTypeArray[41] = OBLIQUE_BOTTOM_RIGHT;
        presetCameraTypeArray[42] = OBLIQUE_LEFT;
        presetCameraTypeArray[43] = OBLIQUE_RIGHT;
        presetCameraTypeArray[44] = OBLIQUE_TOP;
        presetCameraTypeArray[45] = OBLIQUE_TOP_LEFT;
        presetCameraTypeArray[46] = OBLIQUE_TOP_RIGHT;
        presetCameraTypeArray[47] = ORTHOGRAPHIC_FRONT;
        presetCameraTypeArray[48] = PERSPECTIVE_ABOVE;
        presetCameraTypeArray[49] = PERSPECTIVE_ABOVE_LEFT_FACING;
        presetCameraTypeArray[50] = PERSPECTIVE_ABOVE_RIGHT_FACING;
        presetCameraTypeArray[51] = PERSPECTIVE_BELOW;
        presetCameraTypeArray[52] = PERSPECTIVE_CONTRASTING_LEFT_FACING;
        presetCameraTypeArray[53] = PERSPECTIVE_CONTRASTING_RIGHT_FACING;
        presetCameraTypeArray[54] = PERSPECTIVE_FRONT;
        presetCameraTypeArray[55] = PERSPECTIVE_HEROIC_EXTREME_LEFT_FACING;
        presetCameraTypeArray[56] = PERSPECTIVE_HEROIC_EXTREME_RIGHT_FACING;
        presetCameraTypeArray[57] = PERSPECTIVE_HEROIC_LEFT_FACING;
        presetCameraTypeArray[58] = PERSPECTIVE_HEROIC_RIGHT_FACING;
        presetCameraTypeArray[59] = PERSPECTIVE_LEFT;
        presetCameraTypeArray[60] = PERSPECTIVE_RELAXED;
        presetCameraTypeArray[61] = PERSPECTIVE_RELAXED_MODERATELY;
        presetCameraTypeArray[62] = PERSPECTIVE_RIGHT;
        spr_u201D_ = presetCameraTypeArray;
    }

    public static PresetCameraType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PresetCameraType.class, name);
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public String getName() {
        return this.spr_u203C_;
    }
}

