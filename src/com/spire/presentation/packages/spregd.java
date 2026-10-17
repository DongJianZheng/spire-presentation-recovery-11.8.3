package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class spregd implements sprrm {
   private SecureRandom spr_u201D_;
   private sprwmd spr_u2031_;

   public spreb spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprelb();
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      if (sprt instanceof spraed) {
         spraed spraed;
         if (!((spraed = (spraed)sprt).spr_u25D1_/* $VF was: spr◑ */() instanceof sprwmd)) {
            throw new IllegalArgumentException(
               sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "4\u0005!3\u0013*\u0018%:#\b\u0016\u00104\u0010+\u00142\u00144\u0002f\u00104\u0014f\u0003#\u00003\u00184\u0014\"Q \u001e4Q(\u00141Q6\u0004$\u001d/\u0012f\u001a#\bf\u00054\u0010(\u0002 \u001e4\u001ch"
               )
            );
         }

         this.spr_u2031_ = (sprwmd)spraed.spr_u25D1_/* $VF was: spr◑ */();
         this.spr_u201D_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         if (!(sprt instanceof sprwmd)) {
            throw new IllegalArgumentException(
               sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("SzFLtU\u007fZ]\\oiwKwTsMsKe\u0019wKs\u0019d\\gL\u007fKs]6_yK6WsN6Ic[zPu\u0019}\\o\u0019bKwWe_yK{\u0017")
            );
         }

         this.spr_u2031_ = (sprwmd)sprt;
         this.spr_u201D_ = new SecureRandom();
      }
   }

   @Override
   public sprrhd spr_u258A__uFEFF__u2014_/* $VF was: spr▊﻿— */(sprrhd sprrhd) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(
            sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u00032\b\u00141!3\u0013*\u0018%:#\b\u0012\u0003'\u001f5\u0017)\u0003+Q(\u001e2Q/\u001f/\u0005/\u0010*\u00185\u0014\""
            )
         );
      }

      sprqid sprqid;
      BigInteger biginteger = (sprqid = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      spreb spreb = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();
      BigInteger biginteger1 = sprbhd.spr_u21C7__u21A1_/* $VF was: spr⇇↡ */(biginteger, this.spr_u201D_);
      sprrlb[] asprrlb1 = new sprrlb[2];
      boolean flag = true;
      asprrlb1[0] = spreb.spr_u253C_/* $VF was: spr┼ */(sprqid.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger1);
      asprrlb1[1] = this.spr_u2031_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger1).spr_u2500__u203C_/* $VF was: spr─‼ */(sprrhd.spr_u3181_());
      sprrlb[] asprrlb = asprrlb1;
      sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u222B__u203C_/* $VF was: spr∫‼ */(asprrlb);
      return new sprrhd(asprrlb[0], asprrlb[1]);
   }
}
