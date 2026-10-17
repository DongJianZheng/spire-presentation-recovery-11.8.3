package com.spire.presentation.packages;

import java.security.PrivateKey;
import javax.security.auth.x500.X500Principal;

public class sprlol extends sprqnl {
   public sprlol(PrivateKey privatekey, sprnbm sprnbm) {
      this(privatekey, new sprigm(sprnbm));
   }

   public sprlol(PrivateKey privatekey, X500Principal x500principal) {
      this(privatekey, sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded()));
   }

   public sprlol(PrivateKey privatekey, sprigm sprigm) {
      super(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(privatekey.getEncoded()), sprigm);
   }
}
