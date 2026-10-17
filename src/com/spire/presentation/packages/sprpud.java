package com.spire.presentation.packages;

import java.security.PrivateKey;
import javax.security.auth.x500.X500Principal;

public class sprpud extends sprctd {
   public sprpud(PrivateKey privatekey, sprmee sprmee) {
      super(sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(privatekey.getEncoded()), sprmee);
   }

   public sprpud(PrivateKey privatekey, spruhe spruhe) {
      this(privatekey, new sprmee(spruhe));
   }

   public sprpud(PrivateKey privatekey, X500Principal x500principal) {
      this(privatekey, spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded()));
   }
}
