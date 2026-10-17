package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;

public class sprgsl extends sprvsl {
   public sprgsl spr_u2019__u21AE_/* $VF was: spr’↮ */(X500Principal x500principal) {
      if (x500principal != null) {
         this.spr_u2120__u2476_/* $VF was: spr℠⑶ */(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded()));
      }

      return this;
   }

   public sprgsl(BigInteger biginteger) {
      super(biginteger);
   }

   public sprgsl spr_u25A9__u21AE_/* $VF was: spr▩↮ */(X500Principal x500principal) {
      if (x500principal != null) {
         this.spr_u244A__u2476_/* $VF was: spr⑊⑶ */(new sprigm(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded())));
      }

      return this;
   }

   public sprgsl spr_u201C__u201C_/* $VF was: spr““ */(PublicKey publickey) {
      this.spr_u2525__u2476_/* $VF was: spr┥⑶ */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()));
      return this;
   }

   public sprgsl spr_u2013__u21AE_/* $VF was: spr–↮ */(X500Principal x500principal) {
      if (x500principal != null) {
         this.spr_u2578__u2476_/* $VF was: spr╸⑶ */(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(x500principal.getEncoded()));
      }

      return this;
   }
}
