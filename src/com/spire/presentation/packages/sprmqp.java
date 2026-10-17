package com.spire.presentation.packages;

@sprtea
public class sprmqp extends sprpnp {
   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return sprmpp.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0016:oMt>\u0007");
   }

   @Override
   public sprxrp spr_u21A1__u252A_/* $VF was: spr↡┪ */(spronp spronp) {
      byte[] abyte = spronp.spr_u2046__u2523_/* $VF was: spr⁆┣ */();
      int i = 10;
      int j = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(abyte.length, 30);
      byte b0;
      int l = b0 = 0;

      while (true) {
         if (l < j - 1) {
            int k = spr_u2594__u252A_/* $VF was: spr▔┪ */(abyte[b0], abyte[b0 + 1]);
            if (b0 == 0 && k == 65279) {
               i = 100;
               l = j;
               break;
            }

            if ((i = spr_u2550__u252A_/* $VF was: spr═┪ */(k, i)) != 0) {
               if (i == 100) {
                  l = j;
                  break;
               }

               b0 += 2;
               l = b0;
               continue;
            }
         }

         l = j;
         break;
      }

      if (l < 4 && i < 100) {
         i = 0;
      }

      return i > 0 ? new sprxrp(spronp, this, i) : null;
   }
}
