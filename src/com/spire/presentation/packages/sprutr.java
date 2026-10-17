package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationCommandBehavior;
import com.spire.presentation.drawing.animation.AnimationCommandType;

public class sprutr {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2;
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = 2 << 3;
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

   public static void spr_u2540__u2543_/* $VF was: spr╀╃ */(AnimationCommandBehavior animationcommandbehavior, sprxjt sprxjt, sprapx sprapx) {
      sprrur a = animationcommandbehavior.spr_u252A__u253A_/* $VF was: spr┪┺ */();
      animationcommandbehavior.setValue(sprxjt.spr_u2502__u2553_/* $VF was: spr│╓ */());
      animationcommandbehavior.setType(AnimationCommandType.getAnimationCommandTypeFromValue(sprxjt.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */()));
      a.spr_u253D__u2543_/* $VF was: spr┽╃ */(
         sprcrx.spr_u2536__u2585_/* $VF was: spr┶▅ */(sprxjt.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */().spr_u2541__u2555_/* $VF was: spr╁╕ */().spr_u2586__u2554_/* $VF was: spr▆╔ */())
      );
      a.spr_u253C__u2543_/* $VF was: spr┼╃ */(sprxjt.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */().spr_u2541__u2555_/* $VF was: spr╁╕ */().spr_u2582__u2512_/* $VF was: spr▂┒ */());
      animationcommandbehavior.spr_u2595__u2539_/* $VF was: spr▕┹ */(
         sprxlx.spr_u253E__u2584_/* $VF was: spr┾▄ */(sprapx, sprxjt.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */().spr_u2579__u2554_/* $VF was: spr╹╔ */())
      );
   }

   public static void spr_u2440__u2543_/* $VF was: spr⑀╃ */(AnimationCommandBehavior animationcommandbehavior, sprrxs sprrxs, sprybt[] asprybt) throws Exception {
      sprxjt a = (sprxjt)sprrxs.spr_u25A7__u2506_/* $VF was: spr▧┆ */("cmd").spr_u2514__u2022_/* $VF was: spr└• */();
      asprybt[0] = a.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      sprrur ax = animationcommandbehavior.spr_u252A__u253A_/* $VF was: spr┪┺ */();
      a.spr_u251B__u2553_/* $VF was: spr┛╓ */(sprowq.spr_u215F__u2539_/* $VF was: spr⅟┹ */(animationcommandbehavior.getType().getValue()));
      a.spr_uFE3B__u2553_/* $VF was: spr︻╓ */(animationcommandbehavior.getValue());
   }
}
