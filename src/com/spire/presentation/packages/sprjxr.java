package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.TimeAnimationValueCollection;
import java.util.Iterator;

public class sprjxr {
   public static void spr_u224C__u2544_/* $VF was: spr≌╄ */(TimeAnimationValueCollection timeanimationvaluecollection, sprwct sprwct) throws Exception {
      if (sprwct != null) {
         sprxht[] a;
         int i = (a = sprwct.spr_u2109__u2555_/* $VF was: spr℉╕ */()).length;

         int ax;
         for (int k = ax = 0; k < i; k = ++ax) {
            sprxht sprxht = a[ax];
            float f = "indefinite".equals(sprxht.spr_u257B__u2555_/* $VF was: spr╻╕ */())
               ? Float.NaN
               : (sprxht.spr_u257B__u2555_/* $VF was: spr╻╕ */() == null ? 0.0F : spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(sprxht.spr_u257B__u2555_/* $VF was: spr╻╕ */()) / 1000.0F);
            String s = sprxht.spr_u2042__u2554_/* $VF was: spr⁂╔ */() == null ? "" : sprxht.spr_u2042__u2554_/* $VF was: spr⁂╔ */();
            if (sprxht.spr_u2157__u2555_/* $VF was: spr⅗╕ */() != null) {
               timeanimationvaluecollection.spr_u2501__u2539_/* $VF was: spr━┹ */(new spribr(f, sprbws.spr_u258E__u2556_/* $VF was: spr▎╖ */(sprxht.spr_u2157__u2555_/* $VF was: spr⅗╕ */()), s));
            }
         }
      }
   }

   public static void spr_u251C__u2543_/* $VF was: spr├╃ */(TimeAnimationValueCollection timeanimationvaluecollection, sprwct sprwct) throws Exception {
      Iterator a;
      Iterator iterator1 = a = timeanimationvaluecollection.iterator();

      while (iterator1.hasNext()) {
         spribr spribr = (spribr)a.next();
         sprxht sprxht = sprwct.spr_u2555__u2555_/* $VF was: spr╕╕ */().spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */();
         if (!Float.isNaN(spribr.spr_u215E__u21A0_/* $VF was: spr⅞↠ */())) {
            sprxht.spr_u2594__u2555_/* $VF was: spr▔╕ */(
               spruwga.spr_u2243_/* $VF was: spr≃ */((int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(spribr.spr_u215E__u21A0_/* $VF was: spr⅞↠ */() * 1000.0F))
            );
         }

         sprxht.spr_u232D__u2555_/* $VF was: spr⌭╕ */(spribr.spr_u2508__u2539_/* $VF was: spr┈┹ */());
         iterator1 = a;
         sprbws.spr_u2517__u2556_/* $VF was: spr┗╖ */(spribr.spr_u2540_/* $VF was: spr╀ */(), sprxht.spr_u251A__u2555_/* $VF was: spr┚╕ */().spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */());
      }
   }
}
