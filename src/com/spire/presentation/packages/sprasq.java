package com.spire.presentation.packages;

public class sprasq {
   private spralq spr_u201D_;
   private Object spr_u2031_ = new Object();

   public sprasq() {
      this.spr_u201D_ = new spralq();
   }

   public sprjlq spr_u3181__u252E_/* $VF was: sprㆁ┮ */(String s) {
      return this.spr_u201D_.containsKey(s) ? (sprjlq)this.spr_u201D_.get(s) : null;
   }

   public void spr_uFE3C__u252E_/* $VF was: spr︼┮ */(String s, String[] astring) {
      if (!this.spr_u201D_.containsKey(s)) {
         synchronized (this.spr_u2031_) {
            if (!this.spr_u201D_.containsKey(s)) {
               sprjlq sprjlq = new sprjlq();

               int a;
               for (int j = a = 0; j < astring.length; j = a) {
                  int k = a;
                  sprjlq.spr_u00AC__u222D_/* $VF was: spr¬∭ */(a++, astring[k]);
               }

               this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, sprjlq);
            }
         }
      }
   }
}
