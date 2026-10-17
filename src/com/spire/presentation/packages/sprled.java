package com.spire.presentation.packages;


import com.spire.presentation.packages.sprchd;
import com.spire.presentation.packages.sprdsh;
import com.spire.presentation.packages.sprel;
import com.spire.presentation.packages.sprib;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.spruyda;
public class sprled implements sprib {
   private int spr_u203C_;
   private sprlc spr_u201D_;
   private byte[] spr_u2031_;

   public sprlc spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u201D_;
   }

   public sprled(sprlc sprlc) {
      this.spr_u201D_ = sprlc;
      this.spr_u203C_ = sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   @Override
   public void spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprel sprel) {
      if (!(sprel instanceof sprchd)) {
         throw new IllegalArgumentException(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("EhN\u000fxNzNeJ|Jz\\(]m^}FzJl\u000fn@z\u000fEhN\u001eOJfJzN|@z"));
      }

      sprchd sprchd = (sprchd)sprel;
      this.spr_u2031_ = sprchd.spr_u222E__u2031_/* $VF was: spr∮‱ */();
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprjkd, IllegalArgumentException {
      if (abyte.length - j < i) {
         throw new sprjkd(sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("L4W1V5\u0003#V'E$QaW.LaP,B-O"));
      }

      byte[] abyte3 = new byte[this.spr_u203C_];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      abyte3 = new byte[4];
      flag = true;
      byte[] abyte2 = abyte3;
      int k = 0;
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      if (j > this.spr_u203C_) {
         do {
            this.spr_u253F__uFE34_/* $VF was: spr┿︴ */(k, abyte2);
            this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
            this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
            this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
            int l = i + k * this.spr_u203C_;
            k++;
            System.arraycopy(abyte1, 0, abyte, l, this.spr_u203C_);
         } while (k < j / this.spr_u203C_);
      }

      if (k * this.spr_u203C_ < j) {
         this.spr_u253F__uFE34_/* $VF was: spr┿︴ */(k, abyte2);
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
         this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         System.arraycopy(abyte1, 0, abyte, i + k * this.spr_u203C_, j - k * this.spr_u203C_);
      }

      return j;
   }


   private /* synthetic */ void spr_u253F__uFE34_(int value, byte[] bytes) {
      bytes[0] = (byte)(value >>> 24);
      bytes[1] = (byte)(value >>> 16);
      bytes[2] = (byte)(value >>> 8);
      bytes[3] = (byte)(value >>> 0);
   }
}
