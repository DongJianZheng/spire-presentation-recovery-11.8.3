package com.spire.presentation.packages;

@sprtea
public class sprolo {
   private boolean spr_u00B6_;
   private boolean spr_u201C_;
   private long spr_u2018_;
   private sprggo spr_u2020_;
   private spremo spr_u2026_;
   private int spr_u203C_;
   private sprumo spr_u201D_;
   private spreen spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 3 << 1;
      int l1 = 5 << 4 ^ 2 << 2 ^ 3;
      int i2 = (2 ^ 5) << 3 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprolo(sprggo sprggo) {
      this.spr_u2020_ = sprggo;
      this.spr_u201D_ = new sprumo(this.spr_u2020_);
      this.spr_u2026_ = new spremo(this.spr_u2020_);
   }

   @sprtea
   public boolean spr_u2157__u2513_/* $VF was: spr⅗┓ */() {
      return this.spr_u201C_;
   }

   public sprhio spr_u2447__u2514_/* $VF was: spr⑇└ */() {
      return this.spr_u2020_.spr_u2447__u2514_/* $VF was: spr⑇└ */();
   }

   public boolean spr_u2103__u2514_/* $VF was: spr℃└ */() {
      return this.spr_u00B6_;
   }

   public sprxno spr_u25A8__u2514_/* $VF was: spr▨└ */() {
      return this.spr_u2020_.spr_u25A8__u2514_/* $VF was: spr▨└ */();
   }

