package com.spire.presentation.packages;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class sprngia {
   public Method[] spr_u2026_;
   public Constructor[] spr_u201D_;
   public Field[] spr_u2031_;
   public final com.spire.presentation.packages.spromia spr_u203C_;

   public Constructor[] spr_u2590__u222E__uFEFF__u2014_/* $VF was: spr▐∮﻿— */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = spromia.spr_u2551__u222E__uFEFF__u2014_/* $VF was: spr║∮﻿— */(this.spr_u203C_).getConstructors();
      }

      return this.spr_u201D_;
   }

   public void spr_u250A__u2018_() {
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue4 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.spromia recoveredValue6 = this.spr_u203C_;
      java.lang.Class recoveredValue7 = com.spire.presentation.packages.spromia.spr_u2551__u222E__uFEFF__u2014_((com.spire.presentation.packages.spromia)(recoveredValue6));
      this.spr_u253B__u222F__uFEFF__u2014_((java.lang.Class)(recoveredValue7), (com.spire.presentation.packages.sprvrx<java.lang.reflect.Field>)(recoveredValue2), (com.spire.presentation.packages.sprvrx<java.lang.reflect.Method>)(recoveredValue5));
      java.lang.reflect.Field[] recoveredValue8 = new java.lang.reflect.Field[0];
      java.lang.Object[] recoveredValue9 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue8));
      java.lang.reflect.Field[] recoveredValue10 = (java.lang.reflect.Field[])(recoveredValue9);
      this.spr_u2031_ = recoveredValue10;
      com.spire.presentation.packages.spromia recoveredValue11 = this.spr_u203C_;
      java.lang.Class recoveredValue12 = com.spire.presentation.packages.spromia.spr_u2551__u222E__uFEFF__u2014_((com.spire.presentation.packages.spromia)(recoveredValue11));
      java.lang.reflect.Constructor[] recoveredValue13 = ((java.lang.Class)(recoveredValue12)).getDeclaredConstructors();
      this.spr_u201D_ = recoveredValue13;
      java.lang.reflect.Method[] recoveredValue14 = new java.lang.reflect.Method[0];
      java.lang.Object[] recoveredValue15 = ((com.spire.presentation.packages.sprvrx)(recoveredValue5)).toArray((java.lang.Object[])(recoveredValue14));
      java.lang.reflect.Method[] recoveredValue16 = (java.lang.reflect.Method[])(recoveredValue15);
      this.spr_u2026_ = recoveredValue16;
      return;
   }

   public Method[] spr_u2592__u222F__uFEFF__u2014_/* $VF was: spr▒∯﻿— */() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = spromia.spr_u2551__u222E__uFEFF__u2014_/* $VF was: spr║∮﻿— */(this.spr_u203C_).getMethods();
      }

      return this.spr_u2026_;
   }

   public Field[] spr_u25A9__u2030__uFEFF__u2014_/* $VF was: spr▩‰﻿— */() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = spromia.spr_u2551__u222E__uFEFF__u2014_/* $VF was: spr║∮﻿— */(this.spr_u203C_).getFields();
      }

      return this.spr_u2031_;
   }

   public sprngia(com.spire.presentation.packages.spromia arg0, com.spire.presentation.packages.sprvkia arg1) {
      this((com.spire.presentation.packages.spromia)(arg0));
   }

   private sprngia(com.spire.presentation.packages.spromia arg0) {
      this.spr_u203C_ = arg0;
      super();
   }

   private void spr_u253B__u222F__uFEFF__u2014_(java.lang.Class arg0, com.spire.presentation.packages.sprvrx<java.lang.reflect.Field> arg1, com.spire.presentation.packages.sprvrx<java.lang.reflect.Method> arg2) {
      java.lang.Class recoveredValue0 = ((java.lang.Class)(arg0)).getSuperclass();
      joinrecoveredValue1: {
if (recoveredValue0 == null) {
         
         break joinrecoveredValue1;
      } else {
         java.lang.Class recoveredValue3 = ((java.lang.Class)(arg0)).getSuperclass();
         java.lang.Class recoveredValue4 = java.lang.Object.class;
         if (((java.lang.Object)(recoveredValue3)) == ((java.lang.Object)(recoveredValue4))) {
            
            break joinrecoveredValue1;
         } else {
            java.lang.Class recoveredValue6 = ((java.lang.Class)(arg0)).getSuperclass();
            this.spr_u253B__u222F__uFEFF__u2014_((java.lang.Class)(recoveredValue6), (com.spire.presentation.packages.sprvrx<java.lang.reflect.Field>)(arg1), (com.spire.presentation.packages.sprvrx<java.lang.reflect.Method>)(arg2));
            
            break joinrecoveredValue1;
         }
      }
      }
      java.lang.reflect.Field[] recoveredValue8 = ((java.lang.Class)(arg0)).getDeclaredFields();
      java.lang.reflect.Field[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = recoveredValue8.length;
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue12);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 >= recoveredValue11) {
            java.lang.reflect.Method[] recoveredValue16 = ((java.lang.Class)(arg0)).getDeclaredMethods();
            java.lang.reflect.Method[] recoveredValue17 = recoveredValue16;
            int recoveredValue18 = recoveredValue16.length;
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = 0;
            int recoveredValue21 = (int)(recoveredValue20);
            int recoveredValue22 = (int)(0);
            looprecoveredValue23: while (true) {
               if (recoveredValue22 >= recoveredValue19) {
                  return;
               } else {
                  java.lang.reflect.Method recoveredValue24 = recoveredValue17[recoveredValue21];
                  java.lang.reflect.Method recoveredValue25 = recoveredValue24;
                  int recoveredValue26 = ((java.lang.reflect.Method)(recoveredValue24)).getModifiers();
                  boolean recoveredValue27 = java.lang.reflect.Modifier.isPrivate((int)(recoveredValue26));
                  if ((recoveredValue27 ? 1 : 0) == 0) {
                     boolean recoveredValue28 = ((java.lang.reflect.Method)(recoveredValue25)).isBridge();
                     if ((recoveredValue28 ? 1 : 0) != 0) {
                        int recoveredValue29 = recoveredValue21 + (1);
                        int recoveredValue30 = (int)(recoveredValue29);
                        int recoveredValue31 = (int)(recoveredValue29);
                        recoveredValue21 = recoveredValue30;
                        recoveredValue22 = recoveredValue31;
                        continue looprecoveredValue23;
                     } else {
                        java.lang.reflect.Method[] recoveredValue32 = new java.lang.reflect.Method[1];
                        java.lang.reflect.Method[] recoveredValue33 = recoveredValue32;
                        boolean recoveredValue34 = this.spr_u257C__u222F__uFEFF__u2014_((java.lang.reflect.Method)(recoveredValue25), (com.spire.presentation.packages.sprvrx<java.lang.reflect.Method>)(arg2), (java.lang.reflect.Method[])(recoveredValue33));
                        if ((recoveredValue34 ? 1 : 0) == 0) {
                           ((com.spire.presentation.packages.sprvrx)(arg2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue25));
                           int recoveredValue35 = recoveredValue21 + (1);
                           int recoveredValue36 = (int)(recoveredValue35);
                           int recoveredValue37 = (int)(recoveredValue35);
                           recoveredValue21 = recoveredValue36;
                           recoveredValue22 = recoveredValue37;
                           continue looprecoveredValue23;
                        } else {
                           java.lang.reflect.Method recoveredValue38 = recoveredValue33[0];
                           boolean recoveredValue39 = ((com.spire.presentation.packages.sprvrx)(arg2)).spr_u2527__u00AC_((java.lang.Object)(recoveredValue38));
                           if (!((recoveredValue39 ? 1 : 0) != 0)) {
                              java.lang.IllegalStateException recoveredValue41 = new java.lang.IllegalStateException();
                              throw recoveredValue41;
                           }
                           ((com.spire.presentation.packages.sprvrx)(arg2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue25));
                           int recoveredValue42 = recoveredValue21 + (1);
                           int recoveredValue43 = (int)(recoveredValue42);
                           int recoveredValue44 = (int)(recoveredValue42);
                           recoveredValue21 = recoveredValue43;
                           recoveredValue22 = recoveredValue44;
                           continue looprecoveredValue23;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spromia recoveredValue45 = ((com.spire.presentation.packages.sprngia)(this)).spr_u203C_;
                     java.lang.Class recoveredValue46 = com.spire.presentation.packages.spromia.spr_u2551__u222E__uFEFF__u2014_((com.spire.presentation.packages.spromia)(recoveredValue45));
                     boolean recoveredValue47 = ((java.lang.Object)(arg0)).equals((java.lang.Object)(recoveredValue46));
                     if ((recoveredValue47 ? 1 : 0) == 0) {
                        int recoveredValue48 = recoveredValue21 + (1);
                        int recoveredValue49 = (int)(recoveredValue48);
                        int recoveredValue50 = (int)(recoveredValue48);
                        recoveredValue21 = recoveredValue49;
                        recoveredValue22 = recoveredValue50;
                        continue looprecoveredValue23;
                     } else {
                        boolean recoveredValue51 = ((java.lang.reflect.Method)(recoveredValue25)).isBridge();
                        if ((recoveredValue51 ? 1 : 0) != 0) {
                           int recoveredValue52 = recoveredValue21 + (1);
                           int recoveredValue53 = (int)(recoveredValue52);
                           int recoveredValue54 = (int)(recoveredValue52);
                           recoveredValue21 = recoveredValue53;
                           recoveredValue22 = recoveredValue54;
                           continue looprecoveredValue23;
                        } else {
                           java.lang.reflect.Method[] recoveredValue55 = new java.lang.reflect.Method[1];
                           java.lang.reflect.Method[] recoveredValue56 = recoveredValue55;
                           boolean recoveredValue57 = this.spr_u257C__u222F__uFEFF__u2014_((java.lang.reflect.Method)(recoveredValue25), (com.spire.presentation.packages.sprvrx<java.lang.reflect.Method>)(arg2), (java.lang.reflect.Method[])(recoveredValue56));
                           if ((recoveredValue57 ? 1 : 0) == 0) {
                              ((com.spire.presentation.packages.sprvrx)(arg2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue25));
                              int recoveredValue58 = recoveredValue21 + (1);
                              int recoveredValue59 = (int)(recoveredValue58);
                              int recoveredValue60 = (int)(recoveredValue58);
                              recoveredValue21 = recoveredValue59;
                              recoveredValue22 = recoveredValue60;
                              continue looprecoveredValue23;
                           } else {
                              java.lang.reflect.Method recoveredValue61 = recoveredValue56[0];
                              boolean recoveredValue62 = ((com.spire.presentation.packages.sprvrx)(arg2)).spr_u2527__u00AC_((java.lang.Object)(recoveredValue61));
                              if (!((recoveredValue62 ? 1 : 0) != 0)) {
                                 java.lang.IllegalStateException recoveredValue64 = new java.lang.IllegalStateException();
                                 throw recoveredValue64;
                              }
                              ((com.spire.presentation.packages.sprvrx)(arg2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue25));
                              int recoveredValue65 = recoveredValue21 + (1);
                              int recoveredValue66 = (int)(recoveredValue65);
                              int recoveredValue67 = (int)(recoveredValue65);
                              recoveredValue21 = recoveredValue66;
                              recoveredValue22 = recoveredValue67;
                              continue looprecoveredValue23;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.reflect.Field recoveredValue68 = recoveredValue9[recoveredValue13];
            java.lang.reflect.Field recoveredValue69 = recoveredValue68;
            com.spire.presentation.packages.spromia recoveredValue70 = ((com.spire.presentation.packages.sprngia)(this)).spr_u203C_;
            java.lang.Class recoveredValue71 = com.spire.presentation.packages.spromia.spr_u2551__u222E__uFEFF__u2014_((com.spire.presentation.packages.spromia)(recoveredValue70));
            boolean recoveredValue72 = ((java.lang.Object)(arg0)).equals((java.lang.Object)(recoveredValue71));
            joinrecoveredValue73: {
      if ((recoveredValue72 ? 1 : 0) == 0) {
               int recoveredValue74 = ((java.lang.reflect.Field)(recoveredValue69)).getModifiers();
               boolean recoveredValue75 = java.lang.reflect.Modifier.isPrivate((int)(recoveredValue74));
               if ((recoveredValue75 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue73;
               } else {
                  ((com.spire.presentation.packages.sprvrx)(arg1)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue69));
                  
                  break joinrecoveredValue73;
               }
            } else {
               ((com.spire.presentation.packages.sprvrx)(arg1)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue69));
               
               break joinrecoveredValue73;
            }
            }
            int recoveredValue79 = recoveredValue13 + (1);
            int recoveredValue80 = (int)(recoveredValue79);
            int recoveredValue81 = (int)(recoveredValue79);
            recoveredValue13 = recoveredValue80;
            recoveredValue14 = recoveredValue81;
            continue looprecoveredValue15;
         }
      }
   }

   private boolean spr_u257C__u222F__uFEFF__u2014_(java.lang.reflect.Method arg0, com.spire.presentation.packages.sprvrx<java.lang.reflect.Method> arg1, java.lang.reflect.Method[] arg2) {
      java.util.Iterator recoveredValue0 = ((com.spire.presentation.packages.sprvrx)(arg1)).iterator();
      java.util.Iterator recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Iterator)(recoveredValue1)).hasNext();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Iterator)(recoveredValue1)).next();
            java.lang.reflect.Method recoveredValue5 = (java.lang.reflect.Method)((java.lang.Object)(recoveredValue4));
            java.lang.reflect.Method recoveredValue6 = recoveredValue5;
            boolean recoveredValue7 = this.spr_u2154__u222E__uFEFF__u2014_((java.lang.reflect.Method)(recoveredValue6), (java.lang.reflect.Method)(arg0));
            if ((recoveredValue7 ? 1 : 0) == 0) {
               continue looprecoveredValue2;
            } else {
               ((java.lang.Object[])(arg2))[0] = recoveredValue6;
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private boolean spr_u2154__u222E__uFEFF__u2014_(java.lang.reflect.Method arg0, java.lang.reflect.Method arg1) {
      java.lang.String recoveredValue0 = ((java.lang.reflect.Method)(arg0)).getName();
      java.lang.String recoveredValue1 = ((java.lang.reflect.Method)(arg1)).getName();
      boolean recoveredValue2 = ((java.lang.String)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         java.lang.Class[] recoveredValue3 = ((java.lang.reflect.Method)(arg1)).getParameterTypes();
         boolean recoveredValue4 = com.spire.presentation.packages.sprwgga.spr_u21A1__u203B__uFEFF__u2014_((java.lang.reflect.Method)(arg0), (java.lang.Class[])(recoveredValue3));
         return recoveredValue4;
      }
      return ((0 & 1) != 0);
   }
}
