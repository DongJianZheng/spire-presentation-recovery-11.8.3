package com.spire.presentation.packages;

public class sprvfha extends Number implements Comparable<sprvfha> {
   private Long spr_u2019_;
   private static final int[] spr_u00B6_;
   public static sprvfha spr_u201C_;
   public static sprvfha spr_u2018_;
   private static boolean spr_u2020_;
   public static sprvfha spr_u2026_;
   private static final int[] spr_u203C_;
   public static final String spr_u201D_ = "18446744073709551615";
   private static final long[] spr_u2031_;

   @Override
   public double doubleValue() {
      return Double.parseDouble(this.toString());
   }

   public static void spr_u00B6__u21C7__uFEFF__u2014_/* $VF was: spr¶⇇﻿— */(boolean i) {
      spr_u2020_ = (boolean)i;
   }

   public static sprvfha spr_u2545__u21C7__uFEFF__u2014_/* $VF was: spr╅⇇﻿— */(sprvfha sprvfha) {
      if (spr_u2020_ && spr_u25CD__u21C7__uFEFF__u2014_/* $VF was: spr◍⇇﻿— */(sprvfha, spr_u2155__u21AE__uFEFF__u2014_/* $VF was: spr⅕↮﻿— */(new sprvfha(0L)))) {
         throw new sprzgia(sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u00129\u0017:\t3\u0012fE3\u0015\u0003,2\u0006.\u00001\u00002\u0011"));
      }

      Long olong = sprvfha.spr_u2019_;
      return new sprvfha(Long.valueOf(olong - 1L));
   }

   @Override
   public short shortValue() {
      return this.spr_u2019_.shortValue();
   }

   static {
      long[] along = new long[37];
      int l = 1;
      spr_u2031_ = along;
      int[] aint = new int[37];
      l = 1;
      spr_u203C_ = aint;
      int[] aint1 = new int[37];
      l = 1;
      spr_u00B6_ = aint1;

      int i;
      for (int j = i = 2; j <= 36; j = i) {
         spr_u2031_[i] = spr_u2023__u21C6__uFEFF__u2014_/* $VF was: spr‣⇆﻿— */(new sprvfha(-1L), new sprvfha((long)i)).spr_u2019_;
         spr_u203C_[i] = (int)spr_u2327__u21AE__uFEFF__u2014_/* $VF was: spr⌧↮﻿— */(new sprvfha(-1L), new sprvfha((long)i)).spr_u2019_.longValue();
         int[] aint2 = spr_u00B6_;
         int k = i;
         l = Long.toString(Long.MAX_VALUE, i).length();
         i++;
         aint2[k] = l;
      }

      spr_u2020_ = false;
      spr_u201C_ = new sprvfha("18446744073709551615");
      spr_u2018_ = new sprvfha(0L);
      spr_u2026_ = new sprvfha(1L);
   }

   public static java.lang.String spr_u2013__u21C7__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprvfha)(arg0)).longValue();
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprvfha.spr_u25D1__u21A0__uFEFF__u2014_((long)(recoveredValue0));
      return (java.lang.String)(recoveredValue1);
   }

   public boolean spr_u2508__u21C7__uFEFF__u2014_/* $VF was: spr┈⇇﻿— */(sprvfha sprvfha) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, sprvfha)) {
         return false;
      } else {
         return sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, sprvfha) ? true : this.spr_u2019_.equals(sprvfha.spr_u2019_);
      }
   }

      public static com.spire.presentation.packages.sprvfha spr_u2023__u21C6__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      com.spire.presentation.packages.sprvfha recoveredValue0 = com.spire.presentation.packages.sprvfha.spr_u2018_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2508__u21C7__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0));
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprzgia recoveredValue5 = new com.spire.presentation.packages.sprzgia((java.lang.String)((com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)((">1\f1\t1\u00156Z:\u0003x\u0000=\b7"))))));
         throw recoveredValue5;
      }
      java.lang.Long recoveredValue6 = ((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_;
      long recoveredValue7 = ((java.lang.Long)(recoveredValue6)).longValue();
      long recoveredValue8 = recoveredValue7;
      java.lang.Long recoveredValue9 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_;
      long recoveredValue10 = ((java.lang.Long)(recoveredValue9)).longValue();
      long recoveredValue11 = recoveredValue10;
      int recoveredValue12 = (recoveredValue10 > 0L ? 1 : recoveredValue10 == 0L ? 0 : -1);
      if (!(recoveredValue12 >= 0)) {
         int recoveredValue13 = com.spire.presentation.packages.sprvfha.spr_uFEFF__u2014__u21C6__uFEFF__u2014_((long)(recoveredValue8), (long)(recoveredValue11));
         if (!(recoveredValue13 >= 0)) {
            com.spire.presentation.packages.sprvfha recoveredValue14 = com.spire.presentation.packages.sprvfha.spr_u2018_;
            return (com.spire.presentation.packages.sprvfha)(recoveredValue14);
         }
         com.spire.presentation.packages.sprvfha recoveredValue15 = com.spire.presentation.packages.sprvfha.spr_u2026_;
         return (com.spire.presentation.packages.sprvfha)(recoveredValue15);
      }
      int recoveredValue16 = (recoveredValue8 > 0L ? 1 : recoveredValue8 == 0L ? 0 : -1);
      if (!(recoveredValue16 < 0)) {
         com.spire.presentation.packages.sprvfha recoveredValue19 = new com.spire.presentation.packages.sprvfha((long)(((recoveredValue8 / recoveredValue11))));
         return (com.spire.presentation.packages.sprvfha)(recoveredValue19);
      }
      long recoveredValue20 = (recoveredValue8 >>> 1);
      long recoveredValue21 = (recoveredValue20 / recoveredValue11);
      long recoveredValue22 = (recoveredValue21 << 1);
      long recoveredValue23 = recoveredValue22;
      long recoveredValue24 = (recoveredValue23 * recoveredValue11);
      long recoveredValue25 = (recoveredValue8 - recoveredValue24);
      long recoveredValue26 = recoveredValue25;
      int recoveredValue28;
      int recoveredValue32;
      long recoveredValue33;
      long recoveredValue34;
      com.spire.presentation.packages.sprvfha recoveredValue35 = new com.spire.presentation.packages.sprvfha((switch (0) { default -> {
         recoveredValue28 = com.spire.presentation.packages.sprvfha.spr_uFEFF__u2014__u21C6__uFEFF__u2014_((long)(recoveredValue26), (long)(recoveredValue11));
         joinrecoveredValue29: {
if (recoveredValue28 < 0) {
         recoveredValue32 = (int)(0);
         break joinrecoveredValue29;
      } else {
         recoveredValue32 = (int)(1);
         break joinrecoveredValue29;
      }
      }
         recoveredValue33 = (long)(recoveredValue32);
         recoveredValue34 = (recoveredValue23 + recoveredValue33);
         yield (long)(recoveredValue34);
      } }));
      return (com.spire.presentation.packages.sprvfha)(recoveredValue35);
   }


   

      public static boolean spr_u25CD__u21C7__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      java.lang.Long recoveredValue0 = ((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_;
      long recoveredValue1 = ((java.lang.Long)(recoveredValue0)).longValue();
      java.lang.Long recoveredValue2 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_;
      long recoveredValue3 = ((java.lang.Long)(recoveredValue2)).longValue();
      int recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_uFEFF__u2014__u21C6__uFEFF__u2014_((long)(recoveredValue1), (long)(recoveredValue3));
      if (!(recoveredValue4 >= 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public static boolean spr_u2503__u21AE__uFEFF__u2014_/* $VF was: spr┃↮﻿— */(String s, sprvfha[] asprvfha) {
      return spr_u2243__u21AE__uFEFF__u2014_/* $VF was: spr≃↮﻿— */(s, 7, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */(), asprvfha);
   }

      public static com.spire.presentation.packages.sprvfha spr_u2585__u21A0__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      java.lang.Long recoveredValue0 = ((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_;
      long recoveredValue1 = ((java.lang.Long)(recoveredValue0)).longValue();
      com.spire.presentation.packages.sprvfha recoveredValue2 = com.spire.presentation.packages.sprvfha.spr_u2018_;
      java.lang.Long recoveredValue3 = ((com.spire.presentation.packages.sprvfha)(recoveredValue2)).spr_u2019_;
      long recoveredValue4 = ((java.lang.Long)(recoveredValue3)).longValue();
      int recoveredValue5 = com.spire.presentation.packages.sprvfha.spr_uFEFF__u2014__u21C6__uFEFF__u2014_((long)(recoveredValue1), (long)(recoveredValue4));
      if (recoveredValue5 == 0) {
         com.spire.presentation.packages.sprvfha recoveredValue6 = com.spire.presentation.packages.sprvfha.spr_u2018_;
         return (com.spire.presentation.packages.sprvfha)(recoveredValue6);
      } else {
         java.lang.Long recoveredValue7 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_;
         long recoveredValue8 = ((java.lang.Long)(recoveredValue7)).longValue();
         com.spire.presentation.packages.sprvfha recoveredValue9 = com.spire.presentation.packages.sprvfha.spr_u2018_;
         java.lang.Long recoveredValue10 = ((com.spire.presentation.packages.sprvfha)(recoveredValue9)).spr_u2019_;
         long recoveredValue11 = ((java.lang.Long)(recoveredValue10)).longValue();
         int recoveredValue12 = com.spire.presentation.packages.sprvfha.spr_uFEFF__u2014__u21C6__uFEFF__u2014_((long)(recoveredValue8), (long)(recoveredValue11));
         if (!(recoveredValue12 != 0)) {
            com.spire.presentation.packages.sprvfha recoveredValue13 = com.spire.presentation.packages.sprvfha.spr_u2018_;
            return (com.spire.presentation.packages.sprvfha)(recoveredValue13);
         }
         java.lang.Long recoveredValue14 = ((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_;
         long recoveredValue15 = ((java.lang.Long)(recoveredValue14)).longValue();
         java.lang.Long recoveredValue16 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_;
         long recoveredValue17 = ((java.lang.Long)(recoveredValue16)).longValue();
         long recoveredValue18 = (recoveredValue15 * recoveredValue17);
         long recoveredValue19 = recoveredValue18;
         com.spire.presentation.packages.sprvfha recoveredValue21 = new com.spire.presentation.packages.sprvfha((long)(recoveredValue19));
         com.spire.presentation.packages.sprvfha recoveredValue22 = com.spire.presentation.packages.sprvfha.spr_u2023__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue21), (com.spire.presentation.packages.sprvfha)(arg1));
         com.spire.presentation.packages.sprvfha recoveredValue23 = recoveredValue22;
         boolean recoveredValue24 = com.spire.presentation.packages.sprvfha.spr_u2020_;
         if ((recoveredValue24 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprvfha recoveredValue26 = new com.spire.presentation.packages.sprvfha((long)(recoveredValue19));
            return (com.spire.presentation.packages.sprvfha)(recoveredValue26);
         } else {
            boolean recoveredValue27 = com.spire.presentation.packages.sprvfha.spr_u258B__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (com.spire.presentation.packages.sprvfha)(recoveredValue23));
            if (!((recoveredValue27 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprzgia recoveredValue31 = new com.spire.presentation.packages.sprzgia((java.lang.String)((com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)(("\u0017\r=\b>\u00167\rbZ7\n\u00077-\u0016,\u0013(\u0016!"))))));
               throw recoveredValue31;
            }
            com.spire.presentation.packages.sprvfha recoveredValue33 = new com.spire.presentation.packages.sprvfha((long)(recoveredValue19));
            return (com.spire.presentation.packages.sprvfha)(recoveredValue33);
         }
      }
   }


      public static com.spire.presentation.packages.sprvfha spr_u2327__u21AE__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      com.spire.presentation.packages.sprvfha recoveredValue0 = com.spire.presentation.packages.sprvfha.spr_u2018_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2508__u21C7__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue0));
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprzgia recoveredValue5 = new com.spire.presentation.packages.sprzgia((java.lang.String)((com.spire.presentation.packages.sprnsc.spr_u2156__u201C_((java.lang.String)(("\u0018\f*\f/\f3\u000b|\u0007%E&\u0000.\n"))))));
         throw recoveredValue5;
      }
      java.lang.Long recoveredValue6 = ((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_;
      long recoveredValue7 = ((java.lang.Long)(recoveredValue6)).longValue();
      long recoveredValue8 = recoveredValue7;
      java.lang.Long recoveredValue9 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_;
      long recoveredValue10 = ((java.lang.Long)(recoveredValue9)).longValue();
      long recoveredValue11 = recoveredValue10;
      int recoveredValue12 = (recoveredValue10 > 0L ? 1 : recoveredValue10 == 0L ? 0 : -1);
      if (!(recoveredValue12 >= 0)) {
         int recoveredValue13 = com.spire.presentation.packages.sprvfha.spr_uFEFF__u2014__u21C6__uFEFF__u2014_((long)(recoveredValue8), (long)(recoveredValue11));
         if (!(recoveredValue13 >= 0)) {
            com.spire.presentation.packages.sprvfha recoveredValue15 = new com.spire.presentation.packages.sprvfha((long)(recoveredValue8));
            return (com.spire.presentation.packages.sprvfha)(recoveredValue15);
         }
         com.spire.presentation.packages.sprvfha recoveredValue18 = new com.spire.presentation.packages.sprvfha((long)(((recoveredValue8 - recoveredValue11))));
         return (com.spire.presentation.packages.sprvfha)(recoveredValue18);
      }
      int recoveredValue19 = (recoveredValue8 > 0L ? 1 : recoveredValue8 == 0L ? 0 : -1);
      if (!(recoveredValue19 < 0)) {
         com.spire.presentation.packages.sprvfha recoveredValue22 = new com.spire.presentation.packages.sprvfha((long)(((recoveredValue8 % recoveredValue11))));
         return (com.spire.presentation.packages.sprvfha)(recoveredValue22);
      }
      long recoveredValue23 = (recoveredValue8 >>> 1);
      long recoveredValue24 = (recoveredValue23 / recoveredValue11);
      long recoveredValue25 = (recoveredValue24 << 1);
      long recoveredValue26 = recoveredValue25;
      long recoveredValue27 = (recoveredValue26 * recoveredValue11);
      long recoveredValue28 = (recoveredValue8 - recoveredValue27);
      long recoveredValue29 = recoveredValue28;
      int recoveredValue31;
      long recoveredValue35;
      long recoveredValue36;
      com.spire.presentation.packages.sprvfha recoveredValue37 = new com.spire.presentation.packages.sprvfha((switch (0) { default -> {
         recoveredValue31 = com.spire.presentation.packages.sprvfha.spr_uFEFF__u2014__u21C6__uFEFF__u2014_((long)(recoveredValue29), (long)(recoveredValue11));
         joinrecoveredValue32: {
if (recoveredValue31 < 0) {
         recoveredValue35 = (long)(0L);
         break joinrecoveredValue32;
      } else {
         recoveredValue35 = (long)(recoveredValue11);
         break joinrecoveredValue32;
      }
      }
         recoveredValue36 = (recoveredValue29 - recoveredValue35);
         yield (long)(recoveredValue36);
      } }));
      return (com.spire.presentation.packages.sprvfha)(recoveredValue37);
   }


      public static boolean spr_u251A__u21AE__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      java.lang.Long recoveredValue0 = ((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_;
      java.lang.Long recoveredValue1 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_;
      boolean recoveredValue2 = ((java.lang.Long)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      return recoveredValue2;
   }


      public static com.spire.presentation.packages.sprvfha spr_u252C__u21AE__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      com.spire.presentation.packages.sprvfha recoveredValue6 = new com.spire.presentation.packages.sprvfha((long)((((((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_))).longValue()) + (((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_))).longValue())))));
      com.spire.presentation.packages.sprvfha recoveredValue7 = recoveredValue6;
      boolean recoveredValue8 = com.spire.presentation.packages.sprvfha.spr_u2020_;
      if ((recoveredValue8 ? 1 : 0) == 0) {
         return (com.spire.presentation.packages.sprvfha)(recoveredValue7);
      } else {
         com.spire.presentation.packages.sprvfha recoveredValue9 = com.spire.presentation.packages.sprvfha.spr_u2018_;
         boolean recoveredValue10 = com.spire.presentation.packages.sprvfha.spr_u2121__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (com.spire.presentation.packages.sprvfha)(recoveredValue9));
         if ((recoveredValue10 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprvfha)(recoveredValue7);
         } else {
            com.spire.presentation.packages.sprvfha recoveredValue11 = com.spire.presentation.packages.sprvfha.spr_u2018_;
            boolean recoveredValue12 = com.spire.presentation.packages.sprvfha.spr_u2121__u21AE__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg1), (com.spire.presentation.packages.sprvfha)(recoveredValue11));
            if ((recoveredValue12 ? 1 : 0) == 0) {
               return (com.spire.presentation.packages.sprvfha)(recoveredValue7);
            } else {
               boolean recoveredValue13 = com.spire.presentation.packages.sprvfha.spr_u25CD__u21C7__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue7), (com.spire.presentation.packages.sprvfha)(arg0));
               if ((recoveredValue13 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprzgia recoveredValue17 = new com.spire.presentation.packages.sprzgia((java.lang.String)((com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)(("\u0017\r=\b>\u00167\rbZ7\n\u0007;<\u001e1\u000e1\u00156"))))));
                  throw recoveredValue17;
               } else {
                  boolean recoveredValue18 = com.spire.presentation.packages.sprvfha.spr_u25CD__u21C7__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(recoveredValue7), (com.spire.presentation.packages.sprvfha)(arg1));
                  if (!((recoveredValue18 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprzgia recoveredValue22 = new com.spire.presentation.packages.sprzgia((java.lang.String)((com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)(("\u0017\r=\b>\u00167\rbZ7\n\u0007;<\u001e1\u000e1\u00156"))))));
                     throw recoveredValue22;
                  }
                  return (com.spire.presentation.packages.sprvfha)(recoveredValue7);
               }
            }
         }
      }
   }


      public static boolean spr_u258D__u21A0__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      java.lang.Long recoveredValue0 = ((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_;
      long recoveredValue1 = ((java.lang.Long)(recoveredValue0)).longValue();
      java.lang.Long recoveredValue2 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_;
      long recoveredValue3 = ((java.lang.Long)(recoveredValue2)).longValue();
      int recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_uFEFF__u2014__u21C6__uFEFF__u2014_((long)(recoveredValue1), (long)(recoveredValue3));
      if (!(recoveredValue4 < 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   @Override
   public String toString() {
      return sprxwda.spr_u2159__u215E_/* $VF was: spr⅙⅞ */(null, this, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */());
   }

      public static com.spire.presentation.packages.sprvfha spr_u233A__u21AE__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      com.spire.presentation.packages.sprvfha recoveredValue6 = new com.spire.presentation.packages.sprvfha((long)((((((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_))).longValue()) & (((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_))).longValue())))));
      return (com.spire.presentation.packages.sprvfha)(recoveredValue6);
   }


   

      public static boolean spr_u258B__u21AE__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      java.lang.Long recoveredValue0 = ((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_;
      java.lang.Long recoveredValue1 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_;
      boolean recoveredValue2 = ((java.lang.Long)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public static sprvfha spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return sprxwda.spr_u21A1__u2122_/* $VF was: spr↡™ */(sprwxca.spr_u251E__u2512_/* $VF was: spr┞┒ */(s));
   }

   public static sprvfha spr_u2555__u21A0__uFEFF__u2014_/* $VF was: spr╕↠﻿— */(sprvfha sprvfha, int i) {
      return new sprvfha(sprvfha.spr_u2019_ >>> i);
   }

   public static boolean spr_u2243__u21AE__uFEFF__u2014_/* $VF was: spr≃↮﻿— */(String s, int i, sprcta sprcta, sprvfha[] asprvfha) {
      try {
         asprvfha[0] = spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta);
         return true;
      } catch (sprcqq sprcqq) {
         return false;
      }
   }

   

   

   public int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 12;
   }

   public static boolean spr_u2339__u21AE__uFEFF__u2014_/* $VF was: spr⌹↮﻿— */() {
      return spr_u2020_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2019_.hashCode();
   }

      public static com.spire.presentation.packages.sprvfha spr_u322B__u20E1__u21AE__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprvfha.spr_u2020_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprvfha recoveredValue7 = new com.spire.presentation.packages.sprvfha((long)((((((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_))).longValue()) - (((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_))).longValue())))));
         return (com.spire.presentation.packages.sprvfha)(recoveredValue7);
      } else {
         boolean recoveredValue8 = com.spire.presentation.packages.sprvfha.spr_u25CD__u21C7__uFEFF__u2014_((com.spire.presentation.packages.sprvfha)(arg0), (com.spire.presentation.packages.sprvfha)(arg1));
         if (!((recoveredValue8 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprzgia recoveredValue12 = new com.spire.presentation.packages.sprzgia((java.lang.String)((com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)(("\r\u0014<\u001f*\u001c4\u0015/@x\u0015(%\u000b\u000f:\u000e*\u001b;\u000e1\u00156"))))));
            throw recoveredValue12;
         }
         com.spire.presentation.packages.sprvfha recoveredValue19 = new com.spire.presentation.packages.sprvfha((long)((((((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_))).longValue()) - (((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_))).longValue())))));
         return (com.spire.presentation.packages.sprvfha)(recoveredValue19);
      }
   }


      public static com.spire.presentation.packages.sprvfha spr_u2582__u21A0__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      com.spire.presentation.packages.sprvfha recoveredValue6 = new com.spire.presentation.packages.sprvfha((long)((((((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_))).longValue()) | (((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_))).longValue())))));
      return (com.spire.presentation.packages.sprvfha)(recoveredValue6);
   }


   @Override
   public float floatValue() {
      return Float.parseFloat(this.toString());
   }

   public static sprvfha spr_u2155__u21AE__uFEFF__u2014_/* $VF was: spr⅕↮﻿— */(sprvfha sprvfha) {
      if (spr_u2020_ && spr_u2121__u21AE__uFEFF__u2014_/* $VF was: spr℡↮﻿— */(sprvfha, spr_u322B__u20E1__u21AE__uFEFF__u2014_/* $VF was: spr㈫⃡↮﻿— */(spr_u201C_, spr_u2026_))) {
         throw new sprzgia(sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u00129\u0017:\t3\u0012fE3\u0015\u0003,2\u0006.\u00001\u00002\u0011"));
      }

      Long olong = sprvfha.spr_u2019_;
      return new sprvfha(Long.valueOf(olong + 1L));
   }

   public static long spr_u2446__u21AE__uFEFF__u2014_(java.lang.String arg0, int arg1) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (!(recoveredValue0 != 0)) {
         com.spire.presentation.packages.sprskia recoveredValue4 = new com.spire.presentation.packages.sprskia((java.lang.String)((com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)(("\u001f5\n,\u0003x\t,\b1\u0014?"))))));
         throw recoveredValue4;
      }
      int[] recoveredValue5 = com.spire.presentation.packages.sprvfha.spr_u00B6_;
      int recoveredValue6 = recoveredValue5[arg1];
      int recoveredValue7 = (recoveredValue6 - 1);
      int recoveredValue8 = recoveredValue7;
      long recoveredValue9 = 0L;
      int recoveredValue10 = 0;
      long recoveredValue11 = (long)(recoveredValue9);
      int recoveredValue12 = (int)(recoveredValue10);
      int recoveredValue13 = (int)(0);
      looprecoveredValue14: while (true) {
         int recoveredValue15 = ((java.lang.String)(arg0)).length();
         if (recoveredValue13 >= recoveredValue15) {
            return (long)(recoveredValue11);
         } else {
            char recoveredValue16 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue12));
            int recoveredValue17 = com.spire.presentation.packages.sprvfha.spr_u253A__u21AE__uFEFF__u2014_((char)(recoveredValue16), (int)(arg1));
            int recoveredValue18 = recoveredValue17;
            if (!(recoveredValue17 != -1)) {
               com.spire.presentation.packages.sprskia recoveredValue20 = new com.spire.presentation.packages.sprskia((java.lang.String)(arg0));
               throw recoveredValue20;
            }
            if (recoveredValue12 <= recoveredValue8) {
               long recoveredValue21 = (long)(arg1);
               long recoveredValue22 = (recoveredValue11 * recoveredValue21);
               int recoveredValue23 = recoveredValue12 + (1);
               long recoveredValue24 = (long)(recoveredValue18);
               long recoveredValue25 = (recoveredValue22 + recoveredValue24);
               long recoveredValue26 = recoveredValue25;
               long recoveredValue27 = (long)(recoveredValue26);
               int recoveredValue28 = (int)(recoveredValue23);
               int recoveredValue29 = (int)(recoveredValue23);
               recoveredValue11 = recoveredValue27;
               recoveredValue12 = recoveredValue28;
               recoveredValue13 = recoveredValue29;
               continue looprecoveredValue14;
            } else {
               boolean recoveredValue30 = com.spire.presentation.packages.sprvfha.spr_u250D__u21C7__uFEFF__u2014_((long)(recoveredValue11), (int)(recoveredValue18), (int)(arg1));
               if (!((recoveredValue30 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprskia recoveredValue39 = new com.spire.presentation.packages.sprskia((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnsc.spr_u2156__u201C_((java.lang.String)(("13\n|\t=\u0017;\u0000|\u00033\u0017|\u00102\u00165\u00022\u00008E0\n2\u0002fE"))))))))).append((java.lang.String)(arg0))))).toString())));
                  throw recoveredValue39;
               }
               long recoveredValue40 = (long)(arg1);
               long recoveredValue41 = (recoveredValue11 * recoveredValue40);
               int recoveredValue42 = recoveredValue12 + (1);
               long recoveredValue43 = (long)(recoveredValue18);
               long recoveredValue44 = (recoveredValue41 + recoveredValue43);
               long recoveredValue45 = recoveredValue44;
               long recoveredValue46 = (long)(recoveredValue45);
               int recoveredValue47 = (int)(recoveredValue42);
               int recoveredValue48 = (int)(recoveredValue42);
               recoveredValue11 = recoveredValue46;
               recoveredValue12 = recoveredValue47;
               recoveredValue13 = recoveredValue48;
               continue looprecoveredValue14;
            }
         }
      }
   }

   @Override
   public boolean equals(Object object) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(object) != spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprvfha.class)
            ? false
            : this.spr_u2508__u21C7__uFEFF__u2014_/* $VF was: spr┈⇇﻿— */((sprvfha)object);
      }
   }

   public String spr_u21A1__u00A7_/* $VF was: spr↡§ */(String s, sprcta sprcta) {
      return sprxwda.spr_u2159__u215E_/* $VF was: spr⅙⅞ */(s, this, sprxija.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta));
   }

   @Override
   public byte byteValue() {
      return this.spr_u2019_.byteValue();
   }

   public static int spr_u2102__u21AE__uFEFF__u2014_/* $VF was: sprℂ↮﻿— */() {
      return 8;
   }

   public static sprvfha spr_u322F__u20E0__u21AE__uFEFF__u2014_/* $VF was: spr㈯⃠↮﻿— */(byte[] abyte) {
      return new sprvfha(sprtzja.spr_u25A1__u2447__uFEFF__u2014_/* $VF was: spr□⑇﻿— */(abyte, 0));
   }

   @Override
   public int intValue() {
      return this.spr_u2019_.intValue();
   }

   public String spr_u2586__u201C_/* $VF was: spr▆“ */(sprcta sprcta) {
      return sprxwda.spr_u2159__u215E_/* $VF was: spr⅙⅞ */(null, this, sprxija.spr_u252D__u232B__uFEFF__u2014_/* $VF was: spr┭⌫﻿— */(sprcta));
   }

   public int spr_u250B__u21AE__uFEFF__u2014_/* $VF was: spr┋↮﻿— */(sprvfha sprvfha) {
      return spr_uFEFF__u2014__u21C6__uFEFF__u2014_/* $VF was: spr﻿—⇆﻿— */(this.spr_u2019_, sprvfha.spr_u2019_);
   }

   public static sprvfha spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      return sprxwda.spr_u21A1__u2122_/* $VF was: spr↡™ */(sprwxca.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta));
   }

      public static boolean spr_u2121__u21AE__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      java.lang.Long recoveredValue0 = ((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_;
      long recoveredValue1 = ((java.lang.Long)(recoveredValue0)).longValue();
      java.lang.Long recoveredValue2 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_;
      long recoveredValue3 = ((java.lang.Long)(recoveredValue2)).longValue();
      int recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_uFEFF__u2014__u21C6__uFEFF__u2014_((long)(recoveredValue1), (long)(recoveredValue3));
      if (!(recoveredValue4 <= 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   @Override
   public long longValue() {
      return this.spr_u2019_;
   }

   public static sprvfha spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return sprxwda.spr_u21A1__u2122_/* $VF was: spr↡™ */(sprwxca.spr_u215F__u2159_/* $VF was: spr⅟⅙ */(s, i));
   }

      public static com.spire.presentation.packages.sprvfha spr_u2546__u21A0__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      com.spire.presentation.packages.sprvfha recoveredValue6 = new com.spire.presentation.packages.sprvfha((long)((((((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_))).longValue()) ^ (((java.lang.Long)((((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_))).longValue())))));
      return (com.spire.presentation.packages.sprvfha)(recoveredValue6);
   }


   public static sprvfha spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return sprxwda.spr_u21A1__u2122_/* $VF was: spr↡™ */(sprwxca.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprcta));
   }

   public static sprvfha spr_u2591__u21A0__uFEFF__u2014_/* $VF was: spr░↠﻿— */(sprvfha sprvfha, int i) {
      return new sprvfha(sprvfha.spr_u2019_ << i);
   }

   public static sprvfha spr_u2547__u21A0__uFEFF__u2014_/* $VF was: spr╇↠﻿— */(sprvfha sprvfha) {
      return new sprvfha(~sprvfha.spr_u2019_);
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      return sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(this.spr_u2019_);
   }

      public static boolean spr_u25A0__u21A0__uFEFF__u2014_(com.spire.presentation.packages.sprvfha arg0, com.spire.presentation.packages.sprvfha arg1) {
      java.lang.Long recoveredValue0 = ((com.spire.presentation.packages.sprvfha)(arg0)).spr_u2019_;
      long recoveredValue1 = ((java.lang.Long)(recoveredValue0)).longValue();
      java.lang.Long recoveredValue2 = ((com.spire.presentation.packages.sprvfha)(arg1)).spr_u2019_;
      long recoveredValue3 = ((java.lang.Long)(recoveredValue2)).longValue();
      int recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_uFEFF__u2014__u21C6__uFEFF__u2014_((long)(recoveredValue1), (long)(recoveredValue3));
      if (!(recoveredValue4 > 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public String spr_u21C6__u2030_/* $VF was: spr⇆‰ */(String s) {
      return sprxwda.spr_u2159__u215E_/* $VF was: spr⅙⅞ */(s, this, sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */());
   }

   private static int spr_uFEFF__u2014__u21C6__uFEFF__u2014_(long arg0, long arg1) {
      long var4 = arg0 ^ Long.MIN_VALUE;
      long var6 = arg1 ^ Long.MIN_VALUE;
      if (var4 < var6) {
         return -1;
      } else {
         return var4 > var6 ? 1 : 0;
      }
   }
   @Override
   public int compareTo(sprvfha left) { return this.spr_u250B__u21AE__uFEFF__u2014_(left); }

   private static boolean spr_u250D__u21C7__uFEFF__u2014_(long arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 > 0L ? 1 : arg0 == 0L ? 0 : -1);
      if (recoveredValue0 < 0) {
         return ((1 & 1) != 0);
      } else {
         long[] recoveredValue1 = com.spire.presentation.packages.sprvfha.spr_u2031_;
         long recoveredValue2 = recoveredValue1[arg2];
         int recoveredValue3 = (arg0 > recoveredValue2 ? 1 : arg0 == recoveredValue2 ? 0 : -1);
         if (recoveredValue3 >= 0) {
            long[] recoveredValue4 = com.spire.presentation.packages.sprvfha.spr_u2031_;
            long recoveredValue5 = recoveredValue4[arg2];
            int recoveredValue6 = (arg0 > recoveredValue5 ? 1 : arg0 == recoveredValue5 ? 0 : -1);
            if (recoveredValue6 <= 0) {
               int[] recoveredValue7 = com.spire.presentation.packages.sprvfha.spr_u203C_;
               int recoveredValue8 = recoveredValue7[arg2];
               if (arg1 <= recoveredValue8) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }

   private static java.lang.String spr_u25D1__u21A0__uFEFF__u2014_(long arg0) {
      long recoveredValue0 = (arg0 & 9223372036854775807L);
      long recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg0 > recoveredValue1 ? 1 : arg0 == recoveredValue1 ? 0 : -1);
      if (!(recoveredValue2 != 0)) {
         java.lang.String recoveredValue3 = java.lang.String.valueOf((long)(recoveredValue1));
         return (java.lang.String)(recoveredValue3);
      }
      java.lang.String recoveredValue4 = "q\\nWoVkWlVj]iQkRi]l]";
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprnsc.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
      char[] recoveredValue6 = ((java.lang.String)(recoveredValue5)).toCharArray();
      char[] recoveredValue7 = recoveredValue6;
      recoveredValue6[0] = (char)(48);
      int recoveredValue8 = recoveredValue6.length;
      int recoveredValue9 = (recoveredValue8 - 1);
      int recoveredValue10 = recoveredValue9;
      long recoveredValue11 = (long)(recoveredValue1);
      int recoveredValue12 = (int)(recoveredValue10);
      int recoveredValue13 = (int)(recoveredValue9);
      looprecoveredValue14: while (true) {
         if (recoveredValue13 == 0) {
            char recoveredValue15 = recoveredValue7[0];
            int recoveredValue16 = (49 - recoveredValue15);
            int recoveredValue17 = recoveredValue16;
            java.lang.String recoveredValue21 = new java.lang.String((char[])(recoveredValue7), (int)(recoveredValue17), (int)((((recoveredValue7.length) - recoveredValue17))));
            return (java.lang.String)(recoveredValue21);
         } else {
            int recoveredValue22 = (recoveredValue11 > 0L ? 1 : recoveredValue11 == 0L ? 0 : -1);
            if (recoveredValue22 == 0) {
               char recoveredValue23 = recoveredValue7[0];
               int recoveredValue24 = (49 - recoveredValue23);
               int recoveredValue25 = recoveredValue24;
               java.lang.String recoveredValue29 = new java.lang.String((char[])(recoveredValue7), (int)(recoveredValue25), (int)((((recoveredValue7.length) - recoveredValue25))));
               return (java.lang.String)(recoveredValue29);
            } else {
               char recoveredValue30 = recoveredValue7[recoveredValue12];
               long recoveredValue31 = (long)(recoveredValue30);
               long recoveredValue32 = (recoveredValue11 % 10L);
               long recoveredValue33 = (recoveredValue31 + recoveredValue32);
               int recoveredValue34 = (int)(recoveredValue33);
               char recoveredValue35 = (char)(recoveredValue34);
               recoveredValue7[recoveredValue12] = recoveredValue35;
               if (recoveredValue35 <= 57) {
                  int recoveredValue36 = recoveredValue12 + (-1);
                  long recoveredValue37 = (recoveredValue11 / 10L);
                  long recoveredValue38 = recoveredValue37;
                  long recoveredValue39 = (long)(recoveredValue38);
                  int recoveredValue40 = (int)(recoveredValue36);
                  int recoveredValue41 = (int)(recoveredValue36);
                  recoveredValue11 = recoveredValue39;
                  recoveredValue12 = recoveredValue40;
                  recoveredValue13 = recoveredValue41;
                  continue looprecoveredValue14;
               } else {
                  char recoveredValue42 = recoveredValue7[recoveredValue12];
                  int recoveredValue43 = (recoveredValue42 - 10);
                  char recoveredValue44 = (char)(recoveredValue43);
                  recoveredValue7[recoveredValue12] = recoveredValue44;
                  int recoveredValue45 = (recoveredValue12 - 1);
                  char recoveredValue46 = recoveredValue7[recoveredValue45];
                  int recoveredValue47 = (recoveredValue46 + 1);
                  char recoveredValue48 = (char)(recoveredValue47);
                  recoveredValue7[recoveredValue45] = recoveredValue48;
                  int recoveredValue49 = recoveredValue12 + (-1);
                  long recoveredValue50 = (recoveredValue11 / 10L);
                  long recoveredValue51 = recoveredValue50;
                  long recoveredValue52 = (long)(recoveredValue51);
                  int recoveredValue53 = (int)(recoveredValue49);
                  int recoveredValue54 = (int)(recoveredValue49);
                  recoveredValue11 = recoveredValue52;
                  recoveredValue12 = recoveredValue53;
                  recoveredValue13 = recoveredValue54;
                  continue looprecoveredValue14;
               }
            }
         }
      }
   }


   public sprvfha(java.lang.String arg0) {
      java.lang.String recoveredValue0 = "l\u001d";
      super();
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprnsc.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      boolean recoveredValue2 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) != 0) {
         java.lang.String recoveredValue3 = ((java.lang.String)(arg0)).substring((int)(2));
         java.lang.String recoveredValue4 = recoveredValue3;
         java.lang.String recoveredValue5 = ")";
         java.lang.String recoveredValue6 = com.spire.presentation.packages.sprnsc.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
         boolean recoveredValue7 = ((java.lang.String)(recoveredValue3)).endsWith((java.lang.String)(recoveredValue6));
         if ((recoveredValue7 ? 1 : 0) == 0) {
            long recoveredValue8 = com.spire.presentation.packages.sprvfha.spr_u2446__u21AE__uFEFF__u2014_((java.lang.String)(recoveredValue4), (int)(16));
            java.lang.Long recoveredValue9 = java.lang.Long.valueOf((long)(recoveredValue8));
            this.spr_u2019_ = recoveredValue9;
            return;
         } else {
            int recoveredValue10 = ((java.lang.String)(recoveredValue4)).length();
            int recoveredValue11 = (recoveredValue10 - 1);
            java.lang.String recoveredValue12 = ((java.lang.String)(recoveredValue4)).substring((int)(0), (int)(recoveredValue11));
            java.lang.String recoveredValue13 = recoveredValue12;
            long recoveredValue14 = com.spire.presentation.packages.sprvfha.spr_u2446__u21AE__uFEFF__u2014_((java.lang.String)(recoveredValue13), (int)(16));
            java.lang.Long recoveredValue15 = java.lang.Long.valueOf((long)(recoveredValue14));
            this.spr_u2019_ = recoveredValue15;
            return;
         }
      } else {
         java.lang.String recoveredValue16 = "J\u0000";
         java.lang.String recoveredValue17 = com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)(recoveredValue16));
         boolean recoveredValue18 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue17));
         if (!((recoveredValue18 ? 1 : 0) == 0)) {
            java.lang.String recoveredValue19 = ((java.lang.String)(arg0)).substring((int)(2));
            java.lang.String recoveredValue20 = recoveredValue19;
            java.lang.String recoveredValue21 = ")";
            java.lang.String recoveredValue22 = com.spire.presentation.packages.sprnsc.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
            boolean recoveredValue23 = ((java.lang.String)(recoveredValue19)).endsWith((java.lang.String)(recoveredValue22));
            if ((recoveredValue23 ? 1 : 0) == 0) {
               long recoveredValue24 = com.spire.presentation.packages.sprvfha.spr_u2446__u21AE__uFEFF__u2014_((java.lang.String)(recoveredValue20), (int)(16));
               java.lang.Long recoveredValue25 = java.lang.Long.valueOf((long)(recoveredValue24));
               this.spr_u2019_ = recoveredValue25;
               return;
            } else {
               int recoveredValue26 = ((java.lang.String)(recoveredValue20)).length();
               int recoveredValue27 = (recoveredValue26 - 1);
               java.lang.String recoveredValue28 = ((java.lang.String)(recoveredValue20)).substring((int)(0), (int)(recoveredValue27));
               java.lang.String recoveredValue29 = recoveredValue28;
               long recoveredValue30 = com.spire.presentation.packages.sprvfha.spr_u2446__u21AE__uFEFF__u2014_((java.lang.String)(recoveredValue29), (int)(16));
               java.lang.Long recoveredValue31 = java.lang.Long.valueOf((long)(recoveredValue30));
               this.spr_u2019_ = recoveredValue31;
               return;
            }
         }
         long recoveredValue32 = com.spire.presentation.packages.sprvfha.spr_u2446__u21AE__uFEFF__u2014_((java.lang.String)(arg0), (int)(10));
         java.lang.Long recoveredValue33 = java.lang.Long.valueOf((long)(recoveredValue32));
         this.spr_u2019_ = recoveredValue33;
         return;
      }
   }

   public sprvfha(java.lang.Long arg0) {
      super();
      this.spr_u2019_ = arg0;
      return;
   }

   public sprvfha(long arg0) {
      super();
      java.lang.Long recoveredValue0 = java.lang.Long.valueOf((long)(arg0));
      this.spr_u2019_ = recoveredValue0;
      return;
   }

   public sprvfha(int arg0) {
      super();
      java.lang.Long recoveredValue2 = new java.lang.Long((long)(((long)(arg0))));
      this.spr_u2019_ = recoveredValue2;
      return;
   }

   private static int spr_u253A__u21AE__uFEFF__u2014_(char arg0, int arg1) {
      char recoveredValue0 = arg0;
      switch (arg1) {
         case 8: {
         int recoveredValue1 = (int)(recoveredValue0);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               int recoveredValue3 = (int)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               if (recoveredValue1 < 48) {
                  if (recoveredValue0 < 48) {
                     if (recoveredValue0 < 48) {
                        if (recoveredValue0 < 65) {
                           if (recoveredValue0 < 97) {
                              int recoveredValue4 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue4);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue5 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue5);
                              }
                              int recoveredValue6 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue6);
                           }
                        } else {
                           if (!(recoveredValue0 > 70)) {
                              int recoveredValue7 = (recoveredValue0 - 55);
                              return (int)(recoveredValue7);
                           }
                           if (recoveredValue0 < 97) {
                              int recoveredValue8 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue8);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue9 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue9);
                              }
                              int recoveredValue10 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue10);
                           }
                        }
                     } else {
                        if (!(recoveredValue0 > 57)) {
                           int recoveredValue11 = (recoveredValue0 - 48);
                           return (int)(recoveredValue11);
                        }
                        if (recoveredValue0 < 65) {
                           if (recoveredValue0 < 97) {
                              int recoveredValue12 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue12);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue13 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue13);
                              }
                              int recoveredValue14 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue14);
                           }
                        } else {
                           if (!(recoveredValue0 > 70)) {
                              int recoveredValue15 = (recoveredValue0 - 55);
                              return (int)(recoveredValue15);
                           }
                           if (recoveredValue0 < 97) {
                              int recoveredValue16 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue16);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue17 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue17);
                              }
                              int recoveredValue18 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue18);
                           }
                        }
                     }
                  } else {
                     if (!(recoveredValue0 > 57)) {
                        int recoveredValue19 = (recoveredValue0 - 48);
                        return (int)(recoveredValue19);
                     }
                     if (recoveredValue0 < 48) {
                        if (recoveredValue0 < 65) {
                           if (recoveredValue0 < 97) {
                              int recoveredValue20 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue20);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue21 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue21);
                              }
                              int recoveredValue22 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue22);
                           }
                        } else {
                           if (!(recoveredValue0 > 70)) {
                              int recoveredValue23 = (recoveredValue0 - 55);
                              return (int)(recoveredValue23);
                           }
                           if (recoveredValue0 < 97) {
                              int recoveredValue24 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue24);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue25 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue25);
                              }
                              int recoveredValue26 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue26);
                           }
                        }
                     } else {
                        if (!(recoveredValue0 > 57)) {
                           int recoveredValue27 = (recoveredValue0 - 48);
                           return (int)(recoveredValue27);
                        }
                        if (recoveredValue0 < 65) {
                           if (recoveredValue0 < 97) {
                              int recoveredValue28 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue28);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue29 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue29);
                              }
                              int recoveredValue30 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue30);
                           }
                        } else {
                           if (!(recoveredValue0 > 70)) {
                              int recoveredValue31 = (recoveredValue0 - 55);
                              return (int)(recoveredValue31);
                           }
                           if (recoveredValue0 < 97) {
                              int recoveredValue32 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue32);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue33 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue33);
                              }
                              int recoveredValue34 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue34);
                           }
                        }
                     }
                  }
               } else {
                  if (!(recoveredValue0 > 55)) {
                     int recoveredValue35 = (recoveredValue0 - 48);
                     return (int)(recoveredValue35);
                  }
                  if (recoveredValue0 < 48) {
                     if (recoveredValue0 < 48) {
                        if (recoveredValue0 < 65) {
                           if (recoveredValue0 < 97) {
                              int recoveredValue36 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue36);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue37 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue37);
                              }
                              int recoveredValue38 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue38);
                           }
                        } else {
                           if (!(recoveredValue0 > 70)) {
                              int recoveredValue39 = (recoveredValue0 - 55);
                              return (int)(recoveredValue39);
                           }
                           if (recoveredValue0 < 97) {
                              int recoveredValue40 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue40);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue41 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue41);
                              }
                              int recoveredValue42 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue42);
                           }
                        }
                     } else {
                        if (!(recoveredValue0 > 57)) {
                           int recoveredValue43 = (recoveredValue0 - 48);
                           return (int)(recoveredValue43);
                        }
                        if (recoveredValue0 < 65) {
                           if (recoveredValue0 < 97) {
                              int recoveredValue44 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue44);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue45 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue45);
                              }
                              int recoveredValue46 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue46);
                           }
                        } else {
                           if (!(recoveredValue0 > 70)) {
                              int recoveredValue47 = (recoveredValue0 - 55);
                              return (int)(recoveredValue47);
                           }
                           if (recoveredValue0 < 97) {
                              int recoveredValue48 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue48);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue49 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue49);
                              }
                              int recoveredValue50 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue50);
                           }
                        }
                     }
                  } else {
                     if (!(recoveredValue0 > 57)) {
                        int recoveredValue51 = (recoveredValue0 - 48);
                        return (int)(recoveredValue51);
                     }
                     if (recoveredValue0 < 48) {
                        if (recoveredValue0 < 65) {
                           if (recoveredValue0 < 97) {
                              int recoveredValue52 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue52);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue53 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue53);
                              }
                              int recoveredValue54 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue54);
                           }
                        } else {
                           if (!(recoveredValue0 > 70)) {
                              int recoveredValue55 = (recoveredValue0 - 55);
                              return (int)(recoveredValue55);
                           }
                           if (recoveredValue0 < 97) {
                              int recoveredValue56 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue56);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue57 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue57);
                              }
                              int recoveredValue58 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue58);
                           }
                        }
                     } else {
                        if (!(recoveredValue0 > 57)) {
                           int recoveredValue59 = (recoveredValue0 - 48);
                           return (int)(recoveredValue59);
                        }
                        if (recoveredValue0 < 65) {
                           if (recoveredValue0 < 97) {
                              int recoveredValue60 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue60);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue61 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue61);
                              }
                              int recoveredValue62 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue62);
                           }
                        } else {
                           if (!(recoveredValue0 > 70)) {
                              int recoveredValue63 = (recoveredValue0 - 55);
                              return (int)(recoveredValue63);
                           }
                           if (recoveredValue0 < 97) {
                              int recoveredValue64 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue64);
                           } else {
                              if (!(recoveredValue0 > 102)) {
                                 int recoveredValue65 = (recoveredValue0 - 87);
                                 return (int)(recoveredValue65);
                              }
                              int recoveredValue66 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                              return (int)(recoveredValue66);
                           }
                        }
                     }
                  }
               }
            }
         }
         }
         case 10: {
         if (recoveredValue0 < 48) {
            if (recoveredValue0 < 48) {
               if (recoveredValue0 < 65) {
                  if (recoveredValue0 < 97) {
                     int recoveredValue67 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue67);
                  } else {
                     if (!(recoveredValue0 > 102)) {
                        int recoveredValue68 = (recoveredValue0 - 87);
                        return (int)(recoveredValue68);
                     }
                     int recoveredValue69 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue69);
                  }
               } else {
                  if (!(recoveredValue0 > 70)) {
                     int recoveredValue70 = (recoveredValue0 - 55);
                     return (int)(recoveredValue70);
                  }
                  if (recoveredValue0 < 97) {
                     int recoveredValue71 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue71);
                  } else {
                     if (!(recoveredValue0 > 102)) {
                        int recoveredValue72 = (recoveredValue0 - 87);
                        return (int)(recoveredValue72);
                     }
                     int recoveredValue73 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue73);
                  }
               }
            } else {
               if (!(recoveredValue0 > 57)) {
                  int recoveredValue74 = (recoveredValue0 - 48);
                  return (int)(recoveredValue74);
               }
               if (recoveredValue0 < 65) {
                  if (recoveredValue0 < 97) {
                     int recoveredValue75 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue75);
                  } else {
                     if (!(recoveredValue0 > 102)) {
                        int recoveredValue76 = (recoveredValue0 - 87);
                        return (int)(recoveredValue76);
                     }
                     int recoveredValue77 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue77);
                  }
               } else {
                  if (!(recoveredValue0 > 70)) {
                     int recoveredValue78 = (recoveredValue0 - 55);
                     return (int)(recoveredValue78);
                  }
                  if (recoveredValue0 < 97) {
                     int recoveredValue79 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue79);
                  } else {
                     if (!(recoveredValue0 > 102)) {
                        int recoveredValue80 = (recoveredValue0 - 87);
                        return (int)(recoveredValue80);
                     }
                     int recoveredValue81 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue81);
                  }
               }
            }
         } else {
            if (!(recoveredValue0 > 57)) {
               int recoveredValue82 = (recoveredValue0 - 48);
               return (int)(recoveredValue82);
            }
            if (recoveredValue0 < 48) {
               if (recoveredValue0 < 65) {
                  if (recoveredValue0 < 97) {
                     int recoveredValue83 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue83);
                  } else {
                     if (!(recoveredValue0 > 102)) {
                        int recoveredValue84 = (recoveredValue0 - 87);
                        return (int)(recoveredValue84);
                     }
                     int recoveredValue85 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue85);
                  }
               } else {
                  if (!(recoveredValue0 > 70)) {
                     int recoveredValue86 = (recoveredValue0 - 55);
                     return (int)(recoveredValue86);
                  }
                  if (recoveredValue0 < 97) {
                     int recoveredValue87 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue87);
                  } else {
                     if (!(recoveredValue0 > 102)) {
                        int recoveredValue88 = (recoveredValue0 - 87);
                        return (int)(recoveredValue88);
                     }
                     int recoveredValue89 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue89);
                  }
               }
            } else {
               if (!(recoveredValue0 > 57)) {
                  int recoveredValue90 = (recoveredValue0 - 48);
                  return (int)(recoveredValue90);
               }
               if (recoveredValue0 < 65) {
                  if (recoveredValue0 < 97) {
                     int recoveredValue91 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue91);
                  } else {
                     if (!(recoveredValue0 > 102)) {
                        int recoveredValue92 = (recoveredValue0 - 87);
                        return (int)(recoveredValue92);
                     }
                     int recoveredValue93 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue93);
                  }
               } else {
                  if (!(recoveredValue0 > 70)) {
                     int recoveredValue94 = (recoveredValue0 - 55);
                     return (int)(recoveredValue94);
                  }
                  if (recoveredValue0 < 97) {
                     int recoveredValue95 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue95);
                  } else {
                     if (!(recoveredValue0 > 102)) {
                        int recoveredValue96 = (recoveredValue0 - 87);
                        return (int)(recoveredValue96);
                     }
                     int recoveredValue97 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                     return (int)(recoveredValue97);
                  }
               }
            }
         }
         }
         case 16: {
         if (recoveredValue0 < 48) {
            if (recoveredValue0 < 65) {
               if (recoveredValue0 < 97) {
                  int recoveredValue98 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                  return (int)(recoveredValue98);
               } else {
                  if (!(recoveredValue0 > 102)) {
                     int recoveredValue99 = (recoveredValue0 - 87);
                     return (int)(recoveredValue99);
                  }
                  int recoveredValue100 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                  return (int)(recoveredValue100);
               }
            } else {
               if (!(recoveredValue0 > 70)) {
                  int recoveredValue101 = (recoveredValue0 - 55);
                  return (int)(recoveredValue101);
               }
               if (recoveredValue0 < 97) {
                  int recoveredValue102 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                  return (int)(recoveredValue102);
               } else {
                  if (!(recoveredValue0 > 102)) {
                     int recoveredValue103 = (recoveredValue0 - 87);
                     return (int)(recoveredValue103);
                  }
                  int recoveredValue104 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                  return (int)(recoveredValue104);
               }
            }
         } else {
            if (!(recoveredValue0 > 57)) {
               int recoveredValue105 = (recoveredValue0 - 48);
               return (int)(recoveredValue105);
            }
            if (recoveredValue0 < 65) {
               if (recoveredValue0 < 97) {
                  int recoveredValue106 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                  return (int)(recoveredValue106);
               } else {
                  if (!(recoveredValue0 > 102)) {
                     int recoveredValue107 = (recoveredValue0 - 87);
                     return (int)(recoveredValue107);
                  }
                  int recoveredValue108 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                  return (int)(recoveredValue108);
               }
            } else {
               if (!(recoveredValue0 > 70)) {
                  int recoveredValue109 = (recoveredValue0 - 55);
                  return (int)(recoveredValue109);
               }
               if (recoveredValue0 < 97) {
                  int recoveredValue110 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                  return (int)(recoveredValue110);
               } else {
                  if (!(recoveredValue0 > 102)) {
                     int recoveredValue111 = (recoveredValue0 - 87);
                     return (int)(recoveredValue111);
                  }
                  int recoveredValue112 = java.lang.Character.digit((char)(arg0), (int)(arg1));
                  return (int)(recoveredValue112);
               }
            }
         }
         }
         default: {
         int recoveredValue113 = java.lang.Character.digit((char)(arg0), (int)(arg1));
         return (int)(recoveredValue113);
         }
      }
   }
}
