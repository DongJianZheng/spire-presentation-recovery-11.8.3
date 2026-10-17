package com.spire.presentation.packages;

@sprtea
public class sprrwp {
   private int spr_u203C_;
   private sprlqp spr_u201D_;
   private int spr_u2031_;

   public String spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprlqp.spr_u2514__u2529_/* $VF was: spr└┩ */(this.spr_u201D_)[this.spr_u2031_];
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u2031_ < sprlqp.spr_u232B__u2521_/* $VF was: spr⌫┡ */(this.spr_u201D_)) {
         if (sprlqp.spr_u233C__u2529_/* $VF was: spr⌼┩ */(this.spr_u201D_)[this.spr_u2031_] >= 0) {
            return true;
         }
      }

      this.spr_u2031_ = -1;
      return false;
   }

   public double spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprlqp.spr_u2588__u2521_/* $VF was: spr█┡ */(this.spr_u201D_)[this.spr_u2031_];
   }

   @sprtea
   public sprrwp(sprlqp sprlqp) {
      this.spr_u201D_ = sprlqp;
      this.spr_u203C_ = sprlqp.spr_u232C__u2521_/* $VF was: spr⌬┡ */(sprlqp);
      this.spr_u2031_ = -1;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u2031_ = -1;
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprrwp sprrwp2 = this;
           if (sprrwp2.spr_u203C_ != sprlqp.spr_u232C__u2521_((sprlqp)sprrwp2.spr_u201D_)) {
               throw new IllegalStateException(sprtks.spr_u2156__u201C_((String)"F}w5v|qa{z|t`l2}sf2wwp|5q}s{upv92azp2p|`\u007fp`tf|}{2vs{2{}a2e`zqpwq<"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u2031_ == -1) {
               throw new IllegalStateException(sprknp.spr_u2156__u201C_((String)"UJ4AzQyAfE`M{J4W|KaHp\u0004vA4W`EfPq@4FqB{Vq\u0004uGwAgW}Js\u0004wQfVqJ`\u0004\u007fAm\u0004{V4RuHaA:"));
           }
       }
}
