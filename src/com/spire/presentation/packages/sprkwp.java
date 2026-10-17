package com.spire.presentation.packages;

@sprtea
public class sprkwp {
   private int spr_u203C_;
   private sprzsp spr_u201D_;
   private int spr_u2031_;

   public int spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprzsp.spr_u2524__u2522_/* $VF was: spr┤┢ */(this.spr_u201D_)[this.spr_u2031_];
   }

   @sprtea
   public sprkwp(sprzsp sprzsp) {
      this.spr_u201D_ = sprzsp;
      this.spr_u203C_ = sprzsp.spr_u2556__u2529_/* $VF was: spr╖┩ */(sprzsp);
      this.spr_u2031_ = -1;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u2031_ = -1;
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u2031_ < sprzsp.spr_u222B__u2522_/* $VF was: spr∫┢ */(this.spr_u201D_)) {
         if (sprzsp.spr_u2580__u2522_/* $VF was: spr▀┢ */(this.spr_u201D_)[this.spr_u2031_] >= 0) {
            return true;
         }
      }

      this.spr_u2031_ = -1;
      return false;
   }

   public int spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprzsp.spr_u257D__u2529_/* $VF was: spr╽┩ */(this.spr_u201D_)[this.spr_u2031_];
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprkwp sprkwp2 = this;
           if (sprkwp2.spr_u203C_ != sprzsp.spr_u2556__u2529_((sprzsp)sprkwp2.spr_u201D_)) {
               throw new IllegalStateException(sprvro.spr_u2156__u201C_((String)"\u0019*(b)+.6$-##?;m*,1m ('#b.*,,*')nm6%'m'#7 '?#9+\",m!,,m,\"6m2?-.'(&c"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u2031_ == -1) {
               throw new IllegalStateException(sprvsr.spr_u2156__u201C_((String)"$dEo\u000b\u007f\bo\u0017k\u0011c\ndEy\re\u0010f\u0001*\u0007oEy\u0011k\u0017~\u0000nEh\u0000l\nx\u0000*\u0004i\u0006o\u0016y\fd\u0002*\u0006\u007f\u0017x\u0000d\u0011*\u000eo\u001c*\nxE|\u0004f\u0010oK"));
           }
       }
}
