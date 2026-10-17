package com.spire.presentation.packages;

public class spryur {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 2;
      int k1 = 5 << 4 ^ (3 ^ 5) << 1;
      int l1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static sprmrn spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr sprshr) {
      if (sprshr.spr_u2589__u2542_/* $VF was: spr▉╂ */()) {
         return null;
      }

      sprmrn sprmrn = new sprmrn();
      sprxkr a;
      sprxkr sprxkrx = a = sprshr.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
      a.spr_u25A2__u2509_/* $VF was: spr▢┉ */(sprmrn);
      sprxkrx.spr_u2242__u250B_/* $VF was: spr≂┋ */(sprmrn);
      spr_u2555__u2542_/* $VF was: spr╕╂ */(a.spr_u2554__u2509_/* $VF was: spr╔┉ */(), sprshr);
      if (spr_u2157__u2542_/* $VF was: spr⅗╂ */(sprxkrx.spr_u21AE__u2542_/* $VF was: spr↮╂ */().spr_u2527__u2541_/* $VF was: spr┧╁ */(sprujr.spr_u2511_))) {
         sprxkrx = a;
         spr_u2514__u2542_/* $VF was: spr└╂ */(sprshr);
      } else {
         sprshr.spr_u252F__u2542_/* $VF was: spr┯╂ */();
         sprxkrx = a;
      }

      sprxkrx.spr_u2519__u2509_/* $VF was: spr┙┉ */();
      return sprmrn;
   }

   public static void spr_u2555__u2542_/* $VF was: spr╕╂ */(sprmrn sprmrn, sprshr sprshr) {
      while (sprshr.spr_u252D__u2542_/* $VF was: spr┭╂ */()) {
         String a;
         if ((a = sprshr.spr_u25A7__u253B_/* $VF was: spr▧┻ */()).equals("transform")) {
            sprmrn.spr_u2595__u2508_/* $VF was: spr▕┈ */(sprmir.spr_u21A1__u2541_/* $VF was: spr↡╁ */(sprshr.spr_u2540_/* $VF was: spr╀ */(), sprshr.spr_u2531__u00AC_/* $VF was: spr┱¬ */()));
         } else if (a.equals(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u00165\nq\n=\u000e4"))) {
            sprxln sprxln = sprshr.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u3027__u2541_/* $VF was: spr〧╁ */(sprshr.spr_u2540_/* $VF was: spr╀ */());
            sprmrn.spr_u258B__u2508_/* $VF was: spr▋┈ */(sprxln);
         } else {
            sprshr.spr_u2531__u00AC_/* $VF was: spr┱¬ */()
               .spr_u21AE__u2542_/* $VF was: spr↮╂ */()
               .spr_uFE3C__u253B_/* $VF was: spr︼┻ */(sprshr.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), sprshr.spr_u2540_/* $VF was: spr╀ */());
         }
      }
   }

   public static void spr_u2447__u2542_/* $VF was: spr⑇╂ */(sprshr sprshr) {
      spr_u2584__u2542_/* $VF was: spr▄╂ */(sprshr, false);
   }

   public static void spr_u2584__u2542_/* $VF was: spr▄╂ */(sprshr sprshr, boolean i) {
      if (i) {
         String s1;
         if ((s1 = sprshr.spr_u25A7__u253B_/* $VF was: spr▧┻ */()).equals("symbol")) {
            spr_u2120__u2541_/* $VF was: spr℠╁ */(sprshr);
         } else if (s1.equals("g")) {
            spr_u2120__u2541_/* $VF was: spr℠╁ */(sprshr);
         } else if (s1.equals("a")) {
            spr_u2120__u2541_/* $VF was: spr℠╁ */(sprshr);
         } else if (s1.equals(sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("%K']"))) {
            spr_uFEFF__u2014__u2542_/* $VF was: spr﻿—╂ */(sprshr);
         } else if (s1.equals("pattern")) {
            sprzcs.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (s1.equals("linearGradient")) {
            spruxr.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (s1.equals("radialGradient")) {
            spruxr.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else {
            sprshr.spr_u252F__u2542_/* $VF was: spr┯╂ */();
         }
      } else {
         String a;
         if ((a = sprshr.spr_u25A7__u253B_/* $VF was: spr▧┻ */()).equals("symbol")) {
            spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e9\u001c/"))) {
            sprshr.spr_u252F__u2542_/* $VF was: spr┯╂ */();
         } else if (a.equals("g")) {
            spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals("a")) {
            spr_u2510__u2542_/* $VF was: spr┐╂ */(sprshr);
         } else if (a.equals("path")) {
            sprnkr.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals("rect")) {
            sprnkr.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals("circle")) {
            sprnkr.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals("ellipse")) {
            sprnkr.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals("line")) {
            sprnkr.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals("polyline")) {
            sprnkr.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals("polygon")) {
            sprnkr.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals(sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"B(^\u0011O5F"))) {
            sprshr.spr_u252F__u2542_/* $VF was: spr┯╂ */();
         } else if (a.equals("text")) {
            sprwpr.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals(sproai.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\t9"))) {
            spr_u2538__u2542_/* $VF was: spr┸╂ */(sprshr);
         } else if (a.equals("image")) {
            spribs.spr_u2588__u2540_/* $VF was: spr█╀ */(sprshr);
         } else if (a.equals("pattern")) {
            sprshr.spr_u252F__u2542_/* $VF was: spr┯╂ */();
         } else if (a.equals("linearGradient")) {
            sprshr.spr_u252F__u2542_/* $VF was: spr┯╂ */();
         } else if (a.equals("radialGradient")) {
            sprshr.spr_u252F__u2542_/* $VF was: spr┯╂ */();
         } else if (a.equals("marker")) {
            sprshr.spr_u252F__u2542_/* $VF was: spr┯╂ */();
         } else {
            sprfpaa sprfpaa = com.spire.presentation.packages.sprfpaa.spr_u2019_;
            String s2 = sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004B$C$@5\u000efUqSf\u000e(]a[/K9^$M5K%\u000e ZaZ)G2\u000e-A\"O5G.@aO/JaY(B-\u000e#KaG&@.\\$J");
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = sprshr.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
            sprshr.spr_u215F__u2541_/* $VF was: spr⅟╁ */(sprfpaa, String.format(s2, aobject));
         }
      }
   }

   public static void spr_u2120__u2541_(com.spire.presentation.packages.sprshr arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2589__u2542_();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprxkr recoveredValue1 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2531__u00AC_();
         com.spire.presentation.packages.sprmrn recoveredValue3 = new com.spire.presentation.packages.sprmrn();
         ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue3));
         com.spire.presentation.packages.spryur.spr_u2594__u2542_((com.spire.presentation.packages.sprshr)(arg0), (boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprxkr recoveredValue4 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2531__u00AC_();
         ((com.spire.presentation.packages.sprxkr)(recoveredValue4)).spr_u2519__u2509_();
         return;
      } else {
         return;
      }
   }

   private static void spr_u2514__u2542_(com.spire.presentation.packages.sprshr arg0) {
      com.spire.presentation.packages.spryur.spr_u2594__u2542_((com.spire.presentation.packages.sprshr)(arg0), (boolean)(false));
      return;
   }

   private static boolean spr_u2157__u2542_(java.lang.String arg0) {
      java.lang.String recoveredValue0 = "hidden";
      if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue0))) {
         return ((0 & 1) != 0);
      } else {
         java.lang.String recoveredValue1 = "collapse";
         if (!(((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue1)))) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }

   private static void spr_uFEFF__u2014__u2542_(com.spire.presentation.packages.sprshr arg0) {
      com.spire.presentation.packages.sprxkr recoveredValue0 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2531__u00AC_();
      com.spire.presentation.packages.sprmrn recoveredValue2 = new com.spire.presentation.packages.sprmrn();
      ((com.spire.presentation.packages.sprxkr)(recoveredValue0)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue2));
      com.spire.presentation.packages.spryur.spr_u2594__u2542_((com.spire.presentation.packages.sprshr)(arg0), (boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.sprxkr recoveredValue3 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2531__u00AC_();
      ((com.spire.presentation.packages.sprxkr)(recoveredValue3)).spr_u2519__u2509_();
      return;
   }

   private static void spr_u2510__u2542_(com.spire.presentation.packages.sprshr arg0) {
      java.lang.String recoveredValue0 = "href";
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u257B__u2541_((java.lang.String)(recoveredValue0), (java.lang.String)(null));
      java.lang.String recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "target";
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u257B__u2541_((java.lang.String)(recoveredValue3), (java.lang.String)(null));
      java.lang.String recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2042__u2542_();
      com.spire.presentation.packages.sprmrn recoveredValue7 = com.spire.presentation.packages.spryur.spr_u2588__u2540_((com.spire.presentation.packages.sprshr)(arg0));
      com.spire.presentation.packages.sprmrn recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprepn recoveredValue10 = new com.spire.presentation.packages.sprepn();
      com.spire.presentation.packages.sprgeja recoveredValue11 = ((com.spire.presentation.packages.sprepn)(recoveredValue10)).spr_u322F__u20E0__u2508_((com.spire.presentation.packages.sprvjn)(recoveredValue8));
      com.spire.presentation.packages.sprgeja recoveredValue12 = recoveredValue11;
      return;
   }

   private static void spr_u2594__u2542_(com.spire.presentation.packages.sprshr arg0, boolean arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2042__u2542_();
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u25A7__u253B_();
      java.lang.String recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprshr recoveredValue3 = (com.spire.presentation.packages.sprshr)(arg0);
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprshr)(recoveredValue3)).spr_u2327__u2542_((java.lang.String)(recoveredValue2));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprshr recoveredValue6 = (com.spire.presentation.packages.sprshr)(arg0);
            looprecoveredValue7: while (true) {
               boolean recoveredValue8 = com.spire.presentation.packages.spryur.spr_u25CF__u2542_((com.spire.presentation.packages.sprshr)(recoveredValue6));
               if ((recoveredValue8 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprshr recoveredValue9 = (com.spire.presentation.packages.sprshr)(arg0);
                  looprecoveredValue10: while (true) {
                     boolean recoveredValue11 = ((com.spire.presentation.packages.sprshr)(recoveredValue9)).spr_u2589__u2542_();
                     if ((recoveredValue11 ? 1 : 0) == 0) {
                        boolean recoveredValue12 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u25A8__u2542_((java.lang.String)(recoveredValue2));
                        if (!((recoveredValue12 ? 1 : 0) == 0)) {
                           return;
                        }
                        com.spire.presentation.packages.spryur.spr_u2584__u2542_((com.spire.presentation.packages.sprshr)(arg0), (boolean)(arg1));
                        com.spire.presentation.packages.sprshr recoveredValue13 = (com.spire.presentation.packages.sprshr)(arg0);
                        recoveredValue3 = recoveredValue13;
                        continue looprecoveredValue4;
                     } else {
                        java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u25A7__u253B_();
                        if (((java.lang.Object)(recoveredValue2)) != ((java.lang.Object)(recoveredValue14))) {
                           boolean recoveredValue15 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u25A8__u2542_((java.lang.String)(recoveredValue2));
                           if (!((recoveredValue15 ? 1 : 0) == 0)) {
                              return;
                           }
                           com.spire.presentation.packages.spryur.spr_u2584__u2542_((com.spire.presentation.packages.sprshr)(arg0), (boolean)(arg1));
                           com.spire.presentation.packages.sprshr recoveredValue16 = (com.spire.presentation.packages.sprshr)(arg0);
                           recoveredValue3 = recoveredValue16;
                           continue looprecoveredValue4;
                        } else {
                           java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2546__u2542_();
                           com.spire.presentation.packages.sprshr recoveredValue18 = (com.spire.presentation.packages.sprshr)(arg0);
                           recoveredValue9 = recoveredValue18;
                           continue looprecoveredValue10;
                        }
                     }
                  }
               } else {
                  if ((arg1 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprshr recoveredValue19 = (com.spire.presentation.packages.sprshr)(arg0);
                     looprecoveredValue20: while (true) {
                        boolean recoveredValue21 = ((com.spire.presentation.packages.sprshr)(recoveredValue19)).spr_u2589__u2542_();
                        if ((recoveredValue21 ? 1 : 0) == 0) {
                           boolean recoveredValue22 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u25A8__u2542_((java.lang.String)(recoveredValue2));
                           if (!((recoveredValue22 ? 1 : 0) == 0)) {
                              return;
                           }
                           com.spire.presentation.packages.spryur.spr_u2584__u2542_((com.spire.presentation.packages.sprshr)(arg0), (boolean)(arg1));
                           com.spire.presentation.packages.sprshr recoveredValue23 = (com.spire.presentation.packages.sprshr)(arg0);
                           recoveredValue3 = recoveredValue23;
                           continue looprecoveredValue4;
                        } else {
                           java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u25A7__u253B_();
                           if (((java.lang.Object)(recoveredValue2)) != ((java.lang.Object)(recoveredValue24))) {
                              boolean recoveredValue25 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u25A8__u2542_((java.lang.String)(recoveredValue2));
                              if (!((recoveredValue25 ? 1 : 0) == 0)) {
                                 return;
                              }
                              com.spire.presentation.packages.spryur.spr_u2584__u2542_((com.spire.presentation.packages.sprshr)(arg0), (boolean)(arg1));
                              com.spire.presentation.packages.sprshr recoveredValue26 = (com.spire.presentation.packages.sprshr)(arg0);
                              recoveredValue3 = recoveredValue26;
                              continue looprecoveredValue4;
                           } else {
                              java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2546__u2542_();
                              com.spire.presentation.packages.sprshr recoveredValue28 = (com.spire.presentation.packages.sprshr)(arg0);
                              recoveredValue19 = recoveredValue28;
                              continue looprecoveredValue20;
                           }
                        }
                     }
                  } else {
                     java.lang.String recoveredValue29 = "id";
                     java.lang.String recoveredValue30 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u257B__u2541_((java.lang.String)(recoveredValue29), (java.lang.String)(null));
                     java.lang.String recoveredValue31 = recoveredValue30;
                     boolean recoveredValue32 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2042__u2542_();
                     java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2546__u2542_();
                     java.lang.String recoveredValue34 = recoveredValue33;
                     com.spire.presentation.packages.sprxkr recoveredValue35 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2531__u00AC_();
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue35)).spr_u322F__u20E0__u2542_((java.lang.String)(recoveredValue34), (java.lang.String)(recoveredValue31));
                     com.spire.presentation.packages.sprshr recoveredValue38 = new com.spire.presentation.packages.sprshr((java.lang.String)(recoveredValue34), (com.spire.presentation.packages.sprxkr)((((com.spire.presentation.packages.sprshr)(arg0)).spr_u2531__u00AC_())));
                     com.spire.presentation.packages.spryur.spr_u2584__u2542_((com.spire.presentation.packages.sprshr)(recoveredValue38), (boolean)(((1 & 1) != 0)));
                     com.spire.presentation.packages.sprshr recoveredValue39 = (com.spire.presentation.packages.sprshr)(arg0);
                     recoveredValue6 = recoveredValue39;
                     continue looprecoveredValue7;
                  }
               }
            }
         }
      }
   }

   private static void spr_u2538__u2542_(com.spire.presentation.packages.sprshr arg0) {
      com.spire.presentation.packages.sprxkr recoveredValue0 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2531__u00AC_();
      com.spire.presentation.packages.sprxkr recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprmrn recoveredValue3 = new com.spire.presentation.packages.sprmrn();
      com.spire.presentation.packages.sprmrn recoveredValue4 = recoveredValue3;
      java.lang.Object recoveredValue5 = null;
      float recoveredValue6 = 0.0F;
      float recoveredValue7 = 0.0F;
      java.lang.Object recoveredValue8 = null;
      java.lang.String recoveredValue9 = (java.lang.String)((java.lang.String)(recoveredValue5));
      float recoveredValue10 = (float)(recoveredValue6);
      float recoveredValue11 = (float)(recoveredValue7);
      com.spire.presentation.packages.sprqgp recoveredValue12 = (com.spire.presentation.packages.sprqgp)((com.spire.presentation.packages.sprqgp)(recoveredValue8));
      looprecoveredValue13: while (true) {
         boolean recoveredValue14 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u252D__u2542_();
         if ((recoveredValue14 ? 1 : 0) == 0) {
            if (recoveredValue12 == null) {
               boolean recoveredValue15 = com.spire.presentation.packages.spryxp.spr_u2541__u2523_((float)(recoveredValue10));
               if ((recoveredValue15 ? 1 : 0) == 0) {
                  if (recoveredValue12 != null) {
                     com.spire.presentation.packages.sprqgp recoveredValue16 = ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u322B__u20E1__u00AC_();
                     ((com.spire.presentation.packages.sprqgp)(recoveredValue16)).spr_u252F__u00A9_((float)(recoveredValue10), (float)(recoveredValue11));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u25A2__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2553__u2541_((java.lang.String)(recoveredValue9));
                     com.spire.presentation.packages.spryur.spr_u2555__u2542_((com.spire.presentation.packages.sprmrn)(recoveredValue4), (com.spire.presentation.packages.sprshr)(arg0));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2519__u2509_();
                     return;
                  } else {
                     com.spire.presentation.packages.sprqgp recoveredValue18 = new com.spire.presentation.packages.sprqgp();
                     ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u2595__u2508_((com.spire.presentation.packages.sprqgp)(recoveredValue18));
                     com.spire.presentation.packages.sprqgp recoveredValue19 = ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u322B__u20E1__u00AC_();
                     ((com.spire.presentation.packages.sprqgp)(recoveredValue19)).spr_u252F__u00A9_((float)(recoveredValue10), (float)(recoveredValue11));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u25A2__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2553__u2541_((java.lang.String)(recoveredValue9));
                     com.spire.presentation.packages.spryur.spr_u2555__u2542_((com.spire.presentation.packages.sprmrn)(recoveredValue4), (com.spire.presentation.packages.sprshr)(arg0));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2519__u2509_();
                     return;
                  }
               } else {
                  boolean recoveredValue20 = com.spire.presentation.packages.spryxp.spr_u2541__u2523_((float)(recoveredValue11));
                  if ((recoveredValue20 ? 1 : 0) != 0) {
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u25A2__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2553__u2541_((java.lang.String)(recoveredValue9));
                     com.spire.presentation.packages.spryur.spr_u2555__u2542_((com.spire.presentation.packages.sprmrn)(recoveredValue4), (com.spire.presentation.packages.sprshr)(arg0));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2519__u2509_();
                     return;
                  } else {
                     if (recoveredValue12 != null) {
                        com.spire.presentation.packages.sprqgp recoveredValue21 = ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u322B__u20E1__u00AC_();
                        ((com.spire.presentation.packages.sprqgp)(recoveredValue21)).spr_u252F__u00A9_((float)(recoveredValue10), (float)(recoveredValue11));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u25A2__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue4));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue4));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2553__u2541_((java.lang.String)(recoveredValue9));
                        com.spire.presentation.packages.spryur.spr_u2555__u2542_((com.spire.presentation.packages.sprmrn)(recoveredValue4), (com.spire.presentation.packages.sprshr)(arg0));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2519__u2509_();
                        return;
                     } else {
                        com.spire.presentation.packages.sprqgp recoveredValue23 = new com.spire.presentation.packages.sprqgp();
                        ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u2595__u2508_((com.spire.presentation.packages.sprqgp)(recoveredValue23));
                        com.spire.presentation.packages.sprqgp recoveredValue24 = ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u322B__u20E1__u00AC_();
                        ((com.spire.presentation.packages.sprqgp)(recoveredValue24)).spr_u252F__u00A9_((float)(recoveredValue10), (float)(recoveredValue11));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u25A2__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue4));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue4));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2553__u2541_((java.lang.String)(recoveredValue9));
                        com.spire.presentation.packages.spryur.spr_u2555__u2542_((com.spire.presentation.packages.sprmrn)(recoveredValue4), (com.spire.presentation.packages.sprshr)(arg0));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2519__u2509_();
                        return;
                     }
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u2595__u2508_((com.spire.presentation.packages.sprqgp)(recoveredValue12));
               boolean recoveredValue25 = com.spire.presentation.packages.spryxp.spr_u2541__u2523_((float)(recoveredValue10));
               if ((recoveredValue25 ? 1 : 0) == 0) {
                  if (recoveredValue12 != null) {
                     com.spire.presentation.packages.sprqgp recoveredValue26 = ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u322B__u20E1__u00AC_();
                     ((com.spire.presentation.packages.sprqgp)(recoveredValue26)).spr_u252F__u00A9_((float)(recoveredValue10), (float)(recoveredValue11));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u25A2__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2553__u2541_((java.lang.String)(recoveredValue9));
                     com.spire.presentation.packages.spryur.spr_u2555__u2542_((com.spire.presentation.packages.sprmrn)(recoveredValue4), (com.spire.presentation.packages.sprshr)(arg0));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2519__u2509_();
                     return;
                  } else {
                     com.spire.presentation.packages.sprqgp recoveredValue28 = new com.spire.presentation.packages.sprqgp();
                     ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u2595__u2508_((com.spire.presentation.packages.sprqgp)(recoveredValue28));
                     com.spire.presentation.packages.sprqgp recoveredValue29 = ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u322B__u20E1__u00AC_();
                     ((com.spire.presentation.packages.sprqgp)(recoveredValue29)).spr_u252F__u00A9_((float)(recoveredValue10), (float)(recoveredValue11));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u25A2__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2553__u2541_((java.lang.String)(recoveredValue9));
                     com.spire.presentation.packages.spryur.spr_u2555__u2542_((com.spire.presentation.packages.sprmrn)(recoveredValue4), (com.spire.presentation.packages.sprshr)(arg0));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2519__u2509_();
                     return;
                  }
               } else {
                  boolean recoveredValue30 = com.spire.presentation.packages.spryxp.spr_u2541__u2523_((float)(recoveredValue11));
                  if ((recoveredValue30 ? 1 : 0) != 0) {
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u25A2__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue4));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2553__u2541_((java.lang.String)(recoveredValue9));
                     com.spire.presentation.packages.spryur.spr_u2555__u2542_((com.spire.presentation.packages.sprmrn)(recoveredValue4), (com.spire.presentation.packages.sprshr)(arg0));
                     ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2519__u2509_();
                     return;
                  } else {
                     if (recoveredValue12 != null) {
                        com.spire.presentation.packages.sprqgp recoveredValue31 = ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u322B__u20E1__u00AC_();
                        ((com.spire.presentation.packages.sprqgp)(recoveredValue31)).spr_u252F__u00A9_((float)(recoveredValue10), (float)(recoveredValue11));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u25A2__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue4));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue4));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2553__u2541_((java.lang.String)(recoveredValue9));
                        com.spire.presentation.packages.spryur.spr_u2555__u2542_((com.spire.presentation.packages.sprmrn)(recoveredValue4), (com.spire.presentation.packages.sprshr)(arg0));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2519__u2509_();
                        return;
                     } else {
                        com.spire.presentation.packages.sprqgp recoveredValue33 = new com.spire.presentation.packages.sprqgp();
                        ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u2595__u2508_((com.spire.presentation.packages.sprqgp)(recoveredValue33));
                        com.spire.presentation.packages.sprqgp recoveredValue34 = ((com.spire.presentation.packages.sprmrn)(recoveredValue4)).spr_u322B__u20E1__u00AC_();
                        ((com.spire.presentation.packages.sprqgp)(recoveredValue34)).spr_u252F__u00A9_((float)(recoveredValue10), (float)(recoveredValue11));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u25A2__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue4));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2242__u250B_((com.spire.presentation.packages.sprmrn)(recoveredValue4));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2553__u2541_((java.lang.String)(recoveredValue9));
                        com.spire.presentation.packages.spryur.spr_u2555__u2542_((com.spire.presentation.packages.sprmrn)(recoveredValue4), (com.spire.presentation.packages.sprshr)(arg0));
                        ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u2519__u2509_();
                        return;
                     }
                  }
               }
            }
         } else {
            java.lang.String recoveredValue35 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u25A7__u253B_();
            java.lang.String recoveredValue36 = recoveredValue35;
            java.lang.String recoveredValue37 = "transform";
            boolean recoveredValue38 = ((java.lang.String)(recoveredValue35)).equals((java.lang.Object)(recoveredValue37));
            if ((recoveredValue38 ? 1 : 0) == 0) {
               java.lang.String recoveredValue39 = "href";
               boolean recoveredValue40 = ((java.lang.String)(recoveredValue36)).equals((java.lang.Object)(recoveredValue39));
               if ((recoveredValue40 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue41 = "id";
                  boolean recoveredValue42 = ((java.lang.String)(recoveredValue36)).equals((java.lang.Object)(recoveredValue41));
                  if ((recoveredValue42 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue43 = "x";
                     boolean recoveredValue44 = ((java.lang.String)(recoveredValue36)).equals((java.lang.Object)(recoveredValue43));
                     if ((recoveredValue44 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue45 = "y";
                        boolean recoveredValue46 = ((java.lang.String)(recoveredValue36)).equals((java.lang.Object)(recoveredValue45));
                        if ((recoveredValue46 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprfpaa recoveredValue47 = com.spire.presentation.packages.sprfpaa.spr_u2019_;
                           java.lang.String recoveredValue48 = "\u001d\u000e(\b5\u0018)\u000e9Z{\u0001l\u0007{Z5\t|\u000f2\u001f$\n9\u0019(\u001f8Z=\u00148Z+\u00130\u0016|\u00189Z5\u001d2\u0015.\u001f8";
                           java.lang.String recoveredValue49 = com.spire.presentation.packages.sproai.spr_u2156__u201C_((java.lang.String)(recoveredValue48));
                           java.lang.Object[] recoveredValue50 = new java.lang.Object[1];
                           java.lang.String recoveredValue51 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u25A7__u253B_();
                           ((java.lang.Object[])(recoveredValue50))[0] = recoveredValue51;
                           java.lang.String recoveredValue52 = java.lang.String.format((java.lang.String)(recoveredValue49), (java.lang.Object[])(recoveredValue50));
                           ((com.spire.presentation.packages.sprxkr)(recoveredValue1)).spr_u215D__u2542_((com.spire.presentation.packages.sprfpaa)(recoveredValue47), (java.lang.String)(recoveredValue52));
                           java.lang.String recoveredValue53 = (java.lang.String)(recoveredValue9);
                           float recoveredValue54 = (float)(recoveredValue10);
                           float recoveredValue55 = (float)(recoveredValue11);
                           com.spire.presentation.packages.sprqgp recoveredValue56 = (com.spire.presentation.packages.sprqgp)(recoveredValue12);
                           recoveredValue9 = recoveredValue53;
                           recoveredValue10 = recoveredValue54;
                           recoveredValue11 = recoveredValue55;
                           recoveredValue12 = recoveredValue56;
                           continue looprecoveredValue13;
                        } else {
                           java.lang.String recoveredValue57 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2540_();
                           float recoveredValue58 = com.spire.presentation.packages.sprmir.spr_u253D__u2540_((java.lang.String)(recoveredValue57), (com.spire.presentation.packages.sprxkr)(recoveredValue1));
                           float recoveredValue59 = recoveredValue58;
                           java.lang.String recoveredValue60 = (java.lang.String)(recoveredValue9);
                           float recoveredValue61 = (float)(recoveredValue10);
                           float recoveredValue62 = (float)(recoveredValue59);
                           com.spire.presentation.packages.sprqgp recoveredValue63 = (com.spire.presentation.packages.sprqgp)(recoveredValue12);
                           recoveredValue9 = recoveredValue60;
                           recoveredValue10 = recoveredValue61;
                           recoveredValue11 = recoveredValue62;
                           recoveredValue12 = recoveredValue63;
                           continue looprecoveredValue13;
                        }
                     } else {
                        java.lang.String recoveredValue64 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2540_();
                        float recoveredValue65 = com.spire.presentation.packages.sprmir.spr_u253D__u2540_((java.lang.String)(recoveredValue64), (com.spire.presentation.packages.sprxkr)(recoveredValue1));
                        float recoveredValue66 = recoveredValue65;
                        java.lang.String recoveredValue67 = (java.lang.String)(recoveredValue9);
                        float recoveredValue68 = (float)(recoveredValue66);
                        float recoveredValue69 = (float)(recoveredValue11);
                        com.spire.presentation.packages.sprqgp recoveredValue70 = (com.spire.presentation.packages.sprqgp)(recoveredValue12);
                        recoveredValue9 = recoveredValue67;
                        recoveredValue10 = recoveredValue68;
                        recoveredValue11 = recoveredValue69;
                        recoveredValue12 = recoveredValue70;
                        continue looprecoveredValue13;
                     }
                  } else {
                     java.lang.String recoveredValue71 = (java.lang.String)(recoveredValue9);
                     float recoveredValue72 = (float)(recoveredValue10);
                     float recoveredValue73 = (float)(recoveredValue11);
                     com.spire.presentation.packages.sprqgp recoveredValue74 = (com.spire.presentation.packages.sprqgp)(recoveredValue12);
                     recoveredValue9 = recoveredValue71;
                     recoveredValue10 = recoveredValue72;
                     recoveredValue11 = recoveredValue73;
                     recoveredValue12 = recoveredValue74;
                     continue looprecoveredValue13;
                  }
               } else {
                  java.lang.String recoveredValue75 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2540_();
                  java.lang.String recoveredValue76 = recoveredValue75;
                  java.lang.String recoveredValue77 = (java.lang.String)(recoveredValue76);
                  float recoveredValue78 = (float)(recoveredValue10);
                  float recoveredValue79 = (float)(recoveredValue11);
                  com.spire.presentation.packages.sprqgp recoveredValue80 = (com.spire.presentation.packages.sprqgp)(recoveredValue12);
                  recoveredValue9 = recoveredValue77;
                  recoveredValue10 = recoveredValue78;
                  recoveredValue11 = recoveredValue79;
                  recoveredValue12 = recoveredValue80;
                  continue looprecoveredValue13;
               }
            } else {
               java.lang.String recoveredValue81 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2540_();
               com.spire.presentation.packages.sprqgp recoveredValue82 = com.spire.presentation.packages.sprmir.spr_u21A1__u2541_((java.lang.String)(recoveredValue81), (com.spire.presentation.packages.sprxkr)(recoveredValue1));
               com.spire.presentation.packages.sprqgp recoveredValue83 = recoveredValue82;
               java.lang.String recoveredValue84 = (java.lang.String)(recoveredValue9);
               float recoveredValue85 = (float)(recoveredValue10);
               float recoveredValue86 = (float)(recoveredValue11);
               com.spire.presentation.packages.sprqgp recoveredValue87 = (com.spire.presentation.packages.sprqgp)(recoveredValue83);
               recoveredValue9 = recoveredValue84;
               recoveredValue10 = recoveredValue85;
               recoveredValue11 = recoveredValue86;
               recoveredValue12 = recoveredValue87;
               continue looprecoveredValue13;
            }
         }
      }
   }

   private static boolean spr_u25CF__u2542_(com.spire.presentation.packages.sprshr arg0) {
      java.lang.String recoveredValue0 = "id";
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u257B__u2541_((java.lang.String)(recoveredValue0), (java.lang.String)(null));
      java.lang.String recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprshr)(arg0)).spr_u2042__u2542_();
      boolean recoveredValue4 = com.spire.presentation.packages.sprznp.spr_u2589__u252A_((java.lang.String)(recoveredValue2));
      return recoveredValue4;
   }
}
