package com.spire.presentation.packages;

@sprtea
public class sprqqp {
   private int spr_u203C_;
   private sprqsp spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public sprqqp(sprqsp arg0) {
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = sprqsp.spr_u2120__u2529_/* $VF was: spr℠┩ */(arg0);
      this.spr_u2031_ = -1;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u2031_ = -1;
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u2031_ < sprqsp.spr_u222F__u2522_/* $VF was: spr∯┢ */(this.spr_u201D_)) {
         if (sprqsp.spr_u2515__u2522_/* $VF was: spr┕┢ */(this.spr_u201D_)[this.spr_u2031_] >= 0) {
            return true;
         }
      }

      this.spr_u2031_ = -1;
      return false;
   }

   public Object spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprqsp.spr_u250F__u2522_/* $VF was: spr┏┢ */(this.spr_u201D_)[this.spr_u2031_];
   }

   public double spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprqsp.spr_u258A__u2529_/* $VF was: spr▊┩ */(this.spr_u201D_)[this.spr_u2031_];
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprqqp sprqqp2 = this;
           if (sprqqp2.spr_u203C_ != sprqsp.spr_u2120__u2529_((sprqsp)sprqqp2.spr_u201D_)) {
               throw new IllegalStateException(sprkrl.spr_u2156__u201C_((String)"\u0006(7`6)14;/<! 9r(33r\"7%<`1(3.5%6lr4:%r%<5?% !&)=.r#3.r.=4r0 /1%7$|"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u2031_ == -1) {
               throw new IllegalStateException(spryno.spr_u2156__u201C_((String)"\u0007}fv(f+v4r2z)}f`.|3\u007f\"3$vf`2r4g#wfq#u)a#3'p%v5`/}!3%f4a#}23-v?3)afe'\u007f3vh"));
           }
       }
}
