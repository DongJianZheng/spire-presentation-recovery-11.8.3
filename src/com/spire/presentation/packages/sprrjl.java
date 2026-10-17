package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprrjl implements spruy {
   private sprov spr_u203C_;
   private int spr_u201D_ = 0;
   private spryye spr_u2031_;

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) {
      sprrjl sprrjl;
      if (sprbj instanceof spruek) {
         this.spr_u201D_ = 32;
         sprrjl = this;
         this.spr_u203C_ = new sprzgl();
      } else {
         if (!(sprbj instanceof sprsfk)) {
            throw new IllegalArgumentException(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c%q`a3(.m)|(m2(\u0018:u=q1`f/z`Pt<x"));
         }

         sprrjl = this;
         this.spr_u201D_ = 56;
         this.spr_u203C_ = new sprril();
      }

      sprrjl.spr_u2031_ = (spryye)sprbj;
      this.spr_u203C_.spr_u2547__u2013_/* $VF was: spr╇– */(sprbj);
   }

   @Override
   public BigInteger spr_u2531__u2013_/* $VF was: spr┱– */(sprbj sprbj) {
      byte[] abyte1 = new byte[this.spr_u201D_];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u203C_.spr_u2540__u2013_/* $VF was: spr╀– */(sprbj, abyte, 0);
      return new BigInteger(1, abyte);
   }

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return this.spr_u201D_;
   }
}
