package com.spire.presentation.packages;

import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.animation.AnimationColorBehavior;
import com.spire.presentation.drawing.animation.AnimationColorDirection;
import com.spire.presentation.drawing.animation.AnimationColorspace;

public class sprecs {
   private static final sprusca spr_u2031_;

   public static void spr_u2507__u2544_/* $VF was: spr┇╄ */(AnimationColorBehavior animationcolorbehavior, sprrxs sprrxs, sprybt[] asprybt) throws Exception {
      sprqmt a;
      sprqmt sprqmtx = a = (sprqmt)sprrxs.spr_u25A7__u2506_/* $VF was: spr▧┆ */("animClr").spr_u2514__u2022_/* $VF was: spr└• */();
      asprybt[0] = a.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      sprqmtx.spr_u252A__u2554_/* $VF was: spr┪╔ */(sprhyq.spr_u2046__u253A_/* $VF was: spr⁆┺ */(animationcolorbehavior.getAnimationColorspace().getValue()));
      if (animationcolorbehavior.getFrom().getColorType() != ColorType.NONE) {
         sprhpw sprhpw = a.spr_u252C__u2553_/* $VF was: spr┬╓ */().spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */();
         sprmsr.spr_u232D__u2543_/* $VF was: spr⌭╃ */(animationcolorbehavior.getFrom(), sprhpw);
      }

      if (animationcolorbehavior.getTo().getColorType() != ColorType.NONE) {
         sprhpw sprhpw = a.spr_u21AE__u2555_/* $VF was: spr↮╕ */().spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */();
         sprmsr.spr_u232D__u2543_/* $VF was: spr⌭╃ */(animationcolorbehavior.getTo(), sprhpw);
      }

      a.spr_u233A__u2553_/* $VF was: spr⌺╓ */(spraus.spr_u2156__u2557_/* $VF was: spr⅖╗ */(animationcolorbehavior.getDirection().getValue()));
      if (!Float.isNaN(animationcolorbehavior.getBy().spr_u2509__u2539_/* $VF was: spr┉┹ */())
         && !Float.isNaN(animationcolorbehavior.getBy().spr_u258F__u2539_/* $VF was: spr▏┹ */())
         && !Float.isNaN(animationcolorbehavior.getBy().spr_u258C__u2539_/* $VF was: spr▌┹ */())
         && a.spr_u2594__u2553_/* $VF was: spr▔╓ */() != sprhyq.spr_u2020_) {
         sprxgt sprxgt = a.spr_u2555__u2554_/* $VF was: spr╕╔ */().spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */();
         if (a.spr_u2594__u2553_/* $VF was: spr▔╓ */() == sprhyq.spr_u203C_) {
            spryat spryat = (spryat)a.spr_u215E__u2557_/* $VF was: spr⅞╗ */().spr_u257C__u2553_/* $VF was: spr╼╓ */().spr_u25A7__u2506_/* $VF was: spr▧┆ */("hsl").spr_u2514__u2022_/* $VF was: spr└• */();
            animationcolorbehavior.getBy().spr_u246B__u253A_/* $VF was: spr⑫┺ */(animationcolorbehavior.getBy().spr_u2509__u2539_/* $VF was: spr┉┹ */() % 360.0F);
            if (animationcolorbehavior.getBy().spr_u2509__u2539_/* $VF was: spr┉┹ */() < 0.0F) {
               animationcolorbehavior.getBy().spr_u246B__u253A_/* $VF was: spr⑫┺ */(animationcolorbehavior.getBy().spr_u2509__u2539_/* $VF was: spr┉┹ */() + 360.0F);
            }

            spryat.spr_u258E__u2554_/* $VF was: spr▎╔ */(animationcolorbehavior.getBy().spr_u2509__u2539_/* $VF was: spr┉┹ */());
            spryat.spr_u2590__u2554_/* $VF was: spr▐╔ */(animationcolorbehavior.getBy().spr_u258F__u2539_/* $VF was: spr▏┹ */() * 100.0F);
            spryat.spr_u00AE__u2553_/* $VF was: spr®╓ */(animationcolorbehavior.getBy().spr_u258C__u2539_/* $VF was: spr▌┹ */() * 100.0F);
            return;
         }

         sproit ax = (sproit)a.spr_u215E__u2557_/* $VF was: spr⅞╗ */().spr_u257C__u2553_/* $VF was: spr╼╓ */().spr_u25A7__u2506_/* $VF was: spr▧┆ */("rgb").spr_u2514__u2022_/* $VF was: spr└• */();
         ax.spr_u203B__u2553_/* $VF was: spr※╓ */(animationcolorbehavior.getBy().spr_u2509__u2539_/* $VF was: spr┉┹ */() * 100.0F);
         ax.spr_u2524__u2553_/* $VF was: spr┤╓ */(animationcolorbehavior.getBy().spr_u258F__u2539_/* $VF was: spr▏┹ */() * 100.0F);
         ax.spr_u2021__u2506_/* $VF was: spr‡┆ */(animationcolorbehavior.getBy().spr_u258C__u2539_/* $VF was: spr▌┹ */() * 100.0F);
      }
   }

