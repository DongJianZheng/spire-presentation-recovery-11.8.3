package com.spire.presentation.packages;

import java.util.Iterator;

public class sprpmq extends sprqnq {
   public sprpmq(sproka sproka) {
      super(sproka);
   }

   @Override
   public void spr_u2449__u252C_/* $VF was: spr⑉┬ */(sprovq sprovq, sprqxq sprqxq, sproka sproka) {
      sprqxq.spr_u222E__u2538_/* $VF was: spr∮┸ */(sprovq);
      sprqxq.spr_u215A__u2538_/* $VF was: spr⅚┸ */(sprovq.spr_u2589__u252D_/* $VF was: spr▉┭ */(), sprovq.spr_u2154__u252D_/* $VF was: spr⅔┭ */());
      sprpda a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sproka, sprpda.class)) != null) {
         int i = 0;
         Iterator iterator = sprqxq.spr_u233C__u224B_/* $VF was: spr⌼≋ */().spr_u251E__u250F_/* $VF was: spr┞┏ */().iterator();

         while (iterator.hasNext()) {
            sprhtq sprhtq;
            sprcla ax;
            if ((sprhtq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax = (sprcla)iterator.next(), sprhtq.class)) != null) {
               a.spr_u254B__u00AE_/* $VF was: spr╋® */(sprhtq);
            } else {
               sprvlq sprvlq;
               if ((sprvlq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax, sprvlq.class)) != null) {
                  a.spr_u2031__u00AE_/* $VF was: spr‱® */(sprvlq);
               } else {
                  sprdpq sprdpq;
                  if ((sprdpq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax, sprdpq.class)) != null) {
                     a.spr_u2505__u00AE_/* $VF was: spr┅® */(sprdpq);
                  } else if (ax instanceof sprgnq) {
                     a.spr_u252B__u00AE_/* $VF was: spr┫® */();
                  }
               }
            }
         }
      }
   }
}
