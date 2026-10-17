package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class spronc implements sprec {
   public spronc(sprwkc ignored) {
      this();
   }

   private spronc() {
   }

   @Override
   public BigInteger[] spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) throws IOException {
      sprbne sprbne = (sprbne)sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
      BigInteger[] abiginteger1 = new BigInteger[2];
      boolean flag = true;
      BigInteger[] abiginteger = abiginteger1;
      abiginteger[0] = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u2540_/* $VF was: spr╀ */();
      abiginteger[1] = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u2540_/* $VF was: spr╀ */();
      return abiginteger;
   }

   @Override
   public byte[] spr_u232C__uFEFF__u2014_/* $VF was: spr⌬﻿— */(BigInteger biginteger, BigInteger biginteger1) throws IOException {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(biginteger));
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(biginteger1));
      return new sprpse(sprlre).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
   }
}
