package com.spire.presentation.packages;


import com.spire.presentation.packages.spraed;
import com.spire.presentation.packages.sprbjy;
import com.spire.presentation.packages.sprcmf;
import com.spire.presentation.packages.sprh;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprlid;
import com.spire.presentation.packages.sprpjd;
import com.spire.presentation.packages.sprt;
import java.security.SecureRandom;

public class spryid implements sprh {
   private sprlc spr_u2020_;
   private SecureRandom spr_u2026_;
   private boolean spr_u203C_;
   private byte[] spr_u201D_;
   private sprh spr_u2031_;

      public spryid(com.spire.presentation.packages.sprh arg0) {
      com.spire.presentation.packages.sprlid recoveredValue1 = new com.spire.presentation.packages.sprlid();
      this((com.spire.presentation.packages.sprh)(arg0), (com.spire.presentation.packages.sprlc)(recoveredValue1), (byte[])(null));
      return;
   }


   public byte[] spr_u258F__u06E9_/* $VF was: spr▏۩ */(byte[] abyte, int i, int j) throws sprpjd {
      int i2;
      byte[] abyte1;
      byte[] abyte2;
      byte[] abyte5;
      if ((abyte1 = this.spr_u2031_.spr_u250A_/* $VF was: spr┊ */(abyte, i, j)).length < this.spr_u2031_.spr_u2502_/* $VF was: spr│ */()) {
         abyte5 = new byte[this.spr_u2031_.spr_u2502_/* $VF was: spr│ */()];
         boolean flag2 = true;
         abyte2 = abyte5;
         System.arraycopy(abyte1, 0, abyte2, abyte2.length - abyte1.length, abyte1.length);
         abyte5 = abyte2;
      } else {
         abyte5 = abyte2 = abyte1;
      }

      if (abyte5.length < 2 * this.spr_u201D_.length + 1) {
         throw new sprpjd(sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("YrIr\u001dgR|\u001d`U|Og"));
      }

      byte[] abyte3 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte2, this.spr_u201D_.length, abyte2.length - this.spr_u201D_.length, this.spr_u201D_.length);

      int k;
      for (int i1 = k = 0; i1 != this.spr_u201D_.length; i1 = k) {
         int k2 = k;
         byte b0 = (byte)(abyte2[k] ^ abyte3[k]);
         k++;
         abyte2[k2] = b0;
      }

