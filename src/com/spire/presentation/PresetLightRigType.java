/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprtks
 *  com.spire.presentation.packages.sprzvo
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprtks;
import com.spire.presentation.packages.sprzvo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PresetLightRigType
extends recovery.build.EnumBase<PresetLightRigType> {
    public static final /* enum */ PresetLightRigType LEGACY_FLAT_3;
    public static final /* enum */ PresetLightRigType LEGACY_HARSH_2;
    private String spr_u203C_;
    public static final /* enum */ PresetLightRigType LEGACY_FLAT_4;
    public static final /* enum */ PresetLightRigType NONE;
    public static final /* enum */ PresetLightRigType BRIGHT_ROOM;
    public static final /* enum */ PresetLightRigType LEGACY_HARSH_1;
    private static final /* synthetic */ PresetLightRigType[] spr_u201D_;
    public static final /* enum */ PresetLightRigType TWO_PT;
    public static final /* enum */ PresetLightRigType LEGACY_NORMAL_2;
    public static final /* enum */ PresetLightRigType SUNRISE;
    public static final /* enum */ PresetLightRigType SUNSET;
    public static final /* enum */ PresetLightRigType LEGACY_NORMAL_4;
    public static final /* enum */ PresetLightRigType SOFT;
    public static final /* enum */ PresetLightRigType LEGACY_NORMAL_1;
    public static final /* enum */ PresetLightRigType CONTRASTING;
    public static final /* enum */ PresetLightRigType LEGACY_NORMAL_3;
    public static final /* enum */ PresetLightRigType GLOW;
    public static final /* enum */ PresetLightRigType LEGACY_HARSH_4;
    public static final /* enum */ PresetLightRigType FLOOD;
    public static final /* enum */ PresetLightRigType LEGACY_HARSH_3;
    public static final /* enum */ PresetLightRigType LEGACY_FLAT_1;
    public static final /* enum */ PresetLightRigType THREE_PT;
    public static final /* enum */ PresetLightRigType MORNING;
    public static final /* enum */ PresetLightRigType LEGACY_FLAT_2;
    public static final /* enum */ PresetLightRigType FREEZING;
    private int spr_u2031_;
    public static final /* enum */ PresetLightRigType BALANCED;
    public static final /* enum */ PresetLightRigType CHILLY;
    public static final /* enum */ PresetLightRigType FLAT;
    public static final /* enum */ PresetLightRigType HARSH;

    public static PresetLightRigType getPresetLightRigTypeFromValue(int value) {
        int a;
        PresetLightRigType[] a2 = PresetLightRigType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprtks.spr_u2156__u201C_("[}5ztdp2az|a5aa`||rSy{r|xw{f"));
    }

    private PresetLightRigType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    static {
        NONE = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\tz\tp"), 0, sprtks.spr_u2156__u201C_("[}{w"), -1);
        BALANCED = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u0005t\u000bt\tv\u0002q"), 1, sprtks.spr_u2156__u201C_("Wsys{qpv"), 0);
        BRIGHT_ROOM = new PresetLightRigType(sprzvo.spr_u2156__u201C_("w\u0015|\u0000}\u0013j\u0015z\bx"), 2, sprtks.spr_u2156__u201C_("Pg{rzaMG}z\u007f"), 1);
        CHILLY = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u0004}\u000ey\u000bl"), 3, sprtks.spr_u2156__u201C_("Vz|~yk"), 2);
        CONTRASTING = new PresetLightRigType(sprzvo.spr_u2156__u201C_("v\b{\u0013g\u0006f\u0013|\tr"), 4, sprtks.spr_u2156__u201C_("Qz|a`taa{{u"), 3);
        FLAT = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u0001y\u0006a"), 5, sprtks.spr_u2156__u201C_("S~tf"), 4);
        FLOOD = new PresetLightRigType(sprzvo.spr_u2156__u201C_("s\u000bz\bq"), 6, sprtks.spr_u2156__u201C_("Ty}zv"), 5);
        FREEZING = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u0001g\u0002p\u001d|\tr"), 7, sprtks.spr_u2156__u201C_("S`pwo{{u"), 6);
        GLOW = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u0000y\bb"), 8, sprtks.spr_u2156__u201C_("R~ze"), 7);
        HARSH = new PresetLightRigType(sprzvo.spr_u2156__u201C_("}\u0006g\u0014}"), 9, sprtks.spr_u2156__u201C_("Zt`fz"), 8);
        LEGACY_FLAT_1 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("y\u0002r\u0006v\u001ej\u0001y\u0006a\u0018\u0004"), 10, sprtks.spr_u2156__u201C_("^putqlMS~tfJ#"), 9);
        LEGACY_FLAT_2 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("y\u0002r\u0006v\u001ej\u0001y\u0006a\u0018\u0007"), 11, sprtks.spr_u2156__u201C_("^putqlMS~tfJ "), 10);
        LEGACY_FLAT_3 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("y\u0002r\u0006v\u001ej\u0001y\u0006a\u0018\u0006"), 12, sprtks.spr_u2156__u201C_("^putqlMS~tfJ!"), 11);
        LEGACY_FLAT_4 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("y\u0002r\u0006v\u001ej\u0001y\u0006a\u0018\u0001"), 13, sprtks.spr_u2156__u201C_("^putqlMS~tfJ&"), 12);
        LEGACY_HARSH_1 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u000bp\u0000t\u0004l\u0018}\u0006g\u0014}\u0018\u0004"), 14, sprtks.spr_u2156__u201C_("YwrsvkJZt`fzJ#"), 13);
        LEGACY_HARSH_2 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u000bp\u0000t\u0004l\u0018}\u0006g\u0014}\u0018\u0007"), 15, sprtks.spr_u2156__u201C_("YwrsvkJZt`fzJ "), 14);
        LEGACY_HARSH_3 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u000bp\u0000t\u0004l\u0018}\u0006g\u0014}\u0018\u0006"), 16, sprtks.spr_u2156__u201C_("YwrsvkJZt`fzJ!"), 15);
        LEGACY_HARSH_4 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u000bp\u0000t\u0004l\u0018}\u0006g\u0014}\u0018\u0001"), 17, sprtks.spr_u2156__u201C_("YwrsvkJZt`fzJ&"), 16);
        LEGACY_NORMAL_1 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("y\u0002r\u0006v\u001ej\tz\u0015x\u0006y\u0018\u0004"), 18, sprtks.spr_u2156__u201C_("^putqlM[}g\u007ft~J#"), 17);
        LEGACY_NORMAL_2 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("y\u0002r\u0006v\u001ej\tz\u0015x\u0006y\u0018\u0007"), 19, sprtks.spr_u2156__u201C_("^putqlM[}g\u007ft~J "), 18);
        LEGACY_NORMAL_3 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("y\u0002r\u0006v\u001ej\tz\u0015x\u0006y\u0018\u0006"), 20, sprtks.spr_u2156__u201C_("^putqlM[}g\u007ft~J!"), 19);
        LEGACY_NORMAL_4 = new PresetLightRigType(sprzvo.spr_u2156__u201C_("y\u0002r\u0006v\u001ej\tz\u0015x\u0006y\u0018\u0001"), 21, sprtks.spr_u2156__u201C_("^putqlM[}g\u007ft~J&"), 20);
        MORNING = new PresetLightRigType(sprzvo.spr_u2156__u201C_("x\bg\t|\tr"), 22, sprtks.spr_u2156__u201C_("_z`{{{u"), 21);
        SOFT = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u0014z\u0001a"), 23, sprtks.spr_u2156__u201C_("F}sf"), 22);
        SUNRISE = new PresetLightRigType(sprzvo.spr_u2156__u201C_("f\u0012{\u0015|\u0014p"), 24, sprtks.spr_u2156__u201C_("A`|g{fw"), 23);
        SUNSET = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u0014`\tf\u0002a"), 25, sprtks.spr_u2156__u201C_("Fg{apf"), 24);
        THREE_PT = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u0013}\u0015p\u0002j\u0017a"), 26, sprtks.spr_u2156__u201C_("AzgwpMEf"), 25);
        TWO_PT = new PresetLightRigType(sprzvo.spr_u2156__u201C_("\u0013b\bj\u0017a"), 27, sprtks.spr_u2156__u201C_("AezMEf"), 26);
        PresetLightRigType[] presetLightRigTypeArray = new PresetLightRigType[28];
        presetLightRigTypeArray[0] = NONE;
        presetLightRigTypeArray[1] = BALANCED;
        presetLightRigTypeArray[2] = BRIGHT_ROOM;
        presetLightRigTypeArray[3] = CHILLY;
        presetLightRigTypeArray[4] = CONTRASTING;
        presetLightRigTypeArray[5] = FLAT;
        presetLightRigTypeArray[6] = FLOOD;
        presetLightRigTypeArray[7] = FREEZING;
        presetLightRigTypeArray[8] = GLOW;
        presetLightRigTypeArray[9] = HARSH;
        presetLightRigTypeArray[10] = LEGACY_FLAT_1;
        presetLightRigTypeArray[11] = LEGACY_FLAT_2;
        presetLightRigTypeArray[12] = LEGACY_FLAT_3;
        presetLightRigTypeArray[13] = LEGACY_FLAT_4;
        presetLightRigTypeArray[14] = LEGACY_HARSH_1;
        presetLightRigTypeArray[15] = LEGACY_HARSH_2;
        presetLightRigTypeArray[16] = LEGACY_HARSH_3;
        presetLightRigTypeArray[17] = LEGACY_HARSH_4;
        presetLightRigTypeArray[18] = LEGACY_NORMAL_1;
        presetLightRigTypeArray[19] = LEGACY_NORMAL_2;
        presetLightRigTypeArray[20] = LEGACY_NORMAL_3;
        presetLightRigTypeArray[21] = LEGACY_NORMAL_4;
        presetLightRigTypeArray[22] = MORNING;
        presetLightRigTypeArray[23] = SOFT;
        presetLightRigTypeArray[24] = SUNRISE;
        presetLightRigTypeArray[25] = SUNSET;
        presetLightRigTypeArray[26] = THREE_PT;
        presetLightRigTypeArray[27] = TWO_PT;
        spr_u201D_ = presetLightRigTypeArray;
    }

    public static PresetLightRigType[] values() {
        return (PresetLightRigType[])spr_u201D_.clone();
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public static PresetLightRigType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PresetLightRigType.class, name);
    }
}

