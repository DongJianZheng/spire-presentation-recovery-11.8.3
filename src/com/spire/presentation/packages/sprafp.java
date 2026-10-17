package com.spire.presentation.packages;

@sprtea
public class sprafp extends sprqep {
   @sprtea
   @Override
   public sprwvn spr_u2022__u250D_/* $VF was: spr•┍ */() {
      try {
         sprmjp sprmjp = new sprmjp(false);
         String[] astring;
         int i = (astring = spr_u00AE__u2527_/* $VF was: spr®┧ */()).length;

         int j;
         for (int k = j = 0; k < i; k = ++j) {
            String s;
            if (sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s = astring[j]) && sprsyia.spr_u2547__u2516_/* $VF was: spr╇┖ */(s)) {
               try {
                  for (String s2 : sprpro.spr_u2444__u251A_/* $VF was: spr⑄┚ */(s, true)) {
                     sprmjp.spr_u203C__u2529_/* $VF was: spr‼┩ */(s2, s2);
                  }
               } catch (Exception exception) {
                  String s1 = exception.getMessage();
               }
            }
         }

         if (sprnsp.spr_u2154__u252A_/* $VF was: spr⅔┪ */() == 0) {
            sprefp.spr_u2102__u2520_/* $VF was: sprℂ┠ */(sprmjp);
         }

         sprwvn sprwvn = new sprwvn();
         if (sprmjp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            sprtcp sprtcpx;
            sprtcp sprtcpx__local34_20 = sprtcpx = sprmjp.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

            while (sprtcpx__local34_20.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
               sprtcpx__local34_20 = sprtcpx__local34_20;
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, new sprxgp(sprtcpx__local34_20.spr_u2594__u2521_/* $VF was: spr▔┡ */()));
            }
         }

         return sprwvn;
      } catch (Exception exception1) {
         return new sprwvn();
      }
   }

   public static String[] spr_u00AE__u2527_/* $VF was: spr®┧ */() {
      switch (sprnsp.spr_u2154__u252A_/* $VF was: spr⅔┪ */()) {
         case 0:

            String[] astring1 = new String[1];
            boolean flag1 = true;
            astring1[0] = sprefp.spr_u251E__u2528_/* $VF was: spr┞┨ */();
            return astring1;
         case 1:
            return sprefp.spr_u2590__u2528_/* $VF was: spr▐┨ */();
         case 2:
         case 4:
            String[] astring = new String[1];
            boolean flag = true;
            astring[0] = spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0007Q)J*J2\u0017\rW%L8");
            return astring;
         case 3:
            return sprefp.spr_u2592__u2528_/* $VF was: spr▒┨ */();
         default:
            String[] astring2 = new String[0];
            boolean flag2 = true;
            return astring2;
      }
   }

   public sprafp(int i) {
      super(i);
   }

   public sprafp() {
   }
}
