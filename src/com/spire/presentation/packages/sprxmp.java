package com.spire.presentation.packages;

import java.io.IOException;
import java.util.logging.Level;

public class sprxmp extends sprynp {
   public final sprawp spr_u201D_;
   public final sprqop spr_u2031_;

   public sprxmp(sprawp sprawp, String s, Object[] aobject, sprqop sprqop) {
      super(s, aobject);
      this.spr_u201D_ = sprawp;
      this.spr_u2031_ = sprqop;
   }

   @Override
   public void spr_u2513__u2534_/* $VF was: spr┓┴ */() {
      try {
         sprxvp.spr_u246B__u2535_/* $VF was: spr⑫┵ */(this.spr_u201D_.spr_u2031_).spr_u2508__u2534_/* $VF was: spr┈┴ */(this.spr_u2031_);
      } catch (IOException ioexception1) {
         sprlyp.spr_u2031_
            .log(
               Level.INFO,
               new StringBuilder()
                  .insert(
                     0,
                     sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "?R\u0018M\u001cD:O\u0017N\u001cC\rI\u0016NWl\u0010S\rE\u0017E\u000b\u0000\u001fA\u0010L\fR\u001c\u0000\u001fO\u000b\u0000"
                     )
                  )
                  .append(sprxvp.spr_u251A__u2534_/* $VF was: spr┚┴ */(this.spr_u201D_.spr_u2031_))
                  .toString(),
               ioexception1
            );

         try {
            this.spr_u2031_.spr_u2511__u2534_/* $VF was: spr┑┴ */(sprmrp.spr_u2026_);
         } catch (IOException ioexception) {
         }
      }
   }
}
