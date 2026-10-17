package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprxto implements sprpt {
   private static final int spr_u2026_ = 44;
   private int spr_u203C_ = 65536;
   private spravp spr_u201D_ = new spravp(true);
   private static final int spr_u2031_ = 20;

   public sprxto() {
   }

   @Override
   public void spr_u215E__u00AC_/* $VF was: spr⅞¬ */(int i) {
      this.spr_u203C_ = i;
   }

   @Override
   public byte[] spr_u2519__u00A9_/* $VF was: spr┙© */() {
      sprpdja sprpdja = new sprpdja();

      try {
         this.spr_u251F__u00AC_/* $VF was: spr┟¬ */(sprpdja);
         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public sprxto(int i) {
      this();
      this.spr_u203C_ = i;
   }

   @Override
   public void spr_u250A__u00AC_/* $VF was: spr┊¬ */(String s, byte[] abyte) {
      this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, abyte);
   }

   @Override
   public int spr_u2581__u00AC_/* $VF was: spr▁¬ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u251F__u00AC_/* $VF was: spr┟¬ */(spreen spreen) {
      sprruo sprruo = new sprruo(spreen);
      long i;
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */((i = spreen.spr_u25A6_/* $VF was: spr▦ */()) + 44L);
      long j;
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */((j = spreen.spr_u25A6_/* $VF was: spr▦ */()) + 20 * this.spr_u201D_.size());
      long k = spreen.spr_u25A6_/* $VF was: spr▦ */();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); k = spreen.spr_u25A6_/* $VF was: spr▦ */()) {
         sprnyja sprnyja;
         String s = (String)(sprnyja = (sprnyja)iterator.next()).getKey();
         byte[] abyte = (byte[])sprnyja.getValue();
         if ("head".equals(s)) {
            abyte[8] = 0;
            abyte[9] = 0;
            abyte[10] = 0;
            abyte[11] = 0;
         }

         int l = spr_u2547__u2524_/* $VF was: spr╇┤ */(abyte);
         if ("head".equals(s)) {
            byte[] abyte2 = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(this.spr_u2019__u2524_/* $VF was: spr’┤ */(abyte));
            abyte[8] = abyte2[3];
            abyte[9] = abyte2[2];
            abyte[10] = abyte2[1];
            abyte[11] = abyte2[0];
         }

         byte[] abyte1;
         if ((abyte1 = sprwfp.spr_u222C__u2503_/* $VF was: spr∬┃ */(abyte, 1)).length >= abyte.length) {
            abyte1 = abyte;
         }

         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(j);
         spr_u2551__u2524_/* $VF was: spr║┤ */(sprruo, s, (int)k, abyte1.length, abyte.length, l);
         j += 20L;
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(k);
         sprruo.spr_u2581__u2513_/* $VF was: spr▁┓ */(abyte1, 0, abyte1.length);
         iterator1 = iterator;
         spr_u215A__u251C_/* $VF was: spr⅚├ */(sprruo);
      }

      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
      this.spr_u2023__u2524_/* $VF was: spr‣┤ */(sprruo);
   }

   private static void spr_u215A__u251C_(com.spire.presentation.packages.sprruo arg0) {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprruo)(arg0)).spr_u251A__u250B_();
      com.spire.presentation.packages.sprmvo.spr_u2102__u2516_((com.spire.presentation.packages.spreen)(recoveredValue0), (int)(4));
      return;
   }

   private void spr_u2023__u2524_(com.spire.presentation.packages.sprruo arg0) {
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(2001684038));
      int recoveredValue1 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(recoveredValue1));
      com.spire.presentation.packages.spreen recoveredValue3 = ((com.spire.presentation.packages.sprruo)(arg0)).spr_u251A__u250B_();
      long recoveredValue4 = ((com.spire.presentation.packages.spreen)(recoveredValue3)).spr_u2031__u2013_();
      int recoveredValue5 = (int)(recoveredValue4);
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(recoveredValue5));
      com.spire.presentation.packages.spravp recoveredValue7 = this.spr_u201D_;
      int recoveredValue8 = ((com.spire.presentation.packages.spravp)(recoveredValue7)).size();
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2501__u2517_((int)(recoveredValue8));
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2501__u2517_((int)(0));
      int recoveredValue11 = this.spr_u2103__u251C_();
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(recoveredValue11));
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2501__u2517_((int)(1));
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2501__u2517_((int)(0));
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(0));
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(0));
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(0));
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(0));
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(0));
      return;
   }

   private static int spr_u2547__u2524_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 + 3);
      long recoveredValue2 = (long)(recoveredValue1);
      long recoveredValue3 = (recoveredValue2 & 4294967292L);
      int recoveredValue4 = (int)(recoveredValue3);
      byte[] recoveredValue5 = new byte[recoveredValue4];
      byte[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = arg0.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue6), (int)(0), (int)(recoveredValue7));
      int recoveredValue8 = com.spire.presentation.packages.sprkto.spr_u2547__u2524_((byte[])(recoveredValue6));
      return (int)(recoveredValue8);
   }

   private int spr_u2019__u2524_(byte[] arg0) {
      com.spire.presentation.packages.sprfso recoveredValue2 = new com.spire.presentation.packages.sprfso((int)((((com.spire.presentation.packages.sprxto)(this)).spr_u203C_)));
      com.spire.presentation.packages.sprfso recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.spravp recoveredValue4 = ((com.spire.presentation.packages.sprxto)(this)).spr_u201D_;
      java.util.Iterator recoveredValue5 = ((java.lang.Iterable)(recoveredValue4)).iterator();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      java.util.Iterator recoveredValue7 = (java.util.Iterator)(recoveredValue5);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            byte[] recoveredValue10 = ((com.spire.presentation.packages.sprfso)(recoveredValue3)).spr_u2519__u00A9_();
            byte[] recoveredValue11 = recoveredValue10;
            int recoveredValue12 = com.spire.presentation.packages.sprkto.spr_u2547__u2524_((byte[])(recoveredValue11));
            long recoveredValue13 = (long)(recoveredValue12);
            long recoveredValue14 = (2981146554L - recoveredValue13);
            long recoveredValue15 = (recoveredValue14 & 4294967295L);
            int recoveredValue16 = (int)(recoveredValue15);
            return (int)(recoveredValue16);
         } else {
            java.lang.Object recoveredValue17 = ((java.util.Iterator)(recoveredValue6)).next();
            com.spire.presentation.packages.sprnyja recoveredValue18 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue17));
            com.spire.presentation.packages.sprnyja recoveredValue19 = recoveredValue18;
            java.lang.Object recoveredValue20 = ((com.spire.presentation.packages.sprnyja)(recoveredValue18)).getKey();
            java.lang.String recoveredValue21 = (java.lang.String)((java.lang.Object)(recoveredValue20));
            java.lang.String recoveredValue22 = recoveredValue21;
            java.lang.Object recoveredValue23 = ((com.spire.presentation.packages.sprnyja)(recoveredValue19)).getValue();
            byte[] recoveredValue24 = (byte[])((java.lang.Object)(recoveredValue23));
            byte[] recoveredValue25 = (byte[])((java.lang.Object)(recoveredValue24));
            byte[] recoveredValue26 = recoveredValue25;
            java.lang.String recoveredValue27 = "head";
            boolean recoveredValue28 = ((java.lang.String)(recoveredValue27)).equals((java.lang.Object)(recoveredValue22));
            if ((recoveredValue28 ? 1 : 0) == 0) {
               ((com.spire.presentation.packages.sprfso)(recoveredValue3)).spr_u250A__u00AC_((java.lang.String)(recoveredValue22), (byte[])(recoveredValue26));
               java.util.Iterator recoveredValue29 = (java.util.Iterator)(recoveredValue6);
               recoveredValue7 = recoveredValue29;
               continue looprecoveredValue8;
            } else {
               byte[] recoveredValue30 = arg0;
               ((com.spire.presentation.packages.sprfso)(recoveredValue3)).spr_u250A__u00AC_((java.lang.String)(recoveredValue22), (byte[])(recoveredValue30));
               java.util.Iterator recoveredValue31 = (java.util.Iterator)(recoveredValue6);
               recoveredValue7 = recoveredValue31;
               continue looprecoveredValue8;
            }
         }
      }
   }

   private static void spr_u2551__u2524_(com.spire.presentation.packages.sprruo arg0, java.lang.String arg1, int arg2, int arg3, int arg4, int arg5) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((java.lang.String)(arg1)).length();
         if (recoveredValue2 >= recoveredValue4) {
            ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(arg2));
            ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(arg3));
            ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(arg4));
            ((com.spire.presentation.packages.sprruo)(arg0)).spr_u2536__u2517_((int)(arg5));
            return;
         } else {
            int recoveredValue5 = recoveredValue1 + (1);
            char recoveredValue6 = ((java.lang.String)(arg1)).charAt((int)(recoveredValue1));
            byte recoveredValue7 = (byte)(recoveredValue6);
            ((com.spire.presentation.packages.sprruo)(arg0)).spr_u00AE__u2503_((byte)(recoveredValue7));
            int recoveredValue8 = (int)(recoveredValue5);
            int recoveredValue9 = (int)(recoveredValue5);
            recoveredValue1 = recoveredValue8;
            recoveredValue2 = recoveredValue9;
            continue looprecoveredValue3;
         }
      }
   }

   private int spr_u2103__u251C_() {
      int recoveredValue0 = 12;
      com.spire.presentation.packages.spravp recoveredValue1 = ((com.spire.presentation.packages.sprxto)(this)).spr_u201D_;
      int recoveredValue2 = ((com.spire.presentation.packages.spravp)(recoveredValue1)).size();
      int recoveredValue3 = (16 * recoveredValue2);
      int recoveredValue4 = (12 + recoveredValue3);
      int recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.spravp recoveredValue6 = ((com.spire.presentation.packages.sprxto)(this)).spr_u201D_;
      java.util.Iterator recoveredValue7 = ((java.lang.Iterable)(recoveredValue6)).iterator();
      java.util.Iterator recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (int)(recoveredValue5);
      java.util.Iterator recoveredValue10 = (java.util.Iterator)(recoveredValue7);
      looprecoveredValue11: while (true) {
         boolean recoveredValue12 = ((java.util.Iterator)(recoveredValue10)).hasNext();
         if ((recoveredValue12 ? 1 : 0) == 0) {
            return (int)(recoveredValue9);
         } else {
            java.lang.Object recoveredValue13 = ((java.util.Iterator)(recoveredValue8)).next();
            com.spire.presentation.packages.sprnyja recoveredValue14 = (com.spire.presentation.packages.sprnyja)(recoveredValue13);
            java.lang.Object recoveredValue15 = ((com.spire.presentation.packages.sprnyja)(recoveredValue14)).getValue();
            byte[] recoveredValue16 = (byte[])(recoveredValue15);
            byte[] recoveredValue17 = (byte[])(recoveredValue16);
            byte[] recoveredValue18 = recoveredValue17;
            int recoveredValue19 = recoveredValue18.length;
            int recoveredValue20 = (recoveredValue19 + 3);
            long recoveredValue21 = (long)(recoveredValue20);
            long recoveredValue22 = (recoveredValue21 & 4294967292L);
            int recoveredValue23 = (int)(recoveredValue22);
            int recoveredValue24 = (recoveredValue9 + recoveredValue23);
            int recoveredValue25 = recoveredValue24;
            int recoveredValue26 = (int)(recoveredValue25);
            java.util.Iterator recoveredValue27 = (java.util.Iterator)(recoveredValue8);
            recoveredValue9 = recoveredValue26;
            recoveredValue10 = recoveredValue27;
            continue looprecoveredValue11;
         }
      }
   }
}
