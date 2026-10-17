/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprpug
 *  com.spire.presentation.packages.sprvfo
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprpug;
import com.spire.presentation.packages.sprvfo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TabAlignmentType
extends recovery.build.EnumBase<TabAlignmentType> {
    public static final /* enum */ TabAlignmentType CENTER;
    private static final /* synthetic */ TabAlignmentType[] spr_u203C_;
    public static final /* enum */ TabAlignmentType RIGHT;
    public static final /* enum */ TabAlignmentType LEFT;
    public static final /* enum */ TabAlignmentType NONE;
    private int spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ TabAlignmentType DECIMAL;

    public static TabAlignmentType[] values() {
        return (TabAlignmentType[])spr_u203C_.clone();
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    static {
        NONE = new TabAlignmentType(sprvfo.spr_u2156__u201C_("\u0011}\u0011w"), 0, sprpug.spr_u2156__u201C_("vwV}"), -1);
        LEFT = new TabAlignmentType(sprvfo.spr_u2156__u201C_("\u0013w\u0019f"), 1, "Left", 0);
        CENTER = new TabAlignmentType(sprpug.spr_u2156__u201C_("{]vL}J"), 2, sprvfo.spr_u2156__u201C_("\u001cW1F:@"), 1);
        RIGHT = new TabAlignmentType(sprpug.spr_u2156__u201C_("Jq_pL"), 3, "Right", 2);
        DECIMAL = new TabAlignmentType(sprvfo.spr_u2156__u201C_("v\u001aq\u0016\u007f\u001e~"), 4, sprpug.spr_u2156__u201C_("\\]{QuYt"), 3);
        TabAlignmentType[] tabAlignmentTypeArray = new TabAlignmentType[5];
        tabAlignmentTypeArray[0] = NONE;
        tabAlignmentTypeArray[1] = LEFT;
        tabAlignmentTypeArray[2] = CENTER;
        tabAlignmentTypeArray[3] = RIGHT;
        tabAlignmentTypeArray[4] = DECIMAL;
        spr_u203C_ = tabAlignmentTypeArray;
    }

    public static TabAlignmentType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TabAlignmentType.class, name);
    }

    private TabAlignmentType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static TabAlignmentType getTabAlignmentTypeFromValue(long value) {
        int a;
        TabAlignmentType[] a2 = TabAlignmentType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprvfo.spr_u2156__u201C_("\u0011]\u007fZ>D:\u0012+Z6A\u007fA+@6\\8s3[8\\2W1F"));
    }
}

