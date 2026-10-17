package com.spire.presentation.packages;

public class sprsjk {
   private final sprxp spr_u201D_;
   private final byte[] spr_u2031_;

   public sprsjk(sprxp sprxp, byte[] abyte) {
      this.spr_u201D_ = sprxp;
      this.spr_u2031_ = abyte;
   }

   public sprlfh spr_u2542__u2013_/* $VF was: spr╂– */(byte[] abyte) {
      try {
         return sprlfh.spr_u25A8__u232D_/* $VF was: spr▨⌭ */(
            sprcih.spr_u244A__u232C_/* $VF was: spr⑊⌬ */()
               .spr_u253B__u232D_/* $VF was: spr┻⌭ */(new sprjfh(this.spr_u2031_))
               .spr_u2514__u232E_/* $VF was: spr└⌮ */(this.spr_u201D_.spr_u2589__u2013_/* $VF was: spr▉– */(abyte))
               .spr_u232C__u232D_/* $VF was: spr⌬⌭ */()
         );
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }
}