   public static void spr_u00A7__u2543_/* $VF was: spr§╃ */(AnimationColorBehavior animationcolorbehavior, sprqmt sprqmt) throws Exception {
      if (sprqmt == null) {
         throw new IllegalStateException();
      }

      sprmsr.spr_u21AE__u2543_/* $VF was: spr↮╃ */(animationcolorbehavior.getFrom(), sprqmt.spr_u2535__u2556_/* $VF was: spr┵╖ */());
      sprmsr.spr_u21AE__u2543_/* $VF was: spr↮╃ */(animationcolorbehavior.getTo(), sprqmt.spr_u3004__u2556_/* $VF was: spr〄╖ */());
      animationcolorbehavior.setDirection(
         AnimationColorDirection.getAnimationColorDirectionFromValue(sprqmt.spr_u2449__u2553_/* $VF was: spr⑉╓ */().spr_u2540_/* $VF was: spr╀ */())
      );
      animationcolorbehavior.setAnimationColorspace(
         AnimationColorspace.getAnimationColorspaceFromValue(sprqmt.spr_u2594__u2553_/* $VF was: spr▔╓ */().spr_u2540_/* $VF was: spr╀ */())
      );
      if (sprqmt.spr_u215E__u2557_/* $VF was: spr⅞╗ */() != null) {
         switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprqmt.spr_u215E__u2557_/* $VF was: spr⅞╗ */().spr_u2581__u2553_/* $VF was: spr▁╓ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            case 0:

               sproit sproit = (sproit)sprqmt.spr_u215E__u2557_/* $VF was: spr⅞╗ */().spr_u2581__u2553_/* $VF was: spr▁╓ */().spr_u2514__u2022_/* $VF was: spr└• */();
               animationcolorbehavior.getBy().spr_u246B__u253A_/* $VF was: spr⑫┺ */(sproit.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() / 100.0F);
               animationcolorbehavior.getBy().spr_u222B__u253A_/* $VF was: spr∫┺ */(sproit.spr_u2584__u2020_/* $VF was: spr▄† */() / 100.0F);
               animationcolorbehavior.getBy().spr_u251C__u253A_/* $VF was: spr├┺ */(sproit.spr_u2512__u00AC_/* $VF was: spr┒¬ */() / 100.0F);
               return;
            case 1:
               spryat a = (spryat)sprqmt.spr_u215E__u2557_/* $VF was: spr⅞╗ */().spr_u2581__u2553_/* $VF was: spr▁╓ */().spr_u2514__u2022_/* $VF was: spr└• */();
               animationcolorbehavior.getBy().spr_u246B__u253A_/* $VF was: spr⑫┺ */(a.spr_u2507__u2046_/* $VF was: spr┇⁆ */());
               animationcolorbehavior.getBy().spr_u246B__u253A_/* $VF was: spr⑫┺ */(animationcolorbehavior.getBy().spr_u2509__u2539_/* $VF was: spr┉┹ */() % 360.0F);
               if (animationcolorbehavior.getBy().spr_u2509__u2539_/* $VF was: spr┉┹ */() < 0.0F) {
                  animationcolorbehavior.getBy().spr_u246B__u253A_/* $VF was: spr⑫┺ */(animationcolorbehavior.getBy().spr_u2509__u2539_/* $VF was: spr┉┹ */() + 360.0F);
               }

               animationcolorbehavior.getBy().spr_u222B__u253A_/* $VF was: spr∫┺ */(a.spr_u2030__u2328_/* $VF was: spr‰⌨ */() / 100.0F);
               animationcolorbehavior.getBy().spr_u251C__u253A_/* $VF was: spr├┺ */(a.spr_u2535__uFE3C_/* $VF was: spr┵︼ */() / 100.0F);
               return;
            default:
               throw new Exception(
                  new StringBuilder()
                     .insert(0, sprjvg.spr_u2156__u201C_/* $VF was: spr⅖“ */("%V\u001bV\u001fO\u001e\u0018\u0015T\u0015U\u0015V\u0004\u0018R"))
                     .append(sprqmt.spr_u215E__u2557_/* $VF was: spr⅞╗ */().spr_u2581__u2553_/* $VF was: spr▁╓ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
                     .append(spraiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g"))
                     .toString()
               );
         }
      }
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "rgb";
      astring[1] = "hsl";
      spr_u2031_ = new sprusca(astring);
   }
}
