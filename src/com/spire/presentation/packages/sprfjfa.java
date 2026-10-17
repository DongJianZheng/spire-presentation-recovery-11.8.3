package com.spire.presentation.packages;

public class sprfjfa implements sprppa {
   @Override
   public boolean spr_u251F__u2018_/* $VF was: spr┟‘ */(byte[] abyte, boolean i, sprvrx<sprxpea>[] asprvrx) {
      try {
         String s = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, 0, abyte.length);
         byte b0 = 0;
         if (sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012l\u000fzag\u0012`a#A#").equals(s)) {
            b0 = 12;
         }

         asprvrx[0]
            .spr_u2500__u2584_/* $VF was: spr─▄ */(
               sprvvja.spr_u3020__u2449__uFEFF__u2014_/* $VF was: spr〠⑉﻿— */(
                  i
                     ? sprrlea.spr_u2018__u00A9__uFEFF__u2014_/* $VF was: spr‘©﻿— */(new sprzqea(new sprpdja(abyte, b0, abyte.length - b0)))
                     : sprrlea.spr_u2018__u00A9__uFEFF__u2014_/* $VF was: spr‘©﻿— */(new sprbsea(new sprpdja(abyte, b0, abyte.length - b0)))
               )
            );
         return true;
      } catch (RuntimeException runtimeexception) {
         return false;
      }
   }
}