   public void spr_u2585__u2514_(boolean arg0, boolean arg1) {
      boolean recoveredValue0 = this.spr_u2523__u2013_();
      if ((recoveredValue0 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.sprolo)(this)).spr_u00B6_ = ((0 & 1) != 0);
         ((com.spire.presentation.packages.sprolo)(this)).spr_u201C_ = arg1;
         com.spire.presentation.packages.sprolo recoveredValue1 = (com.spire.presentation.packages.sprolo)(this);
         looprecoveredValue2: while (true) {
            com.spire.presentation.packages.spreen recoveredValue3 = ((com.spire.presentation.packages.sprolo)(recoveredValue1)).spr_u2031_;
            long recoveredValue4 = ((com.spire.presentation.packages.spreen)(recoveredValue3)).spr_u25A6_();
            int recoveredValue5 = ((com.spire.presentation.packages.sprolo)(this)).spr_u203C_;
            long recoveredValue6 = (long)(recoveredValue5);
            int recoveredValue7 = (recoveredValue4 > recoveredValue6 ? 1 : recoveredValue4 == recoveredValue6 ? 0 : -1);
            if (recoveredValue7 >= 0) {
               return;
            } else {
               com.spire.presentation.packages.sprggo recoveredValue8 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2020_;
               com.spire.presentation.packages.sprlmo recoveredValue9 = ((com.spire.presentation.packages.sprggo)(recoveredValue8)).spr_u2531__u00AC_();
               boolean recoveredValue10 = ((com.spire.presentation.packages.sprlmo)(recoveredValue9)).spr_u258B__u2518_();
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  int recoveredValue11 = 8;
                  com.spire.presentation.packages.spreen recoveredValue12 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2031_;
                  long recoveredValue13 = ((com.spire.presentation.packages.spreen)(recoveredValue12)).spr_u25A6_();
                  long recoveredValue14 = (long)(recoveredValue11);
                  long recoveredValue15 = (recoveredValue13 + recoveredValue14);
                  com.spire.presentation.packages.spreen recoveredValue16 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2031_;
                  long recoveredValue17 = ((com.spire.presentation.packages.spreen)(recoveredValue16)).spr_u2031__u2013_();
                  int recoveredValue18 = (recoveredValue15 > recoveredValue17 ? 1 : recoveredValue15 == recoveredValue17 ? 0 : -1);
                  if (recoveredValue18 <= 0) {
                     com.spire.presentation.packages.sprxno recoveredValue19 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
                     ((com.spire.presentation.packages.sprxno)(recoveredValue19)).spr_u222E__uFE3B_();
                     com.spire.presentation.packages.sprxno recoveredValue20 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
                     int recoveredValue21 = ((com.spire.presentation.packages.sprxno)(recoveredValue20)).spr_u222B__u2518_();
                     if (recoveredValue21 >= recoveredValue11) {
                        boolean recoveredValue22 = this.spr_u2503__u2514_();
                        if ((recoveredValue22 ? 1 : 0) != 0) {
                           com.spire.presentation.packages.sprxno recoveredValue23 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
                           ((com.spire.presentation.packages.sprxno)(recoveredValue23)).spr_u3028__u2513_();
                           com.spire.presentation.packages.sprolo recoveredValue24 = (com.spire.presentation.packages.sprolo)(this);
                           recoveredValue1 = recoveredValue24;
                           continue looprecoveredValue2;
                        } else {
                           return;
                        }
                     } else {
                        return;
                     }
                  } else {
                     return;
                  }
               } else {
                  if ((arg0 ? 1 : 0) == 0) {
                     int recoveredValue25 = 8;
                     com.spire.presentation.packages.spreen recoveredValue26 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2031_;
                     long recoveredValue27 = ((com.spire.presentation.packages.spreen)(recoveredValue26)).spr_u25A6_();
                     long recoveredValue28 = (long)(recoveredValue25);
                     long recoveredValue29 = (recoveredValue27 + recoveredValue28);
                     com.spire.presentation.packages.spreen recoveredValue30 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2031_;
                     long recoveredValue31 = ((com.spire.presentation.packages.spreen)(recoveredValue30)).spr_u2031__u2013_();
                     int recoveredValue32 = (recoveredValue29 > recoveredValue31 ? 1 : recoveredValue29 == recoveredValue31 ? 0 : -1);
                     if (recoveredValue32 <= 0) {
                        com.spire.presentation.packages.sprxno recoveredValue33 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
                        ((com.spire.presentation.packages.sprxno)(recoveredValue33)).spr_u222E__uFE3B_();
                        com.spire.presentation.packages.sprxno recoveredValue34 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
                        int recoveredValue35 = ((com.spire.presentation.packages.sprxno)(recoveredValue34)).spr_u222B__u2518_();
                        if (recoveredValue35 >= recoveredValue25) {
                           boolean recoveredValue36 = this.spr_u2503__u2514_();
                           if ((recoveredValue36 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.sprxno recoveredValue37 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
                              ((com.spire.presentation.packages.sprxno)(recoveredValue37)).spr_u3028__u2513_();
                              com.spire.presentation.packages.sprolo recoveredValue38 = (com.spire.presentation.packages.sprolo)(this);
                              recoveredValue1 = recoveredValue38;
                              continue looprecoveredValue2;
                           } else {
                              return;
                           }
                        } else {
                           return;
                        }
                     } else {
                        return;
                     }
                  } else {
                     return;
                  }
               }
            }
         }
      } else {
         return;
      }
   }

   public sprbfo spr_u2153__u2513_/* $VF was: spr⅓┓ */() {
      return this.spr_u2020_.spr_u2153__u2513_/* $VF was: spr⅓┓ */();
   }

   
       private /* synthetic */ boolean spr_u2523__u2013_() {
           int n = this.spr_u2447__u2514_().spr_u232C__u2503_();
           if (n < 4) {
               return false;
           }
           int n2 = this.spr_u2447__u2514_().spr_u232C__u2503_();
           if (726027589 != n2) {
               return false;
           }
           sprolo sprolo2 = this;
           sprolo2.spr_u2018_ = n;
           sprolo2.spr_u2031_ = sprolo2.spr_u2447__u2514_().spr_u251A__u250B_();
           sprolo2.spr_u203C_ = (int)(sprolo2.spr_u2031_.spr_u25A6_() + this.spr_u2018_ - 4L);
           if ((long)sprolo2.spr_u203C_ > this.spr_u2031_.spr_u2031__u2013_()) {
               this.spr_u203C_ = (int)this.spr_u2031_.spr_u2031__u2013_();
           }
           return true;
       }

   private boolean spr_u2503__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u250B__u2514_();
      switch (recoveredValue1) {
         case 16385: {
         com.spire.presentation.packages.sprolo recoveredValue2 = (com.spire.presentation.packages.sprolo)(this);
         looprecoveredValue3: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprolo recoveredValue4 = (com.spire.presentation.packages.sprolo)(recoveredValue2);
               recoveredValue2 = recoveredValue4;
               continue looprecoveredValue3;
            } else {
               recoveredValue2.spr_u253F__u2514_();
               return ((1 & 1) != 0);
            }
         }
         }
         case 16386: {
         return ((0 & 1) != 0);
         }
         case 16387: case 16389: case 16390: case 16391: case 16413: case 16414: case 16415: case 16416: case 16417: case 16418: case 16419: case 16420: case 16440: case 16441: case 16442: {
         return ((1 & 1) != 0);
         }
         case 16388: {
         ((com.spire.presentation.packages.sprolo)(this)).spr_u00B6_ = ((1 & 1) != 0);
         return ((1 & 1) != 0);
         }
         case 16392: {
         com.spire.presentation.packages.spremo recoveredValue5 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2026_;
         ((com.spire.presentation.packages.spremo)(recoveredValue5)).spr_u250A__u2514_();
         return ((1 & 1) != 0);
         }
         case 16393: {
         this.spr_u222D_();
         return ((1 & 1) != 0);
         }
         case 16394: {
         this.spr_u2542__u2514_();
         return ((1 & 1) != 0);
         }
         case 16395: {
         this.spr_u2122__u2514_();
         return ((1 & 1) != 0);
         }
         case 16396: {
         this.spr_u2509__u2514_();
         return ((1 & 1) != 0);
         }
         case 16397: {
         this.spr_u2122__u2513_();
         return ((1 & 1) != 0);
         }
         case 16398: {
         this.spr_u2594__u2514_();
         return ((1 & 1) != 0);
         }
         case 16399: {
         this.spr_u253E__u2514_();
         return ((1 & 1) != 0);
         }
         case 16400: {
         this.spr_u00A9__u2514_();
         return ((1 & 1) != 0);
         }
         case 16401: {
         this.spr_u233A__u2518_();
         return ((1 & 1) != 0);
         }
         case 16402: {
         this.spr_u233E__u2514_();
         return ((1 & 1) != 0);
         }
         case 16403: {
         this.spr_u06E9__u2514_();
         return ((1 & 1) != 0);
         }
         case 16404: {
         this.spr_u2243__u00AC_();
         return ((1 & 1) != 0);
         }
         case 16405: {
         this.spr_u2533__u2514_();
         return ((1 & 1) != 0);
         }
         case 16406: {
         this.spr_u2578__u2514_();
         return ((1 & 1) != 0);
         }
         case 16407: {
         this.spr_u06E9__u2518_();
         return ((1 & 1) != 0);
         }
         case 16408: {
         this.spr_u21C6__u2518_();
         return ((1 & 1) != 0);
         }
         case 16409: {
         this.spr_u2156__u2514_();
         return ((1 & 1) != 0);
         }
         case 16410: {
         this.spr_uFE34__u2514_();
         return ((1 & 1) != 0);
         }
         case 16411: {
         this.spr_u203C__u2518_();
         return ((1 & 1) != 0);
         }
         case 16412: {
         this.spr_u3027__u2514_();
         return ((1 & 1) != 0);
         }
         case 16421: {
         this.spr_u2501__u2514_();
         return ((1 & 1) != 0);
         }
         case 16422: {
         this.spr_u2023__u2518_();
         return ((1 & 1) != 0);
         }
         case 16423: {
         this.spr_uFE3B__u2514_();
         return ((1 & 1) != 0);
         }
         case 16424: {
         this.spr_u2579__u2514_();
         return ((1 & 1) != 0);
         }
         case 16425: {
         this.spr_u2449__u2514_();
         return ((1 & 1) != 0);
         }
         case 16426: {
         this.spr_u222E__u2518_();
         return ((1 & 1) != 0);
         }
         case 16427: {
         com.spire.presentation.packages.sprkmo recoveredValue6 = this.spr_u25A0__u2514_();
         com.spire.presentation.packages.sprlko recoveredValue7 = ((com.spire.presentation.packages.sprkmo)(recoveredValue6)).spr_u2243__u2518_();
         ((com.spire.presentation.packages.sprlko)(recoveredValue7)).spr_u232B__u2518_((com.spire.presentation.packages.sprqgp)(null), (int)(1));
         return ((1 & 1) != 0);
         }
         case 16428: {
         this.spr_u215E__u2514_();
         return ((1 & 1) != 0);
         }
         case 16429: {
         this.spr_u2519__u2514_();
         return ((1 & 1) != 0);
         }
         case 16430: {
         this.spr_u201D__u2518_();
         return ((1 & 1) != 0);
         }
         case 16431: {
         this.spr_u232C__u2518_();
         return ((1 & 1) != 0);
         }
         case 16432: {
         this.spr_u2534__u2514_();
         return ((1 & 1) != 0);
         }
         case 16433: {
         com.spire.presentation.packages.sprkmo recoveredValue8 = this.spr_u25A0__u2514_();
         ((com.spire.presentation.packages.sprkmo)(recoveredValue8)).spr_uFE3B__u00B6_();
         return ((1 & 1) != 0);
         }
         case 16434: {
         this.spr_u21A1__u2514_();
         return ((1 & 1) != 0);
         }
         case 16435: {
         this.spr_u2592__u2514_();
         return ((1 & 1) != 0);
         }
         case 16436: {
         this.spr_u25A9__u2514_();
         return ((1 & 1) != 0);
         }
         case 16437: {
         this.spr_u2327__u2514_();
         return ((1 & 1) != 0);
         }
         case 16438: {
         this.spr_u2506__u2514_();
         return ((1 & 1) != 0);
         }
         case 16439: default: {
         com.spire.presentation.packages.sprggo recoveredValue9 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2020_;
         com.spire.presentation.packages.sprxno recoveredValue10 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
         int recoveredValue11 = ((com.spire.presentation.packages.sprxno)(recoveredValue10)).spr_u250B__u2514_();
         ((com.spire.presentation.packages.sprggo)(recoveredValue9)).spr_u25CF__u2514_((int)(recoveredValue11));
         return ((1 & 1) != 0);
         }
      }
   }

   private void spr_u00A9__u2514_() {
      com.spire.presentation.packages.sprumo recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprumo)(recoveredValue0)).spr_u2013__u2518_();
      com.spire.presentation.packages.sprhio recoveredValue1 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue2 = ((com.spire.presentation.packages.sprhio)(recoveredValue1)).spr_u2591__u2514_();
      float recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u2591__u2514_();
      float recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprgeja recoveredValue7 = this.spr_u232D__u2518_();
      com.spire.presentation.packages.sprgeja recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprtio recoveredValue9 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprumo recoveredValue10 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      com.spire.presentation.packages.sprxln recoveredValue11 = ((com.spire.presentation.packages.sprtio)(recoveredValue9)).spr_u2159__u2514_((com.spire.presentation.packages.sprgeja)(recoveredValue8), (float)(recoveredValue3), (float)(recoveredValue6), (int)(2147483647), (com.spire.presentation.packages.sprumo)(recoveredValue10));
      com.spire.presentation.packages.sprxln recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprkmo recoveredValue13 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue14 = ((com.spire.presentation.packages.sprkmo)(recoveredValue13)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue14)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue12));
      return;
   }

   private void spr_u2579__u2514_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u232C__u2503_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprkmo recoveredValue3 = this.spr_u25A0__u2514_();
      ((com.spire.presentation.packages.sprkmo)(recoveredValue3)).spr_u2530__u2514_((int)(recoveredValue2));
      return;
   }

   private void spr_u2519__u2514_() {
      int recoveredValue0 = this.spr_u2516__u2514_();
      int recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprhio recoveredValue2 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue3 = ((com.spire.presentation.packages.sprhio)(recoveredValue2)).spr_u2591__u2514_();
      float recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprhio recoveredValue5 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue6 = ((com.spire.presentation.packages.sprhio)(recoveredValue5)).spr_u2591__u2514_();
      float recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprqgp recoveredValue9 = new com.spire.presentation.packages.sprqgp();
      com.spire.presentation.packages.sprqgp recoveredValue10 = recoveredValue9;
      ((com.spire.presentation.packages.sprqgp)(recoveredValue9)).spr_u252F__u00A9_((float)(recoveredValue4), (float)(recoveredValue7));
      com.spire.presentation.packages.sprkmo recoveredValue11 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprlko recoveredValue12 = ((com.spire.presentation.packages.sprkmo)(recoveredValue11)).spr_u2243__u2518_();
      ((com.spire.presentation.packages.sprlko)(recoveredValue12)).spr_u232B__u2518_((com.spire.presentation.packages.sprqgp)(recoveredValue10), (int)(recoveredValue1));
      return;
   }

   private void spr_u2023__u2518_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u232C__u2503_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprkmo recoveredValue3 = this.spr_u25A0__u2514_();
      ((com.spire.presentation.packages.sprkmo)(recoveredValue3)).spr_u2545__u2514_((int)(recoveredValue2));
      return;
   }

   private void spr_u2122__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u232C__u2503_();
      com.spire.presentation.packages.sprgeja[] recoveredValue6 = this.spr_u2447__u2518_((int)(recoveredValue5));
      com.spire.presentation.packages.sprgeja[] recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprtio recoveredValue8 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprxln recoveredValue9 = ((com.spire.presentation.packages.sprtio)(recoveredValue8)).spr_u2550__u2514_((com.spire.presentation.packages.sprgeja[])(recoveredValue7), (int)(recoveredValue3), (com.spire.presentation.packages.sprumo)(null));
      com.spire.presentation.packages.sprxln recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprkmo recoveredValue11 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue12 = ((com.spire.presentation.packages.sprkmo)(recoveredValue11)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue12)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue10));
      return;
   }

   private void spr_u233E__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u2591__u2514_();
      float recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprhio recoveredValue7 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue8 = ((com.spire.presentation.packages.sprhio)(recoveredValue7)).spr_u2591__u2514_();
      float recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprgeja recoveredValue10 = this.spr_u232D__u2518_();
      com.spire.presentation.packages.sprgeja recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprtio recoveredValue12 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprxln recoveredValue13 = ((com.spire.presentation.packages.sprtio)(recoveredValue12)).spr_u2520__u2514_((com.spire.presentation.packages.sprgeja)(recoveredValue11), (float)(recoveredValue6), (float)(recoveredValue9), (int)(recoveredValue3), (com.spire.presentation.packages.sprumo)(null));
      com.spire.presentation.packages.sprxln recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprkmo recoveredValue15 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue16 = ((com.spire.presentation.packages.sprkmo)(recoveredValue15)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue16)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue14));
      return;
   }

   private void spr_u2509__u2514_() {
      com.spire.presentation.packages.sprumo recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprumo)(recoveredValue0)).spr_u2013__u2518_();
      com.spire.presentation.packages.sprhio recoveredValue1 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprhio)(recoveredValue1)).spr_u232C__u2503_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprbfo recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2153__u2513_();
      com.spire.presentation.packages.sprxno recoveredValue5 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue6 = ((com.spire.presentation.packages.sprxno)(recoveredValue5)).spr_u2528__u21C7_();
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprcpo)(recoveredValue6)).spr_u258E__u2514_();
      com.spire.presentation.packages.sprxno recoveredValue8 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue9 = ((com.spire.presentation.packages.sprxno)(recoveredValue8)).spr_u2528__u21C7_();
      boolean recoveredValue10 = ((com.spire.presentation.packages.sprcpo)(recoveredValue9)).spr_u250D__u2502_();
      com.spire.presentation.packages.sprsuja[] recoveredValue11 = ((com.spire.presentation.packages.sprbfo)(recoveredValue4)).spr_u2026__u2518_((int)(recoveredValue3), (boolean)(recoveredValue7), (boolean)(recoveredValue10));
      com.spire.presentation.packages.sprsuja[] recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprtio recoveredValue13 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprumo recoveredValue14 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      com.spire.presentation.packages.sprvjn recoveredValue15 = ((com.spire.presentation.packages.sprtio)(recoveredValue13)).spr_u2525__u2514_((com.spire.presentation.packages.sprsuja[])(recoveredValue12), (boolean)(((1 & 1) != 0)), (int)(2147483647), (com.spire.presentation.packages.sprumo)(recoveredValue14));
      com.spire.presentation.packages.sprvjn recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprkmo recoveredValue17 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue18 = ((com.spire.presentation.packages.sprkmo)(recoveredValue17)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue18)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue16));
      return;
   }

   private void spr_u253F__u2514_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u232C__u2503_();
      com.spire.presentation.packages.sprhio recoveredValue2 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue3 = ((com.spire.presentation.packages.sprhio)(recoveredValue2)).spr_u232C__u2503_();
      com.spire.presentation.packages.sprggo recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2020_;
      com.spire.presentation.packages.sprpoo recoveredValue5 = ((com.spire.presentation.packages.sprggo)(recoveredValue4)).spr_u251C__u2514_();
      com.spire.presentation.packages.sprhio recoveredValue6 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      long recoveredValue7 = ((com.spire.presentation.packages.sprhio)(recoveredValue6)).spr_u00AC__u2518_();
      double recoveredValue8 = (double)(recoveredValue7);
      ((com.spire.presentation.packages.sprpoo)(recoveredValue5)).spr_u21A0__u2514_((double)(recoveredValue8));
      com.spire.presentation.packages.sprggo recoveredValue9 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2020_;
      com.spire.presentation.packages.sprpoo recoveredValue10 = ((com.spire.presentation.packages.sprggo)(recoveredValue9)).spr_u251C__u2514_();
      com.spire.presentation.packages.sprhio recoveredValue11 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      long recoveredValue12 = ((com.spire.presentation.packages.sprhio)(recoveredValue11)).spr_u00AC__u2518_();
      double recoveredValue13 = (double)(recoveredValue12);
      ((com.spire.presentation.packages.sprpoo)(recoveredValue10)).spr_u232E__u2514_((double)(recoveredValue13));
      return;
   }

   private void spr_u232C__u2518_() {
      int recoveredValue0 = this.spr_u2516__u2514_();
      int recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprhio recoveredValue2 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue3 = ((com.spire.presentation.packages.sprhio)(recoveredValue2)).spr_u2591__u2514_();
      float recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprqgp recoveredValue6 = new com.spire.presentation.packages.sprqgp();
      com.spire.presentation.packages.sprqgp recoveredValue7 = recoveredValue6;
      ((com.spire.presentation.packages.sprqgp)(recoveredValue6)).spr_uFE34__u2520_((float)(recoveredValue4));
      com.spire.presentation.packages.sprkmo recoveredValue8 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprlko recoveredValue9 = ((com.spire.presentation.packages.sprkmo)(recoveredValue8)).spr_u2243__u2518_();
      ((com.spire.presentation.packages.sprlko)(recoveredValue9)).spr_u232B__u2518_((com.spire.presentation.packages.sprqgp)(recoveredValue7), (int)(recoveredValue1));
      return;
   }

   private void spr_u233A__u2518_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u2591__u2514_();
      float recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprhio recoveredValue7 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue8 = ((com.spire.presentation.packages.sprhio)(recoveredValue7)).spr_u2591__u2514_();
      float recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprgeja recoveredValue10 = this.spr_u232D__u2518_();
      com.spire.presentation.packages.sprgeja recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprtio recoveredValue12 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprxln recoveredValue13 = ((com.spire.presentation.packages.sprtio)(recoveredValue12)).spr_u2159__u2514_((com.spire.presentation.packages.sprgeja)(recoveredValue11), (float)(recoveredValue6), (float)(recoveredValue9), (int)(recoveredValue3), (com.spire.presentation.packages.sprumo)(null));
      com.spire.presentation.packages.sprxln recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprkmo recoveredValue15 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue16 = ((com.spire.presentation.packages.sprkmo)(recoveredValue15)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue16)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue14));
      return;
   }

   private void spr_u21A1__u2514_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      com.spire.presentation.packages.sprgeja recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u250C__u2518_();
      com.spire.presentation.packages.sprgeja recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprxno recoveredValue3 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue4 = ((com.spire.presentation.packages.sprxno)(recoveredValue3)).spr_u2528__u21C7_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprcpo)(recoveredValue4)).spr_u2503__u2518_((int)(4), (int)(7));
      int recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprkmo recoveredValue7 = this.spr_u25A0__u2514_();
      ((com.spire.presentation.packages.sprkmo)(recoveredValue7)).spr_u2523__u2514_((com.spire.presentation.packages.sprgeja)(recoveredValue2), (int)(recoveredValue6));
      return;
   }

   private void spr_u2243__u00AC_() {
      com.spire.presentation.packages.sprumo recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprumo)(recoveredValue0)).spr_u2013__u2518_();
      com.spire.presentation.packages.sprxno recoveredValue1 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue2 = ((com.spire.presentation.packages.sprxno)(recoveredValue1)).spr_u2528__u21C7_();
      int recoveredValue3 = ((com.spire.presentation.packages.sprcpo)(recoveredValue2)).spr_u2517__u21C6_();
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprtio recoveredValue5 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprumo recoveredValue6 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      com.spire.presentation.packages.sprvjn recoveredValue7 = ((com.spire.presentation.packages.sprtio)(recoveredValue5)).spr_u2556__u2514_((int)(recoveredValue4), (int)(2147483647), (com.spire.presentation.packages.sprumo)(recoveredValue6));
      com.spire.presentation.packages.sprvjn recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprkmo recoveredValue9 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue10 = ((com.spire.presentation.packages.sprkmo)(recoveredValue9)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue10)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue8));
      return;
   }

   private void spr_u2594__u2514_() {
      com.spire.presentation.packages.sprumo recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprumo)(recoveredValue0)).spr_u2013__u2518_();
      com.spire.presentation.packages.sprgeja recoveredValue1 = this.spr_u232D__u2518_();
      com.spire.presentation.packages.sprgeja recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprtio recoveredValue3 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprumo recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      com.spire.presentation.packages.sprxln recoveredValue5 = ((com.spire.presentation.packages.sprtio)(recoveredValue3)).spr_u2543__u2514_((com.spire.presentation.packages.sprgeja)(recoveredValue2), (int)(2147483647), (com.spire.presentation.packages.sprumo)(recoveredValue4));
      com.spire.presentation.packages.sprxln recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprkmo recoveredValue7 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue8 = ((com.spire.presentation.packages.sprkmo)(recoveredValue7)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue8)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue6));
      return;
   }

   private void spr_u203C__u2518_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      com.spire.presentation.packages.sprijo recoveredValue3 = this.spr_u215A__u2514_((int)(recoveredValue2));
      com.spire.presentation.packages.sprijo recoveredValue4 = recoveredValue3;
      if (recoveredValue3 != null) {
         com.spire.presentation.packages.sprhio recoveredValue5 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         int recoveredValue6 = ((com.spire.presentation.packages.sprhio)(recoveredValue5)).spr_u232C__u2503_();
         com.spire.presentation.packages.sprhio recoveredValue7 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         int recoveredValue8 = ((com.spire.presentation.packages.sprhio)(recoveredValue7)).spr_u232C__u2503_();
         int recoveredValue9 = recoveredValue8;
         com.spire.presentation.packages.sprhio recoveredValue10 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         com.spire.presentation.packages.sprgeja recoveredValue11 = ((com.spire.presentation.packages.sprhio)(recoveredValue10)).spr_u250C__u2518_();
         com.spire.presentation.packages.sprgeja recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprhio recoveredValue13 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         int recoveredValue14 = ((com.spire.presentation.packages.sprhio)(recoveredValue13)).spr_u232C__u2503_();
         int recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprbfo recoveredValue16 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2153__u2513_();
         com.spire.presentation.packages.sprxno recoveredValue17 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
         com.spire.presentation.packages.sprcpo recoveredValue18 = ((com.spire.presentation.packages.sprxno)(recoveredValue17)).spr_u2528__u21C7_();
         boolean recoveredValue19 = ((com.spire.presentation.packages.sprcpo)(recoveredValue18)).spr_u258E__u2514_();
         com.spire.presentation.packages.sprxno recoveredValue20 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
         com.spire.presentation.packages.sprcpo recoveredValue21 = ((com.spire.presentation.packages.sprxno)(recoveredValue20)).spr_u2528__u21C7_();
         boolean recoveredValue22 = ((com.spire.presentation.packages.sprcpo)(recoveredValue21)).spr_u250D__u2502_();
         com.spire.presentation.packages.sprsuja[] recoveredValue23 = ((com.spire.presentation.packages.sprbfo)(recoveredValue16)).spr_u2026__u2518_((int)(recoveredValue15), (boolean)(recoveredValue19), (boolean)(recoveredValue22));
         com.spire.presentation.packages.sprsuja[] recoveredValue24 = recoveredValue23;
         com.spire.presentation.packages.sprtio recoveredValue25 = this.spr_u215C__u2514_();
         com.spire.presentation.packages.sprmrn recoveredValue26 = ((com.spire.presentation.packages.sprtio)(recoveredValue25)).spr_u2030__u2514_((com.spire.presentation.packages.sprijo)(recoveredValue4), (com.spire.presentation.packages.sprgeja)(recoveredValue12), (int)(recoveredValue9), (com.spire.presentation.packages.sprsuja[])(recoveredValue24));
         com.spire.presentation.packages.sprmrn recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.sprkmo recoveredValue28 = this.spr_u25A0__u2514_();
         com.spire.presentation.packages.sprmio recoveredValue29 = ((com.spire.presentation.packages.sprkmo)(recoveredValue28)).spr_u2500__u2518_();
         ((com.spire.presentation.packages.sprmio)(recoveredValue29)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue27));
         return;
      } else {
         return;
      }
   }

   private void spr_u215E__u2514_() {
      com.spire.presentation.packages.sprqgp recoveredValue0 = this.spr_u2527__u2514_();
      com.spire.presentation.packages.sprqgp recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u2516__u2514_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprkmo recoveredValue4 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprlko recoveredValue5 = ((com.spire.presentation.packages.sprkmo)(recoveredValue4)).spr_u2243__u2518_();
      ((com.spire.presentation.packages.sprlko)(recoveredValue5)).spr_u232B__u2518_((com.spire.presentation.packages.sprqgp)(recoveredValue1), (int)(recoveredValue3));
      return;
   }

   private com.spire.presentation.packages.sprkmo spr_u25A0__u2514_() {
      com.spire.presentation.packages.sprggo recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2020_;
      com.spire.presentation.packages.sprkmo recoveredValue1 = ((com.spire.presentation.packages.sprggo)(recoveredValue0)).spr_u25A0__u2514_();
      return (com.spire.presentation.packages.sprkmo)(recoveredValue1);
   }

   private void spr_u2578__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2019__u2514_((int)(2));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         int recoveredValue3 = 0;
         com.spire.presentation.packages.sprumo recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprumo)(recoveredValue4)).spr_u2013__u2518_();
         com.spire.presentation.packages.sprhio recoveredValue5 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         float recoveredValue6 = ((com.spire.presentation.packages.sprhio)(recoveredValue5)).spr_u2591__u2514_();
         float recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprhio recoveredValue8 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         int recoveredValue9 = ((com.spire.presentation.packages.sprhio)(recoveredValue8)).spr_u232C__u2503_();
         int recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprbfo recoveredValue11 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2153__u2513_();
         com.spire.presentation.packages.sprxno recoveredValue12 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
         com.spire.presentation.packages.sprcpo recoveredValue13 = ((com.spire.presentation.packages.sprxno)(recoveredValue12)).spr_u2528__u21C7_();
         boolean recoveredValue14 = ((com.spire.presentation.packages.sprcpo)(recoveredValue13)).spr_u258E__u2514_();
         com.spire.presentation.packages.sprxno recoveredValue15 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
         com.spire.presentation.packages.sprcpo recoveredValue16 = ((com.spire.presentation.packages.sprxno)(recoveredValue15)).spr_u2528__u21C7_();
         boolean recoveredValue17 = ((com.spire.presentation.packages.sprcpo)(recoveredValue16)).spr_u250D__u2502_();
         com.spire.presentation.packages.sprsuja[] recoveredValue18 = ((com.spire.presentation.packages.sprbfo)(recoveredValue11)).spr_u2026__u2518_((int)(recoveredValue10), (boolean)(recoveredValue14), (boolean)(recoveredValue17));
         com.spire.presentation.packages.sprsuja[] recoveredValue19 = recoveredValue18;
         com.spire.presentation.packages.sprtio recoveredValue20 = this.spr_u215C__u2514_();
         com.spire.presentation.packages.sprumo recoveredValue21 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
         com.spire.presentation.packages.sprxln recoveredValue22 = ((com.spire.presentation.packages.sprtio)(recoveredValue20)).spr_u21A0__u2518_((com.spire.presentation.packages.sprsuja[])(recoveredValue19), (float)(recoveredValue7), (int)(2147483647), (com.spire.presentation.packages.sprumo)(recoveredValue21));
         com.spire.presentation.packages.sprxln recoveredValue23 = recoveredValue22;
         ((com.spire.presentation.packages.sprxln)(recoveredValue22)).spr_u222D__u2013_((int)(recoveredValue3));
         com.spire.presentation.packages.sprkmo recoveredValue24 = this.spr_u25A0__u2514_();
         com.spire.presentation.packages.sprmio recoveredValue25 = ((com.spire.presentation.packages.sprkmo)(recoveredValue24)).spr_u2500__u2518_();
         ((com.spire.presentation.packages.sprmio)(recoveredValue25)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue23));
         return;
      } else {
         int recoveredValue26 = 1;
         com.spire.presentation.packages.sprumo recoveredValue27 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprumo)(recoveredValue27)).spr_u2013__u2518_();
         com.spire.presentation.packages.sprhio recoveredValue28 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         float recoveredValue29 = ((com.spire.presentation.packages.sprhio)(recoveredValue28)).spr_u2591__u2514_();
         float recoveredValue30 = recoveredValue29;
         com.spire.presentation.packages.sprhio recoveredValue31 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         int recoveredValue32 = ((com.spire.presentation.packages.sprhio)(recoveredValue31)).spr_u232C__u2503_();
         int recoveredValue33 = recoveredValue32;
         com.spire.presentation.packages.sprbfo recoveredValue34 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2153__u2513_();
         com.spire.presentation.packages.sprxno recoveredValue35 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
         com.spire.presentation.packages.sprcpo recoveredValue36 = ((com.spire.presentation.packages.sprxno)(recoveredValue35)).spr_u2528__u21C7_();
         boolean recoveredValue37 = ((com.spire.presentation.packages.sprcpo)(recoveredValue36)).spr_u258E__u2514_();
         com.spire.presentation.packages.sprxno recoveredValue38 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
         com.spire.presentation.packages.sprcpo recoveredValue39 = ((com.spire.presentation.packages.sprxno)(recoveredValue38)).spr_u2528__u21C7_();
         boolean recoveredValue40 = ((com.spire.presentation.packages.sprcpo)(recoveredValue39)).spr_u250D__u2502_();
         com.spire.presentation.packages.sprsuja[] recoveredValue41 = ((com.spire.presentation.packages.sprbfo)(recoveredValue34)).spr_u2026__u2518_((int)(recoveredValue33), (boolean)(recoveredValue37), (boolean)(recoveredValue40));
         com.spire.presentation.packages.sprsuja[] recoveredValue42 = recoveredValue41;
         com.spire.presentation.packages.sprtio recoveredValue43 = this.spr_u215C__u2514_();
         com.spire.presentation.packages.sprumo recoveredValue44 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
         com.spire.presentation.packages.sprxln recoveredValue45 = ((com.spire.presentation.packages.sprtio)(recoveredValue43)).spr_u21A0__u2518_((com.spire.presentation.packages.sprsuja[])(recoveredValue42), (float)(recoveredValue30), (int)(2147483647), (com.spire.presentation.packages.sprumo)(recoveredValue44));
         com.spire.presentation.packages.sprxln recoveredValue46 = recoveredValue45;
         ((com.spire.presentation.packages.sprxln)(recoveredValue45)).spr_u222D__u2013_((int)(recoveredValue26));
         com.spire.presentation.packages.sprkmo recoveredValue47 = this.spr_u25A0__u2514_();
         com.spire.presentation.packages.sprmio recoveredValue48 = ((com.spire.presentation.packages.sprkmo)(recoveredValue47)).spr_u2500__u2518_();
         ((com.spire.presentation.packages.sprmio)(recoveredValue48)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue46));
         return;
      }
   }

   private void spr_u253E__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprgeja recoveredValue4 = this.spr_u232D__u2518_();
      com.spire.presentation.packages.sprgeja recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprtio recoveredValue6 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprxln recoveredValue7 = ((com.spire.presentation.packages.sprtio)(recoveredValue6)).spr_u2543__u2514_((com.spire.presentation.packages.sprgeja)(recoveredValue5), (int)(recoveredValue3), (com.spire.presentation.packages.sprumo)(null));
      com.spire.presentation.packages.sprxln recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprkmo recoveredValue9 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue10 = ((com.spire.presentation.packages.sprkmo)(recoveredValue9)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue10)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue8));
      return;
   }

   private void spr_u3027__u2514_() {
      com.spire.presentation.packages.sprumo recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprumo)(recoveredValue0)).spr_u2013__u2518_();
      com.spire.presentation.packages.sprhio recoveredValue1 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprhio)(recoveredValue1)).spr_u232C__u2503_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u232C__u2503_();
      int recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprhio recoveredValue7 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      com.spire.presentation.packages.sprgeja recoveredValue8 = ((com.spire.presentation.packages.sprhio)(recoveredValue7)).spr_u250C__u2518_();
      com.spire.presentation.packages.sprgeja recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprhio recoveredValue10 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprhio)(recoveredValue10)).spr_u258F__u2518_((int)(recoveredValue6));
      java.lang.String recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprxno recoveredValue13 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue14 = ((com.spire.presentation.packages.sprxno)(recoveredValue13)).spr_u2528__u21C7_();
      int recoveredValue15 = ((com.spire.presentation.packages.sprcpo)(recoveredValue14)).spr_u2517__u21C6_();
      int recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprtio recoveredValue17 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprumo recoveredValue18 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      com.spire.presentation.packages.sprmrn recoveredValue19 = ((com.spire.presentation.packages.sprtio)(recoveredValue17)).spr_u2327__u2518_((java.lang.String)(recoveredValue12), (com.spire.presentation.packages.sprgeja)(recoveredValue9), (int)(recoveredValue3), (com.spire.presentation.packages.sprumo)(recoveredValue18), (int)(recoveredValue16));
      com.spire.presentation.packages.sprmrn recoveredValue20 = recoveredValue19;
      com.spire.presentation.packages.sprkmo recoveredValue21 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue22 = ((com.spire.presentation.packages.sprkmo)(recoveredValue21)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue22)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue20));
      return;
   }

   private void spr_u2592__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2503__u2518_((int)(8), (int)(15));
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprxno recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue5 = ((com.spire.presentation.packages.sprxno)(recoveredValue4)).spr_u2528__u21C7_();
      int recoveredValue6 = ((com.spire.presentation.packages.sprcpo)(recoveredValue5)).spr_u2503__u2518_((int)(4), (int)(7));
      int recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprkmo recoveredValue8 = this.spr_u25A0__u2514_();
      ((com.spire.presentation.packages.sprkmo)(recoveredValue8)).spr_u2500__u2514_((int)(recoveredValue3), (int)(recoveredValue7));
      return;
   }

   private void spr_u222E__u2518_() {
      com.spire.presentation.packages.sprqgp recoveredValue0 = this.spr_u2527__u2514_();
      com.spire.presentation.packages.sprqgp recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprkmo recoveredValue2 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprlko recoveredValue3 = ((com.spire.presentation.packages.sprkmo)(recoveredValue2)).spr_u2243__u2518_();
      ((com.spire.presentation.packages.sprlko)(recoveredValue3)).spr_u232B__u2518_((com.spire.presentation.packages.sprqgp)(recoveredValue1), (int)(4));
      return;
   }

   private void spr_u2156__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u232C__u2503_();
      int recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprbfo recoveredValue7 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2153__u2513_();
      com.spire.presentation.packages.sprxno recoveredValue8 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue9 = ((com.spire.presentation.packages.sprxno)(recoveredValue8)).spr_u2528__u21C7_();
      boolean recoveredValue10 = ((com.spire.presentation.packages.sprcpo)(recoveredValue9)).spr_u258E__u2514_();
      com.spire.presentation.packages.sprxno recoveredValue11 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue12 = ((com.spire.presentation.packages.sprxno)(recoveredValue11)).spr_u2528__u21C7_();
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprcpo)(recoveredValue12)).spr_u250D__u2502_();
      com.spire.presentation.packages.sprsuja[] recoveredValue14 = ((com.spire.presentation.packages.sprbfo)(recoveredValue7)).spr_u2026__u2518_((int)(recoveredValue6), (boolean)(recoveredValue10), (boolean)(recoveredValue13));
      com.spire.presentation.packages.sprsuja[] recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprtio recoveredValue16 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprvjn recoveredValue17 = ((com.spire.presentation.packages.sprtio)(recoveredValue16)).spr_u257C__u2514_((com.spire.presentation.packages.sprsuja[])(recoveredValue15), (int)(recoveredValue3), (com.spire.presentation.packages.sprumo)(null));
      com.spire.presentation.packages.sprvjn recoveredValue18 = recoveredValue17;
      com.spire.presentation.packages.sprkmo recoveredValue19 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue20 = ((com.spire.presentation.packages.sprkmo)(recoveredValue19)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue20)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue18));
      return;
   }

   private void spr_u201D__u2518_() {
      int recoveredValue0 = this.spr_u2516__u2514_();
      int recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprhio recoveredValue2 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue3 = ((com.spire.presentation.packages.sprhio)(recoveredValue2)).spr_u2591__u2514_();
      float recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprhio recoveredValue5 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue6 = ((com.spire.presentation.packages.sprhio)(recoveredValue5)).spr_u2591__u2514_();
      float recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprqgp recoveredValue9 = new com.spire.presentation.packages.sprqgp();
      com.spire.presentation.packages.sprqgp recoveredValue10 = recoveredValue9;
      ((com.spire.presentation.packages.sprqgp)(recoveredValue9)).spr_u2539__u2520_((float)(recoveredValue4), (float)(recoveredValue7));
      com.spire.presentation.packages.sprkmo recoveredValue11 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprlko recoveredValue12 = ((com.spire.presentation.packages.sprkmo)(recoveredValue11)).spr_u2243__u2518_();
      ((com.spire.presentation.packages.sprlko)(recoveredValue12)).spr_u232B__u2518_((com.spire.presentation.packages.sprqgp)(recoveredValue10), (int)(recoveredValue1));
      return;
   }

   private void spr_u2122__u2513_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u232C__u2503_();
      int recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprbfo recoveredValue7 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2153__u2513_();
      com.spire.presentation.packages.sprxno recoveredValue8 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue9 = ((com.spire.presentation.packages.sprxno)(recoveredValue8)).spr_u2528__u21C7_();
      boolean recoveredValue10 = ((com.spire.presentation.packages.sprcpo)(recoveredValue9)).spr_u258E__u2514_();
      com.spire.presentation.packages.sprxno recoveredValue11 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue12 = ((com.spire.presentation.packages.sprxno)(recoveredValue11)).spr_u2528__u21C7_();
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprcpo)(recoveredValue12)).spr_u250D__u2502_();
      com.spire.presentation.packages.sprsuja[] recoveredValue14 = ((com.spire.presentation.packages.sprbfo)(recoveredValue7)).spr_u2026__u2518_((int)(recoveredValue6), (boolean)(recoveredValue10), (boolean)(recoveredValue13));
      com.spire.presentation.packages.sprsuja[] recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprxno recoveredValue16 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue17 = ((com.spire.presentation.packages.sprxno)(recoveredValue16)).spr_u2528__u21C7_();
      boolean recoveredValue18 = ((com.spire.presentation.packages.sprcpo)(recoveredValue17)).spr_u2019__u2514_((int)(2));
      boolean recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprtio recoveredValue20 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprvjn recoveredValue21 = ((com.spire.presentation.packages.sprtio)(recoveredValue20)).spr_u2525__u2514_((com.spire.presentation.packages.sprsuja[])(recoveredValue15), (boolean)(recoveredValue19), (int)(recoveredValue3), (com.spire.presentation.packages.sprumo)(null));
      com.spire.presentation.packages.sprvjn recoveredValue22 = recoveredValue21;
      com.spire.presentation.packages.sprkmo recoveredValue23 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue24 = ((com.spire.presentation.packages.sprkmo)(recoveredValue23)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue24)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue22));
      return;
   }

   private void spr_u2449__u2514_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u232C__u2503_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprkmo recoveredValue3 = this.spr_u25A0__u2514_();
      ((com.spire.presentation.packages.sprkmo)(recoveredValue3)).spr_u232C__u2514_((int)(recoveredValue2));
      return;
   }

   private void spr_u25A9__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2503__u2518_((int)(8), (int)(15));
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprxno recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue5 = ((com.spire.presentation.packages.sprxno)(recoveredValue4)).spr_u2528__u21C7_();
      int recoveredValue6 = ((com.spire.presentation.packages.sprcpo)(recoveredValue5)).spr_u2503__u2518_((int)(4), (int)(7));
      int recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprkmo recoveredValue8 = this.spr_u25A0__u2514_();
      ((com.spire.presentation.packages.sprkmo)(recoveredValue8)).spr_u222C__u2518_((int)(recoveredValue3), (int)(recoveredValue7));
      return;
   }

   private void spr_u2542__u2514_() {
      com.spire.presentation.packages.sprumo recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprumo)(recoveredValue0)).spr_u2013__u2518_();
      com.spire.presentation.packages.sprhio recoveredValue1 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprhio)(recoveredValue1)).spr_u232C__u2503_();
      com.spire.presentation.packages.sprgeja[] recoveredValue3 = this.spr_u2447__u2518_((int)(recoveredValue2));
      com.spire.presentation.packages.sprgeja[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprtio recoveredValue5 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprumo recoveredValue6 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      com.spire.presentation.packages.sprxln recoveredValue7 = ((com.spire.presentation.packages.sprtio)(recoveredValue5)).spr_u2550__u2514_((com.spire.presentation.packages.sprgeja[])(recoveredValue4), (int)(2147483647), (com.spire.presentation.packages.sprumo)(recoveredValue6));
      com.spire.presentation.packages.sprxln recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprkmo recoveredValue9 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue10 = ((com.spire.presentation.packages.sprkmo)(recoveredValue9)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue10)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue8));
      return;
   }

   private void spr_u2501__u2514_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u232C__u2503_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprkmo recoveredValue3 = this.spr_u25A0__u2514_();
      ((com.spire.presentation.packages.sprkmo)(recoveredValue3)).spr_u215B__u2513_((int)(recoveredValue2));
      return;
   }

   private void spr_uFE3B__u2514_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      com.spire.presentation.packages.sprgeja recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u250C__u2518_();
      com.spire.presentation.packages.sprhio recoveredValue2 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      com.spire.presentation.packages.sprgeja recoveredValue3 = ((com.spire.presentation.packages.sprhio)(recoveredValue2)).spr_u250C__u2518_();
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u232C__u2503_();
      int recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprkmo recoveredValue7 = this.spr_u25A0__u2514_();
      ((com.spire.presentation.packages.sprkmo)(recoveredValue7)).spr_u2530__u2514_((int)(recoveredValue6));
      return;
   }

   private void spr_u06E9__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2503__u2518_((int)(8), (int)(15));
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprumo recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprumo)(recoveredValue4)).spr_u2013__u2518_();
      com.spire.presentation.packages.sprkmo recoveredValue5 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue6 = ((com.spire.presentation.packages.sprkmo)(recoveredValue5)).spr_u2500__u2518_();
      com.spire.presentation.packages.sprtio recoveredValue7 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprumo recoveredValue8 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
      com.spire.presentation.packages.sprxln recoveredValue9 = ((com.spire.presentation.packages.sprtio)(recoveredValue7)).spr_u2518__u2514_((int)(recoveredValue3), (com.spire.presentation.packages.sprumo)(recoveredValue8));
      ((com.spire.presentation.packages.sprmio)(recoveredValue6)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue9));
      return;
   }

   private void spr_u2506__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprbio recoveredValue4 = this.spr_u2588__u2514_();
      java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprbio)(recoveredValue4)).spr_u2534_((int)(recoveredValue3));
      com.spire.presentation.packages.sprpio recoveredValue6 = (com.spire.presentation.packages.sprpio)((java.lang.Object)(recoveredValue5));
      com.spire.presentation.packages.sprpio recoveredValue7 = recoveredValue6;
      if (recoveredValue6 != null) {
         com.spire.presentation.packages.sprggo recoveredValue8 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2020_;
         com.spire.presentation.packages.sprhhp recoveredValue9 = ((com.spire.presentation.packages.sprpio)(recoveredValue7)).spr_u258A__u2514_((com.spire.presentation.packages.sprggo)(recoveredValue8));
         com.spire.presentation.packages.sprhhp recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprumo recoveredValue11 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprumo)(recoveredValue11)).spr_u2013__u2518_();
         com.spire.presentation.packages.sprhio recoveredValue12 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         int recoveredValue13 = ((com.spire.presentation.packages.sprhio)(recoveredValue12)).spr_u232C__u2503_();
         int recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprhio recoveredValue15 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         int recoveredValue16 = ((com.spire.presentation.packages.sprhio)(recoveredValue15)).spr_u232C__u2503_();
         if (recoveredValue16 <= 0) {
            int recoveredValue17 = 0;
            com.spire.presentation.packages.sprhio recoveredValue18 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
            int recoveredValue19 = ((com.spire.presentation.packages.sprhio)(recoveredValue18)).spr_u232C__u2503_();
            int recoveredValue20 = recoveredValue19;
            int recoveredValue21 = (recoveredValue14 & 1);
            if (recoveredValue21 == 0) {
               com.spire.presentation.packages.sprhio recoveredValue22 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
               int[] recoveredValue23 = ((com.spire.presentation.packages.sprhio)(recoveredValue22)).spr_u215B__u2518_((int)(recoveredValue20));
               int[] recoveredValue24 = recoveredValue23;
               java.lang.String recoveredValue25 = com.spire.presentation.packages.sprolo.spr_u203C__u2514_((com.spire.presentation.packages.sprhhp)(recoveredValue10), (int[])(recoveredValue24));
               java.lang.String recoveredValue26 = recoveredValue25;
               com.spire.presentation.packages.sprhio recoveredValue27 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
               com.spire.presentation.packages.sprsuja[] recoveredValue28 = ((com.spire.presentation.packages.sprhio)(recoveredValue27)).spr_u2109__u2518_((int)(recoveredValue20));
               com.spire.presentation.packages.sprsuja[] recoveredValue29 = recoveredValue28;
               if (recoveredValue17 == 0) {
                  com.spire.presentation.packages.sprqgp recoveredValue31 = new com.spire.presentation.packages.sprqgp();
                  com.spire.presentation.packages.sprqgp recoveredValue32 = recoveredValue31;
                  com.spire.presentation.packages.sprumo recoveredValue33 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprmrn recoveredValue34 = com.spire.presentation.packages.sprtio.spr_u224C__u2514_((java.lang.String)(recoveredValue26), (com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprsuja[])(recoveredValue29), (com.spire.presentation.packages.sprumo)(recoveredValue33), (int)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue32));
                  com.spire.presentation.packages.sprmrn recoveredValue35 = recoveredValue34;
                  com.spire.presentation.packages.sprkmo recoveredValue36 = this.spr_u25A0__u2514_();
                  com.spire.presentation.packages.sprmio recoveredValue37 = ((com.spire.presentation.packages.sprkmo)(recoveredValue36)).spr_u2500__u2518_();
                  ((com.spire.presentation.packages.sprmio)(recoveredValue37)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue35));
                  return;
               } else {
                  com.spire.presentation.packages.sprhio recoveredValue38 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
                  com.spire.presentation.packages.sprqgp recoveredValue39 = ((com.spire.presentation.packages.sprhio)(recoveredValue38)).spr_u257A__u2515_();
                  com.spire.presentation.packages.sprqgp recoveredValue40 = recoveredValue39;
                  com.spire.presentation.packages.sprumo recoveredValue41 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprmrn recoveredValue42 = com.spire.presentation.packages.sprtio.spr_u224C__u2514_((java.lang.String)(recoveredValue26), (com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprsuja[])(recoveredValue29), (com.spire.presentation.packages.sprumo)(recoveredValue41), (int)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue40));
                  com.spire.presentation.packages.sprmrn recoveredValue43 = recoveredValue42;
                  com.spire.presentation.packages.sprkmo recoveredValue44 = this.spr_u25A0__u2514_();
                  com.spire.presentation.packages.sprmio recoveredValue45 = ((com.spire.presentation.packages.sprkmo)(recoveredValue44)).spr_u2500__u2518_();
                  ((com.spire.presentation.packages.sprmio)(recoveredValue45)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue43));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprhio recoveredValue46 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
               java.lang.String recoveredValue47 = ((com.spire.presentation.packages.sprhio)(recoveredValue46)).spr_u258F__u2518_((int)(recoveredValue20));
               java.lang.String recoveredValue48 = recoveredValue47;
               com.spire.presentation.packages.sprhio recoveredValue49 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
               com.spire.presentation.packages.sprsuja[] recoveredValue50 = ((com.spire.presentation.packages.sprhio)(recoveredValue49)).spr_u2109__u2518_((int)(recoveredValue20));
               com.spire.presentation.packages.sprsuja[] recoveredValue51 = recoveredValue50;
               if (recoveredValue17 == 0) {
                  com.spire.presentation.packages.sprqgp recoveredValue53 = new com.spire.presentation.packages.sprqgp();
                  com.spire.presentation.packages.sprqgp recoveredValue54 = recoveredValue53;
                  com.spire.presentation.packages.sprumo recoveredValue55 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprmrn recoveredValue56 = com.spire.presentation.packages.sprtio.spr_u224C__u2514_((java.lang.String)(recoveredValue48), (com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprsuja[])(recoveredValue51), (com.spire.presentation.packages.sprumo)(recoveredValue55), (int)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue54));
                  com.spire.presentation.packages.sprmrn recoveredValue57 = recoveredValue56;
                  com.spire.presentation.packages.sprkmo recoveredValue58 = this.spr_u25A0__u2514_();
                  com.spire.presentation.packages.sprmio recoveredValue59 = ((com.spire.presentation.packages.sprkmo)(recoveredValue58)).spr_u2500__u2518_();
                  ((com.spire.presentation.packages.sprmio)(recoveredValue59)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue57));
                  return;
               } else {
                  com.spire.presentation.packages.sprhio recoveredValue60 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
                  com.spire.presentation.packages.sprqgp recoveredValue61 = ((com.spire.presentation.packages.sprhio)(recoveredValue60)).spr_u257A__u2515_();
                  com.spire.presentation.packages.sprqgp recoveredValue62 = recoveredValue61;
                  com.spire.presentation.packages.sprumo recoveredValue63 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprmrn recoveredValue64 = com.spire.presentation.packages.sprtio.spr_u224C__u2514_((java.lang.String)(recoveredValue48), (com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprsuja[])(recoveredValue51), (com.spire.presentation.packages.sprumo)(recoveredValue63), (int)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue62));
                  com.spire.presentation.packages.sprmrn recoveredValue65 = recoveredValue64;
                  com.spire.presentation.packages.sprkmo recoveredValue66 = this.spr_u25A0__u2514_();
                  com.spire.presentation.packages.sprmio recoveredValue67 = ((com.spire.presentation.packages.sprkmo)(recoveredValue66)).spr_u2500__u2518_();
                  ((com.spire.presentation.packages.sprmio)(recoveredValue67)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue65));
                  return;
               }
            }
         } else {
            int recoveredValue68 = 1;
            com.spire.presentation.packages.sprhio recoveredValue69 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
            int recoveredValue70 = ((com.spire.presentation.packages.sprhio)(recoveredValue69)).spr_u232C__u2503_();
            int recoveredValue71 = recoveredValue70;
            int recoveredValue72 = (recoveredValue14 & 1);
            if (recoveredValue72 == 0) {
               com.spire.presentation.packages.sprhio recoveredValue73 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
               int[] recoveredValue74 = ((com.spire.presentation.packages.sprhio)(recoveredValue73)).spr_u215B__u2518_((int)(recoveredValue71));
               int[] recoveredValue75 = recoveredValue74;
               java.lang.String recoveredValue76 = com.spire.presentation.packages.sprolo.spr_u203C__u2514_((com.spire.presentation.packages.sprhhp)(recoveredValue10), (int[])(recoveredValue75));
               java.lang.String recoveredValue77 = recoveredValue76;
               com.spire.presentation.packages.sprhio recoveredValue78 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
               com.spire.presentation.packages.sprsuja[] recoveredValue79 = ((com.spire.presentation.packages.sprhio)(recoveredValue78)).spr_u2109__u2518_((int)(recoveredValue71));
               com.spire.presentation.packages.sprsuja[] recoveredValue80 = recoveredValue79;
               if (recoveredValue68 == 0) {
                  com.spire.presentation.packages.sprqgp recoveredValue82 = new com.spire.presentation.packages.sprqgp();
                  com.spire.presentation.packages.sprqgp recoveredValue83 = recoveredValue82;
                  com.spire.presentation.packages.sprumo recoveredValue84 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprmrn recoveredValue85 = com.spire.presentation.packages.sprtio.spr_u224C__u2514_((java.lang.String)(recoveredValue77), (com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprsuja[])(recoveredValue80), (com.spire.presentation.packages.sprumo)(recoveredValue84), (int)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue83));
                  com.spire.presentation.packages.sprmrn recoveredValue86 = recoveredValue85;
                  com.spire.presentation.packages.sprkmo recoveredValue87 = this.spr_u25A0__u2514_();
                  com.spire.presentation.packages.sprmio recoveredValue88 = ((com.spire.presentation.packages.sprkmo)(recoveredValue87)).spr_u2500__u2518_();
                  ((com.spire.presentation.packages.sprmio)(recoveredValue88)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue86));
                  return;
               } else {
                  com.spire.presentation.packages.sprhio recoveredValue89 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
                  com.spire.presentation.packages.sprqgp recoveredValue90 = ((com.spire.presentation.packages.sprhio)(recoveredValue89)).spr_u257A__u2515_();
                  com.spire.presentation.packages.sprqgp recoveredValue91 = recoveredValue90;
                  com.spire.presentation.packages.sprumo recoveredValue92 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprmrn recoveredValue93 = com.spire.presentation.packages.sprtio.spr_u224C__u2514_((java.lang.String)(recoveredValue77), (com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprsuja[])(recoveredValue80), (com.spire.presentation.packages.sprumo)(recoveredValue92), (int)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue91));
                  com.spire.presentation.packages.sprmrn recoveredValue94 = recoveredValue93;
                  com.spire.presentation.packages.sprkmo recoveredValue95 = this.spr_u25A0__u2514_();
                  com.spire.presentation.packages.sprmio recoveredValue96 = ((com.spire.presentation.packages.sprkmo)(recoveredValue95)).spr_u2500__u2518_();
                  ((com.spire.presentation.packages.sprmio)(recoveredValue96)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue94));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprhio recoveredValue97 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
               java.lang.String recoveredValue98 = ((com.spire.presentation.packages.sprhio)(recoveredValue97)).spr_u258F__u2518_((int)(recoveredValue71));
               java.lang.String recoveredValue99 = recoveredValue98;
               com.spire.presentation.packages.sprhio recoveredValue100 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
               com.spire.presentation.packages.sprsuja[] recoveredValue101 = ((com.spire.presentation.packages.sprhio)(recoveredValue100)).spr_u2109__u2518_((int)(recoveredValue71));
               com.spire.presentation.packages.sprsuja[] recoveredValue102 = recoveredValue101;
               if (recoveredValue68 == 0) {
                  com.spire.presentation.packages.sprqgp recoveredValue104 = new com.spire.presentation.packages.sprqgp();
                  com.spire.presentation.packages.sprqgp recoveredValue105 = recoveredValue104;
                  com.spire.presentation.packages.sprumo recoveredValue106 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprmrn recoveredValue107 = com.spire.presentation.packages.sprtio.spr_u224C__u2514_((java.lang.String)(recoveredValue99), (com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprsuja[])(recoveredValue102), (com.spire.presentation.packages.sprumo)(recoveredValue106), (int)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue105));
                  com.spire.presentation.packages.sprmrn recoveredValue108 = recoveredValue107;
                  com.spire.presentation.packages.sprkmo recoveredValue109 = this.spr_u25A0__u2514_();
                  com.spire.presentation.packages.sprmio recoveredValue110 = ((com.spire.presentation.packages.sprkmo)(recoveredValue109)).spr_u2500__u2518_();
                  ((com.spire.presentation.packages.sprmio)(recoveredValue110)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue108));
                  return;
               } else {
                  com.spire.presentation.packages.sprhio recoveredValue111 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
                  com.spire.presentation.packages.sprqgp recoveredValue112 = ((com.spire.presentation.packages.sprhio)(recoveredValue111)).spr_u257A__u2515_();
                  com.spire.presentation.packages.sprqgp recoveredValue113 = recoveredValue112;
                  com.spire.presentation.packages.sprumo recoveredValue114 = ((com.spire.presentation.packages.sprolo)(this)).spr_u201D_;
                  com.spire.presentation.packages.sprmrn recoveredValue115 = com.spire.presentation.packages.sprtio.spr_u224C__u2514_((java.lang.String)(recoveredValue99), (com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprsuja[])(recoveredValue102), (com.spire.presentation.packages.sprumo)(recoveredValue114), (int)(recoveredValue14), (com.spire.presentation.packages.sprqgp)(recoveredValue113));
                  com.spire.presentation.packages.sprmrn recoveredValue116 = recoveredValue115;
                  com.spire.presentation.packages.sprkmo recoveredValue117 = this.spr_u25A0__u2514_();
                  com.spire.presentation.packages.sprmio recoveredValue118 = ((com.spire.presentation.packages.sprkmo)(recoveredValue117)).spr_u2500__u2518_();
                  ((com.spire.presentation.packages.sprmio)(recoveredValue118)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue116));
                  return;
               }
            }
         }
      } else {
         return;
      }
   }

   private void spr_u2534__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2540_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u2591__u2514_();
      float recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprkmo recoveredValue7 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprlko recoveredValue8 = ((com.spire.presentation.packages.sprkmo)(recoveredValue7)).spr_u2243__u2518_();
      double recoveredValue9 = (double)(recoveredValue6);
      ((com.spire.presentation.packages.sprlko)(recoveredValue8)).spr_u2326__u2518_((int)(recoveredValue3), (double)(recoveredValue9));
      return;
   }

   private void spr_u2327__u2514_() {
      com.spire.presentation.packages.sprphja recoveredValue5 = new com.spire.presentation.packages.sprphja((float)((((com.spire.presentation.packages.sprhio)((((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_()))).spr_u2591__u2514_())), (float)((((com.spire.presentation.packages.sprhio)((((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_()))).spr_u2591__u2514_())));
      com.spire.presentation.packages.sprphja recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprkmo recoveredValue7 = this.spr_u25A0__u2514_();
      ((com.spire.presentation.packages.sprkmo)(recoveredValue7)).spr_u2444__u2518_((com.spire.presentation.packages.sprphja)(recoveredValue6));
      return;
   }

   private void spr_u2533__u2514_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u232C__u2503_();
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprxno recoveredValue3 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue4 = ((com.spire.presentation.packages.sprxno)(recoveredValue3)).spr_u2528__u21C7_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprcpo)(recoveredValue4)).spr_u2517__u21C6_();
      int recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprtio recoveredValue7 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprvjn recoveredValue8 = ((com.spire.presentation.packages.sprtio)(recoveredValue7)).spr_u2556__u2514_((int)(recoveredValue6), (int)(recoveredValue2), (com.spire.presentation.packages.sprumo)(null));
      com.spire.presentation.packages.sprvjn recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprkmo recoveredValue10 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue11 = ((com.spire.presentation.packages.sprkmo)(recoveredValue10)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue11)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue9));
      return;
   }

   private void spr_u21C6__u2518_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u2591__u2514_();
      float recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprhio recoveredValue7 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue8 = ((com.spire.presentation.packages.sprhio)(recoveredValue7)).spr_u232C__u2503_();
      int recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprhio recoveredValue10 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue11 = ((com.spire.presentation.packages.sprhio)(recoveredValue10)).spr_u232C__u2503_();
      int recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprhio recoveredValue13 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue14 = ((com.spire.presentation.packages.sprhio)(recoveredValue13)).spr_u232C__u2503_();
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = (recoveredValue9 + recoveredValue12);
      int recoveredValue17 = (recoveredValue16 + 1);
      if (recoveredValue17 <= recoveredValue15) {
         com.spire.presentation.packages.sprbfo recoveredValue18 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2153__u2513_();
         com.spire.presentation.packages.sprxno recoveredValue19 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
         com.spire.presentation.packages.sprcpo recoveredValue20 = ((com.spire.presentation.packages.sprxno)(recoveredValue19)).spr_u2528__u21C7_();
         boolean recoveredValue21 = ((com.spire.presentation.packages.sprcpo)(recoveredValue20)).spr_u250D__u2502_();
         com.spire.presentation.packages.sprsuja[] recoveredValue22 = ((com.spire.presentation.packages.sprbfo)(recoveredValue18)).spr_u2026__u2518_((int)(recoveredValue15), (boolean)(((0 & 1) != 0)), (boolean)(recoveredValue21));
         com.spire.presentation.packages.sprsuja[] recoveredValue23 = recoveredValue22;
         com.spire.presentation.packages.sprtio recoveredValue24 = this.spr_u215C__u2514_();
         com.spire.presentation.packages.sprvjn recoveredValue25 = ((com.spire.presentation.packages.sprtio)(recoveredValue24)).spr_u2521__u2514_((com.spire.presentation.packages.sprsuja[])(recoveredValue23), (int)(recoveredValue9), (int)(recoveredValue12), (float)(recoveredValue6), (int)(recoveredValue3));
         com.spire.presentation.packages.sprvjn recoveredValue26 = recoveredValue25;
         com.spire.presentation.packages.sprkmo recoveredValue27 = this.spr_u25A0__u2514_();
         com.spire.presentation.packages.sprmio recoveredValue28 = ((com.spire.presentation.packages.sprkmo)(recoveredValue27)).spr_u2500__u2518_();
         ((com.spire.presentation.packages.sprmio)(recoveredValue28)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue26));
         return;
      } else {
         return;
      }
   }

   private void spr_uFE34__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      com.spire.presentation.packages.sprijo recoveredValue3 = this.spr_u215A__u2514_((int)(recoveredValue2));
      com.spire.presentation.packages.sprijo recoveredValue4 = recoveredValue3;
      if (recoveredValue3 != null) {
         com.spire.presentation.packages.sprhio recoveredValue5 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         int recoveredValue6 = ((com.spire.presentation.packages.sprhio)(recoveredValue5)).spr_u232C__u2503_();
         com.spire.presentation.packages.sprhio recoveredValue7 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         int recoveredValue8 = ((com.spire.presentation.packages.sprhio)(recoveredValue7)).spr_u232C__u2503_();
         int recoveredValue9 = recoveredValue8;
         com.spire.presentation.packages.sprhio recoveredValue10 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         com.spire.presentation.packages.sprgeja recoveredValue11 = ((com.spire.presentation.packages.sprhio)(recoveredValue10)).spr_u250C__u2518_();
         com.spire.presentation.packages.sprgeja recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprgeja recoveredValue13 = this.spr_u232D__u2518_();
         com.spire.presentation.packages.sprgeja recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprtio recoveredValue15 = this.spr_u215C__u2514_();
         com.spire.presentation.packages.sprmrn recoveredValue16 = ((com.spire.presentation.packages.sprtio)(recoveredValue15)).spr_u25A5__u2514_((com.spire.presentation.packages.sprijo)(recoveredValue4), (com.spire.presentation.packages.sprgeja)(recoveredValue12), (int)(recoveredValue9), (com.spire.presentation.packages.sprgeja)(recoveredValue14));
         com.spire.presentation.packages.sprmrn recoveredValue17 = recoveredValue16;
         com.spire.presentation.packages.sprkmo recoveredValue18 = this.spr_u25A0__u2514_();
         com.spire.presentation.packages.sprmio recoveredValue19 = ((com.spire.presentation.packages.sprkmo)(recoveredValue18)).spr_u2500__u2518_();
         ((com.spire.presentation.packages.sprmio)(recoveredValue19)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue17));
         return;
      } else {
         return;
      }
   }

   private void spr_u222D_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      com.spire.presentation.packages.sprwbp recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u244A__u2515_();
      com.spire.presentation.packages.sprwbp recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprkmo recoveredValue3 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue4 = ((com.spire.presentation.packages.sprkmo)(recoveredValue3)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue4)).spr_u215A__u2518_((com.spire.presentation.packages.sprwbp)(recoveredValue2));
      return;
   }

   private void spr_u06E9__u2518_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2517__u21C6_();
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprhio recoveredValue4 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprhio)(recoveredValue4)).spr_u2591__u2514_();
      float recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprhio recoveredValue7 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      int recoveredValue8 = ((com.spire.presentation.packages.sprhio)(recoveredValue7)).spr_u232C__u2503_();
      int recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprbfo recoveredValue10 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2153__u2513_();
      com.spire.presentation.packages.sprxno recoveredValue11 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue12 = ((com.spire.presentation.packages.sprxno)(recoveredValue11)).spr_u2528__u21C7_();
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprcpo)(recoveredValue12)).spr_u258E__u2514_();
      com.spire.presentation.packages.sprxno recoveredValue14 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue15 = ((com.spire.presentation.packages.sprxno)(recoveredValue14)).spr_u2528__u21C7_();
      boolean recoveredValue16 = ((com.spire.presentation.packages.sprcpo)(recoveredValue15)).spr_u250D__u2502_();
      com.spire.presentation.packages.sprsuja[] recoveredValue17 = ((com.spire.presentation.packages.sprbfo)(recoveredValue10)).spr_u2026__u2518_((int)(recoveredValue9), (boolean)(recoveredValue13), (boolean)(recoveredValue16));
      com.spire.presentation.packages.sprsuja[] recoveredValue18 = recoveredValue17;
      com.spire.presentation.packages.sprtio recoveredValue19 = this.spr_u215C__u2514_();
      com.spire.presentation.packages.sprxln recoveredValue20 = ((com.spire.presentation.packages.sprtio)(recoveredValue19)).spr_u21A0__u2518_((com.spire.presentation.packages.sprsuja[])(recoveredValue18), (float)(recoveredValue6), (int)(recoveredValue3), (com.spire.presentation.packages.sprumo)(null));
      com.spire.presentation.packages.sprxln recoveredValue21 = recoveredValue20;
      com.spire.presentation.packages.sprkmo recoveredValue22 = this.spr_u25A0__u2514_();
      com.spire.presentation.packages.sprmio recoveredValue23 = ((com.spire.presentation.packages.sprkmo)(recoveredValue22)).spr_u2500__u2518_();
      ((com.spire.presentation.packages.sprmio)(recoveredValue23)).spr_u246B__u00AC_((com.spire.presentation.packages.sprvjn)(recoveredValue21));
      return;
   }

   private com.spire.presentation.packages.sprbio spr_u2588__u2514_() {
      com.spire.presentation.packages.sprggo recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2020_;
      com.spire.presentation.packages.sprbio recoveredValue1 = ((com.spire.presentation.packages.sprggo)(recoveredValue0)).spr_u2588__u2514_();
      return (com.spire.presentation.packages.sprbio)(recoveredValue1);
   }

   private int spr_u2516__u2514_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u2019__u2514_((int)(2));
      if ((recoveredValue2 ? 1 : 0) != 0) {
         return (int)(3);
      } else {
         return (int)(2);
      }
   }

   private com.spire.presentation.packages.sprijo spr_u215A__u2514_(int arg0) {
      com.spire.presentation.packages.sprbio recoveredValue0 = this.spr_u2588__u2514_();
      java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.sprbio)(recoveredValue0)).spr_u2534_((int)(arg0));
      com.spire.presentation.packages.sprijo recoveredValue2 = (com.spire.presentation.packages.sprijo)((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprijo recoveredValue3 = recoveredValue2;
      if (recoveredValue2 != null) {
         return (com.spire.presentation.packages.sprijo)(recoveredValue3);
      } else {
         return (com.spire.presentation.packages.sprijo)(null);
      }
   }

   private com.spire.presentation.packages.sprqgp spr_u2527__u2514_() {
      com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
      com.spire.presentation.packages.sprqgp recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u257A__u2515_();
      return (com.spire.presentation.packages.sprqgp)(recoveredValue1);
   }

   private com.spire.presentation.packages.sprgeja spr_u232D__u2518_() {
      com.spire.presentation.packages.sprxno recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
      com.spire.presentation.packages.sprcpo recoveredValue1 = ((com.spire.presentation.packages.sprxno)(recoveredValue0)).spr_u2528__u21C7_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprcpo)(recoveredValue1)).spr_u250D__u2502_();
      com.spire.presentation.packages.sprgeja recoveredValue3 = this.spr_u2155__u2514_((boolean)(recoveredValue2));
      return (com.spire.presentation.packages.sprgeja)(recoveredValue3);
   }

   private com.spire.presentation.packages.sprtio spr_u215C__u2514_() {
      com.spire.presentation.packages.sprggo recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2020_;
      com.spire.presentation.packages.sprtio recoveredValue1 = ((com.spire.presentation.packages.sprggo)(recoveredValue0)).spr_u215C__u2514_();
      return (com.spire.presentation.packages.sprtio)(recoveredValue1);
   }

   private com.spire.presentation.packages.sprgeja[] spr_u2447__u2518_(int arg0) {
      com.spire.presentation.packages.sprgeja[] recoveredValue0 = new com.spire.presentation.packages.sprgeja[arg0];
      com.spire.presentation.packages.sprgeja[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= arg0) {
            return (com.spire.presentation.packages.sprgeja[])(recoveredValue1);
         } else {
            com.spire.presentation.packages.sprxno recoveredValue6 = ((com.spire.presentation.packages.sprolo)(this)).spr_u25A8__u2514_();
            com.spire.presentation.packages.sprcpo recoveredValue7 = ((com.spire.presentation.packages.sprxno)(recoveredValue6)).spr_u2528__u21C7_();
            boolean recoveredValue8 = ((com.spire.presentation.packages.sprcpo)(recoveredValue7)).spr_u250D__u2502_();
            com.spire.presentation.packages.sprgeja recoveredValue9 = this.spr_u2155__u2514_((boolean)(recoveredValue8));
            int recoveredValue10 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue1))[recoveredValue3] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue3 = recoveredValue11;
            recoveredValue4 = recoveredValue12;
            continue looprecoveredValue5;
         }
      }
   }

   private static java.lang.String spr_u203C__u2514_(com.spire.presentation.packages.sprhhp arg0, int[] arg1) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = arg1;
      int recoveredValue4 = arg1.length;
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= recoveredValue5) {
            java.lang.String recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
            return (java.lang.String)(recoveredValue10);
         } else {
            int recoveredValue11 = recoveredValue3[recoveredValue7];
            int recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprfzo recoveredValue13 = ((com.spire.presentation.packages.sprhhp)(arg0)).spr_u251E__u2510_();
            com.spire.presentation.packages.sprzwo recoveredValue14 = ((com.spire.presentation.packages.sprfzo)(recoveredValue13)).spr_u2440__u2506_();
            com.spire.presentation.packages.sprivo recoveredValue15 = ((com.spire.presentation.packages.sprzwo)(recoveredValue14)).spr_u251A__u251C_((int)(recoveredValue12));
            int recoveredValue16 = recoveredValue7 + (1);
            int recoveredValue17 = ((com.spire.presentation.packages.sprivo)(recoveredValue15)).spr_u2030__u00A9_();
            java.lang.String recoveredValue18 = com.spire.presentation.packages.sprxsp.spr_u253A__u252A_((int)(recoveredValue17));
            java.lang.StringBuilder recoveredValue19 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue18));
            int recoveredValue20 = (int)(recoveredValue16);
            int recoveredValue21 = (int)(recoveredValue16);
            recoveredValue7 = recoveredValue20;
            recoveredValue8 = recoveredValue21;
            continue looprecoveredValue9;
         }
      }
   }

   private com.spire.presentation.packages.sprgeja spr_u2155__u2514_(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprhio recoveredValue0 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         com.spire.presentation.packages.sprgeja recoveredValue1 = ((com.spire.presentation.packages.sprhio)(recoveredValue0)).spr_u250C__u2518_();
         return (com.spire.presentation.packages.sprgeja)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprhio recoveredValue2 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         short recoveredValue3 = ((com.spire.presentation.packages.sprhio)(recoveredValue2)).spr_u2592__u2503_();
         short recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprhio recoveredValue5 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         short recoveredValue6 = ((com.spire.presentation.packages.sprhio)(recoveredValue5)).spr_u2592__u2503_();
         short recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprhio recoveredValue8 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         short recoveredValue9 = ((com.spire.presentation.packages.sprhio)(recoveredValue8)).spr_u2592__u2503_();
         short recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprhio recoveredValue11 = ((com.spire.presentation.packages.sprolo)(this)).spr_u2447__u2514_();
         short recoveredValue12 = ((com.spire.presentation.packages.sprhio)(recoveredValue11)).spr_u2592__u2503_();
         short recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprgeja recoveredValue19 = new com.spire.presentation.packages.sprgeja((float)(((float)(recoveredValue4))), (float)(((float)(recoveredValue7))), (float)(((float)(recoveredValue10))), (float)(((float)(recoveredValue13))));
         return (com.spire.presentation.packages.sprgeja)(recoveredValue19);
      }
   }
}
