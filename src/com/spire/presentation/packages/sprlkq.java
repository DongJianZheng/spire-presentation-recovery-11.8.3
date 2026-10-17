package com.spire.presentation.packages;

public class sprlkq extends spralq {
   public spralq spr_u2534_/* $VF was: spr┴ */(int i) {
      return super.containsKey(i) ? (spralq)super.get(i) : null;
   }

   public void spr_u2553__u252F_/* $VF was: spr╓┯ */(int i, sprtnq sprtnq) {
      if (!super.containsKey(i)) {
         super.put(i, new spralq());
      }

      spralq a;
      if (!(a = (spralq)super.get(i)).containsKey(sprtnq.spr_u201D_)) {
         a.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprtnq.spr_u201D_, sprtnq);
      }
   }
}
