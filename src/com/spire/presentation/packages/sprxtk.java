package com.spire.presentation.packages;

public class sprxtk implements sprmr {
   private long[] spr_u201C_;
   private int spr_u2018_ = 12;
   private static final long spr_u2020_ = -7046029254386353131L;
   private static final int spr_u2026_ = 64;
   private boolean spr_u203C_;
   private static final long spr_u201D_ = -5196783011329398165L;
   private static final int spr_u2031_ = 8;

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      return this.spr_u203C_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("+DL*O3");
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (!(sprbj instanceof sprmik)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprjgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\f5\u0003/\u000b'B3\u00031\u0003.\u00077\u00071B3\u00030\u0011&\u0006c\u0016,B\u0011!vTwB*\f*\u0016cOc")
               )
               .append(sprbj.getClass().getName())
               .toString()
         );
      }

      sprmik sprmikx;
      sprmik sprmikx__local37_14 = sprmikx = (sprmik)sprbj;
      this.spr_u203C_ = (boolean)i;
      this.spr_u2018_ = sprmikx__local37_14.spr_u2021__uFE3B_/* $VF was: spr‡︻ */();
      byte[] abyte;
      this.spr_u2501__u2022_/* $VF was: spr━• */(abyte = sprmikx__local37_14.spr_u2447_/* $VF was: spr⑇ */());
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), abyte.length * 8, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
   }

   public sprxtk() {
      this.spr_u201C_ = null;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 16;
   }

       private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
           int n;
           int n2;
           long[] lArray = new long[(arg0.length + 7) / 8];
           int n3 = n2 = 0;
           while (n3 != arg0.length) {
               int n4 = n2 / 8;
               long l = lArray[n4] + ((long)(arg0[n2] & 0xFF) << 8 * (n2 % 8));
               lArray[n4] = l;
               n3 = ++n2;
           }
           this.spr_u201C_ = new long[2 * (this.spr_u2018_ + 1)];
           this.spr_u201C_[0] = -5196783011329398165L;
           int n5 = n2 = 1;
           while (n5 < this.spr_u201C_.length) {
               sprxtk sprxtk2 = this;
               int n6 = n2++;
               sprxtk2.spr_u201C_[n6] = sprxtk2.spr_u201C_[n6 - 1] + -7046029254386353131L;
               n5 = n2;
           }
           n2 = lArray.length > this.spr_u201C_.length ? 3 * lArray.length : 3 * this.spr_u201C_.length;
           long l = 0L;
           long l2 = 0L;
           int n7 = 0;
           int n8 = 0;
           int n9 = n = 0;
           while (n9 < n2) {
               sprxtk sprxtk3 = this;
               int n10 = n7;
               long l3 = sprxtk3.spr_u2555__uFE3C_(sprxtk3.spr_u201C_[n10] + l + l2, 3L);
               this.spr_u201C_[n10] = l3;
               l = l3;
               l2 = lArray[n8] = this.spr_u2555__uFE3C_(lArray[n8] + l + l2, l + l2);
               n7 = (n7 + 1) % this.spr_u201C_.length;
               n8 = (n8 + 1) % lArray.length;
               n9 = ++n;
           }
       }

       private /* synthetic */ int spr_u2103__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprxtk sprxtk2 = this;
           long l = sprxtk2.spr_u2153__uFE3B_((byte[])byArray, (int)n);
           long l2 = sprxtk2.spr_u2153__uFE3B_(byArray, (int)(n + 8));
           int n4 = n3 = sprxtk2.spr_u2018_;
           while (n4 >= 1) {
               sprxtk sprxtk3 = this;
               l2 = sprxtk3.spr_u2531__uFE3C_(l2 - sprxtk3.spr_u201C_[2 * n3 + 1], l) ^ l;
               sprxtk sprxtk4 = this;
               long l3 = sprxtk4.spr_u2531__uFE3C_(l - sprxtk4.spr_u201C_[2 * n3], l2);
               l = l3 ^ l2;
               n4 = --n3;
           }
           sprxtk sprxtk5 = this;
           sprxtk5.spr_u2525__uFE3C_(l - sprxtk5.spr_u201C_[0], (byte[])byArray2, (int)n2);
           this.spr_u2525__uFE3C_(l2 - this.spr_u201C_[1], (byte[])byArray2, (int)(n2 + 8));
           return 16;
       }

       private /* synthetic */ int spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprxtk sprxtk2 = this;
           long l = sprxtk2.spr_u2153__uFE3B_((byte[])byArray, (int)n) + this.spr_u201C_[0];
           long l2 = sprxtk2.spr_u2153__uFE3B_(byArray, (int)(n + 8)) + this.spr_u201C_[1];
           int n4 = n3 = 1;
           while (n4 <= this.spr_u2018_) {
               sprxtk sprxtk3 = this;
               l = this.spr_u2555__uFE3C_(l ^ l2, l2) + sprxtk3.spr_u201C_[2 * n3];
               int n5 = 2 * n3 + 1;
               l2 = sprxtk3.spr_u2555__uFE3C_(l2 ^ l, l) + this.spr_u201C_[n5];
               n4 = ++n3;
           }
           this.spr_u2525__uFE3C_(l, (byte[])byArray2, (int)n2);
           this.spr_u2525__uFE3C_(l2, (byte[])byArray2, (int)(n2 + 8));
           return 16;
       }

   
       private /* synthetic */ long spr_u2555__uFE3C_(long arg0, long arg1) {
           return arg0 << (int)(arg1 & 0x3FL) | arg0 >>> (int)(64L - (arg1 & 0x3FL));
       }

   
       private /* synthetic */ long spr_u2153__uFE3B_(byte[] arg0, int arg1) {
           int n;
           long l = 0L;
           int n2 = n = 7;
           while (n2 >= 0) {
               int n3 = arg0[n + arg1] & 0xFF;
               l = (l << 8) + (long)n3;
               n2 = --n;
           }
           return l;
       }

   
       private /* synthetic */ void spr_u2525__uFE3C_(long arg0, byte[] arg1, int arg2) {
           int n;
           int n2 = n = 0;
           while (n2 < 8) {
               long l = arg0;
               arg1[n + arg2] = (byte)l;
               arg0 = l >>> 8;
               n2 = ++n;
           }
       }

   
       private /* synthetic */ long spr_u2531__uFE3C_(long arg0, long arg1) {
           return arg0 >>> (int)(arg1 & 0x3FL) | arg0 << (int)(64L - (arg1 & 0x3FL));
       }
}
