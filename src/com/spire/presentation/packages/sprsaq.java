/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprjkg;
import com.spire.presentation.packages.sprrbq;
import com.spire.presentation.packages.sprtgq;
import com.spire.presentation.packages.spruyp;
import com.spire.presentation.packages.sprxxd;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public abstract class sprsaq
extends recovery.build.EnumBase<sprsaq> {
    public static final /* enum */ sprsaq spr_u203C_;
    public static final /* enum */ sprsaq spr_u201D_;
    private static final /* synthetic */ sprsaq[] spr_u2031_;

    public static sprsaq valueOf(String arg0) {
        return recovery.build.EnumBase.valueOf(sprsaq.class, arg0);
    }

    public /* synthetic */ sprsaq(String arg0, int arg1, spruyp arg2) {
        this(arg0, arg1);
    }

    static {
        spr_u201D_ = new spruyp(sprxxd.spr_u2156__u201C_(".\",&?+>"), 0);
        spr_u203C_ = new sprtgq(sprjkg.spr_u2156__u201C_("TYUDIJ"), 1);
        sprsaq[] sprsaqArray = new sprsaq[2];
        sprsaqArray[0] = spr_u201D_;
        sprsaqArray[1] = spr_u203C_;
        spr_u2031_ = sprsaqArray;
    }

    public abstract sprrbq spr_u252D__u2531_(Long var1);

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private sprsaq(String arg0, int arg1) {
        super(arg0, arg1);
    }

    public static sprsaq[] values() {
        return (sprsaq[])spr_u2031_.clone();
    }
}
