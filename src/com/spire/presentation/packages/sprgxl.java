package com.spire.presentation.packages;

public class sprgxl extends sprjpl {
   public com.spire.presentation.packages.sprovl spr_u2594__u244A_(com.spire.presentation.packages.sprsv arg0, com.spire.presentation.packages.sprmh arg1) throws com.spire.presentation.packages.sprlyl {
      com.spire.presentation.packages.sprovl recoveredValue0 = this.spr_u2557__u244A_((com.spire.presentation.packages.sprsv)(arg0), (com.spire.presentation.packages.sprmh)(arg1));
      return (com.spire.presentation.packages.sprovl)(recoveredValue0);
   }

   private com.spire.presentation.packages.sprovl spr_u2557__u244A_(com.spire.presentation.packages.sprsv arg0, com.spire.presentation.packages.sprmh arg1) throws com.spire.presentation.packages.sprlyl {
      java.io.ByteArrayOutputStream recoveredValue1 = new java.io.ByteArrayOutputStream();
      java.io.ByteArrayOutputStream recoveredValue2 = recoveredValue1;
      java.io.OutputStream recoveredValue11;
      tryExitrecoveredValue3: {
try {
         java.io.OutputStream recoveredValue4 = ((com.spire.presentation.packages.sprmh)(arg1)).spr_u2440_((java.io.OutputStream)(recoveredValue2));
         java.io.OutputStream recoveredValue5 = recoveredValue4;
         ((com.spire.presentation.packages.sprsv)(arg0)).spr_u21AE__uFEFF__u2014_((java.io.OutputStream)(recoveredValue5));
         ((java.io.OutputStream)(recoveredValue5)).close();
         recoveredValue11 = (java.io.OutputStream)(recoveredValue5);
         break tryExitrecoveredValue3;
      } catch (java.io.IOException recoveredValue7) {
         com.spire.presentation.packages.sprlyl recoveredValue10 = new com.spire.presentation.packages.sprlyl((java.lang.String)(("")));
         throw recoveredValue10;
      }
      }
      byte[] recoveredValue12 = ((java.io.ByteArrayOutputStream)(recoveredValue2)).toByteArray();
      byte[] recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprddm recoveredValue14 = ((com.spire.presentation.packages.sprmh)(arg1)).spr_u250C_();
      com.spire.presentation.packages.sprddm recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprfwm recoveredValue17 = new com.spire.presentation.packages.sprfwm((byte[])(recoveredValue13));
      com.spire.presentation.packages.sprfwm recoveredValue18 = recoveredValue17;
      com.spire.presentation.packages.sprnum recoveredValue21 = new com.spire.presentation.packages.sprnum((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprsv)(arg0)).spr_u322C__u20DD__uFEFF__u2014_())), (com.spire.presentation.packages.sprddm)(recoveredValue15), (com.spire.presentation.packages.sproug)(recoveredValue18));
      com.spire.presentation.packages.sprnum recoveredValue22 = recoveredValue21;
      java.lang.Object recoveredValue23 = null;
      com.spire.presentation.packages.sprak recoveredValue24 = ((com.spire.presentation.packages.sprjpl)(this)).spr_u2031_;
      if (recoveredValue24 == null) {
         com.spire.presentation.packages.sprlvm recoveredValue29 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprgz.spr_uFEFF__u2014_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprnnm((com.spire.presentation.packages.sprnum)(recoveredValue22), (com.spire.presentation.packages.spridn)((com.spire.presentation.packages.spridn)(recoveredValue23))))));
         com.spire.presentation.packages.sprlvm recoveredValue30 = recoveredValue29;
         com.spire.presentation.packages.sprovl recoveredValue32 = new com.spire.presentation.packages.sprovl((com.spire.presentation.packages.sprlvm)(recoveredValue30));
         return (com.spire.presentation.packages.sprovl)(recoveredValue32);
      } else {
         com.spire.presentation.packages.sprak recoveredValue33 = ((com.spire.presentation.packages.sprjpl)(this)).spr_u2031_;
         java.util.Map recoveredValue34 = java.util.Collections.EMPTY_MAP;
         com.spire.presentation.packages.sprjpm recoveredValue35 = ((com.spire.presentation.packages.sprak)(recoveredValue33)).spr_u2242_((java.util.Map)(recoveredValue34));
         com.spire.presentation.packages.sprjpm recoveredValue36 = recoveredValue35;
         com.spire.presentation.packages.sprufn recoveredValue39 = new com.spire.presentation.packages.sprufn((com.spire.presentation.packages.sprrvm)((((com.spire.presentation.packages.sprjpm)(recoveredValue36)).spr_u251F__u21C7_())));
         com.spire.presentation.packages.sprufn recoveredValue40 = recoveredValue39;
         com.spire.presentation.packages.sprlvm recoveredValue45 = new com.spire.presentation.packages.sprlvm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprgz.spr_uFEFF__u2014_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprnnm((com.spire.presentation.packages.sprnum)(recoveredValue22), (com.spire.presentation.packages.spridn)(recoveredValue40)))));
         com.spire.presentation.packages.sprlvm recoveredValue46 = recoveredValue45;
         com.spire.presentation.packages.sprovl recoveredValue48 = new com.spire.presentation.packages.sprovl((com.spire.presentation.packages.sprlvm)(recoveredValue46));
         return (com.spire.presentation.packages.sprovl)(recoveredValue48);
      }
   }
}
