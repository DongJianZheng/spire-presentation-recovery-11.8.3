package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprgpa;
import com.spire.presentation.packages.sprhx;
import com.spire.presentation.packages.sprjvk;
import com.spire.presentation.packages.sprkqk;
public final class sprvrk implements spraq {
   private sprjvk spr_u00B6_;
   private final int spr_u201C_;
   private final int[] spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private static final int spr_u203C_ = 128;
   private final int[] spr_u201D_;
   private final sprkqk spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("y*@m\u0016in>@r")).append(this.spr_u201C_).toString();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u00B6_ != null) {
         this.spr_u2031_.spr_u224C__u00AC_/* $VF was: spr≌¬ */(this.spr_u00B6_);
      }

      this.spr_u222D__u2449_/* $VF was: spr∭⑉ */();
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u201C_ / 8;
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      this.spr_u00B6_ = (sprjvk)this.spr_u2031_.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      this.spr_u222D__u2449_/* $VF was: spr∭⑉ */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = i + k;
         k++;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i1]);
      }
   }

   public sprvrk(int i) {
      this.spr_u2031_ = new sprkqk(i);
      this.spr_u201C_ = i;
      int j;
      int[] aint1 = new int[j = i / 32];
      boolean flag1 = true;
      this.spr_u2018_ = aint1;
      int[] aint = new int[j + 1];
      boolean flag = true;
      this.spr_u201D_ = aint;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2547__u2447_/* $VF was: spr╇⑇ */();
      int j = this.spr_u2026_ * 8;
      short short1 = 128;
      int k = 0;

      for (short short2 = short1; short2 > 0; short2 = short1) {
         if ((i & short1) != 0) {
            this.spr_u25A5__u2447_/* $VF was: spr▥⑇ */(j + k);
         }

         k++;
         short1 >>= 1;
      }
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int k = 0;
      this.spr_u2103__u2447_/* $VF was: spr℃⑇ */();
      this.spr_u25A5__u2447_/* $VF was: spr▥⑇ */(this.spr_u2026_ * 8);

      for (int j = 0; k < this.spr_u2018_.length; k = j) {
         sprjvk.spr_u21C6__u2447_/* $VF was: spr⇆⑇ */(this.spr_u2018_[j], abyte, i + j++ * 4);
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
   }

   private /* synthetic */ void spr_u222D__u2449_() {
        int n;
        int n2 = n = 0;
        while (n2 < this.spr_u2018_.length) {
            this.spr_u2018_[n++] = this.spr_u2031_.spr_u25A4__u2447_();
            n2 = n;
        }
        int n3 = n = 0;
        while (n3 < this.spr_u201D_.length - 1) {
            this.spr_u201D_[n++] = this.spr_u2031_.spr_u25A4__u2447_();
            n3 = n;
        }
        this.spr_u2020_ = this.spr_u201D_.length - 1;
        this.spr_u2026_ = 3;
    }

   private /* synthetic */ void spr_u25A5__u2447_(int arg0) {
        int n;
        int n2 = n = 0;
        while (n2 < this.spr_u2018_.length) {
            int n3 = n;
            int n4 = this.spr_u2018_[n3] ^ this.spr_u2154__u2446_(n, arg0);
            this.spr_u2018_[n3] = n4;
            n2 = ++n;
        }
    }

   private void spr_u2547__u2447_() {
      int recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = (recoveredValue0 + 1);
      int recoveredValue2 = (recoveredValue1 % 4);
      this.spr_u2026_ = recoveredValue2;
      int recoveredValue3 = this.spr_u2026_;
      if (recoveredValue3 != 0) {
         return;
      } else {
         int[] recoveredValue4 = this.spr_u201D_;
         int recoveredValue5 = this.spr_u2020_;
         com.spire.presentation.packages.sprkqk recoveredValue6 = this.spr_u2031_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprkqk)(recoveredValue6)).spr_u25A4__u2447_();
         recoveredValue4[recoveredValue5] = recoveredValue7;
         int recoveredValue8 = this.spr_u2020_;
         int recoveredValue9 = (recoveredValue8 + 1);
         int[] recoveredValue10 = this.spr_u201D_;
         int recoveredValue11 = recoveredValue10.length;
         int recoveredValue12 = (recoveredValue9 % recoveredValue11);
         this.spr_u2020_ = recoveredValue12;
         return;
      }
   }

   private void spr_u2103__u2447_() {
      int recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = (recoveredValue0 + 1);
      int recoveredValue2 = (recoveredValue1 % 4);
      this.spr_u2026_ = recoveredValue2;
      int recoveredValue3 = this.spr_u2026_;
      if (recoveredValue3 != 0) {
         return;
      } else {
         int recoveredValue4 = this.spr_u2020_;
         int recoveredValue5 = (recoveredValue4 + 1);
         int[] recoveredValue6 = this.spr_u201D_;
         int recoveredValue7 = recoveredValue6.length;
         int recoveredValue8 = (recoveredValue5 % recoveredValue7);
         this.spr_u2020_ = recoveredValue8;
         return;
      }
   }

   private int spr_u2154__u2446_(int arg0, int arg1) {
      int[] recoveredValue0 = this.spr_u201D_;
      int recoveredValue1 = this.spr_u2020_;
      int recoveredValue2 = (recoveredValue1 + arg0);
      int[] recoveredValue3 = this.spr_u201D_;
      int recoveredValue4 = recoveredValue3.length;
      int recoveredValue5 = (recoveredValue2 % recoveredValue4);
      int recoveredValue6 = recoveredValue0[recoveredValue5];
      int recoveredValue7 = recoveredValue6;
      if (arg1 != 0) {
         int[] recoveredValue8 = this.spr_u201D_;
         int recoveredValue9 = this.spr_u2020_;
         int recoveredValue10 = (recoveredValue9 + arg0);
         int recoveredValue11 = (recoveredValue10 + 1);
         int[] recoveredValue12 = this.spr_u201D_;
         int recoveredValue13 = recoveredValue12.length;
         int recoveredValue14 = (recoveredValue11 % recoveredValue13);
         int recoveredValue15 = recoveredValue8[recoveredValue14];
         int recoveredValue16 = recoveredValue15;
         int recoveredValue17 = (recoveredValue7 << arg1);
         int recoveredValue18 = (32 - arg1);
         int recoveredValue19 = (recoveredValue16 >>> recoveredValue18);
         int recoveredValue20 = (recoveredValue17 | recoveredValue19);
         return (int)(recoveredValue20);
      } else {
         return (int)(recoveredValue7);
      }
   }
}
