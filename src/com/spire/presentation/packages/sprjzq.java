package com.spire.presentation.packages;

import java.util.Iterator;

public class sprjzq extends sprqxq {
   private boolean spr_u203C_ = false;
   private sprjyq spr_u201D_;
   private Object spr_u2031_ = new Object();

   public sprjyq spr_u2540__u250B_/* $VF was: spr╀┋ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprlqq spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      sprjzq sprjzq;
      if (!this.spr_u203C_) {
         synchronized (this.spr_u2031_) {
            if (!this.spr_u203C_) {
               sprlqq sprlqq = new sprlqq();

               for (Object __recoveredObject22 : this.spr_u2540__u250B_/* $VF was: spr╀┋ */()) { sprwzq sprwzq = (sprwzq)__recoveredObject22;
                  sprovq a = sprwzq.spr_u2517__u252E_/* $VF was: spr┗┮ */();
                  Iterator ax;
                  Iterator iterator1 = ax = sprwzq.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u233C__u224B_/* $VF was: spr⌼≋ */().spr_u251E__u250F_/* $VF was: spr┞┏ */().iterator();

                  while (iterator1.hasNext()) {
                     sprcla axx = (sprcla)((sprcla)ax.next()).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
                     iterator1 = ax;
                     axx.spr_u2046__u2122_/* $VF was: spr⁆™ */(a);
                     sprlqq.spr_u251E__u250F_/* $VF was: spr┞┏ */().spr_u2593__u252D_/* $VF was: spr▓┭ */(axx);
                  }
               }

               this.spr_u00B6_ = sprlqq;
               this.spr_u203C_ = true;
            }
         }

         sprjzq = this;
      } else {
         sprjzq = this;
      }

      return sprjzq.spr_u00B6_;
   }

   public sprjzq() {
      this.spr_u201D_ = new sprjyq();
   }
}
