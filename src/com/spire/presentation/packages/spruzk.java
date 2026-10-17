package com.spire.presentation.packages;

public class spruzk {
   private sprmr spr_u2020_ = null;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */())
         .append(sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013>z?"))
         .append(this.spr_u203C_ * 8)
         .toString();
   }

   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      if (i + this.spr_u203C_ > abyte.length) {
         throw new sprddl(sprqpaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("e0|+x~n+j8i,,*c1,-d1~*"));
      }

      if (j + this.spr_u203C_ > abyte1.length) {
         throw new sprwjl(sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012I\tL\bH]^\bZ\u001bY\u000f\u001c\tS\u0012\u001c\u000eT\u0012N\t"));
      }

      this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u201D_, 0);
      int k = 0;

      for (int l = k; l < this.spr_u203C_; l = k) {
         int i1 = j + k;
         byte b0 = (byte)(this.spr_u201D_[k] ^ abyte[i + k]);
         k++;
         abyte1[i1] = b0;
      }

      System.arraycopy(this.spr_u2026_, this.spr_u203C_, this.spr_u2026_, 0, this.spr_u2026_.length - this.spr_u203C_);
      System.arraycopy(abyte1, j, this.spr_u2026_, this.spr_u2026_.length - this.spr_u203C_, this.spr_u203C_);
      return this.spr_u203C_;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      System.arraycopy(this.spr_u2031_, 0, this.spr_u2026_, 0, this.spr_u2031_.length);
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u203C_;
   }

   public void spr_u00AE__u06E9_/* $VF was: spr®۩ */(byte[] abyte) {
      this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, abyte, 0);
   }

   public spruzk(sprmr sprmr, int i) {
      this.spr_u2020_ = sprmr;
      this.spr_u203C_ = i / 8;
      byte[] abyte2 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u2031_ = abyte2;
      byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }

   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpk;
         byte[] abyte;
         spruzk spruzk;
         if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u2031_.length) {
            System.arraycopy(abyte, 0, this.spr_u2031_, this.spr_u2031_.length - abyte.length, abyte.length);
            spruzk = this;
         } else {
            System.arraycopy(abyte, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
            spruzk = this;
         }

         spruzk.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk.spr_u25D1_/* $VF was: spr◑ */());
      } else {
         this.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      }
   }
}
