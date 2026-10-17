package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbql;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprjhk;
import com.spire.presentation.packages.sprjs;
import com.spire.presentation.packages.sprut;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprzcf;
public class sprgal implements sprjs {
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private sprgf spr_u2031_;

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      if (abyte.length - j < i) {
         throw new sprwjl(sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eF\u0015C\u0014GAQ\u0014U\u0007V\u0013\u0013\u0015\\\u000e\u0013\u0012^\u0000_\r"));
      }

      byte[] abyte3 = new byte[this.spr_u203C_];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      abyte3 = new byte[4];
      flag = true;
      byte[] abyte2 = abyte3;
      int k = 0;
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      if (j > this.spr_u203C_) {
         do {
            this.spr_u253F__uFE34_/* $VF was: spr┿︴ */(k, abyte2);
            this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
            this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
            this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
            int l = i + k * this.spr_u203C_;
            k++;
            System.arraycopy(abyte1, 0, abyte, l, this.spr_u203C_);
         } while (k < j / this.spr_u203C_);
      }

      if (k * this.spr_u203C_ < j) {
         this.spr_u253F__uFE34_/* $VF was: spr┿︴ */(k, abyte2);
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         System.arraycopy(abyte1, 0, abyte, i + k * this.spr_u203C_, j - k * this.spr_u203C_);
      }

      return j;
   }

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      if (!(sprut instanceof sprjhk)) {
         throw new IllegalArgumentException(sprbql.spr_u2156__u201C_/* $VF was: spr⅖“ */("jqa\u0016WWUWJSSSUE\u0007DBGR_USC\u0016AYU\u0016jqa\u0007`SISUWSYU"));
      }

      sprjhk sprjhk = (sprjhk)sprut;
      this.spr_u201D_ = sprjhk.spr_u222E__u2031_/* $VF was: spr∮‱ */();
   }

   public sprgal(sprgf sprgf) {
      this.spr_u2031_ = sprgf;
      this.spr_u203C_ = sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public sprgf spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_;
   }


   private /* synthetic */ void spr_u253F__uFE34_(int value, byte[] bytes) {
      bytes[0] = (byte)(value >>> 24);
      bytes[1] = (byte)(value >>> 16);
      bytes[2] = (byte)(value >>> 8);
      bytes[3] = (byte)(value >>> 0);
   }
}
