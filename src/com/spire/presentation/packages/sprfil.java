package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfil implements sprcv {
   private BigInteger spr_u201D_;
   private sprnzk spr_u2031_;

   public sprfe spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprzph();
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      if (!(sprbj instanceof sprnzk)) {
         throw new IllegalArgumentException(
            sprfma.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\fm:_#T,v*D\u001f\\=\\\"X;X=No\\=XoO*L:T=X+\u001d)R=\u001d)T7X+\u001d;O.S<[ O\"\u0013")
         );
      }

      this.spr_u2031_ = (sprnzk)sprbj;
   }

   @Override
   public sprscl spr_u25CF__u2013_/* $VF was: spr●– */(sprscl sprscl) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(
            sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("8c;I\u0005E\u0019t\u000fA\u0013S\u001bO\u000fM]N\u0012T]I\u0013I\tI\u001cL\u0014S\u0018D")
         );
      }

      sprqxk sprqxk;
      BigInteger biginteger = (sprqxk = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */()).spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      sprfe sprfe = this.spr_u257D__uFE34_/* $VF was: spr╽︴ */();
      BigInteger biginteger1 = this.spr_u201D_.mod(biginteger);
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
      return new sprscl(aspreuh[0], aspreuh[1]);
   }

   @Override
   public BigInteger spr_u2508__uFEFF__u2014_/* $VF was: spr┈﻿— */() {
      return this.spr_u201D_;
   }

   public sprfil(BigInteger biginteger) {
      this.spr_u201D_ = biginteger;
   }
}
