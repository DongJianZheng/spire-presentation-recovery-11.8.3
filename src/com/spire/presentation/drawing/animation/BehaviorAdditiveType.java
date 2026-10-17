/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprnkea
 *  com.spire.presentation.packages.sprsnl
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprnkea;
import com.spire.presentation.packages.sprsnl;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class BehaviorAdditiveType
extends recovery.build.EnumBase<BehaviorAdditiveType> {
    private static final /* synthetic */ BehaviorAdditiveType[] spr_u203C_;
    public static final /* enum */ BehaviorAdditiveType REPLACE;
    public static final /* enum */ BehaviorAdditiveType MULTIPLY;
    public static final /* enum */ BehaviorAdditiveType BASE;
    public static final /* enum */ BehaviorAdditiveType UNDEFINED;
    public static final /* enum */ BehaviorAdditiveType NONE;
    private int spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ BehaviorAdditiveType SUM;

    private BehaviorAdditiveType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static BehaviorAdditiveType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(BehaviorAdditiveType.class, name);
    }

    public static BehaviorAdditiveType getBehaviorAdditiveTypeFromValue(long value) {
        int a;
        BehaviorAdditiveType[] a2 = BehaviorAdditiveType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprsnl.spr_u2156__u201C_("\u0017KyL8R<\u0004-L0WyW-V0J>e5M>J4A7P"));
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static BehaviorAdditiveType[] values() {
        return (BehaviorAdditiveType[])spr_u203C_.clone();
    }

    static {
        UNDEFINED = new BehaviorAdditiveType(sprnkea.spr_u2156__u201C_("'J6A4M<A6"), 0, sprsnl.spr_u2156__u201C_("q7@<B0J<@"), -1);
        NONE = new BehaviorAdditiveType(sprnkea.spr_u2156__u201C_("J=J7"), 1, sprsnl.spr_u2156__u201C_("\u0017K7A"), 0);
        BASE = new BehaviorAdditiveType("BASE", 2, sprnkea.spr_u2156__u201C_("F\u0013w\u0017"), 1);
        SUM = new BehaviorAdditiveType(sprsnl.spr_u2156__u201C_("w\fi"), 3, sprnkea.spr_u2156__u201C_("!q\u001f"), 2);
        REPLACE = new BehaviorAdditiveType(sprsnl.spr_u2156__u201C_("v\u001ct\u0015e\u001aa"), 4, sprnkea.spr_u2156__u201C_(" a\u0002h\u0013g\u0017"), 3);
        MULTIPLY = new BehaviorAdditiveType(sprsnl.spr_u2156__u201C_("\u0014q\u0015p\u0010t\u0015}"), 5, sprnkea.spr_u2156__u201C_("I\u0007h\u0006m\u0002h\u000b"), 4);
        BehaviorAdditiveType[] behaviorAdditiveTypeArray = new BehaviorAdditiveType[6];
        behaviorAdditiveTypeArray[0] = UNDEFINED;
        behaviorAdditiveTypeArray[1] = NONE;
        behaviorAdditiveTypeArray[2] = BASE;
        behaviorAdditiveTypeArray[3] = SUM;
        behaviorAdditiveTypeArray[4] = REPLACE;
        behaviorAdditiveTypeArray[5] = MULTIPLY;
        spr_u203C_ = behaviorAdditiveTypeArray;
    }
}

