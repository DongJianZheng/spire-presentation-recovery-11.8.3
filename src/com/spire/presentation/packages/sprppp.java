package com.spire.presentation.packages;

import java.io.IOException;
import java.net.SocketTimeoutException;

public class sprppp extends sprlxp {
   public final sprqop spr_u2031_;

   @Override
   public void spr_u2122__u2536_/* $VF was: spr™┶ */() {
      this.spr_u2031_.spr_u224C__u2535_/* $VF was: spr≌┵ */(sprmrp.spr_uFEFF__u2014_);
   }

   public sprppp(sprqop sprqop) {
      this.spr_u2031_ = sprqop;
   }

   public void spr_u215E__u2535_/* $VF was: spr⅞┵ */() throws IOException {
      if (this.spr_u322D__u20DF__u2536_/* $VF was: spr㈭⃟┶ */()) {
         throw this.spr_u2476__u2536_/* $VF was: spr⑶┶ */(null);
      }
   }

   @Override
   public IOException spr_u2476__u2536_/* $VF was: spr⑶┶ */(IOException ioexception) {
      SocketTimeoutException sockettimeoutexception = new SocketTimeoutException(sprkqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~/g#e3~"));
      if (ioexception != null) {
         sockettimeoutexception.initCause(ioexception);
      }

      return sockettimeoutexception;
   }
}
