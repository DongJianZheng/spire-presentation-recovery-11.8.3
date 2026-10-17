package com.spire.presentation.packages;

public class sprszda {
   private static boolean spr_u2031_ = true;

   public static com.spire.presentation.packages.sprmja spr_u251A__u215F_(com.spire.presentation.packages.sprnxm arg0) {
      com.spire.presentation.packages.sprplia recoveredValue1 = new com.spire.presentation.packages.sprplia((com.spire.presentation.packages.sprnxm)(arg0));
      com.spire.presentation.packages.sprplia recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = com.spire.presentation.packages.sprszda.spr_u2031_;
      if ((recoveredValue3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprszda.spr_u2547__u215E_((com.spire.presentation.packages.sprnxm)(arg0), (com.spire.presentation.packages.sprplia)(recoveredValue2));
         return (com.spire.presentation.packages.sprmja)(recoveredValue2);
      } else {
         com.spire.presentation.packages.sprszda.spr_u250A__u215F_((com.spire.presentation.packages.sprnxm)(arg0), (com.spire.presentation.packages.sprplia)(recoveredValue2));
         return (com.spire.presentation.packages.sprmja)(recoveredValue2);
      }
   }

   public static void spr_u25A6__u215E_/* $VF was: spr▦⅞ */(spruym spruym, sprmja sprmja) {
      sprmja.spr_u254B__u2019_/* $VF was: spr╋’ */().spr_u2446__u21C7__uFEFF__u2014_/* $VF was: spr⑆⇇﻿— */();
      spruym.spr_u00B6__u2503_/* $VF was: spr¶┃ */();
   }

   private static void spr_u250A__u215F_(com.spire.presentation.packages.sprnxm arg0, com.spire.presentation.packages.sprplia arg1) {
      com.spire.presentation.packages.sprptda recoveredValue1 = new com.spire.presentation.packages.sprptda((com.spire.presentation.packages.sprnxm)(arg0), (com.spire.presentation.packages.sprplia)(arg1));
      boolean recoveredValue2 = com.spire.presentation.packages.sprimha.spr_uFE3C__u21C7__uFEFF__u2014_((com.spire.presentation.packages.sprauda)(recoveredValue1));
      return;
   }

   private static void spr_u2547__u215E_(com.spire.presentation.packages.sprnxm arg0, com.spire.presentation.packages.sprplia arg1) {
      tryExitrecoveredValue0: {
try {
         ((com.spire.presentation.packages.sprnxm)(arg0)).spr_u25A2__u2501_();
         
         break tryExitrecoveredValue0;
      } catch (java.lang.RuntimeException recoveredValue2) {
         tryExitrecoveredValue3: {
   try {
            com.spire.presentation.packages.spruym recoveredValue4 = ((com.spire.presentation.packages.sprnxm)(arg0)).spr_u224B__u2502_();
            ((com.spire.presentation.packages.spruym)(recoveredValue4)).spr_u2520__u2502_((java.lang.RuntimeException)(recoveredValue2));
            
            break tryExitrecoveredValue3;
         } catch (java.lang.Throwable recoveredValue6) {
            ((com.spire.presentation.packages.sprplia)(arg1)).spr_u25A8__u203C__uFEFF__u2014_();
            throw recoveredValue6;
         }
         }
         ((com.spire.presentation.packages.sprplia)(arg1)).spr_u25A8__u203C__uFEFF__u2014_();
         return;
      } catch (java.lang.Throwable recoveredValue7) {
         ((com.spire.presentation.packages.sprplia)(arg1)).spr_u25A8__u203C__uFEFF__u2014_();
         throw recoveredValue7;
      }
      }
      ((com.spire.presentation.packages.sprplia)(arg1)).spr_u25A8__u203C__uFEFF__u2014_();
      return;
   }
}
