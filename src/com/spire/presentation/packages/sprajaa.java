package com.spire.presentation.packages;

@sprtea
public class sprajaa {
   private static char[] spr_u2031_;

   static {
      char[] achar = new char[2];
      boolean flag = true;
      achar[0] = ' ';
      achar[1] = '\t';
      spr_u2031_ = achar;
   }

   @sprtea
   public static void spr_u21C7__u25A6_/* $VF was: spr⇇▦ */(sprylaa sprylaa, sprleaa sprleaa) {
      sprjlaa a;
      if ((a = sprylaa.spr_u2501__u25A6_/* $VF was: spr━▦ */()).spr_u233A__u25A7_/* $VF was: spr⌺▧ */().length() > 0) {
         sprtaaa sprtaaa = null;
         String ax;
         if (sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(ax = a.spr_u233A__u25A7_/* $VF was: spr⌺▧ */().toString())) {
            if (ax.length() == 1 && ax.toCharArray()[0] >= 9312 && ax.toCharArray()[0] <= 9321) {
               if (sprleaa.spr_u233B__u25A8_/* $VF was: spr⌻▨ */() != null && sprleaa.spr_u233B__u25A8_/* $VF was: spr⌻▨ */().getSymbolFont() != null) {
                  sprleaa.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprleaa.spr_u233B__u25A8_/* $VF was: spr⌻▨ */().getSymbolFont().getFontName());
                  sprleaa.spr_u2524__u251A_/* $VF was: spr┤┚ */(false);
               } else {
                  sprleaa.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprprn.spr_u2156__u201C_/* $VF was: spr⅖“ */("宜佒"));
                  sprleaa.spr_u2524__u251A_/* $VF was: spr┤┚ */(false);
               }
            }

            sprtaaa = new sprtaaa(sprylaa.spr_u232B__u2122_/* $VF was: spr⌫™ */(), ax, sprleaa);
            sprylaa.spr_u2042__u25A5_/* $VF was: spr⁂▥ */(sprtaaa);
            a.spr_u233A__u25A7_/* $VF was: spr⌺▧ */().setLength(0);
         }
      }
   }

   @sprtea
   public static boolean spr_u2120__u25A7_/* $VF was: spr℠▧ */(sprylaa sprylaa, sprleaa sprleaa) throws Exception {
      sprjlaa sprjlaa = sprylaa.spr_u2501__u25A6_/* $VF was: spr━▦ */();
      int i = 1;
      if ("br".equals(sprjlaa.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         return i != 0;
      } else if ("r".equals(sprjlaa.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         spr_u2021__u25A5_/* $VF was: spr‡▥ */(sprylaa, sprleaa);
         return i != 0;
      } else {
         boolean flag = false;
         return false;
      }
   }

   @sprtea
   public static void spr_u2586__u25A6_/* $VF was: spr▆▦ */(sprylaa sprylaa, sprleaa sprleaa) throws Exception {
      sprjlaa a;
      String ax = (a = sprylaa.spr_u2501__u25A6_/* $VF was: spr━▦ */()).spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      int i = !sprylaa.spr_u2502__u2542_/* $VF was: spr│╂ */() && !"preserve".equals(a.spr_u257B__u2541_/* $VF was: spr╻╁ */("space", "")) && "t".equals(ax) ? 0 : 1;
      int j = sprylaa != null && sprylaa.spr_u2046__u25A5_/* $VF was: spr⁆▥ */() != 0 && sprylaa.spr_u2046__u25A5_/* $VF was: spr⁆▥ */() != 0 ? sprylaa.spr_u2046__u25A5_/* $VF was: spr⁆▥ */() : 3;

      label48:
      while (true) {
         sprjlaa sprjlaax = a;

         while (sprjlaax.spr_u2592__u2542_/* $VF was: spr▒╂ */(ax, j)) {
            if ("".equals(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               String axx;
               String s2 = axx = a.spr_u2540_/* $VF was: spr╀ */().replace(sprbkaa.spr_u2328_, sprbkaa.spr_u2505_);
               char[] achar = new char[1];
               boolean flag = true;
               achar[0] = '\n';
               sprraia.spr_u257F__u21C6__uFEFF__u2014_/* $VF was: spr╿⇆﻿— */(s2, achar);
               axx = axx.replace(sprbkaa.spr_u2501_, sprbkaa.spr_u2505_);
               if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(axx), "") && i == 0) {
                  axx = sprraia.spr_u250E__u222B__uFEFF__u2014_/* $VF was: spr┎∫﻿— */(axx, spr_u2031_).replace('\t', ' ');
               }

               if (spr_u2019__u25A6_/* $VF was: spr’▦ */(axx)) {
                  spr_u250C__u25A6_/* $VF was: spr┌▦ */(sprylaa, sprleaa, axx.charAt(0));
               } else if (!spr_u2536__u25A6_/* $VF was: spr┶▦ */(axx)) {
                  sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(a.spr_u233A__u25A7_/* $VF was: spr⌺▧ */(), axx);
               }
               continue label48;
            }

            if (sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0015j\bM\u001bC2Q\n@\u001fF").equals(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               sprjlaax = a;
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(a.spr_u233A__u25A7_/* $VF was: spr⌺▧ */(), sprbkaa.spr_u222C_);
            } else if ("br".equals(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               sprjlaax = a;
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(a.spr_u233A__u25A7_/* $VF was: spr⌺▧ */(), sprbkaa.spr_u232C_);
            } else {
               spr_u2120__u25A7_/* $VF was: spr℠▧ */(sprylaa, sprleaa);
               sprjlaax = a;
            }
         }

         return;
      }
   }

   @sprtea
   public static void spr_u2556__u25A6_/* $VF was: spr╖▦ */(sprylaa sprylaa) throws Exception {
      spr_u2021__u25A5_/* $VF was: spr‡▥ */(sprylaa, null);
   }

   @sprtea
   public static void spr_u2021__u25A5_(com.spire.presentation.packages.sprylaa arg0, com.spire.presentation.packages.sprleaa arg1) throws java.lang.Exception {
      if (arg1 != null) {
         com.spire.presentation.packages.sprjlaa recoveredValue0 = ((com.spire.presentation.packages.sprylaa)(arg0)).spr_u2501__u25A6_();
         com.spire.presentation.packages.sprjlaa recoveredValue1 = recoveredValue0;
         looprecoveredValue2: while (true) {
            com.spire.presentation.packages.sprjlaa recoveredValue3 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
            looprecoveredValue4: while (true) {
               boolean recoveredValue5 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue3)).spr_u252D__u2542_();
               if ((recoveredValue5 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprajaa.spr_u2018__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                  com.spire.presentation.packages.sprajaa.spr_u21C7__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                  return;
               } else {
                  java.lang.String recoveredValue6 = "Z\tA\u001el\u001fD";
                  java.lang.String recoveredValue7 = com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
                  java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue9 = ((java.lang.String)(recoveredValue7)).equals((java.lang.Object)(recoveredValue8));
                  if ((recoveredValue9 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue10 = "sdhsS";
                     java.lang.String recoveredValue11 = com.spire.presentation.packages.sprprn.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
                     java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                     boolean recoveredValue13 = ((java.lang.String)(recoveredValue11)).equals((java.lang.Object)(recoveredValue12));
                     if ((recoveredValue13 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue14 = "Z\tA\u001ez*Z";
                        java.lang.String recoveredValue15 = com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
                        java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                        boolean recoveredValue17 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue16));
                        if ((recoveredValue17 ? 1 : 0) == 0) {
                           continue looprecoveredValue2;
                        } else {
                           java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2540_();
                           int recoveredValue19 = com.spire.presentation.packages.sprriaa.spr_u215B__u25A7_((java.lang.String)(recoveredValue18));
                           int recoveredValue20 = recoveredValue19;
                           if (recoveredValue19 == -2147483648) {
                              continue looprecoveredValue2;
                           } else {
                              java.lang.Integer recoveredValue21 = java.lang.Integer.valueOf((int)(recoveredValue20));
                              ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(30), (java.lang.Object)(recoveredValue21));
                              continue looprecoveredValue2;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2540_();
                        int recoveredValue23 = com.spire.presentation.packages.sprriaa.spr_u215B__u25A7_((java.lang.String)(recoveredValue22));
                        int recoveredValue24 = recoveredValue23;
                        if (recoveredValue23 == -2147483648) {
                           continue looprecoveredValue2;
                        } else {
                           int recoveredValue25 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u2157__u25A6_();
                           if (recoveredValue24 == recoveredValue25) {
                              continue looprecoveredValue2;
                           } else {
                              java.lang.Integer recoveredValue26 = java.lang.Integer.valueOf((int)(recoveredValue24));
                              ((com.spire.presentation.packages.sprleaa)(arg1)).spr_uFE3B__u25D0_((int)(40), (java.lang.Object)(recoveredValue26));
                              continue looprecoveredValue2;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprjlaa recoveredValue27 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                     recoveredValue3 = recoveredValue27;
                     continue looprecoveredValue4;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprleaa recoveredValue30 = new com.spire.presentation.packages.sprleaa((com.spire.presentation.packages.sprhga)((((com.spire.presentation.packages.sprylaa)(arg0)).spr_u232B__u2122_())));
         com.spire.presentation.packages.sprleaa recoveredValue31 = recoveredValue30;
         com.spire.presentation.packages.sprjlaa recoveredValue32 = ((com.spire.presentation.packages.sprylaa)(arg0)).spr_u2501__u25A6_();
         com.spire.presentation.packages.sprjlaa recoveredValue33 = recoveredValue32;
         looprecoveredValue34: while (true) {
            com.spire.presentation.packages.sprjlaa recoveredValue35 = (com.spire.presentation.packages.sprjlaa)(recoveredValue33);
            looprecoveredValue36: while (true) {
               boolean recoveredValue37 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue35)).spr_u252D__u2542_();
               if ((recoveredValue37 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprajaa.spr_u2018__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(recoveredValue31));
                  com.spire.presentation.packages.sprajaa.spr_u21C7__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(recoveredValue31));
                  return;
               } else {
                  java.lang.String recoveredValue38 = "Z\tA\u001el\u001fD";
                  java.lang.String recoveredValue39 = com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
                  java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue33)).spr_u25A7__u253B_();
                  boolean recoveredValue41 = ((java.lang.String)(recoveredValue39)).equals((java.lang.Object)(recoveredValue40));
                  if ((recoveredValue41 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue42 = "sdhsS";
                     java.lang.String recoveredValue43 = com.spire.presentation.packages.sprprn.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
                     java.lang.String recoveredValue44 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue33)).spr_u25A7__u253B_();
                     boolean recoveredValue45 = ((java.lang.String)(recoveredValue43)).equals((java.lang.Object)(recoveredValue44));
                     if ((recoveredValue45 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue46 = "Z\tA\u001ez*Z";
                        java.lang.String recoveredValue47 = com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(recoveredValue46));
                        java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue33)).spr_u25A7__u253B_();
                        boolean recoveredValue49 = ((java.lang.String)(recoveredValue47)).equals((java.lang.Object)(recoveredValue48));
                        if ((recoveredValue49 ? 1 : 0) == 0) {
                           continue looprecoveredValue34;
                        } else {
                           java.lang.String recoveredValue50 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue33)).spr_u2540_();
                           int recoveredValue51 = com.spire.presentation.packages.sprriaa.spr_u215B__u25A7_((java.lang.String)(recoveredValue50));
                           int recoveredValue52 = recoveredValue51;
                           if (recoveredValue51 == -2147483648) {
                              continue looprecoveredValue34;
                           } else {
                              java.lang.Integer recoveredValue53 = java.lang.Integer.valueOf((int)(recoveredValue52));
                              ((com.spire.presentation.packages.sprleaa)(recoveredValue31)).spr_uFE3B__u25D0_((int)(30), (java.lang.Object)(recoveredValue53));
                              continue looprecoveredValue34;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue54 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue33)).spr_u2540_();
                        int recoveredValue55 = com.spire.presentation.packages.sprriaa.spr_u215B__u25A7_((java.lang.String)(recoveredValue54));
                        int recoveredValue56 = recoveredValue55;
                        if (recoveredValue55 == -2147483648) {
                           continue looprecoveredValue34;
                        } else {
                           int recoveredValue57 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue33)).spr_u2157__u25A6_();
                           if (recoveredValue56 == recoveredValue57) {
                              continue looprecoveredValue34;
                           } else {
                              java.lang.Integer recoveredValue58 = java.lang.Integer.valueOf((int)(recoveredValue56));
                              ((com.spire.presentation.packages.sprleaa)(recoveredValue31)).spr_uFE3B__u25D0_((int)(40), (java.lang.Object)(recoveredValue58));
                              continue looprecoveredValue34;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprjlaa recoveredValue59 = (com.spire.presentation.packages.sprjlaa)(recoveredValue33);
                     recoveredValue35 = recoveredValue59;
                     continue looprecoveredValue36;
                  }
               }
            }
         }
      }
   }

   private static boolean spr_u2019__u25A6_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (recoveredValue0 != 1) {
         return ((0 & 1) != 0);
      } else {
         char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(0));
         if (recoveredValue1 != 8194) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private static boolean spr_u2536__u25A6_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (recoveredValue0 <= 0) {
         return ((0 & 1) != 0);
      } else {
         char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(0));
         if (recoveredValue1 != 13) {
            return ((0 & 1) != 0);
         } else {
            boolean recoveredValue2 = com.spire.presentation.packages.sprznp.spr_u2542__u252A_((java.lang.String)(arg0));
            return recoveredValue2;
         }
      }
   }

   private static void spr_u250C__u25A6_(com.spire.presentation.packages.sprylaa arg0, com.spire.presentation.packages.sprleaa arg1, char arg2) {
      com.spire.presentation.packages.sprajaa.spr_u21C7__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
      com.spire.presentation.packages.sprtaaa recoveredValue3 = new com.spire.presentation.packages.sprtaaa((com.spire.presentation.packages.sprhga)((((com.spire.presentation.packages.sprylaa)(arg0)).spr_u232B__u2122_())), (java.lang.String)((java.lang.Character.toString((char)(arg2)))), (com.spire.presentation.packages.sprleaa)(arg1));
      ((com.spire.presentation.packages.sprylaa)(arg0)).spr_u2042__u25A5_((com.spire.presentation.packages.sprdzz)(recoveredValue3));
      return;
   }

   private static void spr_u2018__u25A6_(com.spire.presentation.packages.sprylaa arg0, com.spire.presentation.packages.sprleaa arg1) throws java.lang.Exception {
      com.spire.presentation.packages.sprjlaa recoveredValue0 = ((com.spire.presentation.packages.sprylaa)(arg0)).spr_u2501__u25A6_();
      com.spire.presentation.packages.sprjlaa recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue0)).spr_u2042__u2542_();
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
      java.lang.String recoveredValue4 = recoveredValue3;
      looprecoveredValue5: while (true) {
         com.spire.presentation.packages.sprjlaa recoveredValue6 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
         looprecoveredValue7: while (true) {
            boolean recoveredValue8 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue6)).spr_u2327__u2542_((java.lang.String)(recoveredValue4));
            if ((recoveredValue8 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.String recoveredValue9 = "rPr";
               java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
               boolean recoveredValue11 = ((java.lang.String)(recoveredValue9)).equals((java.lang.Object)(recoveredValue10));
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue12 = "t";
                  java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                  boolean recoveredValue14 = ((java.lang.String)(recoveredValue12)).equals((java.lang.Object)(recoveredValue13));
                  if ((recoveredValue14 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprajaa.spr_u2586__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                     com.spire.presentation.packages.sprajaa.spr_u21C7__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                     com.spire.presentation.packages.sprjlaa recoveredValue15 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                     recoveredValue6 = recoveredValue15;
                     continue looprecoveredValue7;
                  } else {
                     java.lang.String recoveredValue16 = "ermCdou";
                     java.lang.String recoveredValue17 = com.spire.presentation.packages.sprprn.spr_u2156__u201C_((java.lang.String)(recoveredValue16));
                     java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                     boolean recoveredValue19 = ((java.lang.String)(recoveredValue17)).equals((java.lang.Object)(recoveredValue18));
                     if ((recoveredValue19 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue20 = "G7I\u000e@";
                        java.lang.String recoveredValue21 = com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
                        java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                        boolean recoveredValue23 = ((java.lang.String)(recoveredValue21)).equals((java.lang.Object)(recoveredValue22));
                        if ((recoveredValue23 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue24 = "tab";
                           java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                           boolean recoveredValue26 = ((java.lang.String)(recoveredValue24)).equals((java.lang.Object)(recoveredValue25));
                           if ((recoveredValue26 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue27 = "dnqu_xgiro";
                              java.lang.String recoveredValue28 = com.spire.presentation.packages.sprprn.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
                              java.lang.String recoveredValue29 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                              boolean recoveredValue30 = ((java.lang.String)(recoveredValue28)).equals((java.lang.Object)(recoveredValue29));
                              if ((recoveredValue30 ? 1 : 0) == 0) {
                                 java.lang.String recoveredValue31 = "F\u0015j\bM\u001bC2Q\n@\u001fF";
                                 java.lang.String recoveredValue32 = com.spire.presentation.packages.sprzyaa.spr_u2156__u201C_((java.lang.String)(recoveredValue31));
                                 java.lang.String recoveredValue33 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                                 boolean recoveredValue34 = ((java.lang.String)(recoveredValue32)).equals((java.lang.Object)(recoveredValue33));
                                 if ((recoveredValue34 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue35 = "separator";
                                    java.lang.String recoveredValue36 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                                    boolean recoveredValue37 = ((java.lang.String)(recoveredValue35)).equals((java.lang.Object)(recoveredValue36));
                                    if ((recoveredValue37 ? 1 : 0) == 0) {
                                       java.lang.String recoveredValue38 = "bxochytvu~nyRrqvsvuxs";
                                       java.lang.String recoveredValue39 = com.spire.presentation.packages.sprprn.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
                                       java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                                       boolean recoveredValue41 = ((java.lang.String)(recoveredValue39)).equals((java.lang.Object)(recoveredValue40));
                                       if ((recoveredValue41 ? 1 : 0) == 0) {
                                          java.lang.String recoveredValue42 = "annotationRef";
                                          java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u25A7__u253B_();
                                          boolean recoveredValue44 = ((java.lang.String)(recoveredValue42)).equals((java.lang.Object)(recoveredValue43));
                                          if ((recoveredValue44 ? 1 : 0) == 0) {
                                             boolean recoveredValue45 = com.spire.presentation.packages.sprajaa.spr_u2120__u25A7_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                                             if ((recoveredValue45 ? 1 : 0) != 0) {
                                                continue looprecoveredValue5;
                                             } else {
                                                ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u252F__u2542_();
                                                com.spire.presentation.packages.sprjlaa recoveredValue46 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                                                recoveredValue6 = recoveredValue46;
                                                continue looprecoveredValue7;
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprjlaa recoveredValue47 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                                             recoveredValue6 = recoveredValue47;
                                             continue looprecoveredValue7;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprajaa.spr_u250C__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1), (char)((char)(4)));
                                          com.spire.presentation.packages.sprajaa.spr_u21C7__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                                          com.spire.presentation.packages.sprjlaa recoveredValue48 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                                          recoveredValue6 = recoveredValue48;
                                          continue looprecoveredValue7;
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprajaa.spr_u250C__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1), (char)((char)(3)));
                                       com.spire.presentation.packages.sprajaa.spr_u21C7__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                                       com.spire.presentation.packages.sprjlaa recoveredValue49 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                                       recoveredValue6 = recoveredValue49;
                                       continue looprecoveredValue7;
                                    }
                                 } else {
                                    java.lang.StringBuilder recoveredValue50 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u233A__u25A7_();
                                    java.lang.String recoveredValue51 = com.spire.presentation.packages.sprbkaa.spr_u222C_;
                                    java.lang.StringBuilder recoveredValue52 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue50), (java.lang.String)(recoveredValue51));
                                    com.spire.presentation.packages.sprajaa.spr_u21C7__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                                    com.spire.presentation.packages.sprjlaa recoveredValue53 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                                    recoveredValue6 = recoveredValue53;
                                    continue looprecoveredValue7;
                                 }
                              } else {
                                 java.lang.StringBuilder recoveredValue54 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u233A__u25A7_();
                                 java.lang.String recoveredValue55 = com.spire.presentation.packages.sprbkaa.spr_uFE3B_;
                                 java.lang.StringBuilder recoveredValue56 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue54), (java.lang.String)(recoveredValue55));
                                 com.spire.presentation.packages.sprajaa.spr_u21C7__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                                 com.spire.presentation.packages.sprjlaa recoveredValue57 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                                 recoveredValue6 = recoveredValue57;
                                 continue looprecoveredValue7;
                              }
                           } else {
                              java.lang.StringBuilder recoveredValue58 = ((com.spire.presentation.packages.sprjlaa)(recoveredValue1)).spr_u233A__u25A7_();
                              java.lang.String recoveredValue59 = com.spire.presentation.packages.sprbkaa.spr_u2449_;
                              java.lang.StringBuilder recoveredValue60 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue58), (java.lang.String)(recoveredValue59));
                              com.spire.presentation.packages.sprajaa.spr_u21C7__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                              com.spire.presentation.packages.sprjlaa recoveredValue61 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                              recoveredValue6 = recoveredValue61;
                              continue looprecoveredValue7;
                           }
                        } else {
                           com.spire.presentation.packages.sprdkaa.spr_u06E9__u25A6_((com.spire.presentation.packages.sprylaa)(arg0));
                           com.spire.presentation.packages.sprjlaa recoveredValue62 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                           recoveredValue6 = recoveredValue62;
                           continue looprecoveredValue7;
                        }
                     } else {
                        com.spire.presentation.packages.sprajaa.spr_u2586__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                        com.spire.presentation.packages.sprajaa.spr_u21C7__u25A6_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                        com.spire.presentation.packages.sprjlaa recoveredValue63 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                        recoveredValue6 = recoveredValue63;
                        continue looprecoveredValue7;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprhnaa.spr_u2021__u25A5_((com.spire.presentation.packages.sprylaa)(arg0), (com.spire.presentation.packages.sprleaa)(arg1));
                  com.spire.presentation.packages.sprjlaa recoveredValue64 = (com.spire.presentation.packages.sprjlaa)(recoveredValue1);
                  recoveredValue6 = recoveredValue64;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }
}
