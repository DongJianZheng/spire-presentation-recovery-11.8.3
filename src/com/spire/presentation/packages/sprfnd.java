package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprfnd implements spraf {
   private sprwmd spr_u203C_;
   private SecureRandom spr_u201D_;
   private BigInteger spr_u2031_;

   public spreb spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprelb();
   }

   @Override
   public sprrhd spr_u258A__uFEFF__u2014_/* $VF was: spr▊﻿— */(sprrhd sprrhd) {
      if (this.spr_u203C_ == null) {
         throw new IllegalStateException(
            sprmuda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "4d?B\u0006u\u0010I\u0015H\u001cI\u0014T\u0002s\u0003F\u001fT\u0017H\u0003JQI\u001eSQN\u001fN\u0005N\u0010K\u0018T\u0014C"
            )
         );
      }

      sprqid sprqid;
      BigInteger biginteger = (sprqid = this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      spreb spreb = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();
      BigInteger biginteger1 = sprbhd.spr_u21C7__u21A1_/* $VF was: spr⇇↡ */(biginteger, this.spr_u201D_);
      sprrlb[] asprrlb1 = new sprrlb[2];
      boolean flag = true;
      asprrlb1[0] = spreb.spr_u253C_/* $VF was: spr┼ */(sprqid.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger1)
         .spr_u2500__u203C_/* $VF was: spr─‼ */(sprrhd.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      asprrlb1[1] = this.spr_u203C_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger1).spr_u2500__u203C_/* $VF was: spr─‼ */(sprrhd.spr_u3181_());
      sprrlb[] asprrlb = asprrlb1;
      sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u222B__u203C_/* $VF was: spr∫‼ */(asprrlb);
      this.spr_u2031_ = biginteger1;
      return new sprrhd(asprrlb[0], asprrlb[1]);
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      if (sprt instanceof spraed) {
         spraed spraed;
         if (!((spraed = (spraed)sprt).spr_u25D1_/* $VF was: spr◑ */() instanceof sprwmd)) {
            throw new IllegalArgumentException(
               sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003A\u0016w$n/a\rg?R'p'o#v#p5\"'p#\"4g7w/p#ffd)pfl#ufp'l\"m+l#q5\"2p'l5d)p+,")
            );
         }

         this.spr_u203C_ = (sprwmd)spraed.spr_u25D1_/* $VF was: spr◑ */();
         this.spr_u201D_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         if (!(sprt instanceof sprwmd)) {
            throw new IllegalArgumentException(
               sprmuda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "4d!R\u0013K\u0018D:B\bw\u0010U\u0010J\u0014S\u0014U\u0002\u0007\u0010U\u0014\u0007\u0003B\u0000R\u0018U\u0014CQA\u001eUQI\u0014PQU\u0010I\u0015H\u001cI\u0014T\u0002\u0007\u0005U\u0010I\u0002A\u001eU\u001c\t"
               )
            );
         }

         this.spr_u203C_ = (sprwmd)sprt;
         this.spr_u201D_ = new SecureRandom();
      }
   }

   @Override
   public BigInteger spr_u2508__uFEFF__u2014_/* $VF was: spr┈﻿— */() {
      return this.spr_u2031_;
   }
}
