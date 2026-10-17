package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprjel implements sprwn {
   private SecureRandom spr_u2020_;
   private byte[] spr_u2026_;
   private boolean spr_u203C_;
   private sprwn spr_u201D_;
   private sprgf spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      sprjel sprjel;
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk = (sprbgk)sprbj;
         sprjel = this;
         this.spr_u2020_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         sprjel = this;
         this.spr_u2020_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      sprjel.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
      this.spr_u203C_ = (boolean)i;
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      int i = this.spr_u201D_.spr_u2502_/* $VF was: spr│ */();
      return this.spr_u203C_ ? i : i - 1 - 2 * this.spr_u2026_.length;
   }

      public sprjel(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, com.spire.presentation.packages.sprgf arg2, byte[] arg3) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg2;
      int recoveredValue0 = ((com.spire.presentation.packages.sprgf)(arg1)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue1 = new byte[recoveredValue0];
      this.spr_u2026_ = recoveredValue1;
      ((com.spire.presentation.packages.sprgf)(arg1)).spr_u2504_();
      if (arg3 == null) {
         byte[] recoveredValue2 = ((com.spire.presentation.packages.sprjel)(this)).spr_u2026_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprgf)(arg1)).spr_u257E_((byte[])(recoveredValue2), (int)(0));
         return;
      } else {
         int recoveredValue4 = arg3.length;
         ((com.spire.presentation.packages.sprgf)(arg1)).spr_u2449_((byte[])(arg3), (int)(0), (int)(recoveredValue4));
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprjel)(this)).spr_u2026_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprgf)(arg1)).spr_u257E_((byte[])(recoveredValue5), (int)(0));
         return;
      }
   }


   public byte[] spr_u2591__u06E9_/* $VF was: spr░۩ */(byte[] abyte, int i, int j) throws sprull {
      if (j > this.spr_u2507_/* $VF was: spr┇ */()) {
         throw new sprddl(sprery.spr_u2156__u201C_/* $VF was: spr⅖“ */("DV]MY\u0018IYYY\rLBW\rTBVJ"));
      }

      byte[] abyte4 = new byte[this.spr_u2507_/* $VF was: spr┇ */() + 1 + 2 * this.spr_u2026_.length];
      byte b0 = 1;
      byte[] abyte1 = abyte4;
      System.arraycopy(abyte, i, abyte1, abyte1.length - j, j);
      abyte1[abyte1.length - j - 1] = 1;
      System.arraycopy(this.spr_u2026_, 0, abyte1, this.spr_u2026_.length, this.spr_u2026_.length);
      abyte4 = new byte[this.spr_u2026_.length];
      byte[] abyte2 = abyte4;
      this.spr_u2020_.nextBytes(abyte2);
      byte[] abyte3 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte4, 0, abyte2.length, abyte1.length - this.spr_u2026_.length);

      int k;
      for (int l = k = this.spr_u2026_.length; l != abyte1.length; l = k) {
         int k1 = k;
         b0 = (byte)(abyte1[k] ^ abyte3[k - this.spr_u2026_.length]);
         k++;
         abyte1[k1] = b0;
      }

      System.arraycopy(abyte2, 0, abyte1, 0, this.spr_u2026_.length);
      abyte3 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte1, this.spr_u2026_.length, abyte1.length - this.spr_u2026_.length, this.spr_u2026_.length);

      for (int i1 = k = 0; i1 != this.spr_u2026_.length; i1 = k) {
         int j1 = k;
         b0 = (byte)(abyte1[k] ^ abyte3[k]);
         k++;
         abyte1[j1] = b0;
      }

      return this.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
   }

      public sprjel(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, byte[] arg2) {
      this((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg1), (byte[])(arg2));
      return;
   }


      public sprjel(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1) {
      this((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)(arg1), (byte[])(null));
      return;
   }


      public sprjel(com.spire.presentation.packages.sprwn arg0) {
      com.spire.presentation.packages.sprgf recoveredValue0 = com.spire.presentation.packages.sprkkk.spr_u2500__u2446_();
      this((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)(recoveredValue0), (byte[])(null));
      return;
   }


   public byte[] spr_u258F__u06E9_/* $VF was: spr▏۩ */(byte[] abyte, int i, int j) throws sprull {
      byte[] abyte1 = this.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(abyte, i, j);
      byte[] abyte5 = new byte[this.spr_u201D_.spr_u2502_/* $VF was: spr│ */()];
      byte b1 = 1;
      byte[] abyte2 = abyte5;
      int k = abyte5.length - (2 * this.spr_u2026_.length + 1) >> 31;
      sprjel sprjel;
      if (abyte1.length <= abyte2.length) {
         System.arraycopy(abyte1, 0, abyte2, abyte2.length - abyte1.length, abyte1.length);
         sprjel = this;
      } else {
         System.arraycopy(abyte1, 0, abyte2, 0, abyte2.length);
         k |= 1;
         sprjel = this;
      }

      byte[] abyte3 = sprjel.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte2, this.spr_u2026_.length, abyte2.length - this.spr_u2026_.length, this.spr_u2026_.length);

      int l;
      for (int k1 = l = 0; k1 != this.spr_u2026_.length; k1 = l) {
         int l2 = l;
         b1 = (byte)(abyte2[l] ^ abyte3[l]);
         l++;
         abyte2[l2] = b1;
      }

      abyte3 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte2, 0, this.spr_u2026_.length, abyte2.length - this.spr_u2026_.length);

      for (int l1 = l = this.spr_u2026_.length; l1 != abyte2.length; l1 = l) {
         int k2 = l;
         b1 = (byte)(abyte2[l] ^ abyte3[l - this.spr_u2026_.length]);
         l++;
         abyte2[k2] = b1;
      }

      for (int i2 = l = 0; i2 != this.spr_u2026_.length; i2 = l) {
         byte b0 = this.spr_u2026_[l];
         b1 = abyte2[this.spr_u2026_.length + l];
         l++;
         k |= b0 ^ b1;
      }

      l = -1;

      int i1;
      for (int j2 = i1 = 2 * this.spr_u2026_.length; j2 != abyte2.length; j2 = i1) {
         int j1 = (-(abyte2[i1] & 255) & l) >> 31;
         l += i1++ & j1;
      }

      k |= l++ >> 31;
      if ((k = k | abyte2[l] ^ 1) != 0) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
         throw new sprull(sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\ty\t-\u001f\u007f\u0007c\u000f"));
      } else {
         l++;
         abyte5 = new byte[abyte2.length - l];
         boolean flag = true;
         byte[] abyte4 = abyte5;
         System.arraycopy(abyte2, l, abyte4, 0, abyte4.length);
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
         return abyte4;
      }
   }

   public sprwn spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      int i = this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */();
      return this.spr_u203C_ ? i - 1 - 2 * this.spr_u2026_.length : i;
   }

   @Override
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) throws sprull {
      return this.spr_u203C_ ? this.spr_u2591__u06E9_/* $VF was: spr░۩ */(abyte, i, j) : this.spr_u258F__u06E9_/* $VF was: spr▏۩ */(abyte, i, j);
   }

   private byte[] spr_u258C__uFE34_(byte[] arg0, int arg1, int arg2, int arg3) {
      byte[] var10000 = new byte[arg3];
      boolean var10002 = true;
      byte[] var5 = var10000;
      byte[] var10001 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_()];
      int var10003 = 1;
      byte[] var6 = var10001;
      var10001 = new byte[4];
      var10003 = 1;
      byte[] var7 = var10001;
      int var8 = 0;
      this.spr_u2031_.spr_u2504_();

      for(int var9 = var8; var9 < arg3 / var6.length; var9 = var8) {
         sprpxe.spr_u2503__u2021_(var8, var7, 0);
         this.spr_u2031_.spr_u2449_(arg0, arg1, arg2);
         this.spr_u2031_.spr_u2449_(var7, 0, var7.length);
         this.spr_u2031_.spr_u257E_(var6, 0);
         var10003 = var8 * var6.length;
         ++var8;
         System.arraycopy(var6, 0, var5, var10003, var6.length);
      }

      if (var8 * var6.length < arg3) {
         sprpxe.spr_u2503__u2021_(var8, var7, 0);
         this.spr_u2031_.spr_u2449_(arg0, arg1, arg2);
         this.spr_u2031_.spr_u2449_(var7, 0, var7.length);
         this.spr_u2031_.spr_u257E_(var6, 0);
         System.arraycopy(var6, 0, var5, var8 * var6.length, var5.length - var8 * var6.length);
      }

      return var5;
   }
}
