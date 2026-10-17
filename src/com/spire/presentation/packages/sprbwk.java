package com.spire.presentation.packages;

public class sprbwk extends sprsrk {
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private final int spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private final sprmr spr_u2031_;

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2026_;
   }

   public sprbwk(sprmr sprmr, int i) {
      super(sprmr);
      if (i <= sprmr.spr_u257C_/* $VF was: spr╼ */() * 8 && i >= 8 && i % 8 == 0) {
         this.spr_u2031_ = sprmr;
         this.spr_u2026_ = i / 8;
         byte[] abyte2 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag2 = true;
         this.spr_u2020_ = abyte2;
         byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag1 = true;
         this.spr_u203C_ = abyte1;
         byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag = true;
         this.spr_u2018_ = abyte;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u0017\f"))
               .append(i)
               .append(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\b\u0003\u0012L\u0015\u0019\u0016\u001c\t\u001e\u0012\t\u0002"))
               .toString()
         );
      }
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u2026_, abyte1, j);
      return this.spr_u2026_;
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) throws sprddl, IllegalStateException {
      if (this.spr_u201D_ == 0) {
         this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u203C_, 0, this.spr_u2018_, 0);
      }

      byte b0 = (byte)(this.spr_u2018_[this.spr_u201D_++] ^ i);
      if (this.spr_u201D_ == this.spr_u2026_) {
         this.spr_u201D_ = 0;
         System.arraycopy(this.spr_u203C_, this.spr_u2026_, this.spr_u203C_, 0, this.spr_u203C_.length - this.spr_u2026_);
         System.arraycopy(this.spr_u2018_, 0, this.spr_u203C_, this.spr_u203C_.length - this.spr_u2026_, this.spr_u2026_);
      }

      return b0;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      System.arraycopy(this.spr_u2020_, 0, this.spr_u203C_, 0, this.spr_u2020_.length);
      this.spr_u201D_ = 0;
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpk;
         byte[] abyte;
         if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u2020_.length) {
            System.arraycopy(abyte, 0, this.spr_u2020_, this.spr_u2020_.length - abyte.length, abyte.length);

            int j;
            for (int k = j = 0; k < this.spr_u2020_.length - abyte.length; k = j) {
               this.spr_u2020_[j++] = 0;
            }
         } else {
            System.arraycopy(abyte, 0, this.spr_u2020_, 0, this.spr_u2020_.length);
         }

         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprkpk.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk.spr_u25D1_/* $VF was: spr◑ */());
            return;
         }
      } else {
         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprbj != null) {
            this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
         }
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */())
         .append(sprjjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u0001\u0017\f"))
         .append(this.spr_u2026_ * 8)
         .toString();
   }
}
