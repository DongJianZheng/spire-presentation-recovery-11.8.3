package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class sprhpz extends sprywq {
   public sprvgz spr_u201D_;
   public sprcjz spr_u2031_;

   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprzmz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprzmz.class)) != null) {
            a.spr_u2515__u253B_/* $VF was: spr┕┻ */();
         }
      }
   }

   @Override
   public sprqwq createElement(String s, String s1, String s2) {
      sprqwq sprqwq = null;

      try {
         sprqwq = this.spr_u2586__u253B_/* $VF was: spr▆┻ */().spr_u25D0__u258F_/* $VF was: spr◐▏ */(s, s1, s2, this);
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
         return sprqwq != null ? sprqwq : new sprzmz(s, s1, s2, this);
      } catch (InvocationTargetException invocationtargetexception) {
         invocationtargetexception.printStackTrace();
         return sprqwq != null ? sprqwq : new sprzmz(s, s1, s2, this);
      } catch (InstantiationException instantiationexception) {
         instantiationexception.printStackTrace();
         return sprqwq != null ? sprqwq : new sprzmz(s, s1, s2, this);
      }

      return sprqwq != null ? sprqwq : new sprzmz(s, s1, s2, this);
   }

   public sprhpz(sprcjz sprcjz) {
      this.spr_u2031_ = sprcjz;
   }

   public sprzmz spr_u2532__u253B_/* $VF was: spr┲┻ */(String s, String s1) {
      sprnxga a;
      return (a = this.spr_u2030__u253B_/* $VF was: spr‰┻ */(s, s1)).spr_u2593__u00AC_/* $VF was: spr▓¬ */() < 1
         ? null
         : spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a.spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(0), sprzmz.class);
   }

   public abstract sprsiz spr_u2586__u253B_/* $VF was: spr▆┻ */();

   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprzmz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprzmz.class)) != null) {
            a.spr_u254B__u253A_/* $VF was: spr╋┺ */();
         }
      }
   }

   public sprzmz[] spr_u2587__u253B_/* $VF was: spr▇┻ */(String[] astring, String s) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprzmz a;
         if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprzmz.class)) != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s)) {
            String[] ax = astring;
            int i = astring.length;

            int axx;
            for (int k = axx = 0; k < i; k = ++axx) {
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(ax[axx], a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
                  break;
               }
            }
         }
      }

      return (sprzmz[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn), sprzmz.class);
   }

   public static com.spire.presentation.packages.spreen spr_u2444__u253B_(com.spire.presentation.packages.spreen arg0) throws java.lang.Exception {
      com.spire.presentation.packages.spridja recoveredValue1 = new com.spire.presentation.packages.spridja((com.spire.presentation.packages.spreen)(arg0));
      com.spire.presentation.packages.spridja recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprszca recoveredValue3 = ((com.spire.presentation.packages.spridja)(recoveredValue1)).spr_u2531__u2326__uFEFF__u2014_();
      com.spire.presentation.packages.sprszca recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprpdja recoveredValue6 = new com.spire.presentation.packages.sprpdja();
      com.spire.presentation.packages.sprpdja recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprmcja recoveredValue9 = new com.spire.presentation.packages.sprmcja((com.spire.presentation.packages.spreen)(recoveredValue7), (com.spire.presentation.packages.sprszca)(recoveredValue4));
      com.spire.presentation.packages.sprmcja recoveredValue10 = recoveredValue9;
      looprecoveredValue11: while (true) {
         int recoveredValue12 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
         int recoveredValue13 = recoveredValue12;
         if (recoveredValue12 < 0) {
            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u222D__u00AE_();
            long recoveredValue14 = ((com.spire.presentation.packages.sprpdja)(recoveredValue7)).spr_u2509__u2502_((long)(0L), (int)(0));
            return (com.spire.presentation.packages.spreen)(recoveredValue7);
         } else {
            char recoveredValue15 = (char)(recoveredValue13);
            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue15));
            if (recoveredValue13 != 60) {
               continue looprecoveredValue11;
            } else {
               int recoveredValue16 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
               int recoveredValue17 = recoveredValue16;
               char recoveredValue18 = (char)(recoveredValue16);
               ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue18));
               if (recoveredValue17 != 33) {
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue19 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                  int recoveredValue20 = recoveredValue19;
                  if (recoveredValue19 >= 0) {
                     if (recoveredValue20 != 91) {
                        if (recoveredValue20 != 45) {
                           continue looprecoveredValue11;
                        } else {
                           java.lang.StringBuilder recoveredValue22 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue23 = recoveredValue22;
                           char recoveredValue24 = (char)(recoveredValue20);
                           java.lang.StringBuilder recoveredValue25 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue24));
                           int recoveredValue26 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                           int recoveredValue27 = recoveredValue26;
                           if (recoveredValue26 >= 0) {
                              char recoveredValue28 = (char)(recoveredValue27);
                              java.lang.StringBuilder recoveredValue29 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue28));
                              int recoveredValue30 = (int)(recoveredValue27);
                              looprecoveredValue31: while (true) {
                                 int recoveredValue32 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                 int recoveredValue33 = recoveredValue32;
                                 if (recoveredValue32 < 0) {
                                    if (recoveredValue33 != 91) {
                                       int recoveredValue34 = 0;
                                       int recoveredValue35 = (int)(recoveredValue33);
                                       int recoveredValue36 = (int)(recoveredValue34);
                                       com.spire.presentation.packages.spridja recoveredValue37 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                       looprecoveredValue38: while (true) {
                                          int recoveredValue39 = ((com.spire.presentation.packages.spridja)(recoveredValue37)).spr_u00A7_();
                                          int recoveredValue40 = recoveredValue39;
                                          if (recoveredValue39 < 0) {
                                             java.lang.String recoveredValue41 = "6l;";
                                             java.lang.String recoveredValue42 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
                                             ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue42));
                                             java.lang.String recoveredValue43 = "]\u000fP";
                                             com.spire.presentation.packages.sprszca recoveredValue44 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                             java.lang.String recoveredValue45 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                             byte[] recoveredValue46 = ((com.spire.presentation.packages.sprszca)(recoveredValue44)).spr_u2557__u2513_((java.lang.String)(recoveredValue45));
                                             java.lang.String recoveredValue47 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue46));
                                             ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue47));
                                             java.lang.String recoveredValue48 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
                                             ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue48));
                                             if (recoveredValue40 < 0) {
                                                continue looprecoveredValue11;
                                             } else {
                                                char recoveredValue49 = (char)(recoveredValue40);
                                                ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue49));
                                                continue looprecoveredValue11;
                                             }
                                          } else {
                                             if (recoveredValue40 != 62) {
                                                char recoveredValue50 = (char)(recoveredValue40);
                                                java.lang.StringBuilder recoveredValue51 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue50));
                                                if (recoveredValue40 != 45) {
                                                   int recoveredValue52 = 0;
                                                   int recoveredValue53 = (int)(recoveredValue40);
                                                   int recoveredValue54 = (int)(recoveredValue52);
                                                   com.spire.presentation.packages.spridja recoveredValue55 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                   recoveredValue35 = recoveredValue53;
                                                   recoveredValue36 = recoveredValue54;
                                                   recoveredValue37 = recoveredValue55;
                                                   continue looprecoveredValue38;
                                                } else {
                                                   int recoveredValue56 = recoveredValue36 + (1);
                                                   int recoveredValue57 = (int)(recoveredValue40);
                                                   int recoveredValue58 = (int)(recoveredValue56);
                                                   com.spire.presentation.packages.spridja recoveredValue59 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                   recoveredValue35 = recoveredValue57;
                                                   recoveredValue36 = recoveredValue58;
                                                   recoveredValue37 = recoveredValue59;
                                                   continue looprecoveredValue38;
                                                }
                                             } else {
                                                if (recoveredValue36 < 2) {
                                                   char recoveredValue60 = (char)(recoveredValue40);
                                                   java.lang.StringBuilder recoveredValue61 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue60));
                                                   if (recoveredValue40 != 45) {
                                                      int recoveredValue62 = 0;
                                                      int recoveredValue63 = (int)(recoveredValue40);
                                                      int recoveredValue64 = (int)(recoveredValue62);
                                                      com.spire.presentation.packages.spridja recoveredValue65 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                      recoveredValue35 = recoveredValue63;
                                                      recoveredValue36 = recoveredValue64;
                                                      recoveredValue37 = recoveredValue65;
                                                      continue looprecoveredValue38;
                                                   } else {
                                                      int recoveredValue66 = recoveredValue36 + (1);
                                                      int recoveredValue67 = (int)(recoveredValue40);
                                                      int recoveredValue68 = (int)(recoveredValue66);
                                                      com.spire.presentation.packages.spridja recoveredValue69 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                      recoveredValue35 = recoveredValue67;
                                                      recoveredValue36 = recoveredValue68;
                                                      recoveredValue37 = recoveredValue69;
                                                      continue looprecoveredValue38;
                                                   }
                                                } else {
                                                   java.lang.String recoveredValue70 = "6l;";
                                                   java.lang.String recoveredValue71 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue70));
                                                   ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue71));
                                                   java.lang.String recoveredValue72 = "]\u000fP";
                                                   com.spire.presentation.packages.sprszca recoveredValue73 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                   java.lang.String recoveredValue74 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                   byte[] recoveredValue75 = ((com.spire.presentation.packages.sprszca)(recoveredValue73)).spr_u2557__u2513_((java.lang.String)(recoveredValue74));
                                                   java.lang.String recoveredValue76 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue75));
                                                   ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue76));
                                                   java.lang.String recoveredValue77 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue72));
                                                   ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue77));
                                                   if (recoveredValue40 < 0) {
                                                      continue looprecoveredValue11;
                                                   } else {
                                                      char recoveredValue78 = (char)(recoveredValue40);
                                                      ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue78));
                                                      continue looprecoveredValue11;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue79 = 32;
                                       int recoveredValue80 = (int)(recoveredValue33);
                                       int recoveredValue81 = (int)(recoveredValue79);
                                       int recoveredValue82 = (int)(32);
                                       looprecoveredValue83: while (true) {
                                          if (recoveredValue82 == 93) {
                                             int recoveredValue84 = (int)(recoveredValue80);
                                             com.spire.presentation.packages.spridja recoveredValue85 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                             looprecoveredValue86: while (true) {
                                                int recoveredValue87 = ((com.spire.presentation.packages.spridja)(recoveredValue85)).spr_u2579__u2506_();
                                                int recoveredValue88 = recoveredValue87;
                                                if (recoveredValue87 < 0) {
                                                   java.lang.String recoveredValue89 = "]\u000fP";
                                                   java.lang.String recoveredValue90 = "6l;";
                                                   java.lang.String recoveredValue91 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue90));
                                                   ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue91));
                                                   com.spire.presentation.packages.sprszca recoveredValue92 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                   java.lang.String recoveredValue93 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                   byte[] recoveredValue94 = ((com.spire.presentation.packages.sprszca)(recoveredValue92)).spr_u2557__u2513_((java.lang.String)(recoveredValue93));
                                                   java.lang.String recoveredValue95 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue94));
                                                   ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue95));
                                                   java.lang.String recoveredValue96 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue89));
                                                   ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue96));
                                                   continue looprecoveredValue11;
                                                } else {
                                                   if (recoveredValue88 <= 32) {
                                                      int recoveredValue97 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                      char recoveredValue98 = (char)(recoveredValue88);
                                                      java.lang.StringBuilder recoveredValue99 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue98));
                                                      int recoveredValue100 = (int)(recoveredValue88);
                                                      com.spire.presentation.packages.spridja recoveredValue101 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                      recoveredValue84 = recoveredValue100;
                                                      recoveredValue85 = recoveredValue101;
                                                      continue looprecoveredValue86;
                                                   } else {
                                                      if (recoveredValue88 != 45) {
                                                         java.lang.String recoveredValue102 = "]\u000fP";
                                                         java.lang.String recoveredValue103 = "6l;";
                                                         java.lang.String recoveredValue104 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue103));
                                                         ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue104));
                                                         com.spire.presentation.packages.sprszca recoveredValue105 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                         java.lang.String recoveredValue106 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                         byte[] recoveredValue107 = ((com.spire.presentation.packages.sprszca)(recoveredValue105)).spr_u2557__u2513_((java.lang.String)(recoveredValue106));
                                                         java.lang.String recoveredValue108 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue107));
                                                         ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue108));
                                                         java.lang.String recoveredValue109 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue102));
                                                         ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue109));
                                                         continue looprecoveredValue11;
                                                      } else {
                                                         int recoveredValue110 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                         char recoveredValue111 = (char)(recoveredValue88);
                                                         java.lang.StringBuilder recoveredValue112 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue111));
                                                         int recoveredValue113 = (int)(recoveredValue88);
                                                         com.spire.presentation.packages.spridja recoveredValue114 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                         recoveredValue84 = recoveredValue113;
                                                         recoveredValue85 = recoveredValue114;
                                                         continue looprecoveredValue86;
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             if (recoveredValue81 == 45) {
                                                int recoveredValue115 = (int)(recoveredValue80);
                                                com.spire.presentation.packages.spridja recoveredValue116 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                looprecoveredValue117: while (true) {
                                                   int recoveredValue118 = ((com.spire.presentation.packages.spridja)(recoveredValue116)).spr_u2579__u2506_();
                                                   int recoveredValue119 = recoveredValue118;
                                                   if (recoveredValue118 < 0) {
                                                      java.lang.String recoveredValue120 = "]\u000fP";
                                                      java.lang.String recoveredValue121 = "6l;";
                                                      java.lang.String recoveredValue122 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue121));
                                                      ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue122));
                                                      com.spire.presentation.packages.sprszca recoveredValue123 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                      java.lang.String recoveredValue124 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                      byte[] recoveredValue125 = ((com.spire.presentation.packages.sprszca)(recoveredValue123)).spr_u2557__u2513_((java.lang.String)(recoveredValue124));
                                                      java.lang.String recoveredValue126 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue125));
                                                      ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue126));
                                                      java.lang.String recoveredValue127 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue120));
                                                      ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue127));
                                                      continue looprecoveredValue11;
                                                   } else {
                                                      if (recoveredValue119 <= 32) {
                                                         int recoveredValue128 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                         char recoveredValue129 = (char)(recoveredValue119);
                                                         java.lang.StringBuilder recoveredValue130 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue129));
                                                         int recoveredValue131 = (int)(recoveredValue119);
                                                         com.spire.presentation.packages.spridja recoveredValue132 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                         recoveredValue115 = recoveredValue131;
                                                         recoveredValue116 = recoveredValue132;
                                                         continue looprecoveredValue117;
                                                      } else {
                                                         if (recoveredValue119 != 45) {
                                                            java.lang.String recoveredValue133 = "]\u000fP";
                                                            java.lang.String recoveredValue134 = "6l;";
                                                            java.lang.String recoveredValue135 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue134));
                                                            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue135));
                                                            com.spire.presentation.packages.sprszca recoveredValue136 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                            java.lang.String recoveredValue137 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                            byte[] recoveredValue138 = ((com.spire.presentation.packages.sprszca)(recoveredValue136)).spr_u2557__u2513_((java.lang.String)(recoveredValue137));
                                                            java.lang.String recoveredValue139 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue138));
                                                            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue139));
                                                            java.lang.String recoveredValue140 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue133));
                                                            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue140));
                                                            continue looprecoveredValue11;
                                                         } else {
                                                            int recoveredValue141 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                            char recoveredValue142 = (char)(recoveredValue119);
                                                            java.lang.StringBuilder recoveredValue143 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue142));
                                                            int recoveredValue144 = (int)(recoveredValue119);
                                                            com.spire.presentation.packages.spridja recoveredValue145 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                            recoveredValue115 = recoveredValue144;
                                                            recoveredValue116 = recoveredValue145;
                                                            continue looprecoveredValue117;
                                                         }
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue146 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                int recoveredValue147 = recoveredValue146;
                                                if (recoveredValue146 < 0) {
                                                   int recoveredValue148 = (int)(recoveredValue147);
                                                   com.spire.presentation.packages.spridja recoveredValue149 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                   looprecoveredValue150: while (true) {
                                                      int recoveredValue151 = ((com.spire.presentation.packages.spridja)(recoveredValue149)).spr_u2579__u2506_();
                                                      int recoveredValue152 = recoveredValue151;
                                                      if (recoveredValue151 < 0) {
                                                         java.lang.String recoveredValue153 = "]\u000fP";
                                                         java.lang.String recoveredValue154 = "6l;";
                                                         java.lang.String recoveredValue155 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue154));
                                                         ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue155));
                                                         com.spire.presentation.packages.sprszca recoveredValue156 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                         java.lang.String recoveredValue157 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                         byte[] recoveredValue158 = ((com.spire.presentation.packages.sprszca)(recoveredValue156)).spr_u2557__u2513_((java.lang.String)(recoveredValue157));
                                                         java.lang.String recoveredValue159 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue158));
                                                         ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue159));
                                                         java.lang.String recoveredValue160 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue153));
                                                         ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue160));
                                                         continue looprecoveredValue11;
                                                      } else {
                                                         if (recoveredValue152 <= 32) {
                                                            int recoveredValue161 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                            char recoveredValue162 = (char)(recoveredValue152);
                                                            java.lang.StringBuilder recoveredValue163 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue162));
                                                            int recoveredValue164 = (int)(recoveredValue152);
                                                            com.spire.presentation.packages.spridja recoveredValue165 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                            recoveredValue148 = recoveredValue164;
                                                            recoveredValue149 = recoveredValue165;
                                                            continue looprecoveredValue150;
                                                         } else {
                                                            if (recoveredValue152 != 45) {
                                                               java.lang.String recoveredValue166 = "]\u000fP";
                                                               java.lang.String recoveredValue167 = "6l;";
                                                               java.lang.String recoveredValue168 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue167));
                                                               ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue168));
                                                               com.spire.presentation.packages.sprszca recoveredValue169 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                               java.lang.String recoveredValue170 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                               byte[] recoveredValue171 = ((com.spire.presentation.packages.sprszca)(recoveredValue169)).spr_u2557__u2513_((java.lang.String)(recoveredValue170));
                                                               java.lang.String recoveredValue172 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue171));
                                                               ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue172));
                                                               java.lang.String recoveredValue173 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue166));
                                                               ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue173));
                                                               continue looprecoveredValue11;
                                                            } else {
                                                               int recoveredValue174 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                               char recoveredValue175 = (char)(recoveredValue152);
                                                               java.lang.StringBuilder recoveredValue176 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue175));
                                                               int recoveredValue177 = (int)(recoveredValue152);
                                                               com.spire.presentation.packages.spridja recoveredValue178 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                               recoveredValue148 = recoveredValue177;
                                                               recoveredValue149 = recoveredValue178;
                                                               continue looprecoveredValue150;
                                                            }
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   char recoveredValue179 = (char)(recoveredValue147);
                                                   java.lang.StringBuilder recoveredValue180 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue179));
                                                   char recoveredValue181 = (char)(recoveredValue147);
                                                   char recoveredValue182 = recoveredValue181;
                                                   int recoveredValue183 = (int)(recoveredValue147);
                                                   int recoveredValue184 = (int)(recoveredValue182);
                                                   int recoveredValue185 = (int)(recoveredValue182);
                                                   recoveredValue80 = recoveredValue183;
                                                   recoveredValue81 = recoveredValue184;
                                                   recoveredValue82 = recoveredValue185;
                                                   continue looprecoveredValue83;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    char recoveredValue186 = (char)(recoveredValue33);
                                    java.lang.StringBuilder recoveredValue187 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue186));
                                    if (recoveredValue33 <= 32) {
                                       int recoveredValue188 = (int)(recoveredValue33);
                                       recoveredValue30 = recoveredValue188;
                                       continue looprecoveredValue31;
                                    } else {
                                       if (recoveredValue33 != 91) {
                                          int recoveredValue189 = 0;
                                          int recoveredValue190 = (int)(recoveredValue33);
                                          int recoveredValue191 = (int)(recoveredValue189);
                                          com.spire.presentation.packages.spridja recoveredValue192 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                          looprecoveredValue193: while (true) {
                                             int recoveredValue194 = ((com.spire.presentation.packages.spridja)(recoveredValue192)).spr_u00A7_();
                                             int recoveredValue195 = recoveredValue194;
                                             if (recoveredValue194 < 0) {
                                                java.lang.String recoveredValue196 = "6l;";
                                                java.lang.String recoveredValue197 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue196));
                                                ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue197));
                                                java.lang.String recoveredValue198 = "]\u000fP";
                                                com.spire.presentation.packages.sprszca recoveredValue199 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                java.lang.String recoveredValue200 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                byte[] recoveredValue201 = ((com.spire.presentation.packages.sprszca)(recoveredValue199)).spr_u2557__u2513_((java.lang.String)(recoveredValue200));
                                                java.lang.String recoveredValue202 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue201));
                                                ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue202));
                                                java.lang.String recoveredValue203 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue198));
                                                ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue203));
                                                if (recoveredValue195 < 0) {
                                                   continue looprecoveredValue11;
                                                } else {
                                                   char recoveredValue204 = (char)(recoveredValue195);
                                                   ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue204));
                                                   continue looprecoveredValue11;
                                                }
                                             } else {
                                                if (recoveredValue195 != 62) {
                                                   char recoveredValue205 = (char)(recoveredValue195);
                                                   java.lang.StringBuilder recoveredValue206 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue205));
                                                   if (recoveredValue195 != 45) {
                                                      int recoveredValue207 = 0;
                                                      int recoveredValue208 = (int)(recoveredValue195);
                                                      int recoveredValue209 = (int)(recoveredValue207);
                                                      com.spire.presentation.packages.spridja recoveredValue210 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                      recoveredValue190 = recoveredValue208;
                                                      recoveredValue191 = recoveredValue209;
                                                      recoveredValue192 = recoveredValue210;
                                                      continue looprecoveredValue193;
                                                   } else {
                                                      int recoveredValue211 = recoveredValue191 + (1);
                                                      int recoveredValue212 = (int)(recoveredValue195);
                                                      int recoveredValue213 = (int)(recoveredValue211);
                                                      com.spire.presentation.packages.spridja recoveredValue214 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                      recoveredValue190 = recoveredValue212;
                                                      recoveredValue191 = recoveredValue213;
                                                      recoveredValue192 = recoveredValue214;
                                                      continue looprecoveredValue193;
                                                   }
                                                } else {
                                                   if (recoveredValue191 < 2) {
                                                      char recoveredValue215 = (char)(recoveredValue195);
                                                      java.lang.StringBuilder recoveredValue216 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue215));
                                                      if (recoveredValue195 != 45) {
                                                         int recoveredValue217 = 0;
                                                         int recoveredValue218 = (int)(recoveredValue195);
                                                         int recoveredValue219 = (int)(recoveredValue217);
                                                         com.spire.presentation.packages.spridja recoveredValue220 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                         recoveredValue190 = recoveredValue218;
                                                         recoveredValue191 = recoveredValue219;
                                                         recoveredValue192 = recoveredValue220;
                                                         continue looprecoveredValue193;
                                                      } else {
                                                         int recoveredValue221 = recoveredValue191 + (1);
                                                         int recoveredValue222 = (int)(recoveredValue195);
                                                         int recoveredValue223 = (int)(recoveredValue221);
                                                         com.spire.presentation.packages.spridja recoveredValue224 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                         recoveredValue190 = recoveredValue222;
                                                         recoveredValue191 = recoveredValue223;
                                                         recoveredValue192 = recoveredValue224;
                                                         continue looprecoveredValue193;
                                                      }
                                                   } else {
                                                      java.lang.String recoveredValue225 = "6l;";
                                                      java.lang.String recoveredValue226 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue225));
                                                      ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue226));
                                                      java.lang.String recoveredValue227 = "]\u000fP";
                                                      com.spire.presentation.packages.sprszca recoveredValue228 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                      java.lang.String recoveredValue229 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                      byte[] recoveredValue230 = ((com.spire.presentation.packages.sprszca)(recoveredValue228)).spr_u2557__u2513_((java.lang.String)(recoveredValue229));
                                                      java.lang.String recoveredValue231 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue230));
                                                      ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue231));
                                                      java.lang.String recoveredValue232 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue227));
                                                      ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue232));
                                                      if (recoveredValue195 < 0) {
                                                         continue looprecoveredValue11;
                                                      } else {
                                                         char recoveredValue233 = (char)(recoveredValue195);
                                                         ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue233));
                                                         continue looprecoveredValue11;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue234 = 32;
                                          int recoveredValue235 = (int)(recoveredValue33);
                                          int recoveredValue236 = (int)(recoveredValue234);
                                          int recoveredValue237 = (int)(32);
                                          looprecoveredValue238: while (true) {
                                             if (recoveredValue237 == 93) {
                                                int recoveredValue239 = (int)(recoveredValue235);
                                                com.spire.presentation.packages.spridja recoveredValue240 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                looprecoveredValue241: while (true) {
                                                   int recoveredValue242 = ((com.spire.presentation.packages.spridja)(recoveredValue240)).spr_u2579__u2506_();
                                                   int recoveredValue243 = recoveredValue242;
                                                   if (recoveredValue242 < 0) {
                                                      java.lang.String recoveredValue244 = "]\u000fP";
                                                      java.lang.String recoveredValue245 = "6l;";
                                                      java.lang.String recoveredValue246 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue245));
                                                      ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue246));
                                                      com.spire.presentation.packages.sprszca recoveredValue247 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                      java.lang.String recoveredValue248 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                      byte[] recoveredValue249 = ((com.spire.presentation.packages.sprszca)(recoveredValue247)).spr_u2557__u2513_((java.lang.String)(recoveredValue248));
                                                      java.lang.String recoveredValue250 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue249));
                                                      ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue250));
                                                      java.lang.String recoveredValue251 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue244));
                                                      ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue251));
                                                      continue looprecoveredValue11;
                                                   } else {
                                                      if (recoveredValue243 <= 32) {
                                                         int recoveredValue252 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                         char recoveredValue253 = (char)(recoveredValue243);
                                                         java.lang.StringBuilder recoveredValue254 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue253));
                                                         int recoveredValue255 = (int)(recoveredValue243);
                                                         com.spire.presentation.packages.spridja recoveredValue256 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                         recoveredValue239 = recoveredValue255;
                                                         recoveredValue240 = recoveredValue256;
                                                         continue looprecoveredValue241;
                                                      } else {
                                                         if (recoveredValue243 != 45) {
                                                            java.lang.String recoveredValue257 = "]\u000fP";
                                                            java.lang.String recoveredValue258 = "6l;";
                                                            java.lang.String recoveredValue259 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue258));
                                                            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue259));
                                                            com.spire.presentation.packages.sprszca recoveredValue260 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                            java.lang.String recoveredValue261 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                            byte[] recoveredValue262 = ((com.spire.presentation.packages.sprszca)(recoveredValue260)).spr_u2557__u2513_((java.lang.String)(recoveredValue261));
                                                            java.lang.String recoveredValue263 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue262));
                                                            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue263));
                                                            java.lang.String recoveredValue264 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue257));
                                                            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue264));
                                                            continue looprecoveredValue11;
                                                         } else {
                                                            int recoveredValue265 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                            char recoveredValue266 = (char)(recoveredValue243);
                                                            java.lang.StringBuilder recoveredValue267 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue266));
                                                            int recoveredValue268 = (int)(recoveredValue243);
                                                            com.spire.presentation.packages.spridja recoveredValue269 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                            recoveredValue239 = recoveredValue268;
                                                            recoveredValue240 = recoveredValue269;
                                                            continue looprecoveredValue241;
                                                         }
                                                      }
                                                   }
                                                }
                                             } else {
                                                if (recoveredValue236 == 45) {
                                                   int recoveredValue270 = (int)(recoveredValue235);
                                                   com.spire.presentation.packages.spridja recoveredValue271 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                   looprecoveredValue272: while (true) {
                                                      int recoveredValue273 = ((com.spire.presentation.packages.spridja)(recoveredValue271)).spr_u2579__u2506_();
                                                      int recoveredValue274 = recoveredValue273;
                                                      if (recoveredValue273 < 0) {
                                                         java.lang.String recoveredValue275 = "]\u000fP";
                                                         java.lang.String recoveredValue276 = "6l;";
                                                         java.lang.String recoveredValue277 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue276));
                                                         ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue277));
                                                         com.spire.presentation.packages.sprszca recoveredValue278 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                         java.lang.String recoveredValue279 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                         byte[] recoveredValue280 = ((com.spire.presentation.packages.sprszca)(recoveredValue278)).spr_u2557__u2513_((java.lang.String)(recoveredValue279));
                                                         java.lang.String recoveredValue281 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue280));
                                                         ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue281));
                                                         java.lang.String recoveredValue282 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue275));
                                                         ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue282));
                                                         continue looprecoveredValue11;
                                                      } else {
                                                         if (recoveredValue274 <= 32) {
                                                            int recoveredValue283 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                            char recoveredValue284 = (char)(recoveredValue274);
                                                            java.lang.StringBuilder recoveredValue285 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue284));
                                                            int recoveredValue286 = (int)(recoveredValue274);
                                                            com.spire.presentation.packages.spridja recoveredValue287 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                            recoveredValue270 = recoveredValue286;
                                                            recoveredValue271 = recoveredValue287;
                                                            continue looprecoveredValue272;
                                                         } else {
                                                            if (recoveredValue274 != 45) {
                                                               java.lang.String recoveredValue288 = "]\u000fP";
                                                               java.lang.String recoveredValue289 = "6l;";
                                                               java.lang.String recoveredValue290 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue289));
                                                               ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue290));
                                                               com.spire.presentation.packages.sprszca recoveredValue291 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                               java.lang.String recoveredValue292 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                               byte[] recoveredValue293 = ((com.spire.presentation.packages.sprszca)(recoveredValue291)).spr_u2557__u2513_((java.lang.String)(recoveredValue292));
                                                               java.lang.String recoveredValue294 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue293));
                                                               ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue294));
                                                               java.lang.String recoveredValue295 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue288));
                                                               ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue295));
                                                               continue looprecoveredValue11;
                                                            } else {
                                                               int recoveredValue296 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                               char recoveredValue297 = (char)(recoveredValue274);
                                                               java.lang.StringBuilder recoveredValue298 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue297));
                                                               int recoveredValue299 = (int)(recoveredValue274);
                                                               com.spire.presentation.packages.spridja recoveredValue300 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                               recoveredValue270 = recoveredValue299;
                                                               recoveredValue271 = recoveredValue300;
                                                               continue looprecoveredValue272;
                                                            }
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue301 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                   int recoveredValue302 = recoveredValue301;
                                                   if (recoveredValue301 < 0) {
                                                      int recoveredValue303 = (int)(recoveredValue302);
                                                      com.spire.presentation.packages.spridja recoveredValue304 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                      looprecoveredValue305: while (true) {
                                                         int recoveredValue306 = ((com.spire.presentation.packages.spridja)(recoveredValue304)).spr_u2579__u2506_();
                                                         int recoveredValue307 = recoveredValue306;
                                                         if (recoveredValue306 < 0) {
                                                            java.lang.String recoveredValue308 = "]\u000fP";
                                                            java.lang.String recoveredValue309 = "6l;";
                                                            java.lang.String recoveredValue310 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue309));
                                                            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue310));
                                                            com.spire.presentation.packages.sprszca recoveredValue311 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                            java.lang.String recoveredValue312 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                            byte[] recoveredValue313 = ((com.spire.presentation.packages.sprszca)(recoveredValue311)).spr_u2557__u2513_((java.lang.String)(recoveredValue312));
                                                            java.lang.String recoveredValue314 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue313));
                                                            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue314));
                                                            java.lang.String recoveredValue315 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue308));
                                                            ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue315));
                                                            continue looprecoveredValue11;
                                                         } else {
                                                            if (recoveredValue307 <= 32) {
                                                               int recoveredValue316 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                               char recoveredValue317 = (char)(recoveredValue307);
                                                               java.lang.StringBuilder recoveredValue318 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue317));
                                                               int recoveredValue319 = (int)(recoveredValue307);
                                                               com.spire.presentation.packages.spridja recoveredValue320 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                               recoveredValue303 = recoveredValue319;
                                                               recoveredValue304 = recoveredValue320;
                                                               continue looprecoveredValue305;
                                                            } else {
                                                               if (recoveredValue307 != 45) {
                                                                  java.lang.String recoveredValue321 = "]\u000fP";
                                                                  java.lang.String recoveredValue322 = "6l;";
                                                                  java.lang.String recoveredValue323 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue322));
                                                                  ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue323));
                                                                  com.spire.presentation.packages.sprszca recoveredValue324 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                                  java.lang.String recoveredValue325 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                                                                  byte[] recoveredValue326 = ((com.spire.presentation.packages.sprszca)(recoveredValue324)).spr_u2557__u2513_((java.lang.String)(recoveredValue325));
                                                                  java.lang.String recoveredValue327 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue326));
                                                                  ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue327));
                                                                  java.lang.String recoveredValue328 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue321));
                                                                  ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue328));
                                                                  continue looprecoveredValue11;
                                                               } else {
                                                                  int recoveredValue329 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                                  char recoveredValue330 = (char)(recoveredValue307);
                                                                  java.lang.StringBuilder recoveredValue331 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue330));
                                                                  int recoveredValue332 = (int)(recoveredValue307);
                                                                  com.spire.presentation.packages.spridja recoveredValue333 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                                  recoveredValue303 = recoveredValue332;
                                                                  recoveredValue304 = recoveredValue333;
                                                                  continue looprecoveredValue305;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      char recoveredValue334 = (char)(recoveredValue302);
                                                      java.lang.StringBuilder recoveredValue335 = ((java.lang.StringBuilder)(recoveredValue23)).append((char)(recoveredValue334));
                                                      char recoveredValue336 = (char)(recoveredValue302);
                                                      char recoveredValue337 = recoveredValue336;
                                                      int recoveredValue338 = (int)(recoveredValue302);
                                                      int recoveredValue339 = (int)(recoveredValue337);
                                                      int recoveredValue340 = (int)(recoveredValue337);
                                                      recoveredValue235 = recoveredValue338;
                                                      recoveredValue236 = recoveredValue339;
                                                      recoveredValue237 = recoveredValue340;
                                                      continue looprecoveredValue238;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u222D__u00AE_();
                              long recoveredValue341 = ((com.spire.presentation.packages.sprpdja)(recoveredValue7)).spr_u2509__u2502_((long)(0L), (int)(0));
                              return (com.spire.presentation.packages.spreen)(recoveredValue7);
                           }
                        }
                     } else {
                        int recoveredValue342 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                        int recoveredValue343 = recoveredValue342;
                        if (recoveredValue342 >= 0) {
                           if (recoveredValue343 != 67) {
                              java.lang.StringBuilder recoveredValue345 = new java.lang.StringBuilder();
                              java.lang.StringBuilder recoveredValue346 = recoveredValue345;
                              char recoveredValue347 = (char)(recoveredValue20);
                              java.lang.StringBuilder recoveredValue348 = ((java.lang.StringBuilder)(recoveredValue345)).append((char)(recoveredValue347));
                              char recoveredValue349 = (char)(recoveredValue343);
                              java.lang.StringBuilder recoveredValue350 = ((java.lang.StringBuilder)(recoveredValue346)).append((char)(recoveredValue349));
                              int recoveredValue351 = 32;
                              int recoveredValue352 = (int)(recoveredValue20);
                              int recoveredValue353 = (int)(recoveredValue351);
                              int recoveredValue354 = (int)(recoveredValue351);
                              looprecoveredValue355: while (true) {
                                 if (recoveredValue354 == 93) {
                                    int recoveredValue356 = (int)(recoveredValue352);
                                    com.spire.presentation.packages.spridja recoveredValue357 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                    looprecoveredValue358: while (true) {
                                       int recoveredValue359 = ((com.spire.presentation.packages.spridja)(recoveredValue357)).spr_u2579__u2506_();
                                       int recoveredValue360 = recoveredValue359;
                                       if (recoveredValue359 < 0) {
                                          java.lang.String recoveredValue361 = "]\u000fP";
                                          java.lang.String recoveredValue362 = "6l;";
                                          java.lang.String recoveredValue363 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue362));
                                          ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue363));
                                          com.spire.presentation.packages.sprszca recoveredValue364 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                          java.lang.String recoveredValue365 = ((java.lang.StringBuilder)(recoveredValue346)).toString();
                                          byte[] recoveredValue366 = ((com.spire.presentation.packages.sprszca)(recoveredValue364)).spr_u2557__u2513_((java.lang.String)(recoveredValue365));
                                          java.lang.String recoveredValue367 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue366));
                                          ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue367));
                                          java.lang.String recoveredValue368 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue361));
                                          ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue368));
                                          continue looprecoveredValue11;
                                       } else {
                                          if (recoveredValue360 <= 32) {
                                             int recoveredValue369 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                             char recoveredValue370 = (char)(recoveredValue360);
                                             java.lang.StringBuilder recoveredValue371 = ((java.lang.StringBuilder)(recoveredValue346)).append((char)(recoveredValue370));
                                             int recoveredValue372 = (int)(recoveredValue360);
                                             com.spire.presentation.packages.spridja recoveredValue373 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                             recoveredValue356 = recoveredValue372;
                                             recoveredValue357 = recoveredValue373;
                                             continue looprecoveredValue358;
                                          } else {
                                             if (recoveredValue360 != 45) {
                                                java.lang.String recoveredValue374 = "]\u000fP";
                                                java.lang.String recoveredValue375 = "6l;";
                                                java.lang.String recoveredValue376 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue375));
                                                ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue376));
                                                com.spire.presentation.packages.sprszca recoveredValue377 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                java.lang.String recoveredValue378 = ((java.lang.StringBuilder)(recoveredValue346)).toString();
                                                byte[] recoveredValue379 = ((com.spire.presentation.packages.sprszca)(recoveredValue377)).spr_u2557__u2513_((java.lang.String)(recoveredValue378));
                                                java.lang.String recoveredValue380 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue379));
                                                ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue380));
                                                java.lang.String recoveredValue381 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue374));
                                                ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue381));
                                                continue looprecoveredValue11;
                                             } else {
                                                int recoveredValue382 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                char recoveredValue383 = (char)(recoveredValue360);
                                                java.lang.StringBuilder recoveredValue384 = ((java.lang.StringBuilder)(recoveredValue346)).append((char)(recoveredValue383));
                                                int recoveredValue385 = (int)(recoveredValue360);
                                                com.spire.presentation.packages.spridja recoveredValue386 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                recoveredValue356 = recoveredValue385;
                                                recoveredValue357 = recoveredValue386;
                                                continue looprecoveredValue358;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue387 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                    int recoveredValue388 = recoveredValue387;
                                    if (recoveredValue387 < 0) {
                                       int recoveredValue389 = (int)(recoveredValue388);
                                       com.spire.presentation.packages.spridja recoveredValue390 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                       looprecoveredValue391: while (true) {
                                          int recoveredValue392 = ((com.spire.presentation.packages.spridja)(recoveredValue390)).spr_u2579__u2506_();
                                          int recoveredValue393 = recoveredValue392;
                                          if (recoveredValue392 < 0) {
                                             java.lang.String recoveredValue394 = "]\u000fP";
                                             java.lang.String recoveredValue395 = "6l;";
                                             java.lang.String recoveredValue396 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue395));
                                             ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue396));
                                             com.spire.presentation.packages.sprszca recoveredValue397 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                             java.lang.String recoveredValue398 = ((java.lang.StringBuilder)(recoveredValue346)).toString();
                                             byte[] recoveredValue399 = ((com.spire.presentation.packages.sprszca)(recoveredValue397)).spr_u2557__u2513_((java.lang.String)(recoveredValue398));
                                             java.lang.String recoveredValue400 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue399));
                                             ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue400));
                                             java.lang.String recoveredValue401 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue394));
                                             ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue401));
                                             continue looprecoveredValue11;
                                          } else {
                                             if (recoveredValue393 <= 32) {
                                                int recoveredValue402 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                char recoveredValue403 = (char)(recoveredValue393);
                                                java.lang.StringBuilder recoveredValue404 = ((java.lang.StringBuilder)(recoveredValue346)).append((char)(recoveredValue403));
                                                int recoveredValue405 = (int)(recoveredValue393);
                                                com.spire.presentation.packages.spridja recoveredValue406 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                recoveredValue389 = recoveredValue405;
                                                recoveredValue390 = recoveredValue406;
                                                continue looprecoveredValue391;
                                             } else {
                                                if (recoveredValue393 != 45) {
                                                   java.lang.String recoveredValue407 = "]\u000fP";
                                                   java.lang.String recoveredValue408 = "6l;";
                                                   java.lang.String recoveredValue409 = com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(recoveredValue408));
                                                   ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue409));
                                                   com.spire.presentation.packages.sprszca recoveredValue410 = com.spire.presentation.packages.sprkfha.spr_u2517__u2536_();
                                                   java.lang.String recoveredValue411 = ((java.lang.StringBuilder)(recoveredValue346)).toString();
                                                   byte[] recoveredValue412 = ((com.spire.presentation.packages.sprszca)(recoveredValue410)).spr_u2557__u2513_((java.lang.String)(recoveredValue411));
                                                   java.lang.String recoveredValue413 = com.spire.presentation.packages.sprpkja.spr_u251D__u2021_((byte[])(recoveredValue412));
                                                   ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue413));
                                                   java.lang.String recoveredValue414 = com.spire.presentation.packages.sprabi.spr_u2156__u201C_((java.lang.String)(recoveredValue407));
                                                   ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u251D__u250B_((java.lang.String)(recoveredValue414));
                                                   continue looprecoveredValue11;
                                                } else {
                                                   int recoveredValue415 = ((com.spire.presentation.packages.spridja)(recoveredValue2)).spr_u00A7_();
                                                   char recoveredValue416 = (char)(recoveredValue393);
                                                   java.lang.StringBuilder recoveredValue417 = ((java.lang.StringBuilder)(recoveredValue346)).append((char)(recoveredValue416));
                                                   int recoveredValue418 = (int)(recoveredValue393);
                                                   com.spire.presentation.packages.spridja recoveredValue419 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                                   recoveredValue389 = recoveredValue418;
                                                   recoveredValue390 = recoveredValue419;
                                                   continue looprecoveredValue391;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       char recoveredValue420 = (char)(recoveredValue388);
                                       java.lang.StringBuilder recoveredValue421 = ((java.lang.StringBuilder)(recoveredValue346)).append((char)(recoveredValue420));
                                       char recoveredValue422 = (char)(recoveredValue388);
                                       char recoveredValue423 = recoveredValue422;
                                       int recoveredValue424 = (int)(recoveredValue388);
                                       int recoveredValue425 = (int)(recoveredValue423);
                                       int recoveredValue426 = (int)(recoveredValue423);
                                       recoveredValue352 = recoveredValue424;
                                       recoveredValue353 = recoveredValue425;
                                       recoveredValue354 = recoveredValue426;
                                       continue looprecoveredValue355;
                                    }
                                 }
                              }
                           } else {
                              char recoveredValue427 = (char)(recoveredValue20);
                              ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue427));
                              char recoveredValue428 = (char)(recoveredValue343);
                              ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue428));
                              int recoveredValue429 = 1;
                              int recoveredValue430 = (int)(recoveredValue20);
                              int recoveredValue431 = (int)(recoveredValue429);
                              com.spire.presentation.packages.spridja recoveredValue432 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                              looprecoveredValue433: while (true) {
                                 int recoveredValue434 = ((com.spire.presentation.packages.spridja)(recoveredValue432)).spr_u00A7_();
                                 int recoveredValue435 = recoveredValue434;
                                 if (recoveredValue434 < 0) {
                                    continue looprecoveredValue11;
                                 } else {
                                    char recoveredValue436 = (char)(recoveredValue435);
                                    ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue436));
                                    if (recoveredValue435 != 93) {
                                       int recoveredValue437 = 0;
                                       int recoveredValue438 = (int)(recoveredValue435);
                                       int recoveredValue439 = (int)(recoveredValue437);
                                       com.spire.presentation.packages.spridja recoveredValue440 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                       recoveredValue430 = recoveredValue438;
                                       recoveredValue431 = recoveredValue439;
                                       recoveredValue432 = recoveredValue440;
                                       continue looprecoveredValue433;
                                    } else {
                                       if (recoveredValue431 == 0) {
                                          int recoveredValue441 = 1;
                                          int recoveredValue442 = (int)(recoveredValue435);
                                          int recoveredValue443 = (int)(recoveredValue441);
                                          com.spire.presentation.packages.spridja recoveredValue444 = (com.spire.presentation.packages.spridja)(recoveredValue2);
                                          recoveredValue430 = recoveredValue442;
                                          recoveredValue431 = recoveredValue443;
                                          recoveredValue432 = recoveredValue444;
                                          continue looprecoveredValue433;
                                       } else {
                                          continue looprecoveredValue11;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           char recoveredValue445 = (char)(recoveredValue20);
                           ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u2046__u2326__uFEFF__u2014_((char)(recoveredValue445));
                           ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u222D__u00AE_();
                           long recoveredValue446 = ((com.spire.presentation.packages.sprpdja)(recoveredValue7)).spr_u2509__u2502_((long)(0L), (int)(0));
                           return (com.spire.presentation.packages.spreen)(recoveredValue7);
                        }
                     }
                  } else {
                     ((com.spire.presentation.packages.sprmcja)(recoveredValue10)).spr_u222D__u00AE_();
                     long recoveredValue447 = ((com.spire.presentation.packages.sprpdja)(recoveredValue7)).spr_u2509__u2502_((long)(0L), (int)(0));
                     return (com.spire.presentation.packages.spreen)(recoveredValue7);
                  }
               }
            }
         }
      }
   }
}
