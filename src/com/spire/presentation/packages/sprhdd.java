package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprhdd implements spraf {
   private BigInteger spr_u201D_;
   private sprwmd spr_u2031_;

   public spreb spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprelb();
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      if (!(sprt instanceof sprwmd)) {
         throw new IllegalArgumentException(spremy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0012U$g=l2N4|\u0001d#d<`%`#vqd#`qw4t$l#`5%7j#%7l)`5%%w0k\"c>w<+"));
      }

      this.spr_u2031_ = (sprwmd)sprt;
   }

   @Override
   public BigInteger spr_u2508__uFEFF__u2014_/* $VF was: spr┈﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public sprrhd spr_u258A__uFEFF__u2014_/* $VF was: spr▊﻿— */(sprrhd sprrhd) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(sprloja.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0015x?F3Z\u0002L7P%X9L;\u001e8Q\"\u001e?P?J?_:W%[2"));
      }

      sprqid sprqid;
      BigInteger biginteger = (sprqid = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      spreb spreb = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();
      BigInteger biginteger1 = this.spr_u201D_.mod(biginteger);
      sprrlb[] asprrlb1 = new sprrlb[2];
      boolean flag = true;
      asprrlb1[0] = spreb.spr_u253C_/* $VF was: spr┼ */(sprqid.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger1)
         .spr_u2500__u203C_/* $VF was: spr─‼ */(sprrhd.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      asprrlb1[1] = this.spr_u2031_.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger1).spr_u2500__u203C_/* $VF was: spr─‼ */(sprrhd.spr_u3181_());
      sprrlb[] asprrlb = asprrlb1;
      sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u222B__u203C_/* $VF was: spr∫‼ */(asprrlb);
      return new sprrhd(asprrlb[0], asprrlb[1]);
   }

   public sprhdd(BigInteger biginteger) {
      this.spr_u201D_ = biginteger;
   }
}
