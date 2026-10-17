/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprasy
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprmuea
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprasy;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprmuea;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtvaa
extends recovery.build.EnumBase<sprtvaa> {
    public static final /* enum */ sprtvaa spr_u00A9_;
    private String spr_u2019_;
    public static final /* enum */ sprtvaa spr_u00B6_;
    public static final /* enum */ sprtvaa spr_u201C_;
    public static final /* enum */ sprtvaa spr_u2018_;
    public static final /* enum */ sprtvaa spr_u2020_;
    public static final /* enum */ sprtvaa spr_u2026_;
    private static final /* synthetic */ sprtvaa[] spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ sprtvaa spr_u2031_;

    public static sprtvaa spr_u2504__u3181_(long value) {
        int a;
        sprtvaa[] a2 = sprtvaa.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprmuea.spr_u2156__u201C_("X\f6\u000bw\u0015sCb\u000b\u007f\u00106\u0010b\u0011\u007f\rq\"z\nq\r{\u0006x\u0017"));
    }

    static {
        spr_u2031_ = new sprtvaa(sprasy.spr_u2156__u201C_("g\u001bw\u0006k\u0007m\u0010f"), 0, sprmuea.spr_u2156__u201C_(",x<E\u0000d\u0006s\r"), 0);
        spr_u201C_ = new sprtvaa(sprasy.spr_u2156__u201C_("\u0019m\u0001|\u0010z\nx\u0014x\u0010z"), 1, sprmuea.spr_u2156__u201C_("Z\u0006b\u0017s\u0011I3w\u0013s\u0011"), 1);
        spr_u2026_ = new sprtvaa(sprasy.spr_u2156__u201C_("\u0014\u001c\nx\u0014x\u0010z"), 2, sprmuea.spr_u2156__u201C_("WWI3w\u0013s\u0011"), 2);
        spr_u00B6_ = new sprtvaa(sprasy.spr_u2156__u201C_("{\u0019a\u0011m\n\u001b`w\u0018e"), 3, sprmuea.spr_u2156__u201C_("0z\nr\u0006IP#<{\u000e"), 3);
        spr_u2020_ = new sprtvaa(sprasy.spr_u2156__u201C_("\u001a~\u0010z\u001dm\u0014l"), 4, sprmuea.spr_u2156__u201C_("Y\u0015s\u0011~\u0006w\u0007"), 4);
        spr_u00A9_ = new sprtvaa(sprasy.spr_u2156__u201C_("\u0017i\u001bf\u0010z"), 5, sprmuea.spr_u2156__u201C_("T\u0002x\rs\u0011"), 5);
        spr_u2018_ = new sprtvaa(sprasy.spr_u2156__u201C_("\u0016}\u0006|\u001ae"), 6, sprmuea.spr_u2156__u201C_("U\u0016e\u0017y\u000e"), 6);
        sprtvaa[] sprtvaaArray = new sprtvaa[7];
        sprtvaaArray[0] = spr_u2031_;
        sprtvaaArray[1] = spr_u201C_;
        sprtvaaArray[2] = spr_u2026_;
        sprtvaaArray[3] = spr_u00B6_;
        sprtvaaArray[4] = spr_u2020_;
        sprtvaaArray[5] = spr_u00A9_;
        sprtvaaArray[6] = spr_u2018_;
        spr_u203C_ = sprtvaaArray;
    }

    public int spr_u2540_() {
        return this.spr_u201D_;
    }

    private sprtvaa(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2019_ = displayName;
        this.spr_u201D_ = value;
    }

    public static sprtvaa[] values() {
        return (sprtvaa[])spr_u203C_.clone();
    }

    public static sprtvaa valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtvaa.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2019_;
    }
}
