package com.spire.presentation.packages;

@sprtea
public class sprmwp {
   private sprbqp spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public sprmwp(sprbqp sprbqp) {
      this.spr_u203C_ = sprbqp;
      this.spr_u2031_ = sprbqp.spr_u2022__u2522_/* $VF was: spr•┢ */(sprbqp);
      this.spr_u201D_ = -1;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u201D_ = -1;
   }

   public int spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprbqp.spr_u253F__u2522_/* $VF was: spr┿┢ */(this.spr_u203C_)[this.spr_u201D_];
   }

   public String spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprbqp.spr_u2553__u2529_/* $VF was: spr╓┩ */(this.spr_u203C_)[this.spr_u201D_];
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u201D_ < sprbqp.spr_u2539__u2529_/* $VF was: spr┹┩ */(this.spr_u203C_)) {
         if (sprbqp.spr_u252A__u2529_/* $VF was: spr┪┩ */(this.spr_u203C_)[this.spr_u201D_] >= 0) {
            return true;
         }
      }

      this.spr_u201D_ = -1;
      return false;
   }





    private void spr_u2539__u2521_() {
        if (this.spr_u201D_ == -1) {
            throw new IllegalStateException(sprksa.spr_u2156__u201C_((String)"k\u000b\n\u0000D\u0010G\u0000X\u0004^\fE\u000b\n\u0016B\n_\tNEH\u0000\n\u0016^\u0004X\u0011O\u0001\n\u0007O\u0003E\u0017OEK\u0006I\u0000Y\u0016C\u000bMEI\u0010X\u0017O\u000b^EA\u0000SEE\u0017\n\u0013K\t_\u0000\u0004"));
        }
    }




   private /* synthetic */ void spr_u253B__u2521_() {
           sprmwp sprmwp2 = this;
           if (sprmwp2.spr_u2031_ != sprbqp.spr_u2022__u2522_((sprbqp)sprmwp2.spr_u203C_)) {
               throw new IllegalStateException(sproxz.spr_u2156__u201C_((String)"A^p\u0016q_vB|Y{WgO5^tE5TpS{\u0016v^tXrSq\u001a5B}S5S{CxSgWa_zX5UtX5XzB5FgYvSpR;"));
           }
       }
}
