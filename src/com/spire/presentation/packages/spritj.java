package com.spire.presentation.packages;

import java.security.InvalidParameterException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.X509Certificate;
import java.util.HashSet;
import java.util.Set;

public class spritj {
   private Set<X509Certificate> spr_u203C_;
   private final sprgak spr_u201D_;
   private int spr_u2031_ = 5;

   public spritj spr_u2155__u2440_/* $VF was: spr⅕⑀ */(Set<X509Certificate> arg0) {
      this.spr_u203C_.addAll(arg0);
      return this;
   }

   // $VF: synthetic method
   public static sprgak spr_u224B__u2444_/* $VF was: spr≋⑄ */(spritj arg0) {
      return arg0.spr_u201D_;
   }

   public spritj spr_u2593__u201D_/* $VF was: spr▓” */(int arg0) {
      if (arg0 < -1) {
         throw new InvalidParameterException(
            sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\u001c1T9\u0015,\u001d9\u00019T$\u0015 \u001ct\u00181\u001a3\u0000<T$\u0015&\u00159\u0011 \u0011&T7\u0015:T:\u001b T6\u0011t\u00181\u0007'T \u001c5\u001atYeZ"
            )
         );
      }

      this.spr_u2031_ = arg0;
      return this;
   }

   public sprivj spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprivj(this, null);
   }

   // $VF: synthetic method
   public static int spr_u2154__u2440_/* $VF was: spr⅔⑀ */(spritj arg0) {
      return arg0.spr_u2031_;
   }

   public spritj(sprgak arg0) {
      this.spr_u203C_ = new HashSet<>();
      this.spr_u201D_ = arg0;
   }

   public spritj(PKIXBuilderParameters arg0) {
      this.spr_u203C_ = new HashSet<>();
      this.spr_u201D_ = new sprmdk(arg0).spr_u2535__u2013_/* $VF was: spr┵– */();
      this.spr_u2031_ = arg0.getMaxPathLength();
   }

   // $VF: synthetic method
   public static Set spr_u2046__u2444_/* $VF was: spr⁆⑄ */(spritj arg0) {
      return arg0.spr_u203C_;
   }
}
