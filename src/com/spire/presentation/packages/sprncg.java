package com.spire.presentation.packages;

public abstract class sprncg {
   public final int spr_u2021_;
   public final int spr_u2022_;
   public final int spr_u00AE_;
   public final int spr_u00A9_;
   public final int spr_u2019_;
   public final int spr_u00B6_;
   public final int spr_u201C_;
   public final int spr_u2018_;
   public final int spr_u2020_;
   public final boolean spr_u2026_;
   public final int spr_u203C_;
   public final int spr_u201D_;
   public final int spr_u2031_;

   public abstract void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte);

   public abstract byte[] spr_u232B__u2242_/* $VF was: spr⌫≂ */(byte[] abyte, sprydg sprydg, byte[] abyte1);

   public abstract sprcwf spr_u258E__u2242_/* $VF was: spr▎≂ */(byte[] abyte, byte[] abyte1, byte[] abyte2, byte[] abyte3);

   public abstract byte[] spr_u2511__u2243_/* $VF was: spr┑≃ */(byte[] abyte, byte[] abyte1, sprydg sprydg);

   public abstract byte[] spr_u2521__u2243_/* $VF was: spr┡≃ */(byte[] abyte, sprydg sprydg, byte[] abyte1, byte[] abyte2);

   public abstract byte[] spr_u00A7__u2243_/* $VF was: spr§≃ */(byte[] abyte, byte[] abyte1, byte[] abyte2);

   public sprncg(boolean i, int j, int k, int l, int i1, int j1, int k1) {
      this.spr_u00B6_ = j;
      sprncg sprncg;
      if (k == 16) {
         this.spr_u201D_ = 4;
         this.spr_u2031_ = 8 * this.spr_u00B6_ / this.spr_u201D_;
         if (this.spr_u00B6_ <= 8) {
            sprncg = this;
            this.spr_u2021_ = 2;
         } else if (this.spr_u00B6_ <= 136) {
            sprncg = this;
            this.spr_u2021_ = 3;
         } else {
            if (this.spr_u00B6_ > 256) {
               throw new IllegalArgumentException(
                  sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     ";S6\\7FxB*W;]5B-F=\u0012\u000bb\u0000m\u000f}\fa\u0007~\u001d|j\u0012>]*\u00126\u00127G,A1V=\u0012#\u0000t\u0012v\u001ct\u0012j\u0007nO"
                  )
               );
            }

            sprncg = this;
            this.spr_u2021_ = 4;
         }
      } else {
         if (k != 256) {
            throw new IllegalArgumentException(sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("/],A\u0007ExS+A-_=Vx\u0003n\u00127@x\u0000m\u0004"));
         }

         this.spr_u201D_ = 8;
         this.spr_u2031_ = 8 * this.spr_u00B6_ / this.spr_u201D_;
         if (this.spr_u00B6_ <= 1) {
            sprncg = this;
            this.spr_u2021_ = 1;
         } else {
            if (this.spr_u00B6_ > 256) {
               throw new IllegalArgumentException(
                  sprvzaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "yTt[uA:EhPyZwEoA\u007f\u0015IeBjMzNfEy_{(\u0015|Zh\u0015t\u0015u@nFsQ\u007f\u0015a\u00076\u00154\u001b6\u0015(\u0000,H"
                  )
               );
            }

            sprncg = this;
            this.spr_u2021_ = 2;
         }
      }

      this.spr_u201C_ = k;
      this.spr_u203C_ = this.spr_u2031_ + this.spr_u2021_;
      this.spr_u2026_ = (boolean)i;
      this.spr_u2020_ = l;
      this.spr_u00AE_ = i1;
      this.spr_u2019_ = j1;
      this.spr_u2018_ = k1;
      this.spr_u2022_ = k1 / l;
      this.spr_u00A9_ = 1 << i1;
   }

   public abstract byte[] spr_u2500__u2242_/* $VF was: spr─≂ */(byte[] abyte, sprydg sprydg, byte[] abyte1);
}
