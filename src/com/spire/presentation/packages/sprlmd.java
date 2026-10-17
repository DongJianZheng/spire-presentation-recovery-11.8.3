package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprlmd implements sprcg {
   private SecureRandom spr_u201D_;
   private sprwmd spr_u2031_;

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      if (sprt instanceof spraed) {
         spraed spraed;
         if (!((spraed = (spraed)sprt).spr_u25D1_/* $VF was: spr◑ */() instanceof sprwmd)) {
            throw new IllegalArgumentException(
               sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ")x<N\u000eW\u0005X'^\u0015k\rI\rV\tO\tI\u001f\u001b\rI\t\u001b\u001e^\u001dN\u0005I\t_L]\u0003IL^\u0002X\u001eB\u001cO\u0005T\u0002\u0015"
               )
            );
         }

         this.spr_u2031_ = (sprwmd)spraed.spr_u25D1_/* $VF was: spr◑ */();
         this.spr_u201D_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         if (!(sprt instanceof sprwmd)) {
            throw new IllegalArgumentException(
               sprjqc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "(d=R\u000fK\u0004D&B\u0014w\fU\fJ\bS\bU\u001e\u0007\fU\b\u0007\u001fB\u001cR\u0004U\bCMA\u0002UMB\u0003D\u001f^\u001dS\u0004H\u0003\t"
               )
            );
         }

         this.spr_u2031_ = (sprwmd)sprt;
         this.spr_u201D_ = new SecureRandom();
      }
   }

   public spreb spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprelb();
   }

   @Override
   public sprrhd spr_u2326__uFEFF__u2014_/* $VF was: spr⌦﻿— */(sprrlb sprrlb) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(
            sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */(")x)W+Z\u0001Z\u0000~\u0002X\u001eB\u001cO\u0003ILU\u0003OLR\u0002R\u0018R\rW\u0005H\t_")
         );
      }

      sprqid sprqid;
      BigInteger biginteger = sprbhd.spr_u21C7__u21A1_/* $VF was: spr⇇↡ */((sprqid = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), this.spr_u201D_);
      spreb spreb = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();
      sprrlb[] asprrlb1 = new sprrlb[2];
      boolean flag = true;
      asprrlb1[0] = spreb.spr_u253C_/* $VF was: spr┼ */(sprqid.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger);
      asprrlb1[1] = this.spr_u2031_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger).spr_u2500__u203C_/* $VF was: spr─‼ */(sprrlb);
      sprrlb[] asprrlb = asprrlb1;
      sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u222B__u203C_/* $VF was: spr∫‼ */(asprrlb);
      return new sprrhd(asprrlb[0], asprrlb[1]);
   }
}
