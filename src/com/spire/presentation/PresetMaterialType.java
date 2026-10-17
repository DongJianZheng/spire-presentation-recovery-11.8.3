/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprrrd
 *  com.spire.presentation.packages.sprwgo
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprrrd;
import com.spire.presentation.packages.sprwgo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PresetMaterialType
extends recovery.build.EnumBase<PresetMaterialType> {
    public static final /* enum */ PresetMaterialType LEGACY_WIREFRAME;
    public static final /* enum */ PresetMaterialType LEGACY_MATTE;
    public static final /* enum */ PresetMaterialType NONE;
    public static final /* enum */ PresetMaterialType WARM_MATTE;
    public static final /* enum */ PresetMaterialType SOFT_EDGE;
    public static final /* enum */ PresetMaterialType MATTE;
    public static final /* enum */ PresetMaterialType LEGACY_METAL;
    public static final /* enum */ PresetMaterialType POWDER;
    public static final /* enum */ PresetMaterialType PLASTIC;
    private String spr_u203C_;
    public static final /* enum */ PresetMaterialType TRANSLUCENT_POWDER;
    public static final /* enum */ PresetMaterialType DK_EDGE;
    public static final /* enum */ PresetMaterialType SOFTMETAL;
    private static final /* synthetic */ PresetMaterialType[] spr_u201D_;
    public static final /* enum */ PresetMaterialType METAL;
    public static final /* enum */ PresetMaterialType CLEAR;
    private int spr_u2031_;
    public static final /* enum */ PresetMaterialType LEGACY_PLASTIC;
    public static final /* enum */ PresetMaterialType FLAT;

    public String getName() {
        return this.spr_u203C_;
    }

    public static PresetMaterialType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PresetMaterialType.class, name);
    }

    static {
        NONE = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\r\u0005\r\u000f"), 0, sprwgo.spr_u2156__u201C_("Smsg"), -1);
        CLEAR = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\t\u000f\u000f\u0002\u0018"), 1, sprwgo.spr_u2156__u201C_("Aqg|p"), 0);
        DK_EDGE = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u000e\b\u0015\u0006\u000e\u0004\u000f"), 2, sprwgo.spr_u2156__u201C_("Fv]Xfzg"), 1);
        FLAT = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u0005\u0006\u0002\u001e"), 3, sprwgo.spr_u2156__u201C_("[n|v"), 2);
        LEGACY_MATTE = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u000f\u000f\u0004\u000b\u0000\u0013\u001c\u0007\u0002\u001e\u0017\u000f"), 4, sprwgo.spr_u2156__u201C_("Qgzc~{BO|vig"), 3);
        LEGACY_METAL = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u000f\u000f\u0004\u000b\u0000\u0013\u001c\u0007\u0006\u001e\u0002\u0006"), 5, sprwgo.spr_u2156__u201C_("Qgzc~{BOxv|n"), 4);
        LEGACY_PLASTIC = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u000f\u000f\u0004\u000b\u0000\u0013\u001c\u001a\u000f\u000b\u0010\u001e\n\t"), 6, sprwgo.spr_u2156__u201C_("Qgzc~{BRqcnvta"), 5);
        LEGACY_WIREFRAME = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u000f\u000f\u0004\u000b\u0000\u0013\u001c\u001d\n\u0018\u0006\f\u0011\u000b\u000e\u000f"), 7, sprwgo.spr_u2156__u201C_("Qgzc~{BUtpxdocpg"), 6);
        MATTE = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u0007\u0002\u001e\u0017\u000f"), 8, sprwgo.spr_u2156__u201C_("O|vig"), 7);
        METAL = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u0007\u0006\u001e\u0002\u0006"), 9, sprwgo.spr_u2156__u201C_("Oxv|n"), 8);
        PLASTIC = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u001a\u000f\u000b\u0010\u001e\n\t"), 10, sprwgo.spr_u2156__u201C_("Rqcnvta"), 9);
        POWDER = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u0013\u0005\u0014\u000e\u0006\u0018"), 11, sprwgo.spr_u2156__u201C_("Mmjfxp"), 10);
        SOFT_EDGE = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u0019\f\f\u0017\u0015\u0006\u000e\u0004\u000f"), 12, sprwgo.spr_u2156__u201C_("Qrdi]Xfzg"), 11);
        SOFTMETAL = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u0019\f\f\u0017\u0007\u0006\u001e\u0002\u0006"), 13, sprwgo.spr_u2156__u201C_("Qrdioxv|n"), 12);
        TRANSLUCENT_POWDER = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u0017\u0018\u0002\u0004\u0010\u0006\u0016\t\u0006\u0004\u0017\u0015\u0013\u0005\u0014\u000e\u0006\u0018"), 14, sprwgo.spr_u2156__u201C_("Ip|lnnhaxli]Mmjfxp"), 13);
        WARM_MATTE = new PresetMaterialType(sprrrd.spr_u2156__u201C_("\u0014\u000b\u0011\u0007\u001c\u0007\u0002\u001e\u0017\u000f"), 15, sprwgo.spr_u2156__u201C_("JcooBO|vig"), 14);
        PresetMaterialType[] presetMaterialTypeArray = new PresetMaterialType[16];
        presetMaterialTypeArray[0] = NONE;
        presetMaterialTypeArray[1] = CLEAR;
        presetMaterialTypeArray[2] = DK_EDGE;
        presetMaterialTypeArray[3] = FLAT;
        presetMaterialTypeArray[4] = LEGACY_MATTE;
        presetMaterialTypeArray[5] = LEGACY_METAL;
        presetMaterialTypeArray[6] = LEGACY_PLASTIC;
        presetMaterialTypeArray[7] = LEGACY_WIREFRAME;
        presetMaterialTypeArray[8] = MATTE;
        presetMaterialTypeArray[9] = METAL;
        presetMaterialTypeArray[10] = PLASTIC;
        presetMaterialTypeArray[11] = POWDER;
        presetMaterialTypeArray[12] = SOFT_EDGE;
        presetMaterialTypeArray[13] = SOFTMETAL;
        presetMaterialTypeArray[14] = TRANSLUCENT_POWDER;
        presetMaterialTypeArray[15] = WARM_MATTE;
        spr_u201D_ = presetMaterialTypeArray;
    }

    public static PresetMaterialType getPresetMaterialTypeFromValue(long value) {
        int a;
        PresetMaterialType[] a2 = PresetMaterialType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprrrd.spr_u2156__u201C_("\r%c\"\"<&j7\"*9c978*$$\u000b/#$$./->"));
    }

    private PresetMaterialType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public static PresetMaterialType[] values() {
        return (PresetMaterialType[])spr_u201D_.clone();
    }
}

