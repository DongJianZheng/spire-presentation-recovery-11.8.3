package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public class sprrgi implements AlgorithmParameterSpec {
   public static final String spr_u203C_ = "X448";
   private final String spr_u201D_;
   public static final String spr_u2031_ = "X25519";

   public String spr_u00AE__u233E_/* $VF was: spr®⌾ */() {
      return this.spr_u201D_;
   }

   public sprrgi(String s) {
      if (s.equalsIgnoreCase("X25519")) {
         this.spr_u201D_ = "X25519";
      } else if (s.equalsIgnoreCase("X448")) {
         this.spr_u201D_ = "X448";
      } else if (s.equals(sprtu.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
         this.spr_u201D_ = "X25519";
      } else if (s.equals(sprtu.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
         this.spr_u201D_ = "X448";
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprfmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZW]\\LVHWFCJ]\u000fZZKY\\\u000fWNTJ\u0003\u000f")).append(s).toString()
         );
      }
   }
}
