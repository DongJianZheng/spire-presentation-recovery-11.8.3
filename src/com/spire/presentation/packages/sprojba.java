/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprloia
 *  com.spire.presentation.packages.sprylp
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprloia;
import com.spire.presentation.packages.sprylp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprojba
extends recovery.build.EnumBase<sprojba> {
    private int spr_u2019_;
    private String spr_u00B6_;
    public static final /* enum */ sprojba spr_u201C_;
    private static final /* synthetic */ sprojba[] spr_u2018_;
    public static final /* enum */ sprojba spr_u2020_;
    public static final /* enum */ sprojba spr_u2026_;
    public static final /* enum */ sprojba spr_u203C_;
    public static final /* enum */ sprojba spr_u201D_;
    public static final /* enum */ sprojba spr_u2031_;

    public static sprojba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprojba.class, name);
    }

    public static sprojba[] values() {
        return (sprojba[])spr_u2018_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00B6_;
    }

    public int spr_u2540_() {
        return this.spr_u2019_;
    }

    static {
        spr_u2026_ = new sprojba(sprloia.spr_u2156__u201C_("\u0005H\u0005B"), 0, sprylp.spr_u2156__u201C_(" f\u0000l"), 0);
        spr_u2031_ = new sprojba(sprloia.spr_u2156__u201C_("F\u0005N\u0006F\u001fB\u0014E\u0012X\nK\u0007X\u0007B\u001dB\u0007T"), 1, sprylp.spr_u2156__u201C_("H\u0000`\u0003h\u001al1K\u0017V/e\u0002V\"l\u0018l\u0002z"), 1);
        spr_u203C_ = new sprojba(sprloia.spr_u2156__u201C_("F\u0005N\u0006F\u001fB\u0014@\u0019F\u001bO\u0014E\u0012X\u0018B\u0019N\u000eT"), 2, sprylp.spr_u2156__u201C_("H\u0000`\u0003h\u001al1N\u001ch\u001ea1K\u0017V=l\u001c`\u000bz"), 7);
        spr_u201C_ = new sprojba(sprloia.spr_u2156__u201C_("F\u0005N\u0006F\u001fB\u0014@\u0019F\u001bO\u0014E\u0012X\bF\u001fB\fH\u0019^"), 3, sprylp.spr_u2156__u201C_("H\u0000`\u0003h\u001al1N\u001ch\u001ea1K\u0017V-h\u001al\tf\u001cp"), 8);
        spr_u2020_ = new sprojba(sprloia.spr_u2156__u201C_("F\u0005N\u0006F\u001fB\u0014B\u0007B\u0006B\u0005S\u0014N\u0005X\u0018B\u0019N\u000eT"), 4, sprylp.spr_u2156__u201C_("H\u0000`\u0003h\u001al1L\u0002l\u0003l\u0000}1@\u0000V=l\u001c`\u000bz"), 9);
        spr_u201D_ = new sprojba(sprloia.spr_u2156__u201C_("F\u0005N\u0006F\u001fB\u0014B\u0007B\u0006B\u0005S\u0014N\u0005X\bF\u001fB\fH\u0019^"), 5, sprylp.spr_u2156__u201C_("H\u0000`\u0003h\u001al1L\u0002l\u0003l\u0000}1@\u0000V-h\u001al\tf\u001cp"), 10);
        sprojba[] sprojbaArray = new sprojba[6];
        sprojbaArray[0] = spr_u2026_;
        sprojbaArray[1] = spr_u2031_;
        sprojbaArray[2] = spr_u203C_;
        sprojbaArray[3] = spr_u201C_;
        sprojbaArray[4] = spr_u2020_;
        sprojbaArray[5] = spr_u201D_;
        spr_u2018_ = sprojbaArray;
    }

    private sprojba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00B6_ = displayName;
        this.spr_u2019_ = value;
    }

    public static sprojba spr_u2026__u322F__u20E0_(long value) {
        int a;
        sprojba[] a2 = sprojba.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprloia.spr_u2156__u201C_("\u0005hko*q.'?o\"tkt?u\"i,F'n,i&b%s"));
    }
}

