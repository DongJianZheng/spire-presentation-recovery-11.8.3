package com.spire.presentation.packages;

@sprtea
public class sprbqy {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 2 ^ 1;
      int k1 = 4 << 4 ^ 3 << 1;
      int l1 = 5 << 4 ^ 3;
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

   public static void spr_uFE34__u258E_/* $VF was: spr︴▎ */(sprppt sprppt, sprphy sprphy, spryvx spryvx) {
      if (sprppt != null) {
         if (sprphy == null) {
            throw new IllegalStateException();
         }

         sprkgy sprkgy = new sprkgy();
         sprphy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprkgy);
         spr_u2551__u258E_/* $VF was: spr║▎ */(sprppt, sprkgy, spryvx);
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(sprkgy.spr_u2517__u2584_/* $VF was: spr┗▄ */() != null);
         if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(sprppt.spr_u2523__u2022_/* $VF was: spr┣• */())) {
            spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(sprkgy.spr_u2517__u2584_/* $VF was: spr┗▄ */().spr_u2102__u2556_/* $VF was: sprℂ╖ */());
            sprwxx a;
            (a = new sprwxx(sprppt.spr_u2523__u2022_/* $VF was: spr┣• */())).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)1);
            sprkgy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(a);
         }

         if (sprppt.spr_u2526__u2554_/* $VF was: spr┦╔ */() != null
            && sprppt.spr_u2526__u2554_/* $VF was: spr┦╔ */().spr_u2540_/* $VF was: spr╀ */() != null
            && "fltVal".equals(sprppt.spr_u2526__u2554_/* $VF was: spr┦╔ */().spr_u2540_/* $VF was: spr╀ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            sprhtt sprhtt = (sprhtt)sprppt.spr_u2526__u2554_/* $VF was: spr┦╔ */().spr_u2540_/* $VF was: spr╀ */().spr_u2514__u2022_/* $VF was: spr└• */();
            spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(sprkgy.spr_u2517__u2584_/* $VF was: spr┗▄ */().spr_u2158__u2556_/* $VF was: spr⅘╖ */());
            sprvey a = new sprvey(sprhtt.spr_u2157__u2555_/* $VF was: spr⅗╕ */());
            sprkgy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(a);
         }

         sprtxx sprtxx = new sprtxx();
         sprkgy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprtxx);
         spryoy.spr_u2507__u258D_/* $VF was: spr┇▍ */(sprppt.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */(), sprtxx, spryvx);
      }
   }


    private static  void spr_u2551__u258E_(sprppt animateEffectBehaviorElementData, sprkgy timeEffectBehaviorContainer, spryvx timelineSerializationContext) {
        sprgdy sprgdy2;
        sprppt sprppt2;
        sprppt sprppt3;
        if (animateEffectBehaviorElementData == null) {
            throw new NullPointerException();
        }
        if (timeEffectBehaviorContainer == null) {
            throw new NullPointerException();
        }
        sprgdy a = new sprgdy();
        timeEffectBehaviorContainer.spr_u251F__u2556_().add(a);
        if (animateEffectBehaviorElementData.spr_u2546__u2553_() != sprtdr.spr_u2018_) {
            sprppt sprppt4 = animateEffectBehaviorElementData;
            sprppt3 = sprppt4;
            a.spr_u215D__u2556_(true);
            a.spr_u215B__u2557_(sprbqy.spr_u2508__u258E_(sprppt4.spr_u2546__u2553_().spr_u2540_(), timelineSerializationContext));
        } else {
            a.spr_u215D__u2556_(false);
            a.spr_u215B__u2557_(0L);
            sprppt3 = animateEffectBehaviorElementData;
        }
        if (!sprraia.spr_u2551__u2540_(sprppt3.spr_u2523__u2022_())) {
            sprppt2 = animateEffectBehaviorElementData;
            a.spr_u257A__u2557_(true);
        } else {
            a.spr_u257A__u2557_(false);
            sprppt2 = animateEffectBehaviorElementData;
        }
        if (sprppt2.spr_u2526__u2554_() != null && animateEffectBehaviorElementData.spr_u2526__u2554_().spr_u2540_() != null) {
            sprgdy sprgdy3 = a;
            if ("fltVal".equals(animateEffectBehaviorElementData.spr_u2526__u2554_().spr_u2540_().spr_u232D__uFEFF__u2014_())) {
                sprgdy3.spr_u00AC__u2555_(true);
                sprgdy2 = a;
            } else {
                sprgdy3.spr_u00AC__u2555_(false);
                sprgdy2 = a;
            }
        } else {
            sprgdy sprgdy4 = a;
            sprgdy2 = sprgdy4;
            sprgdy4.spr_u00AC__u2555_(false);
        }
        sprgdy2.spr_u2540__u2556_(false);
    }


    private static  long spr_u2508__u258E_(byte transition, spryvx timelineSerializationContext) {
        switch (transition) {
            case 1: {
                return 0L;
            }
            case 2: {
                return 1L;
            }
        }
        return 0L;
    }
}
