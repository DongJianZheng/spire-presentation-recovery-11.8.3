/*
 * Decompiled with CFR 0.152.
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcbaa;
import com.spire.presentation.packages.sprccl;
import com.spire.presentation.packages.sprgn;
import com.spire.presentation.packages.sprhkl;
import com.spire.presentation.packages.sprlil;
import com.spire.presentation.packages.sprzyfa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public abstract class sprhhl
extends recovery.build.EnumBase<sprhhl>
implements sprgn {
    public static final /* enum */ sprhhl spr_u2026_;
    public static final /* enum */ sprhhl spr_u203C_;
    public static final /* enum */ sprhhl spr_u201D_;
    private static final /* synthetic */ sprhhl[] spr_u2031_;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private sprhhl(String arg0, int arg1) {
        super(arg0, arg1);
    }

    public static sprhhl[] values() {
        return (sprhhl[])spr_u2031_.clone();
    }

    static {
        spr_u201D_ = new sprlil(sprcbaa.spr_u2156__u201C_("C]AGK"), 0);
        spr_u203C_ = new sprhkl(sprzyfa.spr_u2156__u201C_(">\u000b-g"), 1);
        spr_u2026_ = new sprccl(sprcbaa.spr_u2156__u201C_("^IMQ?0"), 2);
        sprhhl[] sprhhlArray = new sprhhl[3];
        sprhhlArray[0] = spr_u201D_;
        sprhhlArray[1] = spr_u203C_;
        sprhhlArray[2] = spr_u2026_;
        spr_u2031_ = sprhhlArray;
    }

    public static sprhhl valueOf(String arg0) {
        return recovery.build.EnumBase.valueOf(sprhhl.class, arg0);
    }

    public /* synthetic */ sprhhl(String arg0, int arg1, sprlil arg2) {
        this(arg0, arg1);
    }
}
