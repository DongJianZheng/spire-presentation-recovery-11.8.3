package com.spire.presentation.packages;

import com.spire.presentation.TriState;
import com.spire.presentation.drawing.animation.AnimationScale;

public class sprjsr {
   public static void spr_u2440__u2544_/* $VF was: spr⑀╄ */(AnimationScale animationscale, sprrxs sprrxs, sprybt[] asprybt) throws Exception {
      spript a = (spript)sprrxs.spr_u25A7__u2506_/* $VF was: spr▧┆ */("animScale").spr_u2514__u2022_/* $VF was: spr└• */();
      asprybt[0] = a.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      if (!Float.isNaN(animationscale.spr_u2539__u2539_/* $VF was: spr┹┹ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
         && !Float.isNaN(animationscale.spr_u2539__u2539_/* $VF was: spr┹┹ */().spr_u3181_())) {
         sprcrx.spr_u250E__u2584_/* $VF was: spr┎▄ */(a.spr_u252C__u2553_/* $VF was: spr┬╓ */(), animationscale.spr_u2539__u2539_/* $VF was: spr┹┹ */());
      }

      if (!Float.isNaN(animationscale.spr_u233B__u253A_/* $VF was: spr⌻┺ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
         && !Float.isNaN(animationscale.spr_u233B__u253A_/* $VF was: spr⌻┺ */().spr_u3181_())) {
         sprcrx.spr_u250E__u2584_/* $VF was: spr┎▄ */(a.spr_u21AE__u2555_/* $VF was: spr↮╕ */(), animationscale.spr_u233B__u253A_/* $VF was: spr⌻┺ */());
      }

      if (!Float.isNaN(animationscale.spr_u2154__u2539_/* $VF was: spr⅔┹ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
         && !Float.isNaN(animationscale.spr_u2154__u2539_/* $VF was: spr⅔┹ */().spr_u3181_())) {
         sprcrx.spr_u250E__u2584_/* $VF was: spr┎▄ */(a.spr_u2555__u2554_/* $VF was: spr╕╔ */(), animationscale.spr_u2154__u2539_/* $VF was: spr⅔┹ */());
      }

      a.spr_u2523__u2553_/* $VF was: spr┣╓ */(sprtwx.spr_u2517__u2585_/* $VF was: spr┗▅ */(animationscale.getZoomContent().getValue()));
   }

   public static void spr_u2031__u2543_/* $VF was: spr‱╃ */(AnimationScale animationscale, spript spript) {
      if (spript.spr_u2535__u2556_/* $VF was: spr┵╖ */() != null) {
         animationscale.spr_u258A__u2539_/* $VF was: spr▊┹ */(
            new sprsuja(spript.spr_u2535__u2556_/* $VF was: spr┵╖ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), spript.spr_u2535__u2556_/* $VF was: spr┵╖ */().spr_u3181_())
         );
      }

      if (spript.spr_u3004__u2556_/* $VF was: spr〄╖ */() != null) {
         animationscale.spr_u2593__u2539_/* $VF was: spr▓┹ */(
            new sprsuja(spript.spr_u3004__u2556_/* $VF was: spr〄╖ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), spript.spr_u3004__u2556_/* $VF was: spr〄╖ */().spr_u3181_())
         );
      }

      if (spript.spr_u215E__u2557_/* $VF was: spr⅞╗ */() != null) {
         animationscale.spr_u25A7__u2539_/* $VF was: spr▧┹ */(
            new sprsuja(spript.spr_u215E__u2557_/* $VF was: spr⅞╗ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), spript.spr_u215E__u2557_/* $VF was: spr⅞╗ */().spr_u3181_())
         );
      }

      animationscale.setZoomContent(TriState.getTriStateFromValue(spript.spr_u233A__u2556_/* $VF was: spr⌺╖ */().spr_u2540_/* $VF was: spr╀ */()));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 << 2 ^ 3;
      int l1 = 4 << 4 ^ 2 << 2 ^ 1;
      int i2 = (2 ^ 5) << 4 ^ 1;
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
}
