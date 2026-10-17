package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class sprrrg {
   private static final Logger spr_u2031_ = Logger.getLogger(sprrrg.class.getName());

   public abstract byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException;

   public abstract sprvbh spr_u2157_/* $VF was: spr⅗ */();

   public static List<sprzyg> spr_u2444__u2326_/* $VF was: spr⑄⌦ */(sprmam sprmam) throws IOException {
      ArrayList arraylist = new ArrayList();

      label25:
      while (true) {
         for (sprmam sprmamx = sprmam; sprmamx.spr_u257A__u2476_/* $VF was: spr╺⑶ */() == 2; sprmamx = sprmam) {
            try {
               sprxcm sprxcm = (sprxcm)sprmam.spr_u2446__u2476_/* $VF was: spr⑆⑶ */();
               sprmhm sprmhm = spr_u2541__u232B_/* $VF was: spr╁⌫ */(sprmam);
               arraylist.add(new sprzyg(sprxcm, sprmhm));
            } catch (sprwhm sprwhm) {
               if (spr_u2031_.isLoggable(Level.FINE)) {
                  spr_u2031_.fine(
                     new StringBuilder().insert(0, sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("'?=$$=:3t!:?:;#:t'=3:5 !&1nt")).append(sprwhm.getMessage()).toString()
                  );
               }
               continue label25;
            }
         }

         return arraylist;
      }
   }

   public abstract void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException;

   public static void spr_u2532__u2326_(com.spire.presentation.packages.sprmam arg0, java.util.List<com.spire.presentation.packages.sprde> arg1, java.util.List<com.spire.presentation.packages.sprmhm> arg2, java.util.List<java.util.List<com.spire.presentation.packages.sprzyg>> arg3) throws java.io.IOException {
      com.spire.presentation.packages.sprmam recoveredValue0 = (com.spire.presentation.packages.sprmam)(arg0);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprmam)(recoveredValue0)).spr_u257A__u2476_();
         boolean recoveredValue3 = com.spire.presentation.packages.sprrrg.spr_u21A1__u232B_((int)(recoveredValue2));
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprtzl recoveredValue4 = ((com.spire.presentation.packages.sprmam)(arg0)).spr_u2446__u2476_();
            com.spire.presentation.packages.sprtzl recoveredValue5 = recoveredValue4;
            boolean recoveredValue6 = ((java.lang.Object)(recoveredValue4) instanceof com.spire.presentation.packages.sprdbm);
            if ((recoveredValue6 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprnzl recoveredValue7 = (com.spire.presentation.packages.sprnzl)((java.lang.Object)(recoveredValue5));
               com.spire.presentation.packages.sprnzl recoveredValue8 = recoveredValue7;
               com.spire.presentation.packages.sprnvg recoveredValue11 = new com.spire.presentation.packages.sprnvg((com.spire.presentation.packages.sprqbm[])((((com.spire.presentation.packages.sprnzl)(recoveredValue8)).spr_u2517__u2476_())));
               boolean recoveredValue12 = ((java.util.List)(arg1)).add((java.lang.Object)(recoveredValue11));
               com.spire.presentation.packages.sprmhm recoveredValue13 = com.spire.presentation.packages.sprrrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(arg0));
               boolean recoveredValue14 = ((java.util.List)(arg2)).add((java.lang.Object)(recoveredValue13));
               java.util.List recoveredValue15 = com.spire.presentation.packages.sprrrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(arg0));
               boolean recoveredValue16 = ((java.util.List)(arg3)).add((java.lang.Object)(recoveredValue15));
               com.spire.presentation.packages.sprmam recoveredValue17 = (com.spire.presentation.packages.sprmam)(arg0);
               recoveredValue0 = recoveredValue17;
               continue looprecoveredValue1;
            } else {
               com.spire.presentation.packages.sprdbm recoveredValue18 = (com.spire.presentation.packages.sprdbm)((java.lang.Object)(recoveredValue5));
               com.spire.presentation.packages.sprdbm recoveredValue19 = recoveredValue18;
               boolean recoveredValue20 = ((java.util.List)(arg1)).add((java.lang.Object)(recoveredValue19));
               com.spire.presentation.packages.sprmhm recoveredValue21 = com.spire.presentation.packages.sprrrg.spr_u2541__u232B_((com.spire.presentation.packages.sprmam)(arg0));
               boolean recoveredValue22 = ((java.util.List)(arg2)).add((java.lang.Object)(recoveredValue21));
               java.util.List recoveredValue23 = com.spire.presentation.packages.sprrrg.spr_u2444__u2326_((com.spire.presentation.packages.sprmam)(arg0));
               boolean recoveredValue24 = ((java.util.List)(arg3)).add((java.lang.Object)(recoveredValue23));
               com.spire.presentation.packages.sprmam recoveredValue25 = (com.spire.presentation.packages.sprmam)(arg0);
               recoveredValue0 = recoveredValue25;
               continue looprecoveredValue1;
            }
         }
      }
   }

   public abstract sprvbh spr_u2157__u222F_/* $VF was: spr⅗∯ */(byte[] abyte);

   public static sprmhm spr_u2541__u232B_/* $VF was: spr╁⌫ */(sprmam sprmam) throws IOException {
      return sprmam.spr_u257A__u2476_/* $VF was: spr╺⑶ */() == 12 ? (sprmhm)sprmam.spr_u2446__u2476_/* $VF was: spr⑆⑶ */() : null;
   }

   public abstract int spr_u2339_/* $VF was: spr⌹ */();

   public abstract sprvbh spr_u2500__u2326_/* $VF was: spr─⌦ */(long i);

   public abstract Iterator<sprvbh> spr_u201C__u232B_/* $VF was: spr“⌫ */(long i);

   public abstract Iterator<sprvbh> spr_u2339__u232B_/* $VF was: spr⌹⌫ */();

   private static boolean spr_u21A1__u232B_(int arg0) {
      switch (arg0) {
         case 13: case 17: {
         int recoveredValue0 = (int)(1);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return ((recoveredValue0 & 1) != 0);
            }
         }
         }
         default: {
         return ((0 & 1) != 0);
         }
      }
   }
}
