package com.spire.presentation.packages;

import java.io.IOException;

public final class sprobq extends sprhfq {
   public Character spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      } else {
         String s;
         if ((s = sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */()).length() != 1) {
            throw new spricq(
               new StringBuilder()
                  .insert(0, sproho.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"!\u0017<\u0004-\u000e7\u0000y\u00041\u0006+\u0006:\u0013<\u0015uG>\b-]y"))
                  .append(s)
                  .toString()
            );
         } else {
            return s.charAt(0);
         }
      }
   }

   public void spr_u253E__u2532_/* $VF was: spr┾┲ */(sprwzp sprwzp, Character character) throws IOException {
      sprwzp.spr_u2019__u2531_/* $VF was: spr’┱ */(character == null ? null : String.valueOf(character));
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.lang.Character recoveredValue0 = (java.lang.Character)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprobq)(this)).spr_u253E__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.lang.Character)(recoveredValue0));
      return;
   }

}
