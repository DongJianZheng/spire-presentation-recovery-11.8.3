package com.spire.presentation.packages;


import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprjs;
import com.spire.presentation.packages.sprnvz;
import com.spire.presentation.packages.sprook;
import com.spire.presentation.packages.sprut;
import com.spire.presentation.packages.sprwgo;
import com.spire.presentation.packages.sprwjl;
public class sprlll implements sprjs {
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private sprgf spr_u2031_;

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      if (sprut instanceof sprook) {
         sprook sprookx;
         sprook sprookx__local13_17 = sprookx = (sprook)sprut;
         this.spr_u2026_ = sprookx__local13_17.spr_u2339__uFE3B_/* $VF was: spr⌹︻ */();
         this.spr_u201D_ = sprookx__local13_17.spr_u252A_/* $VF was: spr┪ */();
      } else {
         throw new IllegalArgumentException(sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("IYD=r|p|oxvxpn\"oglwtpxf=drp=exlxp|vrp"));
      }
   }

   public sprlll(sprgf sprgf) {
      this.spr_u2031_ = sprgf;
      this.spr_u203C_ = sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public sprgf spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      if (j <= 0) {
         throw new IllegalArgumentException(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"$ a#4=5n#+apa~"));
      }

      if (abyte.length - j < i) {
         throw new sprwjl(sprwgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("mhvmwi\"\u007fw{dxp=vrm=qpcqn"));
      }

      byte[] abyte3 = new byte[this.spr_u203C_];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      abyte3 = new byte[4];
      flag = true;
      byte[] abyte2 = abyte3;
      int k = 1;
      int l = 0;
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      if (j > this.spr_u203C_) {
         do {
            this.spr_u253F__uFE34_/* $VF was: spr┿︴ */(k, abyte2);
            this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
            this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_, 0, this.spr_u2026_.length);
            this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
            this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
            System.arraycopy(abyte1, 0, abyte, i + l, this.spr_u203C_);
            l += this.spr_u203C_;
         } while (k++ < j / this.spr_u203C_);
      }

      if (l < j) {
         this.spr_u253F__uFE34_/* $VF was: spr┿︴ */(k, abyte2);
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_, 0, this.spr_u2026_.length);
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
         this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         System.arraycopy(abyte1, 0, abyte, i + l, j - l);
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
