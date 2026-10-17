package com.spire.presentation.packages;


import com.spire.presentation.packages.sprabz;
import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprauk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprgvk;
import com.spire.presentation.packages.sprhx;
public final class sprgtk implements spraq {
   private int spr_u201C_;
   private static final int spr_u2018_ = 128;
   private int spr_u2020_;
   private final int[] spr_u2026_;
   private sprgvk spr_u203C_;
   private final sprauk spr_u201D_ = new sprauk(null);
   private int spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u203C_ != null) {
         this.spr_u201D_.spr_u224C__u00AC_/* $VF was: spr≌¬ */(this.spr_u203C_);
      }

      this.spr_u222D__u2449_/* $VF was: spr∭⑉ */();
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return 4;
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      this.spr_u203C_ = (sprgvk)this.spr_u201D_.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
      this.spr_u222D__u2449_/* $VF was: spr∭⑉ */();
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2547__u2447_/* $VF was: spr╇⑇ */();
      int j = this.spr_u201C_ * 8;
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
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = i + k;
         k++;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i1]);
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ohV,\u0007%x|V");
   }

   public sprgtk() {
      int[] aint = new int[2];
      boolean flag = true;
      this.spr_u2026_ = aint;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__u2447_/* $VF was: spr╇⑇ */();
      this.spr_u2020_ = this.spr_u2020_ ^ this.spr_u250C__u2447_/* $VF was: spr┌⑇ */(this.spr_u201C_ * 8);
      this.spr_u2020_ = this.spr_u2020_ ^ this.spr_u257B__u2447_/* $VF was: spr╻⑇ */();
      sprgvk.spr_u21C6__u2447_/* $VF was: spr⇆⑇ */(this.spr_u2020_, abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */();
   }

   private /* synthetic */ void spr_u222D__u2449_() {
        int n;
        this.spr_u2020_ = 0;
        int n2 = n = 0;
        while (n2 < this.spr_u2026_.length - 1) {
            this.spr_u2026_[n++] = this.spr_u201D_.spr_u25A4__u2447_();
            n2 = n;
        }
        this.spr_u2031_ = this.spr_u2026_.length - 1;
        this.spr_u201C_ = 3;
    }

   private /* synthetic */ void spr_u2547__u2447_() {
        sprgtk sprgtk2 = this;
        sprgtk2.spr_u201C_ = (sprgtk2.spr_u201C_ + 1) % 4;
        if (sprgtk2.spr_u201C_ == 0) {
            sprgtk sprgtk3 = this;
            sprgtk3.spr_u2026_[this.spr_u2031_] = this.spr_u201D_.spr_u25A4__u2447_();
            this.spr_u2031_ = (sprgtk3.spr_u2031_ + 1) % this.spr_u2026_.length;
        }
    }

   private void spr_u25A5__u2447_(int arg0) {
      int recoveredValue0 = this.spr_u2020_;
      int recoveredValue1 = this.spr_u250C__u2447_((int)(arg0));
      int recoveredValue2 = (recoveredValue0 ^ recoveredValue1);
      this.spr_u2020_ = recoveredValue2;
      return;
   }

   private int spr_u250C__u2447_(int arg0) {
      int[] recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = this.spr_u2031_;
      int recoveredValue2 = recoveredValue0[recoveredValue1];
      int recoveredValue3 = recoveredValue2;
      if (arg0 != 0) {
         int[] recoveredValue4 = this.spr_u2026_;
         int recoveredValue5 = this.spr_u2031_;
         int recoveredValue6 = (recoveredValue5 + 1);
         int[] recoveredValue7 = this.spr_u2026_;
         int recoveredValue8 = recoveredValue7.length;
         int recoveredValue9 = (recoveredValue6 % recoveredValue8);
         int recoveredValue10 = recoveredValue4[recoveredValue9];
         int recoveredValue11 = recoveredValue10;
         int recoveredValue12 = (recoveredValue3 << arg0);
         int recoveredValue13 = (32 - arg0);
         int recoveredValue14 = (recoveredValue11 >>> recoveredValue13);
         int recoveredValue15 = (recoveredValue12 | recoveredValue14);
         return (int)(recoveredValue15);
      } else {
         return (int)(recoveredValue3);
      }
   }

   private int spr_u257B__u2447_() {
      int recoveredValue0 = this.spr_u201C_;
      if (recoveredValue0 == 0) {
         int recoveredValue1 = this.spr_u2031_;
         int recoveredValue2 = (recoveredValue1 + 1);
         int[] recoveredValue3 = this.spr_u2026_;
         int recoveredValue4 = recoveredValue3.length;
         int recoveredValue5 = (recoveredValue2 % recoveredValue4);
         this.spr_u2031_ = recoveredValue5;
         int[] recoveredValue6 = this.spr_u2026_;
         int recoveredValue7 = this.spr_u2031_;
         int recoveredValue8 = recoveredValue6[recoveredValue7];
         return (int)(recoveredValue8);
      } else {
         com.spire.presentation.packages.sprauk recoveredValue9 = this.spr_u201D_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprauk)(recoveredValue9)).spr_u25A4__u2447_();
         return (int)(recoveredValue10);
      }
   }
}
