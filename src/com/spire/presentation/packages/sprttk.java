package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprexk;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.spriw;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprozz;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtxk;
import com.spire.presentation.packages.sprtzk;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprufba;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprwdl;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprxuk;
import com.spire.presentation.packages.sprybl;
public class sprttk implements spriw {
   private final int spr_u232C_;
   private final int spr_u224B_;
   private final int spr_uFE34_;
   private final int spr_u2042_;
   private final int spr_u2030_;
   private final int spr_uFE3C_;
   private final int[] spr_u2023_;
   private final int spr_u2013_;
   private sprxuk spr_uFEFF__u2014_ = sprxuk.spr_u201D_;
   private byte[] spr_u00AC_;
   private final int spr_uFE3B_;
   private final int spr_u203B_;
   private final int spr_u00A7_;
   private int spr_u2046_ = 0;
   private final int spr_u2122_;
   private final byte[] spr_u2021_;
   private final int spr_u2022_;
   private final int spr_u00AE_;
   private boolean spr_u00A9_;
   private final int spr_u2019_;
   private static final int[] spr_u00B6_;
   private final int[] spr_u201C_;
   private final int[] spr_u2018_;
   private final int spr_u2020_;
   private final int spr_u2026_;
   private final int spr_u203C_;
   private String spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   public int spr_u25A0__u2449_/* $VF was: spr■⑉ */() {
      return this.spr_uFE3B_;
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      if (i > abyte.length - j) {
         throw new sprddl(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("k(r3vf`3d g4\"2m)\"5j)p2"));
      }

      if (j > 0) {
         this.spr_u25D1__u2446_/* $VF was: spr◑⑆ */();
         if (this.spr_u2046_ > 0) {
            int k = this.spr_u203C_ - this.spr_u2046_;
            if (j <= k) {
               System.arraycopy(abyte, i, this.spr_u2021_, this.spr_u2046_, j);
               this.spr_u2046_ += j;
               return;
            }

            System.arraycopy(abyte, i, this.spr_u2021_, this.spr_u2046_, k);
            i += k;
            j -= k;
            this.spr_u2440__u244A_/* $VF was: spr⑀⑊ */(this.spr_u2021_, 0);
         }

         for (int l = j; l > this.spr_u203C_; l = j -= this.spr_u203C_) {
            this.spr_u2440__u244A_/* $VF was: spr⑀⑊ */(abyte, i);
            i += this.spr_u203C_;
         }

         System.arraycopy(abyte, i, this.spr_u2021_, 0, j);
         this.spr_u2046_ = j;
      }
   }

   public int spr_u3180__u2449_/* $VF was: sprㆀ⑉ */() {
      return this.spr_u203C_;
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u00AC_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = Math.max(0, i) - 1;
      int k;
      switch (sprtzk.spr_u2031_[this.spr_uFEFF__u2014_.ordinal()]) {
         case 1:
         case 2:

            k = j = Math.max(0, j - this.spr_u2019_);
            break;
         case 3:
         case 4:
            k = j = Math.max(0, j + this.spr_u2046_ - this.spr_u2019_);
            break;
         case 5:
         case 6:
            k = j = Math.max(0, j + this.spr_u2046_);
            break;
         default:
            k = j;
      }

      return k - j % this.spr_u203C_;
   }

   public static void spr_u258A__u2449_/* $VF was: spr▊⑉ */(sprwdl sprwdl, int[] aint, int i) {
      if (null == sprwdl) {
         throw new NullPointerException(
            sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7;\n C>\u0006'\u000b<\u0007s\n C<\r?\u001as\u0005<\u0011s\u0016 \u0006s\u0001*C\u0000\u00132\u00118\u000f6':\u00046\u0010'"
            )
         );
      }

