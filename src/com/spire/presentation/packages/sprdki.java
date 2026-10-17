package com.spire.presentation.packages;

import java.security.Provider;

public class sprdki extends sprkhi {
   private static volatile Provider spr_u201D_;

   public sprdki() {
      super(spr_u257F__u233C_/* $VF was: spr╿⌼ */());
   }


    private static synchronized java.security.Provider spr_u257F__u233C_() {
      java.lang.String recoveredValue0 = "BC";
      java.security.Provider recoveredValue1 = java.security.Security.getProvider((java.lang.String)(recoveredValue0));
      java.security.Provider recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((java.lang.Object)(recoveredValue1) instanceof com.spire.presentation.packages.sprsci);
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         return (java.security.Provider)(recoveredValue2);
      }
      java.security.Provider recoveredValue4 = com.spire.presentation.packages.sprdki.spr_u201D_;
      if (!(recoveredValue4 == null)) {
         java.security.Provider recoveredValue5 = com.spire.presentation.packages.sprdki.spr_u201D_;
         return (java.security.Provider)(recoveredValue5);
      }
      com.spire.presentation.packages.sprsci recoveredValue7 = new com.spire.presentation.packages.sprsci();
      com.spire.presentation.packages.sprdki.spr_u201D_ = recoveredValue7;
      java.security.Provider recoveredValue8 = com.spire.presentation.packages.sprdki.spr_u201D_;
      return (java.security.Provider)(recoveredValue8);
   }
}
