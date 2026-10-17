package com.spire.presentation.packages;

@sprtea
public class sprxop {
   private int spr_u203C_;
   private sprfpp spr_u201D_;
   private int spr_u2031_;

   public String spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprfpp.spr_u322E__u20DE__u2521_/* $VF was: spr㈮⃞┡ */(this.spr_u201D_)[this.spr_u203C_];
   }

   public int spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprfpp.spr_u2339__u2529_/* $VF was: spr⌹┩ */(this.spr_u201D_)[this.spr_u203C_];
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u203C_ = -1;
   }

   @sprtea
   public sprxop(sprfpp sprfpp) {
      this.spr_u201D_ = sprfpp;
      this.spr_u2031_ = sprfpp.spr_u2500__u2521_/* $VF was: spr─┡ */(sprfpp);
      this.spr_u203C_ = -1;
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u203C_ < sprfpp.spr_u322D__u20DF__u2521_/* $VF was: spr㈭⃟┡ */(this.spr_u201D_)) {
         if (sprfpp.spr_u2243__u2521_/* $VF was: spr≃┡ */(this.spr_u201D_)[this.spr_u203C_] >= 0) {
            return true;
         }
      }

      this.spr_u203C_ = -1;
      return false;
   }









    private void spr_u2539__u2521_() {
        if (this.spr_u203C_ == -1) {
            throw new IllegalStateException(sprzme.spr_u2156__u201C_((String)"Kp*{dkg{x\u007f~wep*mbq\u007frn>h{*m~\u007fxjoz*|oxelo>k}i{ymcpm>ikxlop~>a{s>el*hkr\u007f{$"));
        }
    }




   private /* synthetic */ void spr_u253B__u2521_() {
           sprxop sprxop2 = this;
           if (sprxop2.spr_u2031_ != sprfpp.spr_u2500__u2521_((sprfpp)sprxop2.spr_u201D_)) {
               throw new IllegalStateException(sprqqy.spr_u2156__u201C_((String)"N\u0005\u007fM~\u0004y\u0019s\u0002t\fh\u0014:\u0005{\u001e:\u000f\u007f\btMy\u0005{\u0003}\b~A:\u0019r\b:\bt\u0018w\bh\fn\u0004u\u0003:\u000e{\u0003:\u0003u\u0019:\u001dh\u0002y\b\u007f\t4"));
           }
       }
}
