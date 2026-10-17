package com.spire.presentation.packages;

public class sprlqc {
   public static sprpmb spr_u25A6__u2031_/* $VF was: spr▦‱ */(sprhfd sprhfd) {
      if (sprhfd.spr_u2531_/* $VF was: spr┱ */() == null) {
         return new sprpmb(null, null, 128);
      } else if (sprhfd.spr_u2531_/* $VF was: spr┱ */().spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */().equals("DES")
         || sprhfd.spr_u2531_/* $VF was: spr┱ */().spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */().equals("RC2")
         || sprhfd.spr_u2531_/* $VF was: spr┱ */()
            .spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */()
            .spr_u2589_/* $VF was: spr▉ */()
            .equals(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("y2\u001e\\\u0018C"))
         || sprhfd.spr_u2531_/* $VF was: spr┱ */().spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */().equals(sprbad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u001fEqFh"))) {
         return new sprpmb(null, null, 64, 64);
      } else if (sprhfd.spr_u2531_/* $VF was: spr┱ */().spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */().equals(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("x:b!a0h:"))) {
         return new sprpmb(null, null, 80, 80);
      } else {
         return sprhfd.spr_u2531_/* $VF was: spr┱ */()
               .spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */()
               .spr_u2589_/* $VF was: spr▉ */()
               .equals(sprbad.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b?\u000f$nHmDk"))
            ? new sprpmb(null, null, 256, 256)
            : new sprpmb(null, null, 128, 128);
      }
   }
}