      spr_u00A9__u244A_/* $VF was: spr©⑊ */(aint, i);
   }

   public static void spr_u00A9__u244A_/* $VF was: spr©⑊ */(int[] aint, int i) {
      int j = aint[0];
      int k = aint[1];
      int l = aint[2];
      int i1 = aint[3];
      int j1 = aint[4];
      int k1 = aint[5];
      int l1 = aint[6];
      int i2 = aint[7];
      int j2 = aint[8];
      int k2 = aint[9];
      int l2 = aint[10];
      int i3 = aint[11];
      int j3 = aint[12];
      int k3 = aint[13];
      int l3 = aint[14];
      int i4 = aint[15];

      int j4;
      for (int i13 = j4 = 0; i13 < i; i13 = j4) {
         k ^= spr_u00B6_[j4 & 7];
         i1 ^= j4;
         int k4 = spr_u00B6_[0];
         j += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k, 31);
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 24);
         int i7;
         j = (i7 = j ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k, 17);
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 17);
         int j7;
         j = (j7 = j ^ k4) + k;
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 31);
         int k7;
         j = (k7 = j ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k, 24);
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 16);
         j ^= k4;
         k4 = spr_u00B6_[1];
         l += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i1, 31);
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 24);
         int l7;
         l = (l7 = l ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i1, 17);
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 17);
         int i8;
         l = (i8 = l ^ k4) + i1;
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 31);
         int j8;
         l = (j8 = l ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i1, 24);
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 16);
         l ^= k4;
         k4 = spr_u00B6_[2];
         j1 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k1, 31);
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 24);
         int k8;
         j1 = (k8 = j1 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k1, 17);
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 17);
         int l8;
         j1 = (l8 = j1 ^ k4) + k1;
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 31);
         int i9;
         j1 = (i9 = j1 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k1, 24);
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 16);
         j1 ^= k4;
         k4 = spr_u00B6_[3];
         l1 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i2, 31);
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 24);
         int j9;
         l1 = (j9 = l1 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i2, 17);
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 17);
         int k9;
         l1 = (k9 = l1 ^ k4) + i2;
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 31);
         int l9;
         l1 = (l9 = l1 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i2, 24);
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 16);
         l1 ^= k4;
         k4 = spr_u00B6_[4];
         j2 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k2, 31);
         k2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j2, 24);
         int i10;
         j2 = (i10 = j2 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k2, 17);
         k2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j2, 17);
         int j10;
         j2 = (j10 = j2 ^ k4) + k2;
         k2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j2, 31);
         int k10;
         j2 = (k10 = j2 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k2, 24);
         k2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j2, 16);
         j2 ^= k4;
         k4 = spr_u00B6_[5];
         l2 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i3, 31);
         i3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l2, 24);
         int l10;
         l2 = (l10 = l2 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i3, 17);
         i3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l2, 17);
         int i11;
         l2 = (i11 = l2 ^ k4) + i3;
         i3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l2, 31);
         int j11;
         l2 = (j11 = l2 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i3, 24);
         i3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l2, 16);
         l2 ^= k4;
         k4 = spr_u00B6_[6];
         j3 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k3, 31);
         k3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j3, 24);
         int k11;
         j3 = (k11 = j3 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k3, 17);
         k3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j3, 17);
         int l11;
         j3 = (l11 = j3 ^ k4) + k3;
         k3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j3, 31);
         int i12;
         j3 = (i12 = j3 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k3, 24);
         k3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j3, 16);
         j3 ^= k4;
         k4 = spr_u00B6_[7];
         l3 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i4, 31);
         i4 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l3, 24);
         int j12;
         l3 = (j12 = l3 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i4, 17);
         i4 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l3, 17);
         int k12;
         l3 = (k12 = l3 ^ k4) + i4;
         i4 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l3, 31);
         int l12;
         l3 = (l12 = l3 ^ k4) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i4, 24);
         i4 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l3, 16);
         l3 ^= k4;
         k4 = spr_u2153__u2449_/* $VF was: spr⅓⑉ */(j ^ l ^ j1 ^ l1);
         int l4 = spr_u2153__u2449_/* $VF was: spr⅓⑉ */(k ^ i1 ^ k1 ^ i2);
         int i5 = j ^ j2;
         int j5 = k ^ k2;
         int k5 = l ^ l2;
         int l5 = i1 ^ i3;
         int i6 = j1 ^ j3;
         int j6 = k1 ^ k3;
         int k6 = l1 ^ l3;
         int l6 = i2 ^ i4;
         j2 = j;
         k2 = k;
         l2 = l;
         i3 = i1;
         j3 = j1;
         k3 = k1;
         l3 = l1;
         i4 = i2;
         j = k5 ^ l4;
         k = l5 ^ k4;
         l = i6 ^ l4;
         i1 = j6 ^ k4;
         j1 = k6 ^ l4;
         k1 = l6 ^ k4;
         l1 = i5 ^ l4;
         j4++;
         i2 = j5 ^ k4;
      }

      aint[0] = j;
      aint[1] = k;
      aint[2] = l;
      aint[3] = i1;
      aint[4] = j1;
      aint[5] = k1;
      aint[6] = l1;
      aint[7] = i2;
      aint[8] = j2;
      aint[9] = k2;
      aint[10] = l2;
      aint[11] = i3;
      aint[12] = j3;
      aint[13] = k3;
      aint[14] = l3;
      aint[15] = i4;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = Math.max(0, i);
      switch (sprtzk.spr_u2031_[this.spr_uFEFF__u2014_.ordinal()]) {
         case 1:
         case 2:

            return Math.max(0, j - this.spr_u2019_);
         case 3:
         case 4:
            return Math.max(0, j + this.spr_u2046_ - this.spr_u2019_);
         case 5:
         case 6:
            return j + this.spr_u2046_ + this.spr_u2019_;
         default:
            return j + this.spr_u2019_;
      }
   }

   public static void spr_u201D__u244A_/* $VF was: spr”⑊ */(int[] aint, int i) {
      int j = aint[0];
      int k = aint[1];
      int l = aint[2];
      int i1 = aint[3];
      int j1 = aint[4];
      int k1 = aint[5];
      int l1 = aint[6];
      int i2 = aint[7];
      int j2 = aint[8];
      int k2 = aint[9];
      int l2 = aint[10];
      int i3 = aint[11];

      int j3;
      for (int i10 = j3 = 0; i10 < i; i10 = j3) {
         k ^= spr_u00B6_[j3 & 7];
         i1 ^= j3;
         int k3 = spr_u00B6_[0];
         j += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k, 31);
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 24);
         int k5;
         j = (k5 = j ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k, 17);
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 17);
         int l5;
         j = (l5 = j ^ k3) + k;
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 31);
         int i6;
         j = (i6 = j ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k, 24);
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 16);
         j ^= k3;
         k3 = spr_u00B6_[1];
         l += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i1, 31);
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 24);
         int j6;
         l = (j6 = l ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i1, 17);
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 17);
         int k6;
         l = (k6 = l ^ k3) + i1;
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 31);
         int l6;
         l = (l6 = l ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i1, 24);
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 16);
         l ^= k3;
         k3 = spr_u00B6_[2];
         j1 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k1, 31);
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 24);
         int i7;
         j1 = (i7 = j1 ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k1, 17);
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 17);
         int j7;
         j1 = (j7 = j1 ^ k3) + k1;
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 31);
         int k7;
         j1 = (k7 = j1 ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k1, 24);
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 16);
         j1 ^= k3;
         k3 = spr_u00B6_[3];
         l1 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i2, 31);
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 24);
         int l7;
         l1 = (l7 = l1 ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i2, 17);
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 17);
         int i8;
         l1 = (i8 = l1 ^ k3) + i2;
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 31);
         int j8;
         l1 = (j8 = l1 ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i2, 24);
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 16);
         l1 ^= k3;
         k3 = spr_u00B6_[4];
         j2 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k2, 31);
         k2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j2, 24);
         int k8;
         j2 = (k8 = j2 ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k2, 17);
         k2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j2, 17);
         int l8;
         j2 = (l8 = j2 ^ k3) + k2;
         k2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j2, 31);
         int i9;
         j2 = (i9 = j2 ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k2, 24);
         k2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j2, 16);
         j2 ^= k3;
         k3 = spr_u00B6_[5];
         l2 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i3, 31);
         i3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l2, 24);
         int j9;
         l2 = (j9 = l2 ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i3, 17);
         i3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l2, 17);
         int k9;
         l2 = (k9 = l2 ^ k3) + i3;
         i3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l2, 31);
         int l9;
         l2 = (l9 = l2 ^ k3) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i3, 24);
         i3 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l2, 16);
         l2 ^= k3;
         k3 = spr_u2153__u2449_/* $VF was: spr⅓⑉ */(j ^ l ^ j1);
         int l3 = spr_u2153__u2449_/* $VF was: spr⅓⑉ */(k ^ i1 ^ k1);
         int i4 = j ^ l1;
         int j4 = k ^ i2;
         int k4 = l ^ j2;
         int l4 = i1 ^ k2;
         int i5 = j1 ^ l2;
         int j5 = k1 ^ i3;
         l1 = j;
         i2 = k;
         j2 = l;
         k2 = i1;
         l2 = j1;
         i3 = k1;
         j = k4 ^ l3;
         k = l4 ^ k3;
         l = i5 ^ l3;
         i1 = j5 ^ k3;
         j1 = i4 ^ l3;
         j3++;
         k1 = j4 ^ k3;
      }

      aint[0] = j;
      aint[1] = k;
      aint[2] = l;
      aint[3] = i1;
      aint[4] = j1;
      aint[5] = k1;
      aint[6] = l1;
      aint[7] = i2;
      aint[8] = j2;
      aint[9] = k2;
      aint[10] = l2;
      aint[11] = i3;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      if (i > abyte.length - j) {
         throw new sprddl(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("k(r3vf`3d g4\"2m)\"5j)p2"));
      }

      boolean flag = this.spr_u2046__u2447_/* $VF was: spr⁆⑇ */();
      int l = 0;
      if (flag) {
         if (this.spr_u2046_ > 0) {
            int i1 = this.spr_u203C_ - this.spr_u2046_;
            if (j <= i1) {
               System.arraycopy(abyte, i, this.spr_u2021_, this.spr_u2046_, j);
               this.spr_u2046_ += j;
               return 0;
            }

            System.arraycopy(abyte, i, this.spr_u2021_, this.spr_u2046_, i1);
            i += i1;
            j -= i1;
            this.spr_u21C7__u244A_/* $VF was: spr⇇⑊ */(this.spr_u2021_, 0, abyte1, k);
            l = this.spr_u203C_;
         }

         for (int l1 = j; l1 > this.spr_u203C_; l1 = j) {
            this.spr_u21C7__u244A_/* $VF was: spr⇇⑊ */(abyte, i, abyte1, k + l);
            i += this.spr_u203C_;
            j -= this.spr_u203C_;
            l += this.spr_u203C_;
         }
      } else {
         int j1 = this.spr_u00A7_ - this.spr_u2046_;
         if (j <= j1) {
            System.arraycopy(abyte, i, this.spr_u2021_, this.spr_u2046_, j);
            this.spr_u2046_ += j;
            return 0;
         }

         if (this.spr_u2046_ > this.spr_u203C_) {
            this.spr_u2555__u2449_/* $VF was: spr╕⑉ */(this.spr_u2021_, 0, abyte1, k);
            this.spr_u2046_ = this.spr_u2046_ - this.spr_u203C_;
            System.arraycopy(this.spr_u2021_, this.spr_u203C_, this.spr_u2021_, 0, this.spr_u2046_);
            l = this.spr_u203C_;
            j1 += this.spr_u203C_;
            if (j <= j1) {
               System.arraycopy(abyte, i, this.spr_u2021_, this.spr_u2046_, j);
               this.spr_u2046_ += j;
               return l;
            }
         }

         j1 = this.spr_u203C_ - this.spr_u2046_;
         System.arraycopy(abyte, i, this.spr_u2021_, this.spr_u2046_, j1);
         i += j1;
         j -= j1;
         this.spr_u2555__u2449_/* $VF was: spr╕⑉ */(this.spr_u2021_, 0, abyte1, k + l);
         l += this.spr_u203C_;

         for (int k1 = j; k1 > this.spr_u00A7_; k1 = j) {
            this.spr_u2555__u2449_/* $VF was: spr╕⑉ */(abyte, i, abyte1, k + l);
            i += this.spr_u203C_;
            j -= this.spr_u203C_;
            l += this.spr_u203C_;
         }
      }

      System.arraycopy(abyte, i, this.spr_u2021_, 0, j);
      this.spr_u2046_ = j;
      return l;
   }

   public static void spr_u2109__u2449_/* $VF was: spr℉⑉ */(int[] aint, int i) {
      int j = aint[0];
      int k = aint[1];
      int l = aint[2];
      int i1 = aint[3];
      int j1 = aint[4];
      int k1 = aint[5];
      int l1 = aint[6];
      int i2 = aint[7];

      int j2;
      for (int i7 = j2 = 0; i7 < i; i7 = j2) {
         k ^= spr_u00B6_[j2 & 7];
         i1 ^= j2;
         int k2 = spr_u00B6_[0];
         j += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k, 31);
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 24);
         int i4;
         j = (i4 = j ^ k2) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k, 17);
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 17);
         int j4;
         j = (j4 = j ^ k2) + k;
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 31);
         int k4;
         j = (k4 = j ^ k2) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k, 24);
         k ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j, 16);
         j ^= k2;
         k2 = spr_u00B6_[1];
         l += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i1, 31);
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 24);
         int l4;
         l = (l4 = l ^ k2) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i1, 17);
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 17);
         int i5;
         l = (i5 = l ^ k2) + i1;
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 31);
         int j5;
         l = (j5 = l ^ k2) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i1, 24);
         i1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l, 16);
         l ^= k2;
         k2 = spr_u00B6_[2];
         j1 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k1, 31);
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 24);
         int k5;
         j1 = (k5 = j1 ^ k2) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k1, 17);
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 17);
         int l5;
         j1 = (l5 = j1 ^ k2) + k1;
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 31);
         int i6;
         j1 = (i6 = j1 ^ k2) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(k1, 24);
         k1 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(j1, 16);
         j1 ^= k2;
         k2 = spr_u00B6_[3];
         l1 += spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i2, 31);
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 24);
         int j6;
         l1 = (j6 = l1 ^ k2) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i2, 17);
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 17);
         int k6;
         l1 = (k6 = l1 ^ k2) + i2;
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 31);
         int l6;
         l1 = (l6 = l1 ^ k2) + spruaf.spr_u2550__u201D_/* $VF was: spr═” */(i2, 24);
         i2 ^= spruaf.spr_u2550__u201D_/* $VF was: spr═” */(l1, 16);
         l1 ^= k2;
         k2 = spr_u2153__u2449_/* $VF was: spr⅓⑉ */(j ^ l);
         int l2 = spr_u2153__u2449_/* $VF was: spr⅓⑉ */(k ^ i1);
         int i3 = j ^ j1;
         int j3 = k ^ k1;
         int k3 = l ^ l1;
         int l3 = i1 ^ i2;
         j1 = j;
         k1 = k;
         l1 = l;
         i2 = i1;
         j = k3 ^ l2;
         k = l3 ^ k2;
         l = i3 ^ l2;
         j2++;
         i1 = j3 ^ k2;
      }

      aint[0] = j;
      aint[1] = k;
      aint[2] = l;
      aint[3] = i1;
      aint[4] = j1;
      aint[5] = k1;
      aint[6] = l1;
      aint[7] = i2;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) throws java.lang.IllegalArgumentException {
      java.lang.Object recoveredValue0 = null;
      boolean recoveredValue1 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprtxk);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         boolean recoveredValue2 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprkpk);
         if ((recoveredValue2 ? 1 : 0) == 0) {
            java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("\n=\u00152\u000f:\u0007s\u00132\u00112\u000e6\u00176\u0011 C#\u0002 \u00106\u0007s\u0017<C\u0000\u00132\u00118\u000f6"))))));
            throw recoveredValue6;
         } else {
            com.spire.presentation.packages.sprkpk recoveredValue7 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprkpk recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprbj recoveredValue9 = ((com.spire.presentation.packages.sprkpk)(recoveredValue7)).spr_u25D1_();
            com.spire.presentation.packages.sprbj recoveredValue10 = recoveredValue9;
            boolean recoveredValue11 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprtpk);
            if ((recoveredValue11 ? 1 : 0) == 0) {
               byte[] recoveredValue12 = ((com.spire.presentation.packages.sprkpk)(recoveredValue8)).spr_u252A_();
               byte[] recoveredValue13 = recoveredValue12;
               ((com.spire.presentation.packages.sprttk)(this)).spr_u2031_ = null;
               if (!(recoveredValue0 != null)) {
                  java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("Q6c4i*gfk(k2\"6c4c+g2g4qfo3q2\"/l%n3f#\"'\"-g?"))))));
                  throw recoveredValue17;
               }
               int recoveredValue18 = ((com.spire.presentation.packages.sprttk)(this)).spr_u232C_;
               int recoveredValue19 = (recoveredValue18 * 4);
               int recoveredValue20 = recoveredValue19;
               int recoveredValue21 = ((com.spire.presentation.packages.sprtpk)(recoveredValue0)).spr_u2513__u21C7_();
               if (!(recoveredValue19 == recoveredValue21)) {
                  java.lang.IllegalArgumentException recoveredValue35 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("C!\u0006\"\u0016:\u00116\u0010s\u0006+\u00020\u0017?\u001as"))))))))).append((int)(recoveredValue20))))).append((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("f`?v#qfm \"-g?"))))))))).toString())));
                  throw recoveredValue35;
               }
               int recoveredValue36 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
               int recoveredValue37 = (recoveredValue36 * 4);
               int recoveredValue38 = recoveredValue37;
               if (recoveredValue13 == null) {
                  java.lang.IllegalArgumentException recoveredValue52 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("C!\u0006\"\u0016:\u00116\u0010s\u0006+\u00020\u0017?\u001as"))))))))).append((int)(recoveredValue38))))).append((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("\"${2g5\")dfK\u0010"))))))))).toString())));
                  throw recoveredValue52;
               } else {
                  int recoveredValue53 = recoveredValue13.length;
                  if (!(recoveredValue38 == recoveredValue53)) {
                     java.lang.IllegalArgumentException recoveredValue67 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("C!\u0006\"\u0016:\u00116\u0010s\u0006+\u00020\u0017?\u001as"))))))))).append((int)(recoveredValue38))))).append((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("\"${2g5\")dfK\u0010"))))))))).toString())));
                     throw recoveredValue67;
                  }
                  byte[] recoveredValue68 = ((com.spire.presentation.packages.sprtpk)(recoveredValue0)).spr_u2447_();
                  int[] recoveredValue69 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2023_;
                  com.spire.presentation.packages.sprpxe.spr_uFE34__u2021_((byte[])(recoveredValue68), (int)(0), (int[])(recoveredValue69));
                  int[] recoveredValue70 = ((com.spire.presentation.packages.sprttk)(this)).spr_u201C_;
                  com.spire.presentation.packages.sprpxe.spr_uFE34__u2021_((byte[])(recoveredValue13), (int)(0), (int[])(recoveredValue70));
                  com.spire.presentation.packages.sprfdl recoveredValue74 = new com.spire.presentation.packages.sprfdl((java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u2589_())), (int)(128), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)((com.spire.presentation.packages.sprlrk.spr_u251C__u2446_((boolean)(arg0)))));
                  com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue74));
                  if ((arg0 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprxuk recoveredValue75 = com.spire.presentation.packages.sprxuk.spr_u201C_;
                     ((com.spire.presentation.packages.sprttk)(this)).spr_uFEFF__u2014_ = recoveredValue75;
                     ((com.spire.presentation.packages.sprttk)(this)).spr_u2504_();
                     return;
                  } else {
                     com.spire.presentation.packages.sprxuk recoveredValue76 = com.spire.presentation.packages.sprxuk.spr_u00B6_;
                     ((com.spire.presentation.packages.sprttk)(this)).spr_uFEFF__u2014_ = recoveredValue76;
                     ((com.spire.presentation.packages.sprttk)(this)).spr_u2504_();
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprtpk recoveredValue77 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(recoveredValue10));
               com.spire.presentation.packages.sprtpk recoveredValue78 = recoveredValue77;
               byte[] recoveredValue79 = ((com.spire.presentation.packages.sprkpk)(recoveredValue8)).spr_u252A_();
               byte[] recoveredValue80 = recoveredValue79;
               ((com.spire.presentation.packages.sprttk)(this)).spr_u2031_ = null;
               if (!(recoveredValue78 != null)) {
                  java.lang.IllegalArgumentException recoveredValue84 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("Q6c4i*gfk(k2\"6c4c+g2g4qfo3q2\"/l%n3f#\"'\"-g?"))))));
                  throw recoveredValue84;
               }
               int recoveredValue85 = ((com.spire.presentation.packages.sprttk)(this)).spr_u232C_;
               int recoveredValue86 = (recoveredValue85 * 4);
               int recoveredValue87 = recoveredValue86;
               int recoveredValue88 = ((com.spire.presentation.packages.sprtpk)(recoveredValue78)).spr_u2513__u21C7_();
               if (!(recoveredValue86 == recoveredValue88)) {
                  java.lang.IllegalArgumentException recoveredValue102 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("C!\u0006\"\u0016:\u00116\u0010s\u0006+\u00020\u0017?\u001as"))))))))).append((int)(recoveredValue87))))).append((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("f`?v#qfm \"-g?"))))))))).toString())));
                  throw recoveredValue102;
               }
               int recoveredValue103 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
               int recoveredValue104 = (recoveredValue103 * 4);
               int recoveredValue105 = recoveredValue104;
               if (recoveredValue80 == null) {
                  java.lang.IllegalArgumentException recoveredValue119 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("C!\u0006\"\u0016:\u00116\u0010s\u0006+\u00020\u0017?\u001as"))))))))).append((int)(recoveredValue105))))).append((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("\"${2g5\")dfK\u0010"))))))))).toString())));
                  throw recoveredValue119;
               } else {
                  int recoveredValue120 = recoveredValue80.length;
                  if (!(recoveredValue105 == recoveredValue120)) {
                     java.lang.IllegalArgumentException recoveredValue134 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("C!\u0006\"\u0016:\u00116\u0010s\u0006+\u00020\u0017?\u001as"))))))))).append((int)(recoveredValue105))))).append((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("\"${2g5\")dfK\u0010"))))))))).toString())));
                     throw recoveredValue134;
                  }
                  byte[] recoveredValue135 = ((com.spire.presentation.packages.sprtpk)(recoveredValue78)).spr_u2447_();
                  int[] recoveredValue136 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2023_;
                  com.spire.presentation.packages.sprpxe.spr_uFE34__u2021_((byte[])(recoveredValue135), (int)(0), (int[])(recoveredValue136));
                  int[] recoveredValue137 = ((com.spire.presentation.packages.sprttk)(this)).spr_u201C_;
                  com.spire.presentation.packages.sprpxe.spr_uFE34__u2021_((byte[])(recoveredValue80), (int)(0), (int[])(recoveredValue137));
                  com.spire.presentation.packages.sprfdl recoveredValue141 = new com.spire.presentation.packages.sprfdl((java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u2589_())), (int)(128), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)((com.spire.presentation.packages.sprlrk.spr_u251C__u2446_((boolean)(arg0)))));
                  com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue141));
                  if ((arg0 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprxuk recoveredValue142 = com.spire.presentation.packages.sprxuk.spr_u201C_;
                     ((com.spire.presentation.packages.sprttk)(this)).spr_uFEFF__u2014_ = recoveredValue142;
                     ((com.spire.presentation.packages.sprttk)(this)).spr_u2504_();
                     return;
                  } else {
                     com.spire.presentation.packages.sprxuk recoveredValue143 = com.spire.presentation.packages.sprxuk.spr_u00B6_;
                     ((com.spire.presentation.packages.sprttk)(this)).spr_uFEFF__u2014_ = recoveredValue143;
                     ((com.spire.presentation.packages.sprttk)(this)).spr_u2504_();
                     return;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprtxk recoveredValue144 = (com.spire.presentation.packages.sprtxk)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprtxk recoveredValue145 = recoveredValue144;
         com.spire.presentation.packages.sprtpk recoveredValue146 = ((com.spire.presentation.packages.sprtxk)(recoveredValue144)).spr_u2447_();
         com.spire.presentation.packages.sprtpk recoveredValue147 = recoveredValue146;
         byte[] recoveredValue148 = ((com.spire.presentation.packages.sprtxk)(recoveredValue144)).spr_u2587__u2013_();
         byte[] recoveredValue149 = recoveredValue148;
         byte[] recoveredValue150 = ((com.spire.presentation.packages.sprtxk)(recoveredValue145)).spr_u232C__uFE3C_();
         ((com.spire.presentation.packages.sprttk)(this)).spr_u2031_ = recoveredValue150;
         int recoveredValue151 = ((com.spire.presentation.packages.sprtxk)(recoveredValue145)).spr_u2542__uFEFF__u2014_();
         int recoveredValue152 = recoveredValue151;
         int recoveredValue153 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2019_;
         int recoveredValue154 = (recoveredValue153 * 8);
         if (!(recoveredValue151 == recoveredValue154)) {
            java.lang.IllegalArgumentException recoveredValue163 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("K(t'n/fft'n3gfd)pfO\u0007Afq/x#8f"))))))))).append((int)(recoveredValue152))))).toString())));
            throw recoveredValue163;
         }
         if (!(recoveredValue147 != null)) {
            java.lang.IllegalArgumentException recoveredValue167 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("Q6c4i*gfk(k2\"6c4c+g2g4qfo3q2\"/l%n3f#\"'\"-g?"))))));
            throw recoveredValue167;
         }
         int recoveredValue168 = ((com.spire.presentation.packages.sprttk)(this)).spr_u232C_;
         int recoveredValue169 = (recoveredValue168 * 4);
         int recoveredValue170 = recoveredValue169;
         int recoveredValue171 = ((com.spire.presentation.packages.sprtpk)(recoveredValue147)).spr_u2513__u21C7_();
         if (!(recoveredValue169 == recoveredValue171)) {
            java.lang.IllegalArgumentException recoveredValue185 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("C!\u0006\"\u0016:\u00116\u0010s\u0006+\u00020\u0017?\u001as"))))))))).append((int)(recoveredValue170))))).append((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("f`?v#qfm \"-g?"))))))))).toString())));
            throw recoveredValue185;
         }
         int recoveredValue186 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
         int recoveredValue187 = (recoveredValue186 * 4);
         int recoveredValue188 = recoveredValue187;
         if (recoveredValue149 == null) {
            java.lang.IllegalArgumentException recoveredValue202 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("C!\u0006\"\u0016:\u00116\u0010s\u0006+\u00020\u0017?\u001as"))))))))).append((int)(recoveredValue188))))).append((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("\"${2g5\")dfK\u0010"))))))))).toString())));
            throw recoveredValue202;
         } else {
            int recoveredValue203 = recoveredValue149.length;
            if (!(recoveredValue188 == recoveredValue203)) {
               java.lang.IllegalArgumentException recoveredValue217 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprozz.spr_u2156__u201C_((java.lang.String)(("C!\u0006\"\u0016:\u00116\u0010s\u0006+\u00020\u0017?\u001as"))))))))).append((int)(recoveredValue188))))).append((java.lang.String)((com.spire.presentation.packages.sprufba.spr_u2156__u201C_((java.lang.String)(("\"${2g5\")dfK\u0010"))))))))).toString())));
               throw recoveredValue217;
            }
            byte[] recoveredValue218 = ((com.spire.presentation.packages.sprtpk)(recoveredValue147)).spr_u2447_();
            int[] recoveredValue219 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2023_;
            com.spire.presentation.packages.sprpxe.spr_uFE34__u2021_((byte[])(recoveredValue218), (int)(0), (int[])(recoveredValue219));
            int[] recoveredValue220 = ((com.spire.presentation.packages.sprttk)(this)).spr_u201C_;
            com.spire.presentation.packages.sprpxe.spr_uFE34__u2021_((byte[])(recoveredValue149), (int)(0), (int[])(recoveredValue220));
            com.spire.presentation.packages.sprfdl recoveredValue224 = new com.spire.presentation.packages.sprfdl((java.lang.String)((((com.spire.presentation.packages.sprttk)(this)).spr_u2589_())), (int)(128), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)((com.spire.presentation.packages.sprlrk.spr_u251C__u2446_((boolean)(arg0)))));
            com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue224));
            if ((arg0 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprxuk recoveredValue225 = com.spire.presentation.packages.sprxuk.spr_u201C_;
               ((com.spire.presentation.packages.sprttk)(this)).spr_uFEFF__u2014_ = recoveredValue225;
               ((com.spire.presentation.packages.sprttk)(this)).spr_u2504_();
               return;
            } else {
               com.spire.presentation.packages.sprxuk recoveredValue226 = com.spire.presentation.packages.sprxuk.spr_u00B6_;
               ((com.spire.presentation.packages.sprttk)(this)).spr_uFEFF__u2014_ = recoveredValue226;
               ((com.spire.presentation.packages.sprttk)(this)).spr_u2504_();
               return;
            }
         }
      }
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u25D1__u2446_/* $VF was: spr◑⑆ */();
      if (this.spr_u2046_ == this.spr_u203C_) {
         this.spr_u2440__u244A_/* $VF was: spr⑀⑊ */(this.spr_u2021_, 0);
         this.spr_u2046_ = 0;
      }

      this.spr_u2021_[this.spr_u2046_++] = (byte)i;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      abyte1[0] = (byte)i;
      return this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte1, 0, 1, abyte, j);
   }

   static {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = -1209970334;
      aint[1] = -1083090816;
      aint[2] = 951376470;
      aint[3] = 844003128;
      aint[4] = -1156479509;
      aint[5] = 1333558103;
      aint[6] = -809524792;
      aint[7] = -1028445891;
      spr_u00B6_ = aint;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprull {
      boolean flag;
      int j;
      int k3;
      if (flag = this.spr_u2046__u2447_/* $VF was: spr⁆⑇ */()) {
         j = this.spr_u2046_ + this.spr_u2019_;
         k3 = i;
      } else {
         if (this.spr_u2046_ < this.spr_u2019_) {
            throw new sprull(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("f'v'\"2m)\"5j)p2"));
         }

         this.spr_u2046_ = this.spr_u2046_ - this.spr_u2019_;
         j = this.spr_u2046_;
         k3 = i;
      }

      if (k3 > abyte.length - j) {
         throw new sprwjl(sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\u0016'\u0013&\u0017s\u0001&\u00055\u0006!C'\f<C \u000b<\u0011'"));
      }

      if (this.spr_u00A9_ || this.spr_u2046_ > 0) {
         this.spr_u2018_[this.spr_uFE3C_ - 1] = this.spr_u2018_[this.spr_uFE3C_ - 1] ^ (this.spr_u2046_ < this.spr_u203C_ ? this.spr_u224B_ : this.spr_u2022_);
         int[] aint1 = new int[this.spr_u2020_];
         int i4 = 1;
         int[] aint = aint1;

         int k;
         for (int l1 = k = 0; l1 < this.spr_u2046_; l1 = k) {
            int l3 = k >>> 2;
            i4 = aint[k >>> 2] | (this.spr_u2021_[k] & 255) << ((k & 3) << 3);
            k++;
            aint[l3] = i4;
         }

         if (this.spr_u2046_ < this.spr_u203C_) {
            if (!flag) {
               k = (this.spr_u2046_ & 3) << 3;
               aint[this.spr_u2046_ >>> 2] = aint[this.spr_u2046_ >>> 2] | this.spr_u2018_[this.spr_u2046_ >>> 2] >>> k << k;
               k = (this.spr_u2046_ >>> 2) + 1;
               System.arraycopy(this.spr_u2018_, k, aint, k, this.spr_u2020_ - k);
            }

            aint[this.spr_u2046_ >>> 2] = aint[this.spr_u2046_ >>> 2] ^ 128 << ((this.spr_u2046_ & 3) << 3);
         }

         for (int i2 = k = 0; i2 < this.spr_u2020_ / 2; i2 = k) {
            int l = k + this.spr_u2020_ / 2;
            int i1 = this.spr_u2018_[k];
            int j1 = this.spr_u2018_[l];
            int[] aint2;
            if (flag) {
               this.spr_u2018_[k] = j1 ^ aint[k] ^ this.spr_u2018_[this.spr_u2020_ + k];
               i4 = i1 ^ j1;
               aint2 = aint;
               this.spr_u2018_[l] = i4 ^ aint[l] ^ this.spr_u2018_[this.spr_u2020_ + (l & this.spr_u203B_)];
            } else {
               this.spr_u2018_[k] = i1 ^ j1 ^ aint[k] ^ this.spr_u2018_[this.spr_u2020_ + k];
               aint2 = aint;
               this.spr_u2018_[l] = i1 ^ aint[l] ^ this.spr_u2018_[this.spr_u2020_ + (l & this.spr_u203B_)];
            }

            aint2[k] ^= i1;
            i4 = aint[l] ^ j1;
            k++;
            aint[l] = i4;
         }

         for (int j2 = k = 0; j2 < this.spr_u2046_; j2 = k) {
            int l2 = i++;
            byte b0 = (byte)(aint[k >>> 2] >>> ((k & 3) << 3));
            k++;
            abyte[l2] = b0;
         }

         spr_u250F__u244A_/* $VF was: spr┏⑊ */(this.spr_u2018_, this.spr_u2013_);
      }

      int k1;
      for (int k2 = k1 = 0; k2 < this.spr_u232C_; k2 = k1) {
         int i3 = this.spr_u2020_ + k1;
         int j3 = this.spr_u2018_[this.spr_u2020_ + k1] ^ this.spr_u2023_[k1];
         k1++;
         this.spr_u2018_[i3] = j3;
      }

      byte[] abyte1 = new byte[this.spr_u2019_];
      boolean flag1 = true;
      this.spr_u00AC_ = abyte1;
      sprpxe.spr_u258C__u222C_/* $VF was: spr▌∬ */(this.spr_u2018_, this.spr_u2020_, this.spr_uFE34_, this.spr_u00AC_, 0);
      sprttk sprttk;
      if (flag) {
         System.arraycopy(this.spr_u00AC_, 0, abyte, i, this.spr_u2019_);
         sprttk = this;
      } else {
         if (!sproze.spr_u224C__u222D_/* $VF was: spr≌∭ */(this.spr_u2019_, this.spr_u00AC_, 0, this.spr_u2021_, this.spr_u2046_)) {
            throw new sprull(new StringBuilder().insert(0, this.spr_u201D_).append(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("fo'aff)g5\"(m2\"+c2a.")).toString());
         }

         sprttk = this;
      }

      sprttk.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(!flag);
      return j;
   }

   public static void spr_u233A__u2449_/* $VF was: spr⌺⑉ */(sprwdl sprwdl, int[] aint, int i) {
      if (null == sprwdl) {
         throw new NullPointerException(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("V.k5\"+g2j)ffk5\")l*{fd)pfw5gf`?\"\u0015r'p-n#F/e#q2"));
      }

      spr_u201D__u244A_/* $VF was: spr”⑊ */(aint, i);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprttk(sprexk sprexk) {
      short short1;
      short short2;
      short short3;
      sprttk sprttk;
      switch (sprtzk.spr_u201D_[sprexk.ordinal()]) {
         case 1:

            sprttk = this;
            this.spr_u00AE_ = this.spr_u2026_ = 128;
            short2 = 128;
            short1 = 256;
            short3 = 128;
            this.spr_u2030_ = 7;
            this.spr_u2013_ = 10;
            this.spr_u201D_ = "SCHWAEMM128-128";
            break;
         case 2:
            sprttk = this;
            this.spr_u2026_ = 128;
            this.spr_u00AE_ = 256;
            short2 = 128;
            short1 = 384;
            short3 = 128;
            this.spr_u2030_ = 7;
            this.spr_u2013_ = 11;
            this.spr_u201D_ = "SCHWAEMM256-128";
            break;
         case 3:
            sprttk = this;
            this.spr_u00AE_ = this.spr_u2026_ = 192;
            short2 = 192;
            short1 = 384;
            short3 = 192;
            this.spr_u2030_ = 7;
            this.spr_u2013_ = 11;
            this.spr_u201D_ = "SCHWAEMM192-192";
            break;
         case 4:
            sprttk = this;
            this.spr_u00AE_ = this.spr_u2026_ = 256;
            short2 = 256;
            short1 = 512;
            short3 = 256;
            this.spr_u2030_ = 8;
            this.spr_u2013_ = 12;
            this.spr_u201D_ = "SCHWAEMM256-256";
            break;
         default:
            throw new IllegalArgumentException(
               sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\r%\u0002?\n7C7\u00065\n=\n'\n<\rs\f5C\u0000 \u001b4\u0012&\u001e.s\n=\u0010'\u0002=\u00006")
            );
      }

      this.spr_u232C_ = this.spr_u2026_ >>> 5;
      this.spr_uFE3B_ = this.spr_u2026_ >>> 3;
      this.spr_uFE34_ = short2 >>> 5;
      this.spr_u2019_ = short2 >>> 3;
      this.spr_uFE3C_ = short1 >>> 5;
      this.spr_u2020_ = this.spr_u00AE_ >>> 5;
      this.spr_u203C_ = this.spr_u00AE_ >>> 3;
      int i = short3 >>> 6;
      int j = short3 >>> 5;
      this.spr_u203B_ = this.spr_u2020_ > j ? j - 1 : -1;
      this.spr_u2042_ = 1 << i << 24;
      this.spr_u2122_ = (1 ^ 1 << i) << 24;
      this.spr_u224B_ = (2 ^ 1 << i) << 24;
      this.spr_u2022_ = (3 ^ 1 << i) << 24;
      int[] aint2 = new int[this.spr_uFE3C_];
      boolean flag3 = true;
      this.spr_u2018_ = aint2;
      int[] aint1 = new int[this.spr_u232C_];
      boolean flag1 = true;
      this.spr_u2023_ = aint1;
      int[] aint = new int[this.spr_u2020_];
      boolean flag = true;
      this.spr_u201C_ = aint;
      this.spr_u00A7_ = this.spr_u203C_ + this.spr_u2019_;
      byte[] abyte = new byte[this.spr_u00A7_];
      boolean flag2 = true;
      this.spr_u2021_ = abyte;
   }

   private void spr_uFEFF__u2014__u06E9_(boolean arg0) {
      if (arg0) {
         this.spr_u00AC_ = null;
      }

      sproze.spr_u2579__uFE3C_(this.spr_u2021_);
      this.spr_u2046_ = 0;
      this.spr_u00A9_ = false;
      sprttk var10000;
      switch (sprtzk.spr_u2031_[this.spr_uFEFF__u2014_.ordinal()]) {
         case 1:
         case 7:
            var10000 = this;
            break;
         case 2:
         case 3:
         case 4:
            var10000 = this;


            this.spr_uFEFF__u2014_ = sprxuk.spr_u201C_;
            break;
         case 5:
         case 6:
         case 8:
            this.spr_uFEFF__u2014_ = sprxuk.spr_u2031_;
            return;
         default:
            throw new IllegalStateException((new StringBuilder()).insert(0, this.spr_u2589_()).append(sprozz.spr_u2156__u201C_("C=\u00066\u0007 C'\fs\u00016C:\r:\u0017:\u0002?\n)\u00067")).toString());
      }

      System.arraycopy(var10000.spr_u201C_, 0, this.spr_u2018_, 0, this.spr_u2020_);
      System.arraycopy(this.spr_u2023_, 0, this.spr_u2018_, this.spr_u2020_, this.spr_u232C_);
      spr_u250F__u244A_(this.spr_u2018_, this.spr_u2013_);
      if (this.spr_u2031_ != null) {
         this.spr_u233B__uFEFF__u2014_(this.spr_u2031_, 0, this.spr_u2031_.length);
      }

   }

   private static int spr_u2153__u2449_(int arg0) {
      return spruaf.spr_u2550__u201D_(arg0, 16) ^ arg0 & '\uffff';
   }

   private void spr_u2440__u244A_(byte[] arg0, int arg1) {
      int var3;
      for(int var10000 = var3 = 0; var10000 < this.spr_u2020_ / 2; var10000 = var3) {
         int var4 = var3 + this.spr_u2020_ / 2;
         int var5 = this.spr_u2018_[var3];
         int var6 = this.spr_u2018_[var4];
         int var7 = sprpxe.spr_u2503__u201D_(arg0, arg1 + var3 * 4);
         int var8 = sprpxe.spr_u2503__u201D_(arg0, arg1 + var4 * 4);
         this.spr_u2018_[var3] = var6 ^ var7 ^ this.spr_u2018_[this.spr_u2020_ + var3];
         int var10002 = var5 ^ var6 ^ var8 ^ this.spr_u2018_[this.spr_u2020_ + (var4 & this.spr_u203B_)];
         ++var3;
         this.spr_u2018_[var4] = var10002;
      }

      spr_u250F__u244A_(this.spr_u2018_, this.spr_u2030_);
   }

   private void spr_u2555__u2449_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      if (arg3 > arg2.length - this.spr_u203C_) {
         throw new sprwjl(sprozz.spr_u2156__u201C_("<\u0016'\u0013&\u0017s\u0001&\u00055\u0006!C'\f<C \u000b<\u0011'"));
      } else {
         int var5;
         for(int var10000 = var5 = 0; var10000 < this.spr_u2020_ / 2; var10000 = var5) {
            int var6 = var5 + this.spr_u2020_ / 2;
            int var7 = this.spr_u2018_[var5];
            int var8 = this.spr_u2018_[var6];
            int var9 = sprpxe.spr_u2503__u201D_(arg0, arg1 + var5 * 4);
            int var10 = sprpxe.spr_u2503__u201D_(arg0, arg1 + var6 * 4);
            this.spr_u2018_[var5] = var7 ^ var8 ^ var9 ^ this.spr_u2018_[this.spr_u2020_ + var5];
            this.spr_u2018_[var6] = var7 ^ var10 ^ this.spr_u2018_[this.spr_u2020_ + (var6 & this.spr_u203B_)];
            sprpxe.spr_u2581__u201D_(var9 ^ var7, arg2, arg3 + var5 * 4);
            var10000 = var10 ^ var8;
            ++var5;
            sprpxe.spr_u2581__u201D_(var10000, arg2, arg3 + var6 * 4);
         }

         spr_u250F__u244A_(this.spr_u2018_, this.spr_u2030_);
         this.spr_u00A9_ = true;
      }
   }

   private /* synthetic */ void spr_u25D1__u2446_() {
        switch (sprtzk.spr_u2031_[this.spr_uFEFF__u2014_.ordinal()]) {
            case 1: {
                this.spr_uFEFF__u2014_ = sprxuk.spr_u2019_;
                return;
            }
            case 7: {
                this.spr_uFEFF__u2014_ = sprxuk.spr_u00A9_;
                return;
            }
            case 2: 
            case 8: {
                return;
            }
            case 6: {
                throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u2589_()).append(sprufba.spr_u2156__u201C_((String)"\"%c(l)vf`#\"4g3q#ffd)pfg(a4{6v/m(")).toString());
            }
        }
        throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u2589_()).append(sprozz.spr_u2156__u201C_((String)"C=\u00066\u0007 C'\fs\u00016C:\r:\u0017:\u0002?\n)\u00067")).toString());
    }

   private /* synthetic */ boolean spr_u2046__u2447_() {
        switch (sprtzk.spr_u2031_[this.spr_uFEFF__u2014_.ordinal()]) {
            case 1: 
            case 2: {
                this.spr_u203B__u244A_(sprxuk.spr_u203C_);
                return false;
            }
            case 7: 
            case 8: {
                this.spr_u203B__u244A_(sprxuk.spr_u2020_);
                return true;
            }
            case 3: {
                return false;
            }
            case 5: {
                return true;
            }
            case 6: {
                throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u2589_()).append(sprozz.spr_u2156__u201C_((String)"C0\u0002=\r<\u0017s\u00016C!\u0006&\u00106\u0007s\u0005<\u0011s\u0006=\u0000!\u001a#\u0017:\f=")).toString());
            }
        }
        throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u2589_()).append(sprufba.spr_u2156__u201C_((String)"\"(g#f5\"2mf`#\"/l/v/c*k<g\"")).toString());
    }

   private /* synthetic */ void spr_u21C7__u244A_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
        int n;
        if (arg3 > arg2.length - this.spr_u203C_) {
            throw new sprwjl(sprozz.spr_u2156__u201C_((String)"<\u0016'\u0013&\u0017s\u0001&\u00055\u0006!C'\f<C \u000b<\u0011'"));
        }
        int n2 = n = 0;
        while (n2 < this.spr_u2020_ / 2) {
            int n3 = n + this.spr_u2020_ / 2;
            sprttk sprttk2 = this;
            int n4 = this.spr_u2018_[n];
            int n5 = sprttk2.spr_u2018_[n3];
            int n6 = sprpxe.spr_u2503__u201D_((byte[])arg0, (int)(arg1 + n * 4));
            int n7 = sprpxe.spr_u2503__u201D_((byte[])arg0, (int)(arg1 + n3 * 4));
            sprttk sprttk3 = this;
            sprttk2.spr_u2018_[n] = n5 ^ n6 ^ sprttk3.spr_u2018_[sprttk3.spr_u2020_ + n];
            sprttk sprttk4 = this;
            sprttk2.spr_u2018_[n3] = n4 ^ n5 ^ n7 ^ sprttk4.spr_u2018_[sprttk4.spr_u2020_ + (n3 & this.spr_u203B_)];
            sprpxe.spr_u2581__u201D_((int)(n6 ^ n4), (byte[])arg2, (int)(arg3 + n * 4));
            sprpxe.spr_u2581__u201D_((int)(n7 ^ n5), (byte[])arg2, (int)(arg3 + n3 * 4));
            n2 = ++n;
        }
        sprttk sprttk5 = this;
        sprttk.spr_u250F__u244A_(sprttk5.spr_u2018_, sprttk5.spr_u2030_);
        this.spr_u00A9_ = true;
    }

   private void spr_u203B__u244A_(com.spire.presentation.packages.sprxuk arg0) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprtzk.spr_u2031_;
      com.spire.presentation.packages.sprxuk recoveredValue1 = ((com.spire.presentation.packages.sprttk)(this)).spr_uFEFF__u2014_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprxuk)(recoveredValue1)).ordinal();
      int recoveredValue3 = recoveredValue0[recoveredValue2];
      switch (recoveredValue3) {
         case 2: case 8: {
         com.spire.presentation.packages.sprttk recoveredValue4 = (com.spire.presentation.packages.sprttk)(this);
         looprecoveredValue5: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprttk recoveredValue6 = (com.spire.presentation.packages.sprttk)(recoveredValue4);
               recoveredValue4 = recoveredValue6;
               continue looprecoveredValue5;
            } else {
               recoveredValue4.spr_u2557__u2449_();
               ((com.spire.presentation.packages.sprttk)(recoveredValue4)).spr_u2046_ = 0;
               ((com.spire.presentation.packages.sprttk)(this)).spr_uFEFF__u2014_ = arg0;
               return;
            }
         }
         }
         default: {
         ((com.spire.presentation.packages.sprttk)(this)).spr_u2046_ = 0;
         ((com.spire.presentation.packages.sprttk)(this)).spr_uFEFF__u2014_ = arg0;
         return;
         }
      }
   }

   private static /* synthetic */ void spr_u250F__u244A_(int[] arg0, int arg1) {
        switch (arg0.length) {
            case 8: {
                sprttk.spr_u2109__u2449_(arg0, arg1);
                return;
            }
            case 12: {
                sprttk.spr_u201D__u244A_(arg0, arg1);
                return;
            }
            case 16: {
                sprttk.spr_u00A9__u244A_(arg0, arg1);
                return;
            }
        }
        throw new IllegalStateException();
    }

   private void spr_u2557__u2449_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2046_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprttk)(this)).spr_u203C_;
      if (recoveredValue0 >= recoveredValue1) {
         int[] recoveredValue2 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprttk)(this)).spr_uFE3C_;
         int recoveredValue4 = (recoveredValue3 - 1);
         int recoveredValue5 = recoveredValue2[recoveredValue4];
         int recoveredValue6 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2122_;
         int recoveredValue7 = (recoveredValue5 ^ recoveredValue6);
         recoveredValue2[recoveredValue4] = recoveredValue7;
         int recoveredValue8 = 0;
         int recoveredValue9 = (int)(recoveredValue8);
         int recoveredValue10 = (int)(0);
         looprecoveredValue11: while (true) {
            int recoveredValue12 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
            int recoveredValue13 = (recoveredValue12 / 2);
            if (recoveredValue10 >= recoveredValue13) {
               int[] recoveredValue14 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
               int recoveredValue15 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2013_;
               com.spire.presentation.packages.sprttk.spr_u250F__u244A_((int[])(recoveredValue14), (int)(recoveredValue15));
               return;
            } else {
               int recoveredValue16 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
               int recoveredValue17 = (recoveredValue16 / 2);
               int recoveredValue18 = (recoveredValue9 + recoveredValue17);
               int recoveredValue19 = recoveredValue18;
               int[] recoveredValue20 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
               int recoveredValue21 = recoveredValue20[recoveredValue9];
               int recoveredValue22 = recoveredValue21;
               int[] recoveredValue23 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
               int recoveredValue24 = recoveredValue23[recoveredValue19];
               int recoveredValue25 = recoveredValue24;
               byte[] recoveredValue26 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2021_;
               int recoveredValue27 = (recoveredValue9 * 4);
               int recoveredValue28 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue26), (int)(recoveredValue27));
               int recoveredValue29 = recoveredValue28;
               byte[] recoveredValue30 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2021_;
               int recoveredValue31 = (recoveredValue19 * 4);
               int recoveredValue32 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue30), (int)(recoveredValue31));
               int recoveredValue33 = recoveredValue32;
               int[] recoveredValue34 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
               int recoveredValue35 = (recoveredValue25 ^ recoveredValue29);
               int[] recoveredValue36 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
               int recoveredValue37 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
               int recoveredValue38 = (recoveredValue37 + recoveredValue9);
               int recoveredValue39 = recoveredValue36[recoveredValue38];
               int recoveredValue40 = (recoveredValue35 ^ recoveredValue39);
               recoveredValue34[recoveredValue9] = recoveredValue40;
               int[] recoveredValue41 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
               int recoveredValue42 = (recoveredValue22 ^ recoveredValue25);
               int recoveredValue43 = (recoveredValue42 ^ recoveredValue33);
               int[] recoveredValue44 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
               int recoveredValue45 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
               int recoveredValue46 = ((com.spire.presentation.packages.sprttk)(this)).spr_u203B_;
               int recoveredValue47 = (recoveredValue19 & recoveredValue46);
               int recoveredValue48 = (recoveredValue45 + recoveredValue47);
               int recoveredValue49 = recoveredValue44[recoveredValue48];
               int recoveredValue50 = (recoveredValue43 ^ recoveredValue49);
               int recoveredValue51 = recoveredValue9 + (1);
               recoveredValue41[recoveredValue19] = recoveredValue50;
               int recoveredValue52 = (int)(recoveredValue51);
               int recoveredValue53 = (int)(recoveredValue51);
               recoveredValue9 = recoveredValue52;
               recoveredValue10 = recoveredValue53;
               continue looprecoveredValue11;
            }
         }
      } else {
         int[] recoveredValue54 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
         int recoveredValue55 = ((com.spire.presentation.packages.sprttk)(this)).spr_uFE3C_;
         int recoveredValue56 = (recoveredValue55 - 1);
         int recoveredValue57 = recoveredValue54[recoveredValue56];
         int recoveredValue58 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2042_;
         int recoveredValue59 = (recoveredValue57 ^ recoveredValue58);
         recoveredValue54[recoveredValue56] = recoveredValue59;
         byte[] recoveredValue60 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2021_;
         int recoveredValue61 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2046_;
         recoveredValue60[recoveredValue61] = (byte)(-128);
         com.spire.presentation.packages.sprttk recoveredValue62 = (com.spire.presentation.packages.sprttk)(this);
         looprecoveredValue63: while (true) {
            int recoveredValue64 = ((com.spire.presentation.packages.sprttk)(recoveredValue62)).spr_u2046_;
            int recoveredValue65 = (recoveredValue64 + 1);
            ((com.spire.presentation.packages.sprttk)(recoveredValue62)).spr_u2046_ = recoveredValue65;
            int recoveredValue66 = ((com.spire.presentation.packages.sprttk)(this)).spr_u203C_;
            if (recoveredValue65 >= recoveredValue66) {
               int recoveredValue67 = 0;
               int recoveredValue68 = (int)(recoveredValue67);
               int recoveredValue69 = (int)(0);
               looprecoveredValue70: while (true) {
                  int recoveredValue71 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
                  int recoveredValue72 = (recoveredValue71 / 2);
                  if (recoveredValue69 >= recoveredValue72) {
                     int[] recoveredValue73 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
                     int recoveredValue74 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2013_;
                     com.spire.presentation.packages.sprttk.spr_u250F__u244A_((int[])(recoveredValue73), (int)(recoveredValue74));
                     return;
                  } else {
                     int recoveredValue75 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
                     int recoveredValue76 = (recoveredValue75 / 2);
                     int recoveredValue77 = (recoveredValue68 + recoveredValue76);
                     int recoveredValue78 = recoveredValue77;
                     int[] recoveredValue79 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
                     int recoveredValue80 = recoveredValue79[recoveredValue68];
                     int recoveredValue81 = recoveredValue80;
                     int[] recoveredValue82 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
                     int recoveredValue83 = recoveredValue82[recoveredValue78];
                     int recoveredValue84 = recoveredValue83;
                     byte[] recoveredValue85 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2021_;
                     int recoveredValue86 = (recoveredValue68 * 4);
                     int recoveredValue87 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue85), (int)(recoveredValue86));
                     int recoveredValue88 = recoveredValue87;
                     byte[] recoveredValue89 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2021_;
                     int recoveredValue90 = (recoveredValue78 * 4);
                     int recoveredValue91 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue89), (int)(recoveredValue90));
                     int recoveredValue92 = recoveredValue91;
                     int[] recoveredValue93 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
                     int recoveredValue94 = (recoveredValue84 ^ recoveredValue88);
                     int[] recoveredValue95 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
                     int recoveredValue96 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
                     int recoveredValue97 = (recoveredValue96 + recoveredValue68);
                     int recoveredValue98 = recoveredValue95[recoveredValue97];
                     int recoveredValue99 = (recoveredValue94 ^ recoveredValue98);
                     recoveredValue93[recoveredValue68] = recoveredValue99;
                     int[] recoveredValue100 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
                     int recoveredValue101 = (recoveredValue81 ^ recoveredValue84);
                     int recoveredValue102 = (recoveredValue101 ^ recoveredValue92);
                     int[] recoveredValue103 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2018_;
                     int recoveredValue104 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2020_;
                     int recoveredValue105 = ((com.spire.presentation.packages.sprttk)(this)).spr_u203B_;
                     int recoveredValue106 = (recoveredValue78 & recoveredValue105);
                     int recoveredValue107 = (recoveredValue104 + recoveredValue106);
                     int recoveredValue108 = recoveredValue103[recoveredValue107];
                     int recoveredValue109 = (recoveredValue102 ^ recoveredValue108);
                     int recoveredValue110 = recoveredValue68 + (1);
                     recoveredValue100[recoveredValue78] = recoveredValue109;
                     int recoveredValue111 = (int)(recoveredValue110);
                     int recoveredValue112 = (int)(recoveredValue110);
                     recoveredValue68 = recoveredValue111;
                     recoveredValue69 = recoveredValue112;
                     continue looprecoveredValue70;
                  }
               }
            } else {
               byte[] recoveredValue113 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2021_;
               int recoveredValue114 = ((com.spire.presentation.packages.sprttk)(this)).spr_u2046_;
               recoveredValue113[recoveredValue114] = (byte)(0);
               com.spire.presentation.packages.sprttk recoveredValue115 = (com.spire.presentation.packages.sprttk)(this);
               recoveredValue62 = recoveredValue115;
               continue looprecoveredValue63;
            }
         }
      }
   }
}
