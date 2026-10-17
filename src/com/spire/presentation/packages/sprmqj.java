package com.spire.presentation.packages;

public class sprmqj {
   public static sprcsh spr_u257B__u233C_/* $VF was: spr╻⌼ */(sprirk sprirk, byte[] abyte) {
      if (sprirk == null) {
         return new sprcsh(null, null, 128);
      } else {
         sprmr sprmr;
         if ((sprmr = sprirk.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */()).spr_u2589_/* $VF was: spr▉ */().equals("DES")
            || sprmr.spr_u2589_/* $VF was: spr▉ */().equals("RC2")
            || sprmr.spr_u2589_/* $VF was: spr▉ */().equals(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0016gxag"))
            || sprmr.spr_u2589_/* $VF was: spr▉ */().equals(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@Q'?$&"))) {
            return new sprcsh(null, null, 64, 64, abyte);
         } else if (sprmr.spr_u2589_/* $VF was: spr▉ */().equals(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u001e\u001b\u0005\u0018\u0014\u0011\u001e"))) {
            return new sprcsh(null, null, 80, 80, abyte);
         } else {
            return sprmr.spr_u2589_/* $VF was: spr▉ */().equals(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("U]AF *#&%"))
               ? new sprcsh(null, null, 256, 256, abyte)
               : new sprcsh(null, null, 128, 128, abyte);
         }
      }
   }
}
