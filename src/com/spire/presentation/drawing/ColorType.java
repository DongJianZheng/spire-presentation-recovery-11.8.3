/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprjwn
 *  com.spire.presentation.packages.sprykaa
 */
package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprjwn;
import com.spire.presentation.packages.sprykaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ColorType
extends recovery.build.EnumBase<ColorType> {
    public static final /* enum */ ColorType NONE = new ColorType(sprjwn.spr_u2156__u201C_(">K>A"), 0, sprykaa.spr_u2156__u201C_("7y\u0017s"), -1);
    public static final /* enum */ ColorType HSL;
    private int spr_u203C_;
    public static final /* enum */ ColorType SYSTEM;
    public static final /* enum */ ColorType KNOWN_COLOR;
    private static final /* synthetic */ ColorType[] spr_u201D_;
    public static final /* enum */ ColorType SCHEME;
    public static final /* enum */ ColorType RGB;
    private String spr_u2031_;

    private ColorType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    public static ColorType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ColorType.class, name);
    }

    public String getName() {
        return this.spr_u2031_;
    }

    static {
        RGB = new ColorType(sprjwn.spr_u2156__u201C_("V7F"), 1, sprykaa.spr_u2156__u201C_("D>T"), 0);
        HSL = new ColorType(sprjwn.spr_u2156__u201C_("L#H"), 2, sprykaa.spr_u2156__u201C_("^*Z"), 1);
        SCHEME = new ColorType(sprjwn.spr_u2156__u201C_("#G8A=A"), 3, sprykaa.spr_u2156__u201C_("*u\u0011s\u0014s"), 3);
        SYSTEM = new ColorType(sprjwn.spr_u2156__u201C_("#]#P5I"), 4, sprykaa.spr_u2156__u201C_("*o\nb\u001c{"), 4);
        KNOWN_COLOR = new ColorType(sprjwn.spr_u2156__u201C_("O>K'J/G?H?V"), 5, sprykaa.spr_u2156__u201C_("]\u0017y\u000ex&U\u0016z\u0016d"), 5);
        ColorType[] colorTypeArray = new ColorType[6];
        colorTypeArray[0] = NONE;
        colorTypeArray[1] = RGB;
        colorTypeArray[2] = HSL;
        colorTypeArray[3] = SCHEME;
        colorTypeArray[4] = SYSTEM;
        colorTypeArray[5] = KNOWN_COLOR;
        spr_u201D_ = colorTypeArray;
    }

    public static ColorType[] values() {
        return (ColorType[])spr_u201D_.clone();
    }
}

