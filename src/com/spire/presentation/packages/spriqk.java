package com.spire.presentation.packages;

public class spriqk implements sprmr {
   private int[] spr_u00B6_;
   private static final int spr_u201C_ = 32;
   private int[] spr_u2018_;
   private static final int spr_u2020_ = 8;
   private boolean spr_u2026_;
   private int[] spr_u203C_;
   private boolean spr_u201D_;
   private static final int spr_u2031_ = -1640531527;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprwtf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001i\u001c|");
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (!(sprbj instanceof sprtpk)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\uCzYrQ;EzGzX~A~G;EzFhP\u007f\u0015oZ;a^t;\\u\\o\u00156\u0015"))
               .append(sprbj.getClass().getName())
               .toString()
         );
      }

      this.spr_u2026_ = (boolean)i;
      this.spr_u201D_ = true;
      sprtpk sprtpk = (sprtpk)sprbj;
      this.spr_u2501__u2022_/* $VF was: spr━• */(sprtpk.spr_u2447_/* $VF was: spr⑇ */());
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 128, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
   }

   public spriqk() {
      int[] aint2 = new int[4];
      boolean flag2 = true;
      this.spr_u203C_ = aint2;
      int[] aint1 = new int[32];
      boolean flag1 = true;
      this.spr_u00B6_ = aint1;
      int[] aint = new int[32];
      boolean flag = true;
      this.spr_u2018_ = aint;
      this.spr_u201D_ = false;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (!this.spr_u201D_) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */(";[tA;\\u\\o\\zYrF~Q")).toString()
         );
      } else if (i + 8 > abyte.length) {
         throw new sprddl(sprwtf.spr_u2156__u201C_/* $VF was: spr⅖“ */("0S)H-\u001d;H?[<OyI6RyN1R+I"));
      } else if (j + 8 > abyte1.length) {
         throw new sprwjl(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZnAk@o\u0015y@}S~G;AtZ;FsZiA"));
      } else {
         return this.spr_u2026_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }
   }


private /* synthetic */ int spr_u2103__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
        int n3;
        spriqk spriqk2 = this;
        int n4 = spriqk2.spr_u257E__uFE3B_((byte[])byArray, (int)n);
        int n5 = spriqk2.spr_u257E__uFE3B_(byArray, (int)(n + 4));
        int n6 = n3 = 31;
        while (n6 >= 0) {
            int n7 = this.spr_u00B6_[n3];
            n4 -= ((n5 -= (n4 << 4 ^ n4 >>> 5) + n4 ^ this.spr_u2018_[n3]) << 4 ^ n5 >>> 5) + n5 ^ n7;
            n6 = --n3;
        }
        this.spr_u258E__uFE3C_(n4, (byte[])byArray2, (int)n2);
        this.spr_u258E__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
        return 8;
    }

private /* synthetic */ int spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
        int n3;
        spriqk spriqk2 = this;
        int n4 = spriqk2.spr_u257E__uFE3B_((byte[])byArray, (int)n);
        int n5 = spriqk2.spr_u257E__uFE3B_(byArray, (int)(n + 4));
        int n6 = n3 = 0;
        while (n6 < 32) {
            int n7 = this.spr_u2018_[n3];
            n5 += ((n4 += (n5 << 4 ^ n5 >>> 5) + n5 ^ this.spr_u00B6_[n3]) << 4 ^ n4 >>> 5) + n4 ^ n7;
            n6 = ++n3;
        }
        this.spr_u258E__uFE3C_(n4, (byte[])byArray2, (int)n2);
        this.spr_u258E__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
        return 8;
    }



    private /* synthetic */ void spr_u258E__uFE3C_(int arg0, byte[] arg1, int arg2) {
        byte[] byArray = arg1;
        byte[] byArray2 = arg1;
        byArray[arg2++] = (byte)(arg0 >>> 24);
        byArray2[arg2++] = (byte)(arg0 >>> 16);
        byArray[arg2++] = (byte)(arg0 >>> 8);
        byArray2[arg2] = (byte)arg0;
    }


    private /* synthetic */ int spr_u257E__uFE3B_(byte[] arg0, int arg1) {
        return arg0[arg1] << 24 | (arg0[++arg1] & 0xFF) << 16 | (arg0[++arg1] & 0xFF) << 8 | arg0[++arg1] & 0xFF;
    }


    private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
        int n;
        if (arg0.length != 16) {
            throw new IllegalArgumentException(sprwtf.spr_u2156__u201C_("\u0012X \u001d*T#XyP,N-\u001d;Xy\fk\u0005y_0I*\u0013"));
        }
        int n2 = 0;
        int n3 = n = 0;
        while (n3 < 4) {
            this.spr_u203C_[n++] = this.spr_u257E__uFE3B_(arg0, n2);
            n2 += 4;
            n3 = n;
        }
        n2 = 0;
        int n4 = n = 0;
        while (n4 < 32) {
            spriqk spriqk2 = this;
            int n5 = n2;
            spriqk2.spr_u00B6_[n] = n5 + this.spr_u203C_[n5 & 3];
            int n6 = n2 -= 1640531527;
            spriqk2.spr_u2018_[n++] = n6 + this.spr_u203C_[n6 >>> 11 & 3];
            n4 = n;
        }
    }
}
