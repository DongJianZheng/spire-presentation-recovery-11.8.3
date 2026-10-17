package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationSet;

public class sprgur {
   public static void spr_u2542__u2543_/* $VF was: spr╂╃ */(AnimationSet animationset, sprqdt sprqdt) throws Exception {
      if (sprqdt.spr_u3004__u2556_/* $VF was: spr〄╖ */() != null) {
         animationset.setTo(sprbws.spr_u258E__u2556_/* $VF was: spr▎╖ */(sprqdt.spr_u3004__u2556_/* $VF was: spr〄╖ */()));
      }
   }

   public static void spr_u2551__u2543_/* $VF was: spr║╃ */(AnimationSet animationset, sprrxs sprrxs, sprybt[] asprybt) throws Exception {
      sprqdt a = (sprqdt)sprrxs.spr_u25A7__u2506_/* $VF was: spr▧┆ */("set").spr_u2514__u2022_/* $VF was: spr└• */();
      asprybt[0] = a.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      if (animationset.getTo() != null) {
         sprvwt sprvwt = a.spr_u21AE__u2555_/* $VF was: spr↮╕ */().spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */();
         sprbws.spr_u2517__u2556_/* $VF was: spr┗╖ */(animationset.getTo(), a.spr_u3004__u2556_/* $VF was: spr〄╖ */());
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 4 << 1;
      int k1 = 3 << 3 ^ 2;
      int l1 = 5 << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }
}
