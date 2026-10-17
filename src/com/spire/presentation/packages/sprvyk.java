package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprnkea;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprsrk;
import com.spire.presentation.packages.spryez;
import com.spire.presentation.packages.spryrk;
public class sprvyk extends sprsrk {
   private int spr_u00B6_;
   private int spr_u201C_;
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private boolean spr_u2026_ = false;
   private int spr_u203C_;
   private sprmr spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */()).append(sprnkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("+=B0")).toString();
   }

   public sprvyk(sprmr sprmr) {
      super(sprmr);
      this.spr_u203C_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      this.spr_u201D_ = sprmr;
      byte[] abyte = new byte[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2018_ = abyte;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u2026_) {
         System.arraycopy(this.spr_u2020_, 0, this.spr_u2031_, 0, this.spr_u2020_.length);
         sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2018_);
         this.spr_u00B6_ = 0;
         this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      }
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u203C_, abyte1, j);
      return this.spr_u203C_;
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) {
      if (this.spr_u00B6_ == 0) {
         this.spr_u25A6__u2447_/* $VF was: spr▦⑇ */();
      }

      byte b0 = (byte)(this.spr_u2018_[this.spr_u00B6_] ^ i);
      this.spr_u00B6_++;
      if (this.spr_u00B6_ == this.spr_u257C_/* $VF was: spr╼ */()) {
         this.spr_u00B6_ = 0;
         this.spr_u21C7__u2447_/* $VF was: spr⇇⑇ */();
      }

      return b0;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpk;
         byte[] abyte;
         if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u203C_) {
            throw new IllegalArgumentException(spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\\f\\yX`Xf\u001dy\u001dyHgI4_xRwVGTnX4\u0001)\u001dy"));
         }

         this.spr_u201C_ = abyte.length;
         this.spr_u2023__u2449_/* $VF was: spr‣⑉ */();
         this.spr_u2020_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
         System.arraycopy(this.spr_u2020_, 0, this.spr_u2031_, 0, this.spr_u2020_.length);
         if (sprkpk.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk.spr_u25D1_/* $VF was: spr◑ */());
         }
      } else {
         this.spr_u00B6__u2447_/* $VF was: spr¶⑇ */();
         this.spr_u2023__u2449_/* $VF was: spr‣⑉ */();
         System.arraycopy(this.spr_u2020_, 0, this.spr_u2031_, 0, this.spr_u2020_.length);
         if (sprbj != null) {
            this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
         }
      }

      this.spr_u2026_ = true;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u203C_;
   }

   private /* synthetic */ void spr_u2023__u2449_() {
        sprvyk sprvyk2 = this;
        sprvyk2.spr_u2031_ = new byte[sprvyk2.spr_u201C_];
        sprvyk2.spr_u2020_ = new byte[sprvyk2.spr_u201C_];
    }

   private void spr_u25A6__u2447_() {
      byte[] recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = this.spr_u203C_;
      byte[] recoveredValue2 = com.spire.presentation.packages.spryrk.spr_u252F__u2447_((byte[])(recoveredValue0), (int)(recoveredValue1));
      byte[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprmr recoveredValue4 = this.spr_u201D_;
      byte[] recoveredValue5 = this.spr_u2018_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprmr)(recoveredValue4)).spr_u2543_((byte[])(recoveredValue3), (int)(0), (byte[])(recoveredValue5), (int)(0));
      return;
   }

   private void spr_u21C7__u2447_() {
      byte[] recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = this.spr_u201C_;
      int recoveredValue2 = this.spr_u203C_;
      int recoveredValue3 = (recoveredValue1 - recoveredValue2);
      byte[] recoveredValue4 = com.spire.presentation.packages.spryrk.spr_u2030__u2449_((byte[])(recoveredValue0), (int)(recoveredValue3));
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = this.spr_u2031_;
      int recoveredValue7 = recoveredValue5.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue6), (int)(0), (int)(recoveredValue7));
      byte[] recoveredValue9 = this.spr_u2018_;
      byte[] recoveredValue10 = this.spr_u2031_;
      int recoveredValue11 = recoveredValue5.length;
      int recoveredValue12 = this.spr_u201C_;
      int recoveredValue13 = recoveredValue5.length;
      int recoveredValue14 = (recoveredValue12 - recoveredValue13);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(recoveredValue10), (int)(recoveredValue11), (int)(recoveredValue14));
      return;
   }

   private void spr_u00B6__u2447_() {
      int recoveredValue0 = this.spr_u203C_;
      int recoveredValue1 = (2 * recoveredValue0);
      this.spr_u201C_ = recoveredValue1;
      return;
   }
}
