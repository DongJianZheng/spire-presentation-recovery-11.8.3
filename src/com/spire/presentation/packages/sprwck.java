package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;

public class sprwck {
   private boolean spr_u2018_;
   private boolean spr_u2020_;
   private BigInteger spr_u2026_;
   private byte[] spr_u203C_;
   private boolean spr_u201D_ = false;
   private final CRLSelector spr_u2031_;

   public sprwck spr_u2524__u201C_/* $VF was: spr┤“ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
      return this;
   }

   public void spr_u250A__u201C_/* $VF was: spr┊“ */(BigInteger biginteger) {
      this.spr_u2026_ = biginteger;
   }

   public sprlxj<? extends CRL> spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprlxj<>(this, null);
   }

   public void spr_u201D__u201C_/* $VF was: spr”“ */(byte[] abyte) {
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public void spr_u25A2__u201C_/* $VF was: spr▢“ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public static boolean spr_u201C__u2444_(sprwck value) { return value.spr_u2018_; }
   public static BigInteger spr_u2519__u2440_(sprwck value) { return value.spr_u2026_; }
   public static byte[] spr_u25A4__u2440_(sprwck value) { return value.spr_u203C_; }
   public static boolean spr_u2122__u2440_(sprwck value) { return value.spr_u2020_; }
   public static boolean spr_u2555__u2440_(sprwck value) { return value.spr_u201D_; }
   public static CRLSelector spr_u232C__u2444_(sprwck value) { return value.spr_u2031_; }

   public sprwck(CRLSelector crlselector) {
      this.spr_u2018_ = false;
      this.spr_u2026_ = null;
      this.spr_u203C_ = null;
      this.spr_u2020_ = false;
      this.spr_u2031_ = (CRLSelector)crlselector.clone();
   }

   public sprwck spr_u2013__u201C_/* $VF was: spr–“ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
      return this;
   }
}
