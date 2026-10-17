package com.spire.presentation.packages;

public class sprjez extends sprrys {
   public static final int spr_u201D_ = 4014;

   public sprjez() {
      this.spr_u2026_ = 4014;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4014;
   }

   public sprjez(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u2242__u2588_/* $VF was: spr≂█ */(long i, short j) {
      int k = 0;
      j = (short)(j & 65520);

      for (int l = k; l < this.spr_u2031_.size(); l = ++k) {
         sprhfz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.get(k), sprhfz.class)) != null) {
            if (a.spr_u25A1__u2541_/* $VF was: spr□╁ */() == i && (a.spr_u232C__u2527_/* $VF was: spr⌬┧ */() & '\ufff0') == j) {
               if (k < this.spr_u2031_.size() - 1) {
                  this.spr_u2031_.remove(k + 1);
               }

               this.spr_u2031_.remove(k);
               return;
            }

            k++;
         }
      }
   }

   public spridz spr_u257F__u2590_/* $VF was: spr╿▐ */(long i, short j, sprszaa sprszaa) {
      j = (short)(j & 65520);
      spridz a;
      if ((a = this.spr_u2518__u2587_/* $VF was: spr┘▇ */(i, (short)j)) != null) {
         return a;
      }

      spridz spridzx = a = new spridz();
      this.spr_u2589__u258F_/* $VF was: spr▉▏ */(i, (short)j, sprszaa, a);
      return spridzx;
   }

   public void spr_u2589__u258F_/* $VF was: spr▉▏ */(long i, short j, sprszaa sprszaa, spridz spridz) {
      if (this.spr_u2518__u2587_/* $VF was: spr┘▇ */(i, (short)j) != null) {
         this.spr_u2242__u2588_/* $VF was: spr≂█ */(i, (short)j);
      }

      sprhfz a = new sprhfz();
      a.spr_u2019_ = this.spr_u2019_;
      a.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)j);
      a.spr_u3180__u2542_/* $VF was: sprㆀ╂ */(i);
      a.spr_u2158__u258F_/* $VF was: spr⅘▏ */(sprszaa);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, a);
      spridz.spr_u2019_ = this.spr_u2019_;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, spridz);
   }

   public spridz spr_u2518__u2587_/* $VF was: spr┘▇ */(long i, short j) {
      int k = 0;
      j = (short)(j & 65520);

      for (int l = k; l < this.spr_u2031_.size(); l = ++k) {
         sprhfz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.get(k), sprhfz.class)) != null) {
            if (a.spr_u25A1__u2541_/* $VF was: spr□╁ */() == i && (a.spr_u232C__u2527_/* $VF was: spr⌬┧ */() & '\ufff0') == j && k < this.spr_u2031_.size() - 1) {
               return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.get(k + 1), spridz.class);
            }

            k++;
         }
      }

      return null;
   }
}
