package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class sprhqd {
   public static final sprhqd spr_u2020_ = new sprhqd();
   private static final Map spr_u2026_ = new HashMap();
   private static final Map spr_u203C_ = new HashMap();
   private static final Map spr_u201D_ = new HashMap();
   private static final Map spr_u2031_ = new HashMap();

   static {
      spr_u2026_.put(sprswd.spr_u00A9_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u2026_.put(sprswd.spr_u2022_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u2026_.put(sprswd.spr_u2026_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u2026_.put(sprswd.spr_u203C_, spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u203C_.put(sprswd.spr_u00A9_, sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("-k:k-k"));
      spr_u203C_.put(sprswd.spr_u2022_, sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("EiW"));
      spr_u203C_.put(sprswd.spr_u2026_, sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("o,}"));
      spr_u203C_.put(sprswd.spr_u203C_, sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("EiW"));
      spr_u201D_.put(sprswd.spr_u00A9_, sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("j,},j,\u0001*l*\u00019e*}\\~\bJ\rG\u0007I"));
      spr_u201D_.put(sprswd.spr_u2022_, sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("mA\u007f+oFo+|OoW\u0019TM`HmBc"));
      spr_u201D_.put(sprswd.spr_u2026_, sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("(k:\u0001*l*\u00019e*}\\~\bJ\rG\u0007I"));
      spr_u201D_.put(sprswd.spr_u203C_, sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("mA\u007f+oFo+|OoW\u0019TM`HmBc"));
      spr_u2031_.put(sprswd.spr_u00A9_, sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("j,},j,c\bM"));
      spr_u2031_.put(sprswd.spr_u2022_, sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("mA\u007fIMg"));
      spr_u2031_.put(sprswd.spr_u2026_, sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("(k:c\bM"));
      spr_u2031_.put(sprswd.spr_u203C_, sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("mA\u007fIMg"));
   }

   public static spryxd spr_u2514__u21A0_/* $VF was: spr└↠ */(sprere sprere, sprije sprije, sprch sprch) {
      return spr_u2550__u21A0_/* $VF was: spr═↠ */(sprere, sprije, sprch, null);
   }

   public int spr_u2501__u203B_/* $VF was: spr━※ */(String s) {
      Integer integer;
      if ((integer = (Integer)spr_u2026_.get(s)) == null) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0006\u000e\u0002K\u0010]\u0000T\f\u000e\u000fA\u001b\u000e"))
               .append(s)
               .toString()
         );
      } else {
         return integer;
      }
   }

   public static spryxd spr_u2550__u21A0_/* $VF was: spr═↠ */(sprere sprere, sprije sprije, sprch sprch, sprgi sprgi) {
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j != sprere.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         sprnue sprnue = com.spire.presentation.packages.sprnue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprere.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         spr_u2555__u21A1_/* $VF was: spr╕↡ */(arraylist, sprnue, sprije, sprch, sprgi);
      }

      return new spryxd(arraylist);
   }

   private static void spr_u2555__u21A1_(java.util.List arg0, com.spire.presentation.packages.sprnue arg1, com.spire.presentation.packages.sprije arg2, com.spire.presentation.packages.sprch arg3, com.spire.presentation.packages.sprgi arg4) {
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprnue)(arg1)).spr_u2154__uFE3B_();
      com.spire.presentation.packages.spra recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = (recoveredValue0 instanceof com.spire.presentation.packages.sprbte);
      if ((recoveredValue2 ? 1 : 0) == 0) {
         boolean recoveredValue3 = (recoveredValue1 instanceof com.spire.presentation.packages.sprxne);
         if ((recoveredValue3 ? 1 : 0) == 0) {
            boolean recoveredValue4 = (recoveredValue1 instanceof com.spire.presentation.packages.sprype);
            if ((recoveredValue4 ? 1 : 0) == 0) {
               boolean recoveredValue5 = (recoveredValue1 instanceof com.spire.presentation.packages.sprdqe);
               if ((recoveredValue5 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.packages.sprivd recoveredValue8 = new com.spire.presentation.packages.sprivd((com.spire.presentation.packages.sprdqe)(((com.spire.presentation.packages.sprdqe)(recoveredValue1))), (com.spire.presentation.packages.sprije)(arg2), (com.spire.presentation.packages.sprch)(arg3), (com.spire.presentation.packages.sprgi)(arg4));
                  boolean recoveredValue9 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue8));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprype recoveredValue10 = (com.spire.presentation.packages.sprype)(recoveredValue1);
               com.spire.presentation.packages.sprazd.spr_u2476__u21A0_((java.util.List)(arg0), (com.spire.presentation.packages.sprype)(recoveredValue10), (com.spire.presentation.packages.sprije)(arg2), (com.spire.presentation.packages.sprch)(arg3), (com.spire.presentation.packages.sprgi)(arg4));
               return;
            }
         } else {
            com.spire.presentation.packages.sprxyd recoveredValue13 = new com.spire.presentation.packages.sprxyd((com.spire.presentation.packages.sprxne)(((com.spire.presentation.packages.sprxne)(recoveredValue1))), (com.spire.presentation.packages.sprije)(arg2), (com.spire.presentation.packages.sprch)(arg3), (com.spire.presentation.packages.sprgi)(arg4));
            boolean recoveredValue14 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue13));
            return;
         }
      } else {
         com.spire.presentation.packages.spryud recoveredValue17 = new com.spire.presentation.packages.spryud((com.spire.presentation.packages.sprbte)(((com.spire.presentation.packages.sprbte)(recoveredValue1))), (com.spire.presentation.packages.sprije)(arg2), (com.spire.presentation.packages.sprch)(arg3), (com.spire.presentation.packages.sprgi)(arg4));
         boolean recoveredValue18 = ((java.util.List)(arg0)).add((java.lang.Object)(recoveredValue17));
         return;
      }
   }
}
