/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprgvda
 *  com.spire.presentation.packages.sprrya
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprgvda;
import com.spire.presentation.packages.sprrya;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class PropertyValueType
extends recovery.build.EnumBase<PropertyValueType> {
    private int spr_u203C_;
    public static final /* enum */ PropertyValueType NONE = new PropertyValueType(sprgvda.spr_u2156__u201C_("([(Q"), 0, sprrya.spr_u2156__u201C_("6\\\u0016V"), -1);
    public static final /* enum */ PropertyValueType STRING = new PropertyValueType(sprgvda.spr_u2156__u201C_("5@4](S"), 1, sprrya.spr_u2156__u201C_("+G\nZ\u0016T"), 0);
    private String spr_u201D_;
    public static final /* enum */ PropertyValueType NUMBER = new PropertyValueType(sprgvda.spr_u2156__u201C_("(A+V#F"), 2, sprrya.spr_u2156__u201C_("6F\u0015Q\u001dA"), 1);
    private static final /* synthetic */ PropertyValueType[] spr_u2031_;
    public static final /* enum */ PropertyValueType Color = new PropertyValueType("Color", 3, "Color", 2);

    public int getValue() {
        return this.spr_u203C_;
    }

    static {
        PropertyValueType[] propertyValueTypeArray = new PropertyValueType[4];
        propertyValueTypeArray[0] = NONE;
        propertyValueTypeArray[1] = STRING;
        propertyValueTypeArray[2] = NUMBER;
        propertyValueTypeArray[3] = Color;
        spr_u2031_ = propertyValueTypeArray;
    }

    public static PropertyValueType getPropertyValueTypeFromValue(long value) {
        int a;
        PropertyValueType[] a2 = PropertyValueType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprgvda.spr_u2156__u201C_("({F|\u0007b\u00034\u0012|\u000fgFg\u001fy\u0004{\n{\u0001m2m\u0016q"));
    }

    private PropertyValueType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public static PropertyValueType[] values() {
        return (PropertyValueType[])spr_u2031_.clone();
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public static PropertyValueType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(PropertyValueType.class, name);
    }
}

