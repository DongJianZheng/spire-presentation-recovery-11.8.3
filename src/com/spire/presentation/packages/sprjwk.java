package com.spire.presentation.packages;


import com.spire.presentation.packages.sprabaa;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprkuh;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprsrk;
public class sprjwk extends sprsrk {
   public static final int spr_u00AE_ = 16843012;
   public int spr_u00A9_;
   public boolean spr_u2019_ = true;
   private final int spr_u00B6_;
   private byte[] spr_u201C_;
   private byte[] spr_u2018_;
   private final sprmr spr_u2020_;
   public int spr_u2026_;
   public static final int spr_u203C_ = 16843009;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */()).append(sprkuh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001egrtc")).toString();
   }

   public sprjwk(sprmr sprmr) {
      super(sprmr);
      this.spr_u2020_ = sprmr;
      this.spr_u00B6_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      if (this.spr_u00B6_ != 8) {
         throw new IllegalArgumentException(sprabaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("D_WN#smpz<esq<5(#~jh#~os`w#\u007fjlkyqo"));
      }

      byte[] abyte2 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u2018_ = abyte2;
      byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u201C_ = abyte1;
      byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u2019_ = true;
      this.spr_u00A9_ = 0;
      this.spr_u2026_ = 0;
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpk;
         byte[] abyte;
         if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u2018_.length) {
            System.arraycopy(abyte, 0, this.spr_u2018_, this.spr_u2018_.length - abyte.length, abyte.length);

            int j;
            for (int k = j = 0; k < this.spr_u2018_.length - abyte.length; k = j) {
               this.spr_u2018_[j++] = 0;
            }
         } else {
            System.arraycopy(abyte, 0, this.spr_u2018_, 0, this.spr_u2018_.length);
         }

         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprkpk.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk.spr_u25D1_/* $VF was: spr◑ */());
            return;
         }
      } else {
         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprbj != null) {
            this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
         }
      }
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) {
      if (this.spr_u201D_ == 0) {
         if (this.spr_u2019_) {
            this.spr_u2019_ = false;
            this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201C_, 0, this.spr_u2031_, 0);
            this.spr_u00A9_ = this.spr_u258C__uFE3B_/* $VF was: spr▌︻ */(this.spr_u2031_, 0);
            this.spr_u2026_ = this.spr_u258C__uFE3B_/* $VF was: spr▌︻ */(this.spr_u2031_, 4);
         }

         this.spr_u00A9_ += 16843009;
         this.spr_u2026_ += 16843012;
         if (this.spr_u2026_ < 16843012 && this.spr_u2026_ > 0) {
            this.spr_u2026_++;
         }

         this.spr_u2517__uFE3C_/* $VF was: spr┗︼ */(this.spr_u00A9_, this.spr_u201C_, 0);
         this.spr_u2517__uFE3C_/* $VF was: spr┗︼ */(this.spr_u2026_, this.spr_u201C_, 4);
         this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201C_, 0, this.spr_u2031_, 0);
      }

      byte b0 = (byte)(this.spr_u2031_[this.spr_u201D_++] ^ i);
      if (this.spr_u201D_ == this.spr_u00B6_) {
         this.spr_u201D_ = 0;
         System.arraycopy(this.spr_u201C_, this.spr_u00B6_, this.spr_u201C_, 0, this.spr_u201C_.length - this.spr_u00B6_);
         System.arraycopy(this.spr_u2031_, 0, this.spr_u201C_, this.spr_u201C_.length - this.spr_u00B6_, this.spr_u00B6_);
      }

      return b0;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2019_ = true;
      this.spr_u00A9_ = 0;
      this.spr_u2026_ = 0;
      System.arraycopy(this.spr_u2018_, 0, this.spr_u201C_, 0, this.spr_u2018_.length);
      this.spr_u201D_ = 0;
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u00B6_;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u00B6_, abyte1, j);
      return this.spr_u00B6_;
   }



       private /* synthetic */ int spr_u258C__uFE3B_(byte[] arg0, int arg1) {
        return (arg0[arg1 + 3] << 24 & 0xFF000000) + (arg0[arg1 + 2] << 16 & 0xFF0000) + (arg0[arg1 + 1] << 8 & 0xFF00) + (arg0[arg1] & 0xFF);
    }

   private void spr_u2517__uFE3C_(int arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = (arg2 + 3);
      int recoveredValue1 = (arg0 >>> 24);
      byte recoveredValue2 = (byte)(recoveredValue1);
      arg1[recoveredValue0] = recoveredValue2;
      int recoveredValue4 = (arg2 + 2);
      int recoveredValue5 = (arg0 >>> 16);
      byte recoveredValue6 = (byte)(recoveredValue5);
      arg1[recoveredValue4] = recoveredValue6;
      int recoveredValue8 = (arg2 + 1);
      int recoveredValue9 = (arg0 >>> 8);
      byte recoveredValue10 = (byte)(recoveredValue9);
      arg1[recoveredValue8] = recoveredValue10;
      byte recoveredValue12 = (byte)(arg0);
      arg1[arg2] = recoveredValue12;
      return;
   }
}
