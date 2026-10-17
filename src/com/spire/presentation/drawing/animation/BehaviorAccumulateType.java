/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprzbs
 *  com.spire.presentation.packages.sprzme
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprzbs;
import com.spire.presentation.packages.sprzme;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class BehaviorAccumulateType
extends recovery.build.EnumBase<BehaviorAccumulateType> {
    public static final /* enum */ BehaviorAccumulateType UN_DEFINED = new BehaviorAccumulateType(sprzme.spr_u2156__u201C_("KDAN[LWD[N"), 0, sprzbs.spr_u2156__u201C_("$*.\u0000\u0014\"\u0018*\u0014 "), -1);
    private int spr_u203C_;
    private static final /* synthetic */ BehaviorAccumulateType[] spr_u201D_;
    public static final /* enum */ BehaviorAccumulateType NONE;
    public static final /* enum */ BehaviorAccumulateType ALWAYS;
    private String spr_u2031_;

    public String getName() {
        return this.spr_u2031_;
    }

    public static BehaviorAccumulateType[] values() {
        return (BehaviorAccumulateType[])spr_u201D_.clone();
    }

    static {
        ALWAYS = new BehaviorAccumulateType(sprzme.spr_u2156__u201C_("_FIKGY"), 1, sprzbs.spr_u2156__u201C_("0(\u0006%\b7"), 0);
        NONE = new BehaviorAccumulateType(sprzme.spr_u2156__u201C_("PEPO"), 2, sprzbs.spr_u2156__u201C_("?+\u001f!"), 1);
        BehaviorAccumulateType[] behaviorAccumulateTypeArray = new BehaviorAccumulateType[3];
        behaviorAccumulateTypeArray[0] = UN_DEFINED;
        behaviorAccumulateTypeArray[1] = ALWAYS;
        behaviorAccumulateTypeArray[2] = NONE;
        spr_u201D_ = behaviorAccumulateTypeArray;
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    private BehaviorAccumulateType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u203C_ = value;
    }

    public static BehaviorAccumulateType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(BehaviorAccumulateType.class, name);
    }
}

