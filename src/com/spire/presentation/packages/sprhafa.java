package com.spire.presentation.packages;

public class sprhafa implements sprppa {
   private static final sprusca spr_u2031_;

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("P{FzO7");
      astring[1] = sprtci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u007f\u0010n");
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public boolean spr_u251F__u2018_/* $VF was: spr┟‘ */(byte[] abyte, boolean i, sprvrx<sprxpea>[] asprvrx) {
      try {
         String s = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, 0, abyte.length);
         byte b0 = 0;
         sprvrx[] asprvrx1;
         switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
            case 0:

               b0 = 8;
               asprvrx1 = asprvrx;
               break;
            case 1:
               s = sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u252C__u215B_/* $VF was: spr┬⅛ */(abyte, 0, 8);
               if (sprjil.spr_u2156__u201C_/* $VF was: spr⅖“ */("P{FzObL7V~").equals(s)) {
                  b0 = 12;
                  asprvrx1 = asprvrx;
               } else {
                  asprvrx1 = asprvrx;
               }
               break;
            default:
               return false;
         }

         asprvrx1[0]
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
