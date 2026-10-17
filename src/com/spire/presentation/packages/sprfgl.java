package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprfgl implements sprlr {
   private sprnzk spr_u201D_;
   private SecureRandom spr_u2031_;

   public sprfe spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprzph();
   }

   @Override
   public sprscl spr_u25CF__u2013_/* $VF was: spr●– */(sprscl sprscl) {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\nG,~\u0019|+e j\u0002l0];h'z/f;dig&}i`'`=`(e z,m"));
      }

      sprqxk sprqxk;
      BigInteger biginteger = (sprqxk = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      sprfe sprfe = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();
      BigInteger biginteger1 = sprjgl.spr_u21C7__u21A1_/* $VF was: spr⇇↡ */(biginteger, this.spr_u2031_);
      spreuh[] aspreuh1 = new spreuh[2];
      boolean flag = true;
      aspreuh1[0] = sprfe.spr_u2545__u2013_/* $VF was: spr╅– */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger1);
      aspreuh1[1] = this.spr_u201D_
         .spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()
         .spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger1)
         .spr_u201C__u233C_/* $VF was: spr“⌼ */(sprmvh.spr_u252A__u233B_/* $VF was: spr┪⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprscl.spr_u3181_()));
      spreuh[] aspreuh = aspreuh1;
      sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2120__u233B_/* $VF was: spr℠⌻ */(aspreuh);
      return new sprscl(aspreuh[0], aspreuh[1]);
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk;
         if (!((sprbgk = (sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */() instanceof sprnzk)) {
            throw new IllegalArgumentException(
               sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u001e\n(813>\u00118#\r;/;0?)?/)};/?}(8+(3/?9z;5/z3?*z-/?649}18#}./;3);5/7s")
            );
         }

         this.spr_u201D_ = (sprnzk)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
         this.spr_u2031_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         if (!(sprbj instanceof sprnzk)) {
            throw new IllegalArgumentException(sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fJ\u0019|+e j\u0002l0Y({(d,},{:)({,);l8| {,mio&{ig,~iy<k%`*)\"l0)={(g:o&{$'"));
         }

         this.spr_u201D_ = (sprnzk)sprbj;
         this.spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }
   }
}
