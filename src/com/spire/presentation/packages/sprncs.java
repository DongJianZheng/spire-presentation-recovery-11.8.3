package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationRotation;

public class sprncs {
   public static void spr_u251B__u2543_/* $VF was: spr┛╃ */(AnimationRotation animationrotation, spruot spruot) {
      animationrotation.setFrom(spruot.spr_u2535__u2556_/* $VF was: spr┵╖ */());
      animationrotation.setTo(spruot.spr_u3004__u2556_/* $VF was: spr〄╖ */());
      animationrotation.setBy(spruot.spr_u215E__u2557_/* $VF was: spr⅞╗ */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = 4 << 4 ^ 1;
      int i2 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static void spr_u2526__u2543_/* $VF was: spr┦╃ */(AnimationRotation animationrotation, sprrxs sprrxs, sprybt[] asprybt) throws Exception {
      spruot a = (spruot)sprrxs.spr_u25A7__u2506_/* $VF was: spr▧┆ */("animRot").spr_u2514__u2022_/* $VF was: spr└• */();
      asprybt[0] = a.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      a.spr_u257C__u2556_/* $VF was: spr╼╖ */(animationrotation.getFrom());
      a.spr_u2586__u2556_/* $VF was: spr▆╖ */(animationrotation.getTo());
      a.spr_u2579__u2556_/* $VF was: spr╹╖ */(animationrotation.getBy());
   }
}
