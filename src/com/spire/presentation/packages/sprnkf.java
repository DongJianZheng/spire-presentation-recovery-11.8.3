package com.spire.presentation.packages;

public class sprnkf {
   public static byte[] spr_u322E__u20DE__u222F_/* $VF was: spr㈮⃞∯ */(sprgf sprgf) {
      byte[] abyte1 = new byte[spr_u2122__u2242_/* $VF was: spr™≂ */(sprgf)];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (sprgf instanceof sprud) {
         ((sprud)sprgf).spr_u2543__u2013_/* $VF was: spr╃– */(abyte, 0, abyte.length);
         return abyte;
      } else {
         sprgf.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
         return abyte;
      }
   }

   public static int spr_u2122__u2242_/* $VF was: spr™≂ */(sprgf sprgf) {
      return sprgf instanceof sprud ? sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 2 : sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public static String spr_u00AC__u2242_/* $VF was: spr¬≂ */(sprlem sprlem) {
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u233B_)) {
         return "SHA256";
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2013_)) {
         return "SHA512";
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2026_)) {
         return "SHAKE128";
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_uFE34_)) {
         return "SHAKE256";
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("UzRqC{GzInEp\u0000pIsEgT4o]d.\u0000")).append(sprlem).toString()
         );
      }
   }
}
