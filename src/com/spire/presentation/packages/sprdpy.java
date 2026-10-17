package com.spire.presentation.packages;

@sprtea
public class sprdpy {
   public static void spr_u2554__u258E_/* $VF was: spr╔▎ */(sprqdt sprqdt, sprphy sprphy, spryvx spryvx) {
      if (sprqdt != null) {
         if (sprphy == null) {
            throw new IllegalStateException();
         }

         sprthy sprthy = new sprthy();
         sprphy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprthy);
         spr_u2501__u258F_/* $VF was: spr━▏ */(sprqdt, sprthy, spryvx);
         if (sprqdt.spr_u3004__u2556_/* $VF was: spr〄╖ */() != null
            && sprqdt.spr_u3004__u2556_/* $VF was: spr〄╖ */().spr_u2540_/* $VF was: spr╀ */() != null
            && "strVal".equals(sprqdt.spr_u3004__u2556_/* $VF was: spr〄╖ */().spr_u2540_/* $VF was: spr╀ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            sprstt sprstt = (sprstt)sprqdt.spr_u3004__u2556_/* $VF was: spr〄╖ */().spr_u2540_/* $VF was: spr╀ */().spr_u2514__u2022_/* $VF was: spr└• */();
            sprwxx a = new sprwxx(sprstt.spr_u2157__u2555_/* $VF was: spr⅗╕ */());
            a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)1);
            sprthy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(a);
         }

         sprtxx sprtxx = new sprtxx();
         sprthy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprtxx);
         spryoy.spr_u2507__u258D_/* $VF was: spr┇▍ */(sprqdt.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */(), sprtxx, spryvx);
      }
   }


    private static  void spr_u2501__u258F_(sprqdt setBehaviorElementData, sprthy timeSetBehaviorContainer, spryvx timelineSerializationContext) {
        if (setBehaviorElementData == null) {
            throw new NullPointerException();
        }
        if (timeSetBehaviorContainer == null) {
            throw new NullPointerException();
        }
        sprdyx a = new sprdyx();
        timeSetBehaviorContainer.spr_u251F__u2556_().add(a);
        if (setBehaviorElementData.spr_u3004__u2556_() != null && setBehaviorElementData.spr_u3004__u2556_().spr_u2540_() != null) {
            if ("strVal".equals(setBehaviorElementData.spr_u3004__u2556_().spr_u2540_().spr_u232D__uFEFF__u2014_())) {
                sprdyx sprdyx2 = a;
                sprdyx2.spr_u06E9__u2556_(true);
                sprdyx2.spr_u3020__u2584_(1);
                return;
            }
        } else {
            a.spr_u06E9__u2556_(false);
            a.spr_u3020__u2584_(1);
        }
    }
}
