package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprbbl implements sprwn {
   private sprkik spr_u2026_;
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(1L);
   private SecureRandom spr_u201D_;
   private sprdzk spr_u2031_ = new sprdzk();

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk = (sprbgk)sprbj;
         this.spr_u2026_ = (sprkik)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
         if (this.spr_u2026_ instanceof sprkhk) {
            this.spr_u201D_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         } else {
            this.spr_u201D_ = null;
         }
      } else {
         this.spr_u2026_ = (sprkik)sprbj;
         if (this.spr_u2026_ instanceof sprkhk) {
            this.spr_u201D_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         } else {
            this.spr_u201D_ = null;
         }
      }
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u2031_.spr_u2502_/* $VF was: spr│ */();
   }

   @Override
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) {
      if (this.spr_u2026_ == null) {
         throw new IllegalStateException(sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("3} \u000e\u0004@\u0006G\u000fKA@\u000eZAG\u000fG\u0015G\u0000B\b]\u0004J"));
      }

      BigInteger biginteger = this.spr_u2031_.spr_u2592__uFE3B_/* $VF was: spr▒︻ */(abyte, i, j);
      BigInteger biginteger1;
      if (this.spr_u2026_ instanceof sprkhk) {
         sprkhk sprkhk;
         BigInteger biginteger2;
         if ((biginteger2 = (sprkhk = (sprkhk)this.spr_u2026_).spr_u2157__uFE34_/* $VF was: spr⅗︴ */()) != null) {
            BigInteger biginteger3 = sprkhk.spr_u2542__uFE3B_/* $VF was: spr╂︻ */();
            BigInteger biginteger4;
            BigInteger biginteger5 = (biginteger4 = sprhdf.spr_u2109__u201D_/* $VF was: spr℉” */(spr_u203C_, biginteger3.subtract(spr_u203C_), this.spr_u201D_))
               .modPow(biginteger2, biginteger3)
               .multiply(biginteger)
               .mod(biginteger3);
            BigInteger biginteger6 = this.spr_u2031_.spr_u2247__uFE3C_/* $VF was: spr≇︼ */(biginteger5);
            BigInteger biginteger7 = sprhdf.spr_u2502__u222C_/* $VF was: spr│∬ */(biginteger3, biginteger4);
            biginteger1 = biginteger6.multiply(biginteger7).mod(biginteger3);
            if (!biginteger.equals(biginteger1.modPow(biginteger2, biginteger3))) {
               throw new IllegalStateException(
                  spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0000.\u0013]7\u00135\u0014<\u0018r\u001b3\b>\t+]6\u00181\u000f+\r&\u0014=\u0013}\u000e;\u001a<\u0014<\u001ar\u00197\t7\u001e&\u00186"
                  )
               );
            }
         } else {
            biginteger1 = this.spr_u2031_.spr_u2247__uFE3C_/* $VF was: spr≇︼ */(biginteger);
         }
      } else {
         biginteger1 = this.spr_u2031_.spr_u2247__uFE3C_/* $VF was: spr≇︼ */(biginteger);
      }

      return this.spr_u2031_.spr_u322E__u20DE__uFE3C_/* $VF was: spr㈮⃞︼ */(biginteger1);
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u2031_.spr_u2507_/* $VF was: spr┇ */();
   }
}
