package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationCalculationMode;
import com.spire.presentation.drawing.animation.AnimationProperty;
import com.spire.presentation.drawing.animation.PropertyValueType;

public class sproyr {
   public static void spr_u2541__u2543_/* $VF was: spr╁╃ */(AnimationProperty animationproperty, sprist sprist) throws Exception {
      animationproperty.setFrom(sprist.spr_u2535__u2556_/* $VF was: spr┵╖ */());
      animationproperty.setTo(sprist.spr_u3004__u2556_/* $VF was: spr〄╖ */());
      animationproperty.setBy(sprist.spr_u215E__u2557_/* $VF was: spr⅞╗ */());
      animationproperty.setValueType(PropertyValueType.getPropertyValueTypeFromValue(sprist.spr_u2594__u21AE_/* $VF was: spr▔↮ */().spr_u2540_/* $VF was: spr╀ */()));
      animationproperty.setCalcMode(AnimationCalculationMode.getAnimationCalculationModeFromValue(sprist.spr_u2013__u2550_/* $VF was: spr–═ */().spr_u2540_/* $VF was: spr╀ */()));
      sprjxr.spr_u224C__u2544_/* $VF was: spr≌╄ */(animationproperty.getTimeAnimationValueCollection(), sprist.spr_u2509__u2551_/* $VF was: spr┉║ */());
   }

   public static void spr_u21C7__u2544_/* $VF was: spr⇇╄ */(AnimationProperty animationproperty, sprrxs sprrxs, sprybt[] asprybt) throws Exception {
      sprist a;
      sprist spristx = a = (sprist)sprrxs.spr_u25A7__u2506_/* $VF was: spr▧┆ */("anim").spr_u2514__u2022_/* $VF was: spr└• */();
      asprybt[0] = a.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      a.spr_u2538__u2553_/* $VF was: spr┸╓ */(animationproperty.getFrom());
      a.spr_u2539__u2554_/* $VF was: spr┹╔ */(animationproperty.getTo());
      a.spr_u2580__u2554_/* $VF was: spr▀╔ */(animationproperty.getBy());
      a.spr_u2018__u2551_/* $VF was: spr‘║ */(sprfer.spr_u258E__u2539_/* $VF was: spr▎┹ */(animationproperty.getValueType().getValue()));
      spristx.spr_uFE34__u2553_/* $VF was: spr︴╓ */(sprker.spr_u21A0__u253A_/* $VF was: spr↠┺ */(animationproperty.getCalcMode().getValue()));
      if (animationproperty.getTimeAnimationValueCollection().getCount() != 0) {
         sprwct sprwct = a.spr_u00AC__u2550_/* $VF was: spr¬═ */().spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */();
         sprjxr.spr_u251C__u2543_/* $VF was: spr├╃ */(animationproperty.getTimeAnimationValueCollection(), sprwct);
      }
   }
}
