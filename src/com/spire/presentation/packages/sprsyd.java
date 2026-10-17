package com.spire.presentation.packages;

public class sprsyd extends spravd {
   public com.spire.presentation.packages.sprayd spr_u2585__u21A1_(com.spire.presentation.packages.sprql arg0, com.spire.presentation.packages.sproa arg1) throws com.spire.presentation.packages.sprlqd {
      com.spire.presentation.packages.sprayd recoveredValue0 = this.spr_u2018__u21A0_((com.spire.presentation.packages.sprql)(arg0), (com.spire.presentation.packages.sproa)(arg1));
      return (com.spire.presentation.packages.sprayd)(recoveredValue0);
   }

   private com.spire.presentation.packages.sprayd spr_u2018__u21A0_(com.spire.presentation.packages.sprql arg0, com.spire.presentation.packages.sproa arg1) throws com.spire.presentation.packages.sprlqd {
      java.io.ByteArrayOutputStream recoveredValue1 = new java.io.ByteArrayOutputStream();
      java.io.ByteArrayOutputStream recoveredValue2 = recoveredValue1;
      java.io.OutputStream recoveredValue11;
      tryExitrecoveredValue3: {
try {
         java.io.OutputStream recoveredValue4 = ((com.spire.presentation.packages.sproa)(arg1)).spr_u2440_((java.io.OutputStream)(recoveredValue2));
         java.io.OutputStream recoveredValue5 = recoveredValue4;
         ((com.spire.presentation.packages.sprql)(arg0)).spr_u21AE__uFEFF__u2014_((java.io.OutputStream)(recoveredValue5));
         ((java.io.OutputStream)(recoveredValue5)).close();
         recoveredValue11 = (java.io.OutputStream)(recoveredValue5);
         break tryExitrecoveredValue3;
      } catch (java.io.IOException recoveredValue7) {
         com.spire.presentation.packages.sprlqd recoveredValue10 = new com.spire.presentation.packages.sprlqd((java.lang.String)(("")));
         throw recoveredValue10;
      }
      }
      byte[] recoveredValue12 = ((java.io.ByteArrayOutputStream)(recoveredValue2)).toByteArray();
      byte[] recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprije recoveredValue14 = ((com.spire.presentation.packages.sproa)(arg1)).spr_u250C_();
      com.spire.presentation.packages.sprije recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprnle recoveredValue17 = new com.spire.presentation.packages.sprnle((byte[])(recoveredValue13));
      com.spire.presentation.packages.sprnle recoveredValue18 = recoveredValue17;
      com.spire.presentation.packages.spreoe recoveredValue21 = new com.spire.presentation.packages.spreoe((com.spire.presentation.packages.sprtzd)((((com.spire.presentation.packages.sprql)(arg0)).spr_u322C__u20DD__uFEFF__u2014_())), (com.spire.presentation.packages.sprije)(recoveredValue15), (com.spire.presentation.packages.sprxue)(recoveredValue18));
      com.spire.presentation.packages.spreoe recoveredValue22 = recoveredValue21;
      java.lang.Object recoveredValue23 = null;
      com.spire.presentation.packages.sprn recoveredValue24 = ((com.spire.presentation.packages.spravd)(this)).spr_u2031_;
      if (recoveredValue24 == null) {
         com.spire.presentation.packages.sprnte recoveredValue29 = new com.spire.presentation.packages.sprnte((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprgl.spr_u2022_)), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprbwe((com.spire.presentation.packages.spreoe)(recoveredValue22), (com.spire.presentation.packages.sprere)((com.spire.presentation.packages.sprere)(recoveredValue23))))));
         com.spire.presentation.packages.sprnte recoveredValue30 = recoveredValue29;
         com.spire.presentation.packages.sprayd recoveredValue32 = new com.spire.presentation.packages.sprayd((com.spire.presentation.packages.sprnte)(recoveredValue30));
         return (com.spire.presentation.packages.sprayd)(recoveredValue32);
      } else {
         com.spire.presentation.packages.sprn recoveredValue33 = ((com.spire.presentation.packages.spravd)(this)).spr_u2031_;
         java.util.HashMap recoveredValue35 = new java.util.HashMap();
         com.spire.presentation.packages.sprvte recoveredValue36 = ((com.spire.presentation.packages.sprn)(recoveredValue33)).spr_u2242_((java.util.Map)(recoveredValue35));
         com.spire.presentation.packages.sprvte recoveredValue37 = recoveredValue36;
         com.spire.presentation.packages.sprgve recoveredValue40 = new com.spire.presentation.packages.sprgve((com.spire.presentation.packages.sprlre)((((com.spire.presentation.packages.sprvte)(recoveredValue37)).spr_u251F__u21C7_())));
         com.spire.presentation.packages.sprgve recoveredValue41 = recoveredValue40;
         com.spire.presentation.packages.sprnte recoveredValue46 = new com.spire.presentation.packages.sprnte((com.spire.presentation.packages.sprtzd)((com.spire.presentation.packages.sprgl.spr_u2022_)), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprbwe((com.spire.presentation.packages.spreoe)(recoveredValue22), (com.spire.presentation.packages.sprere)(recoveredValue41)))));
         com.spire.presentation.packages.sprnte recoveredValue47 = recoveredValue46;
         com.spire.presentation.packages.sprayd recoveredValue49 = new com.spire.presentation.packages.sprayd((com.spire.presentation.packages.sprnte)(recoveredValue47));
         return (com.spire.presentation.packages.sprayd)(recoveredValue49);
      }
   }
}
