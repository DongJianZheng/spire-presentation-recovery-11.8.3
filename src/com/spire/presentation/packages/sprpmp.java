package com.spire.presentation.packages;

@sprtea
public class sprpmp {
   private int spr_u203C_;
   private spromp spr_u201D_;
   private int spr_u2031_;

   public int spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return spromp.spr_u2518__u2522_/* $VF was: spr┘┢ */(this.spr_u201D_)[this.spr_u2031_];
   }

   public Object spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return spromp.spr_u2243__u2522_/* $VF was: spr≃┢ */(this.spr_u201D_)[this.spr_u2031_];
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u2031_ < spromp.spr_u2019__u2522_/* $VF was: spr’┢ */(this.spr_u201D_)) {
         if (spromp.spr_u2556__u2522_/* $VF was: spr╖┢ */(this.spr_u201D_)[this.spr_u2031_] >= 0) {
            return true;
         }
      }

      this.spr_u2031_ = -1;
      return false;
   }

   @sprtea
   public sprpmp(spromp spromp) {
      this.spr_u201D_ = spromp;
      this.spr_u203C_ = spromp.spr_u2540__u2522_/* $VF was: spr╀┢ */(spromp);
      this.spr_u2031_ = -1;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u2031_ = -1;
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprpmp sprpmp2 = this;
           if (sprpmp2.spr_u203C_ != spromp.spr_u2540__u2522_((spromp)sprpmp2.spr_u201D_)) {
               throw new IllegalStateException(sprzzz.spr_u2156__u201C_((String)"\u000b\u0006:N;\u0007<\u001a6\u00011\u000f-\u0017\u007f\u0006>\u001d\u007f\f:\u000b1N<\u0006>\u00008\u000b;B\u007f\u001a7\u000b\u007f\u000b1\u001b2\u000b-\u000f+\u00070\u0000\u007f\r>\u0000\u007f\u00000\u001a\u007f\u001e-\u0001<\u000b:\nq"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u2031_ == -1) {
               throw new IllegalStateException(sprtwn.spr_u2156__u201C_((String)"\u0019qxz6j5z*~,v7qxl0p-s<?:zxl,~*k={x}=y7m=?9|;z+l1q??;j*m=q,?3z!?7mxi9s-zv"));
           }
       }
}
