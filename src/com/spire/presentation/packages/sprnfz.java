/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnkp
 *  com.spire.presentation.packages.sprpmfa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprnkp;
import com.spire.presentation.packages.sprpmfa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprnfz
extends recovery.build.EnumBase<sprnfz> {
    public static final /* enum */ sprnfz spr_u00AE_ = new sprnfz(sprpmfa.spr_u2156__u201C_("\u0018X\tD\u0010K\u0018\\\u0010G\u0017"), 0, sprnkp.spr_u2156__u201C_("\u0005\u001c\u0014\u0000\r\u000f\u0005\u0018\r\u0003\n"), 0);
    private static final /* synthetic */ sprnfz[] spr_u00A9_;
    public static final /* enum */ sprnfz spr_u2019_;
    public static final /* enum */ sprnfz spr_u00B6_;
    public static final /* enum */ sprnfz spr_u201C_;
    public static final /* enum */ sprnfz spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprnfz spr_u2026_;
    private int spr_u203C_;
    public static final /* enum */ sprnfz spr_u201D_;
    public static final /* enum */ sprnfz spr_u2031_;

    static {
        spr_u00B6_ = new sprnfz(sprpmfa.spr_u2156__u201C_("\u001aG\u0014X\u0018F\u0000"), 1, sprnkp.spr_u2156__u201C_("\u0007\u0003\t\u001c\u0005\u0002\u001d"), 1);
        spr_u2026_ = new sprnfz(sprpmfa.spr_u2156__u201C_("\u0014I\u0017I\u001eM\u000b"), 2, sprnkp.spr_u2156__u201C_("\t\r\n\r\u0003\t\u0016"), 2);
        spr_u201C_ = new sprnfz(sprpmfa.spr_u2156__u201C_("\tZ\u001c[\u001cF\rI\rA\u0016F\u0006N\u0016Z\u0014I\r"), 3, sprnkp.spr_u2156__u201C_("\u0014\u001e\u0001\u001f\u0001\u0002\u0010\r\u0010\u0005\u000b\u0002;*\u000b\u001e\t\r\u0010"), 3);
        spr_u2018_ = new sprnfz(sprpmfa.spr_u2156__u201C_("[\u0011I\u000bM\u001dW\u001dG\u001a"), 4, sprnkp.spr_u2156__u201C_("\u001f\f\r\u0016\t\u00003 \u0003\u0007"), 4);
        spr_u2019_ = new sprnfz(sprpmfa.spr_u2156__u201C_("\\\u001cE\tD\u0018\\\u001c"), 5, "template", 5);
        spr_u2031_ = new sprnfz(sprnkp.spr_u2156__u201C_("8+8% ;8-!!"), 6, sprpmfa.spr_u2156__u201C_("|6|8d\u0006\\0e<"), 6);
        spr_u201D_ = new sprnfz(sprnkp.spr_u2156__u201C_("$=<!>(%*';.%?!"), 7, sprpmfa.spr_u2156__u201C_("` x<z5a7c\u0006J8{<"), 7);
        sprnfz[] sprnfzArray = new sprnfz[8];
        sprnfzArray[0] = spr_u00AE_;
        sprnfzArray[1] = spr_u00B6_;
        sprnfzArray[2] = spr_u2026_;
        sprnfzArray[3] = spr_u201C_;
        sprnfzArray[4] = spr_u2018_;
        sprnfzArray[5] = spr_u2019_;
        sprnfzArray[6] = spr_u2031_;
        sprnfzArray[7] = spr_u201D_;
        spr_u00A9_ = sprnfzArray;
    }

    public static sprnfz[] values() {
        return (sprnfz[])spr_u00A9_.clone();
    }

    public static sprnfz valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprnfz.class, name);
    }

    private sprnfz(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u203C_ = value;
    }
}
