package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprsgl implements sprcv {
   private SecureRandom spr_u203C_;
   private BigInteger spr_u201D_;
   private sprnzk spr_u2031_;

   @Override
   public BigInteger spr_u2508__uFEFF__u2014_/* $VF was: spr┈﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public sprscl spr_u25CF__u2013_/* $VF was: spr●– */(sprscl sprscl) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(
            sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0\u0001;'\u0002\u0010\u0014,\u0011-\u0018,\u00101\u0006\u0016\u0007#\u001b1\u0013-\u0007/U,\u001a6U+\u001b+\u0001+\u0014.\u001c1\u0010&"
            )
         );
      }

      sprqxk sprqxk;
      BigInteger biginteger = (sprqxk = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      sprfe sprfe = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();
      BigInteger biginteger1 = sprjgl.spr_u21C7__u21A1_/* $VF was: spr⇇↡ */(biginteger, this.spr_u203C_);
      spreuh[] aspreuh1 = new spreuh[2];
      boolean flag = true;
      aspreuh1[0] = sprfe.spr_u2545__u2013_/* $VF was: spr╅– */(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */(), biginteger1)
         .spr_u201C__u233C_/* $VF was: spr“⌼ */(sprmvh.spr_u252A__u233B_/* $VF was: spr┪⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprscl.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()));
      aspreuh1[1] = this.spr_u2031_
         .spr_u322C__u20DD_/* $VF was: spr㈬⃝ */()
         .spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger1)
         .spr_u201C__u233C_/* $VF was: spr“⌼ */(sprmvh.spr_u252A__u233B_/* $VF was: spr┪⌻ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprscl.spr_u3181_()));
      spreuh[] aspreuh = aspreuh1;
      sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2120__u233B_/* $VF was: spr℠⌻ */(aspreuh);
      this.spr_u201D_ = biginteger1;
      return new sprscl(aspreuh[0], aspreuh[1]);
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk;
         if (!((sprbgk = (sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */() instanceof sprnzk)) {
            throw new IllegalArgumentException(sprvrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\\Sjasj|HzzObmbrfkfmp?bmf?qzrjjmf{#ylm#qfh#mbqgpnqflp?wmbqpylmn1"));
         }

         this.spr_u2031_ = (sprnzk)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
         this.spr_u203C_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         if (!(sprbj instanceof sprnzk)) {
            throw new IllegalArgumentException(
               sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "0\u0001%7\u0017.\u001c!>'\f\u0012\u00140\u0014/\u00106\u00100\u0006b\u00140\u0010b\u0007'\u00047\u001c0\u0010&U$\u001a0U,\u00105U0\u0014,\u0011-\u0018,\u00101\u0006b\u00010\u0014,\u0006$\u001a0\u0018l"
               )
            );
         }

         this.spr_u2031_ = (sprnzk)sprbj;
         this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }
   }

   public sprfe spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprzph();
   }
}
