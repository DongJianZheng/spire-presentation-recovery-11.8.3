package com.spire.presentation.packages;

public class sprjeea {
   public final sprfmea spr_u2031_;

   private byte spr_u203C_;
   private sprvna spr_u201D_;

   public sprvna spr_u2579__u2512_/* $VF was: spr╹┒ */() {
      return this.spr_u201D_;
   }

   public sprjeea(sprfmea sprfmea, byte i, sprvna sprvna) {
      this.spr_u2031_ = sprfmea;
      this.spr_u203C_ = (byte)i;
      this.spr_u201D_ = sprvna;
   }

   public sprjeea spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */() {
      if (this.spr_u201D_ != null) {
         short short2 = 2;
         this.spr_u203C_ = 1;
         short short1 = 2;

         while (short2 < this.spr_u201D_.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */()) {
            short2 = short1 <<= 1;
            this.spr_u203C_++;
         }

         if ((this.spr_u203C_ & 255) > 8) {
            this.spr_u203C_ = 8;
            short1 = 256;
         }

         if (short1 != this.spr_u201D_.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */()) {
            int[] aint = this.spr_u201D_.spr_u2557__u2019_/* $VF was: spr╗’ */();
            int[] aint1;
            int i = Math.min((aint1 = sprsmfa.spr_u2516__u201D__uFEFF__u2014_/* $VF was: spr┖”﻿— */(short1)).length, aint.length);
            System.arraycopy(aint, 0, aint1, 0, i);
            this.spr_u201D_ = new spriofa(aint1);
         }

         if ((this.spr_u203C_ & 255) < 2) {
            this.spr_u203C_ = 2;
         }
      }

      return this;
   }

   public byte spr_u25CF__u203B_/* $VF was: spr●※ */() {
      return this.spr_u203C_;
   }
}