      abyte3 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte2, 0, this.spr_u201D_.length, abyte2.length - this.spr_u201D_.length);

      for (int j1 = k = this.spr_u201D_.length; j1 != abyte2.length; j1 = k) {
         int j2 = k;
         byte b1 = (byte)(abyte2[k] ^ abyte3[k - this.spr_u201D_.length]);
         k++;
         abyte2[j2] = b1;
      }

      boolean flag = false;

      int l;
      for (int k1 = l = 0; k1 != this.spr_u201D_.length; k1 = ++l) {
         if (this.spr_u201D_[l] != abyte2[this.spr_u201D_.length + l]) {
            flag = true;
         }
      }

      if (flag) {
         throw new sprpjd(sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */(")[9[mR,I%\u001a:H\"T*"));
      }

      int l1 = l = 2 * this.spr_u201D_.length;

      while (true) {
         if (l1 == abyte2.length) {
            i2 = l;
            break;
         }

         if (abyte2[l] != 0) {
            i2 = l;
            break;
         }

         l1 = ++l;
      }

      if (i2 < abyte2.length - 1 && abyte2[l] == 1) {
         l++;
         abyte5 = new byte[abyte2.length - l];
         boolean flag1 = true;
         byte[] abyte4 = abyte5;
         System.arraycopy(abyte2, l, abyte4, 0, abyte4.length);
         return abyte4;
      } else {
         throw new sprpjd(new StringBuilder().insert(0, sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\\g\\3Ng\\aI3JaR}Z3")).append(l).toString());
      }
   }

   public sprh spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) throws sprpjd {
      return this.spr_u203C_ ? this.spr_u2591__u06E9_/* $VF was: spr░۩ */(abyte, i, j) : this.spr_u258F__u06E9_/* $VF was: spr▏۩ */(abyte, i, j);
   }

      public spryid(com.spire.presentation.packages.sprh arg0, com.spire.presentation.packages.sprlc arg1) {
      this((com.spire.presentation.packages.sprh)(arg0), (com.spire.presentation.packages.sprlc)(arg1), (byte[])(null));
      return;
   }


   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      int i = this.spr_u2031_.spr_u2507_/* $VF was: spr┇ */();
      return this.spr_u203C_ ? i - 1 - 2 * this.spr_u201D_.length : i;
   }

      public spryid(com.spire.presentation.packages.sprh arg0, com.spire.presentation.packages.sprlc arg1, byte[] arg2) {
      this((com.spire.presentation.packages.sprh)(arg0), (com.spire.presentation.packages.sprlc)(arg1), (com.spire.presentation.packages.sprlc)(arg1), (byte[])(arg2));
      return;
   }


      public spryid(com.spire.presentation.packages.sprh arg0, com.spire.presentation.packages.sprlc arg1, com.spire.presentation.packages.sprlc arg2, byte[] arg3) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u2020_ = arg2;
      int recoveredValue0 = ((com.spire.presentation.packages.sprlc)(arg1)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue1 = new byte[recoveredValue0];
      this.spr_u201D_ = recoveredValue1;
      ((com.spire.presentation.packages.sprlc)(arg1)).spr_u2504_();
      if (arg3 == null) {
         byte[] recoveredValue2 = ((com.spire.presentation.packages.spryid)(this)).spr_u201D_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprlc)(arg1)).spr_u257E_((byte[])(recoveredValue2), (int)(0));
         return;
      } else {
         int recoveredValue4 = arg3.length;
         ((com.spire.presentation.packages.sprlc)(arg1)).spr_u2449_((byte[])(arg3), (int)(0), (int)(recoveredValue4));
         byte[] recoveredValue5 = ((com.spire.presentation.packages.spryid)(this)).spr_u201D_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprlc)(arg1)).spr_u257E_((byte[])(recoveredValue5), (int)(0));
         return;
      }
   }


   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      int i = this.spr_u2031_.spr_u2502_/* $VF was: spr│ */();
      return this.spr_u203C_ ? i : i - 1 - 2 * this.spr_u201D_.length;
   }

   public byte[] spr_u2591__u06E9_/* $VF was: spr░۩ */(byte[] abyte, int i, int j) throws sprpjd {
      byte[] abyte4 = new byte[this.spr_u2507_/* $VF was: spr┇ */() + 1 + 2 * this.spr_u201D_.length];
      byte b0 = 1;
      byte[] abyte1 = abyte4;
      System.arraycopy(abyte, i, abyte1, abyte1.length - j, j);
      abyte1[abyte1.length - j - 1] = 1;
      System.arraycopy(this.spr_u201D_, 0, abyte1, this.spr_u201D_.length, this.spr_u201D_.length);
      abyte4 = new byte[this.spr_u201D_.length];
      byte[] abyte2 = abyte4;
      this.spr_u2026_.nextBytes(abyte2);
      byte[] abyte3 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte4, 0, abyte2.length, abyte1.length - this.spr_u201D_.length);

      int k;
      for (int l = k = this.spr_u201D_.length; l != abyte1.length; l = k) {
         int k1 = k;
         b0 = (byte)(abyte1[k] ^ abyte3[k - this.spr_u201D_.length]);
         k++;
         abyte1[k1] = b0;
      }

      System.arraycopy(abyte2, 0, abyte1, 0, this.spr_u201D_.length);
      abyte3 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte1, this.spr_u201D_.length, abyte1.length - this.spr_u201D_.length, this.spr_u201D_.length);

      for (int i1 = k = 0; i1 != this.spr_u201D_.length; i1 = k) {
         int j1 = k;
         b0 = (byte)(abyte1[k] ^ abyte3[k]);
         k++;
         abyte1[j1] = b0;
      }

      return this.spr_u2031_.spr_u250A_/* $VF was: spr┊ */(abyte1, 0, abyte1.length);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      spryid spryid;
      if (sprt instanceof spraed) {
         spraed spraed = (spraed)sprt;
         spryid = this;
         this.spr_u2026_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         spryid = this;
         this.spr_u2026_ = new SecureRandom();
      }

      spryid.spr_u2031_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
      this.spr_u203C_ = (boolean)i;
   }

   private byte[] spr_u258C__uFE34_(byte[] arg0, int arg1, int arg2, int arg3) {
      byte[] var10000 = new byte[arg3];
      boolean var10002 = true;
      byte[] var5 = var10000;
      byte[] var10001 = new byte[this.spr_u2020_.spr_u2522__uFEFF__u2014_()];
      int var10003 = 1;
      byte[] var6 = var10001;
      var10001 = new byte[4];
      var10003 = 1;
      byte[] var7 = var10001;
      int var8 = 0;
      this.spr_u2020_.spr_u2504_();

      for(int var9 = var8; var9 < arg3 / var6.length; var9 = var8) {
         this.spr_u253F__uFE34_(var8, var7);
         this.spr_u2020_.spr_u2449_(arg0, arg1, arg2);
         this.spr_u2020_.spr_u2449_(var7, 0, var7.length);
         this.spr_u2020_.spr_u257E_(var6, 0);
         var10003 = var8 * var6.length;
         ++var8;
         System.arraycopy(var6, 0, var5, var10003, var6.length);
      }

      if (var8 * var6.length < arg3) {
         this.spr_u253F__uFE34_(var8, var7);
         this.spr_u2020_.spr_u2449_(arg0, arg1, arg2);
         this.spr_u2020_.spr_u2449_(var7, 0, var7.length);
         this.spr_u2020_.spr_u257E_(var6, 0);
         System.arraycopy(var6, 0, var5, var8 * var6.length, var5.length - var8 * var6.length);
      }

      return var5;
   }


   private /* synthetic */ void spr_u253F__uFE34_(int value, byte[] bytes) {
      bytes[0] = (byte)(value >>> 24);
      bytes[1] = (byte)(value >>> 16);
      bytes[2] = (byte)(value >>> 8);
      bytes[3] = (byte)(value >>> 0);
   }
}
