package com.spire.presentation.packages;

public class sprkvk implements sprmr {
   private static final int spr_u00B6_ = 4;
   private static final int spr_u201C_ = 5;
   private static final int spr_u2018_ = -1640531527;
   private static final int spr_u2020_ = -1209970333;
   private static final int spr_u2026_ = 20;
   private static final int spr_u203C_ = 32;
   private boolean spr_u201D_;
   private int[] spr_u2031_ = null;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      int k = this.spr_u257C_/* $VF was: spr╼ */();
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(
            sprcll.spr_u2156__u201C_/* $VF was: spr⅖“ */("i+\rH^\u0006\\\u0001U\r\u001b\u0006T\u001c\u001b\u0001U\u0001O\u0001Z\u0004R\u001b^\f")
         );
      } else if (i + k > abyte.length) {
         throw new sprddl(sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("%Z<A8\u0014.A*R)Fl@#[lG$[>@"));
      } else if (j + k > abyte1.length) {
         throw new sprwjl(sprcll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007N\u001cK\u001dOHY\u001d]\u000e^\u001a\u001b\u001cT\u0007\u001b\u001bS\u0007I\u001c"));
      } else {
         return this.spr_u201D_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (!(sprbj instanceof sprtpk)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\"B-X%PlD-F-Y)@)FlD-G?Q(\u00148[lf\u000f\u0002l]\"]8\u0014a\u0014"))
               .append(sprbj.getClass().getName())
               .toString()
         );
      }

      sprtpk sprtpk = (sprtpk)sprbj;
      this.spr_u201D_ = (boolean)i;
      byte[] abyte;
      this.spr_u2501__u2022_/* $VF was: spr━• */(abyte = sprtpk.spr_u2447_/* $VF was: spr⑇ */());
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), abyte.length * 8, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 16;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprcll.spr_u2156__u201C_/* $VF was: spr⅖“ */(":x^");
   }

       private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
           int n;
           int n2;
           int n3 = (arg0.length + 3) / 4;
           if (n3 == 0) {
               n3 = 1;
           }
           int[] nArray = new int[(arg0.length + 4 - 1) / 4];
           int n4 = n2 = arg0.length - 1;
           while (n4 >= 0) {
               nArray[--n2 / 4] = (nArray[n2 / 4] << 8) + (arg0[n2] & 0xFF);
               n4 = n2;
           }
           this.spr_u2031_ = new int[44];
           this.spr_u2031_[0] = -1209970333;
           int n5 = n2 = 1;
           while (n5 < this.spr_u2031_.length) {
               sprkvk sprkvk2 = this;
               int n6 = n2++;
               sprkvk2.spr_u2031_[n6] = sprkvk2.spr_u2031_[n6 - 1] + -1640531527;
               n5 = n2;
           }
           n2 = nArray.length > this.spr_u2031_.length ? 3 * nArray.length : 3 * this.spr_u2031_.length;
           int n7 = 0;
           int n8 = 0;
           int n9 = 0;
           int n10 = 0;
           int n11 = n = 0;
           while (n11 < n2) {
               sprkvk sprkvk3 = this;
               int n12 = n9;
               int n13 = sprkvk3.spr_u00AE__u2021_(sprkvk3.spr_u2031_[n12] + n7 + n8, 3);
               this.spr_u2031_[n12] = n13;
               n7 = n13;
               n8 = nArray[n10] = this.spr_u00AE__u2021_(nArray[n10] + n7 + n8, n7 + n8);
               n9 = (n9 + 1) % this.spr_u2031_.length;
               n10 = (n10 + 1) % nArray.length;
               n11 = ++n;
           }
       }

   
       private /* synthetic */ int spr_u00AE__u2021_(int arg0, int arg1) {
           return arg0 << arg1 | arg0 >>> -arg1;
       }

       private /* synthetic */ int spr_u2103__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprkvk sprkvk2 = this;
           byte[] v1 = byArray;
           int n4 = this.spr_u2153__uFE3B_((byte[])byArray, (int)n);
           int n5 = this.spr_u2153__uFE3B_((byte[])v1, (int)(n + 4));
           int n6 = sprkvk2.spr_u2153__uFE3B_((byte[])v1, (int)(n + 8));
           int n7 = sprkvk2.spr_u2153__uFE3B_(byArray, (int)(n + 12));
           n6 -= this.spr_u2031_[43];
           n4 -= this.spr_u2031_[42];
           int n8 = n3 = 20;
           while (n8 >= 1) {
               int n9 = 0;
               int n10 = 0;
               int n11 = n7;
               n7 = n6;
               n6 = n5;
               n5 = n4;
               n4 = n11;
               int n12 = n5;
               n9 = n12 * (2 * n12 + 1);
               sprkvk sprkvk3 = this;
               n9 = sprkvk3.spr_u00AE__u2021_(n9, 5);
               int n13 = n7;
               n10 = n13 * (2 * n13 + 1);
               n10 = sprkvk3.spr_u00AE__u2021_(n10, 5);
               sprkvk sprkvk4 = this;
               n6 -= sprkvk4.spr_u2031_[2 * n3 + 1];
               n6 = sprkvk4.spr_u2550__u201D_(n6, n9);
               n6 ^= n10;
               n4 -= this.spr_u2031_[2 * n3];
               n4 = sprkvk3.spr_u2550__u201D_(n4, n10);
               n4 ^= n9;
               n8 = --n3;
           }
           n7 -= this.spr_u2031_[1];
           sprkvk sprkvk5 = this;
           sprkvk sprkvk6 = this;
           sprkvk6.spr_uFE34__uFE3C_(n4, (byte[])byArray2, (int)n2);
           sprkvk6.spr_uFE34__uFE3C_(n5 -= this.spr_u2031_[0], (byte[])byArray2, (int)(n2 + 4));
           sprkvk5.spr_uFE34__uFE3C_(n6, (byte[])byArray2, (int)(n2 + 8));
           sprkvk5.spr_uFE34__uFE3C_(n7, (byte[])byArray2, (int)(n2 + 12));
           return 16;
       }

       private /* synthetic */ int spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprkvk sprkvk2 = this;
           byte[] v1 = byArray;
           int n4 = this.spr_u2153__uFE3B_((byte[])byArray, (int)n);
           int n5 = this.spr_u2153__uFE3B_((byte[])v1, (int)(n + 4));
           int n6 = sprkvk2.spr_u2153__uFE3B_((byte[])v1, (int)(n + 8));
           int n7 = sprkvk2.spr_u2153__uFE3B_(byArray, (int)(n + 12));
           n5 += this.spr_u2031_[0];
           n7 += this.spr_u2031_[1];
           int n8 = n3 = 1;
           while (n8 <= 20) {
               int n9 = 0;
               int n10 = 0;
               int n11 = n5;
               n9 = n11 * (2 * n11 + 1);
               sprkvk sprkvk3 = this;
               n9 = sprkvk3.spr_u00AE__u2021_(n9, 5);
               int n12 = n7;
               n10 = n12 * (2 * n12 + 1);
               n10 = sprkvk3.spr_u00AE__u2021_(n10, 5);
               n4 ^= n9;
               n4 = sprkvk3.spr_u00AE__u2021_(n4, n10);
               n6 ^= n10;
               n6 = sprkvk3.spr_u00AE__u2021_(n6, n9);
               int n13 = n4 += this.spr_u2031_[2 * n3];
               n4 = n5;
               n5 = n6 += this.spr_u2031_[2 * n3 + 1];
               n6 = n7;
               n7 = n13;
               n8 = ++n3;
           }
           sprkvk sprkvk4 = this;
           sprkvk sprkvk5 = this;
           sprkvk5.spr_uFE34__uFE3C_(n4 += this.spr_u2031_[42], (byte[])byArray2, (int)n2);
           sprkvk5.spr_uFE34__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
           sprkvk4.spr_uFE34__uFE3C_(n6 += this.spr_u2031_[43], (byte[])byArray2, (int)(n2 + 8));
           sprkvk4.spr_uFE34__uFE3C_(n7, (byte[])byArray2, (int)(n2 + 12));
           return 16;
       }

   
       private /* synthetic */ int spr_u2153__uFE3B_(byte[] arg0, int arg1) {
           int n;
           int n2 = 0;
           int n3 = n = 3;
           while (n3 >= 0) {
               byte by = arg0[n + arg1];
               n2 = (n2 << 8) + (by & 0xFF);
               n3 = --n;
           }
           return n2;
       }

   
       private /* synthetic */ int spr_u2550__u201D_(int arg0, int arg1) {
           return arg0 >>> arg1 | arg0 << -arg1;
       }

   
       private /* synthetic */ void spr_uFE34__uFE3C_(int arg0, byte[] arg1, int arg2) {
           int n;
           int n2 = n = 0;
           while (n2 < 4) {
               int n3 = arg0;
               arg1[n + arg2] = (byte)n3;
               arg0 = n3 >>> 8;
               n2 = ++n;
           }
       }
}
