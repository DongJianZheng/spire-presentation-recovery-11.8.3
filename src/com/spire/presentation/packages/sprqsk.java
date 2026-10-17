package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprsrk;
import com.spire.presentation.packages.sprtig;
import com.spire.presentation.packages.spryrk;
import com.spire.presentation.packages.sprysb;
public class sprqsk extends sprsrk {
   private byte[] spr_u00AE_;
   private byte[] spr_u00A9_;
   private boolean spr_u2019_;
   private sprmr spr_u00B6_;
   private byte[] spr_u201C_;
   private int spr_u2018_;
   private final int spr_u2020_;
   private byte[] spr_u2026_;
   private boolean spr_u203C_ = false;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u2019_ = (boolean)i;
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpk;
         byte[] abyte;
         if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u2031_) {
            throw new IllegalArgumentException(
               sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u00140\u0014/\u00106\u00100U/U/\u00001\u0001b\u0017.\u001a!\u001e\u0011\u001c8\u0010bI\u007fU/")
            );
         }

         this.spr_u201D_ = abyte.length;
         this.spr_u2023__u2449_/* $VF was: spr‣⑉ */();
         this.spr_u00AE_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
         System.arraycopy(this.spr_u00AE_, 0, this.spr_u201C_, 0, this.spr_u00AE_.length);
         if (sprkpk.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u00B6_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk.spr_u25D1_/* $VF was: spr◑ */());
         }
      } else {
         this.spr_u00B6__u2447_/* $VF was: spr¶⑇ */();
         this.spr_u2023__u2449_/* $VF was: spr‣⑉ */();
         System.arraycopy(this.spr_u00AE_, 0, this.spr_u201C_, 0, this.spr_u00AE_.length);
         if (sprbj != null) {
            this.spr_u00B6_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
         }
      }

      this.spr_u203C_ = true;
   }

   public void spr_u2583__u2447_/* $VF was: spr▃⑇ */(byte[] abyte) {
      byte[] abyte1;
      System.arraycopy(abyte1 = spryrk.spr_u2030__u2449_/* $VF was: spr‰⑉ */(this.spr_u201C_, this.spr_u201D_ - this.spr_u2020_), 0, this.spr_u201C_, 0, abyte1.length);
      System.arraycopy(abyte, 0, this.spr_u201C_, abyte1.length, this.spr_u201D_ - abyte1.length);
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u257C_/* $VF was: spr╼ */(), abyte1, j);
      return this.spr_u257C_/* $VF was: spr╼ */();
   }

   public byte[] spr_u2046__u2449_/* $VF was: spr⁆⑉ */() {
      byte[] abyte;
      byte[] abyte2 = new byte[(abyte = spryrk.spr_u252F__u2447_/* $VF was: spr┯⑇ */(this.spr_u201C_, this.spr_u2031_)).length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u00B6_.spr_u2543_/* $VF was: spr╃ */(abyte, 0, abyte1, 0);
      return spryrk.spr_u252F__u2447_/* $VF was: spr┯⑇ */(abyte2, this.spr_u2020_);
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) {
      if (this.spr_u2018_ == 0) {
         this.spr_u2026_ = this.spr_u2046__u2449_/* $VF was: spr⁆⑉ */();
      }

      byte b0 = (byte)(this.spr_u2026_[this.spr_u2018_] ^ i);
      this.spr_u00A9_[this.spr_u2018_++] = (byte)(this.spr_u2019_ ? b0 : i);
      if (this.spr_u2018_ == this.spr_u257C_/* $VF was: spr╼ */()) {
         this.spr_u2018_ = 0;
         this.spr_u2583__u2447_/* $VF was: spr▃⑇ */(this.spr_u00A9_);
      }

      return b0;
   }

   public sprqsk(sprmr sprmr, int i) {
      super(sprmr);
      if (i >= 0 && i <= sprmr.spr_u257C_/* $VF was: spr╼ */() * 8) {
         this.spr_u2031_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u00B6_ = sprmr;
         this.spr_u2020_ = i / 8;
         byte[] abyte = new byte[this.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag = true;
         this.spr_u00A9_ = abyte;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprtig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013d1d.`7`1%!l7G/j n\u0010l9`ch6v7%!`cl-%1d-b&%s%\u007f%!l7G/j n\u0010l9`c9~%"))
               .append(sprmr.spr_u257C_/* $VF was: spr╼ */() * 8)
               .toString()
         );
      }
   }

   public sprqsk(sprmr sprmr) {
      this(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u00B6_.spr_u2589_/* $VF was: spr▉ */())
         .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u00013\u0000"))
         .append(this.spr_u2031_ * 8)
         .toString();
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2018_ = 0;
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u00A9_);
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2026_);
      if (this.spr_u203C_) {
         System.arraycopy(this.spr_u00AE_, 0, this.spr_u201C_, 0, this.spr_u00AE_.length);
         this.spr_u00B6_.spr_u2504_/* $VF was: spr┄ */();
      }
   }

   private /* synthetic */ void spr_u2023__u2449_() {
        sprqsk sprqsk2 = this;
        sprqsk2.spr_u201C_ = new byte[sprqsk2.spr_u201D_];
        sprqsk2.spr_u00AE_ = new byte[sprqsk2.spr_u201D_];
    }

   private void spr_u00B6__u2447_() {
      int recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = (2 * recoveredValue0);
      this.spr_u201D_ = recoveredValue1;
      return;
   }
}
