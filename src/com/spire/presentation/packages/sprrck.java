package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;
import java.security.PublicKey;

public class sprrck implements sprcn {
   private final sprmi spr_u2031_;

   public sprrck(sprmi sprmi) {
      this.spr_u2031_ = sprmi;
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprszm sprszm;
      PublicKey[] apublickey1 = new PublicKey[(sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */()))
         .spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      PublicKey[] apublickey = apublickey1;

      int i;
      for (int j = i = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         sprvhm sprvhmx = sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         int k = i;
         PublicKey publickey = this.spr_u2031_
            .spr_u00A9__u00AC_/* $VF was: spr©¬ */(sprvhmx.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())
            .spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhmx);
         i++;
         apublickey[k] = publickey;
      }

      return new sprwbk(apublickey);
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprszm sprszm;
      PrivateKey[] aprivatekey1 = new PrivateKey[(sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u25D1__u2042_/* $VF was: spr◑⁂ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */()))
         .spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      PrivateKey[] aprivatekey = aprivatekey1;

      int i;
      for (int j = i = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         sprcom sprcomx = sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         int k = i;
         PrivateKey privatekey = this.spr_u2031_
            .spr_u00A9__u00AC_/* $VF was: spr©¬ */(sprcomx.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())
            .spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcomx);
         i++;
         aprivatekey[k] = privatekey;
      }

      return new sprutj(aprivatekey);
   }
}
