package com.spire.presentation.packages;

import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;

public class sprlig extends sprjkg {
   public sprlig(X500Principal x500principal, PublicKey publickey) {
      super(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded()), sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()));
   }

   public sprlig(sprnbm sprnbm, PublicKey publickey) {
      super(sprnbm, sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()));
   }
}
