/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprndda
 *  com.spire.presentation.packages.sprpeka
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprndda;
import com.spire.presentation.packages.sprpeka;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AnimationAmountType
extends recovery.build.EnumBase<AnimationAmountType> {
    public static final /* enum */ AnimationAmountType SMALLER;
    public static final /* enum */ AnimationAmountType HALF_SPIN;
    private String spr_u203C_;
    public static final /* enum */ AnimationAmountType ONE_HUNDRED_PERCENT;
    public static final /* enum */ AnimationAmountType HUGE;
    public static final /* enum */ AnimationAmountType NONE;
    public static final /* enum */ AnimationAmountType FULL_SPIN;
    public static final /* enum */ AnimationAmountType QUARTER_SPIN;
    private static final /* synthetic */ AnimationAmountType[] spr_u201D_;
    public static final /* enum */ AnimationAmountType SEVENTY_FIVE_PERCENT;
    public static final /* enum */ AnimationAmountType TINY;
    public static final /* enum */ AnimationAmountType FIFTY_PERCENT;
    public static final /* enum */ AnimationAmountType LARGER;
    private int spr_u2031_;
    public static final /* enum */ AnimationAmountType TWO_SPIN;
    public static final /* enum */ AnimationAmountType TWENTY_FIVE_PERCENT;

    public static AnimationAmountType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AnimationAmountType.class, name);
    }

    public static AnimationAmountType getAnimationAmountTypeFromValue(long value) {
        int a;
        AnimationAmountType[] a2 = AnimationAmountType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprndda.spr_u2156__u201C_("lx\u0002\u007fCaG7V\u007fKd\u0002d[z@xNxEnvnRr"));
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    static {
        NONE = new AnimationAmountType(sprpeka.spr_u2156__u201C_("ObOh"), 0, sprndda.spr_u2156__u201C_("lXlR"), 0);
        QUARTER_SPIN = new AnimationAmountType(sprpeka.spr_u2156__u201C_("Px@\u007fUhSrR}Hc"), 1, sprndda.spr_u2156__u201C_("sBcEvRpHqGkY"), 1);
        HALF_SPIN = new AnimationAmountType(sprpeka.spr_u2156__u201C_("e@aGrR}Hc"), 2, sprndda.spr_u2156__u201C_("_c[dHqGkY"), 2);
        FULL_SPIN = new AnimationAmountType(sprpeka.spr_u2156__u201C_("kTaMrR}Hc"), 3, sprndda.spr_u2156__u201C_("Qw[nHqGkY"), 3);
        TWO_SPIN = new AnimationAmountType(sprpeka.spr_u2156__u201C_("UzNrR}Hc"), 4, sprndda.spr_u2156__u201C_("v@mHqGkY"), 4);
        TINY = new AnimationAmountType(sprpeka.spr_u2156__u201C_("UdOt"), 5, sprndda.spr_u2156__u201C_("v^lN"), 5);
        SMALLER = new AnimationAmountType(sprpeka.spr_u2156__u201C_("~LlMaD\u007f"), 6, sprndda.spr_u2156__u201C_("DoVn[gE"), 6);
        LARGER = new AnimationAmountType(sprpeka.spr_u2156__u201C_("MlSjD\u007f"), 7, sprndda.spr_u2156__u201C_("nVpPgE"), 7);
        HUGE = new AnimationAmountType(sprpeka.spr_u2156__u201C_("IxFh"), 8, sprndda.spr_u2156__u201C_("jBeR"), 8);
        TWENTY_FIVE_PERCENT = new AnimationAmountType(sprpeka.spr_u2156__u201C_("yVhOyXrGdWh^}D\u007fBhOy"), 9, sprndda.spr_u2156__u201C_("%\u00172"), 9);
        FIFTY_PERCENT = new AnimationAmountType(sprpeka.spr_u2156__u201C_("kHkUt^}D\u007fBhOy"), 10, sprndda.spr_u2156__u201C_("\"\u00122"), 10);
        SEVENTY_FIVE_PERCENT = new AnimationAmountType(sprpeka.spr_u2156__u201C_("RhWhOyXrGdWh^}D\u007fBhOy"), 11, sprndda.spr_u2156__u201C_(" \u00172"), 11);
        ONE_HUNDRED_PERCENT = new AnimationAmountType(sprpeka.spr_u2156__u201C_("bOh^eTcE\u007fDi^}D\u007fBhOy"), 12, sprndda.spr_u2156__u201C_("\u0013'\u00122"), 12);
        AnimationAmountType[] animationAmountTypeArray = new AnimationAmountType[13];
        animationAmountTypeArray[0] = NONE;
        animationAmountTypeArray[1] = QUARTER_SPIN;
        animationAmountTypeArray[2] = HALF_SPIN;
        animationAmountTypeArray[3] = FULL_SPIN;
        animationAmountTypeArray[4] = TWO_SPIN;
        animationAmountTypeArray[5] = TINY;
        animationAmountTypeArray[6] = SMALLER;
        animationAmountTypeArray[7] = LARGER;
        animationAmountTypeArray[8] = HUGE;
        animationAmountTypeArray[9] = TWENTY_FIVE_PERCENT;
        animationAmountTypeArray[10] = FIFTY_PERCENT;
        animationAmountTypeArray[11] = SEVENTY_FIVE_PERCENT;
        animationAmountTypeArray[12] = ONE_HUNDRED_PERCENT;
        spr_u201D_ = animationAmountTypeArray;
    }

    private AnimationAmountType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static AnimationAmountType[] values() {
        return (AnimationAmountType[])spr_u201D_.clone();
    }
}

