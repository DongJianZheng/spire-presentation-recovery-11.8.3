package com.spire.presentation.packages;

public class sprekga extends sprkkga {
   private sprbtga spr_u00A9_;
   private spriiga spr_u2019_;
   private spriiga spr_u00B6_;
   private spriiga spr_u201C_;
   private static final sprusca spr_u2018_;
   private int spr_u2020_;
   private sprujha spr_u2026_;
   private spriiga spr_u203C_;
   private spriiga spr_u201D_;
   private sprbtga spr_u2031_;

   public sprekga(sprrkha sprrkha) {
      super(sprrkha);
   }

   public static double spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(double d0) {
      double d1 = Math.floor(d0);
      return d0 - d1 >= 0.5 ? d1 + 1.0 : d1;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "single";
      astring[1] = sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u000e\"\u000f'\u000b\"\u001e");
      astring[2] = "any";
      astring[3] = "";
      spr_u2018_ = new sprusca(astring);
   }

   @Override
   public void spr_u2523__u2013_/* $VF was: spr┣– */() {
   }

   @Override
   public void spr_u250D__u203C__uFEFF__u2014_/* $VF was: spr┍‼﻿— */(sprrkha sprrkha) {
      if (sprrkha.spr_u2529__u203C__uFEFF__u2014_/* $VF was: spr┩‼﻿— */() != null) {
         sprrkha.spr_u2529__u203C__uFEFF__u2014_/* $VF was: spr┩‼﻿— */().spr_u2539__u203B__uFEFF__u2014_/* $VF was: spr┹※﻿— */(this.spr_u2534__u203B__uFEFF__u2014_/* $VF was: spr┴※﻿— */());
      }

      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = "level";
      astring[1] = "count";
      astring[2] = "from";
      astring[3] = "value";
      astring[4] = "format";
      astring[5] = "lang";
      astring[6] = sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("J(R9C?\u000b;G!S(");
      astring[7] = sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\t!\u000e>\u0012 \u001cc\b+\u000b/\t/\u000f!\t");
      astring[8] = sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("*T\"S=O#A`U$\\(");
      sprrkha.spr_u2155__u21A0__uFEFF__u2014_/* $VF was: spr⅕↠﻿— */("number", astring);
      sprekga sprekga;
      switch (spr_u2018_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprrkha.spr_u251B__u253B_/* $VF was: spr┛┻ */("level"))) {
         case -1:
         case 3:
         default:
            sprekga = this;
            this.spr_u2020_ = 0;
            break;
         case 0:
            sprekga = this;


            this.spr_u2020_ = 0;
            break;
         case 1:
            sprekga = this;
            this.spr_u2020_ = 1;
            break;
         case 2:
            sprekga = this;
            this.spr_u2020_ = 2;
      }

      sprekga.spr_u2031_ = sprrkha.spr_u2440__u21AE__uFEFF__u2014_/* $VF was: spr⑀↮﻿— */(sprrkha.spr_u251B__u253B_/* $VF was: spr┛┻ */("count"), sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */());
      this.spr_u00A9_ = sprrkha.spr_u2440__u21AE__uFEFF__u2014_/* $VF was: spr⑀↮﻿— */(sprrkha.spr_u251B__u253B_/* $VF was: spr┛┻ */("from"), sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */());
      this.spr_u2026_ = sprrkha.spr_u2531__u21AE__uFEFF__u2014_/* $VF was: spr┱↮﻿— */(sprrkha.spr_u251B__u253B_/* $VF was: spr┛┻ */("value"));
      this.spr_u00B6_ = sprrkha.spr_u2532__u21AE__uFEFF__u2014_/* $VF was: spr┲↮﻿— */("format");
      this.spr_u201C_ = sprrkha.spr_u2532__u21AE__uFEFF__u2014_/* $VF was: spr┲↮﻿— */("lang");
      this.spr_u201D_ = sprrkha.spr_u2532__u21AE__uFEFF__u2014_/* $VF was: spr┲↮﻿— */(sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u001e:\u000f+\tc\r/\u0017;\u001e"));
      this.spr_u2019_ = sprrkha.spr_u2532__u21AE__uFEFF__u2014_/* $VF was: spr┲↮﻿— */(sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("A?I8V$H*\u000b>C=G?G9I?"));
      this.spr_u203C_ = sprrkha.spr_u2532__u21AE__uFEFF__u2014_/* $VF was: spr┲↮﻿— */(sprcrh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c<\u0014;\u000b'\u0015)V=\u00124\u001e"));
   }

   @Override
   public void spr_u252E__u203B__uFEFF__u2014_(com.spire.presentation.packages.sprhnga arg0) {
      com.spire.presentation.packages.spreqga recoveredValue0 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2529__u203C__uFEFF__u2014_();
      if (recoveredValue0 == null) {
         java.lang.String recoveredValue1 = this.spr_u203C__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
         java.lang.String recoveredValue2 = recoveredValue1;
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprraia.spr_u201D_;
         boolean recoveredValue4 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue3));
         if ((recoveredValue4 ? 1 : 0) != 0) {
            return;
         } else {
            com.spire.presentation.packages.sprvuga recoveredValue5 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u25CD__u203B__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprvuga)(recoveredValue5)).spr_u2525__u00AC_((java.lang.String)(recoveredValue2));
            return;
         }
      } else {
         com.spire.presentation.packages.spreqga recoveredValue6 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2529__u203C__uFEFF__u2014_();
         com.spire.presentation.packages.sprzzga recoveredValue7 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2534__u203B__uFEFF__u2014_();
         ((com.spire.presentation.packages.spreqga)(recoveredValue6)).spr_u25D1__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0), (com.spire.presentation.packages.sprzzga)(recoveredValue7));
         java.lang.String recoveredValue8 = this.spr_u203C__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
         java.lang.String recoveredValue9 = recoveredValue8;
         java.lang.String recoveredValue10 = com.spire.presentation.packages.sprraia.spr_u201D_;
         boolean recoveredValue11 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue8), (java.lang.String)(recoveredValue10));
         if ((recoveredValue11 ? 1 : 0) != 0) {
            return;
         } else {
            com.spire.presentation.packages.sprvuga recoveredValue12 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u25CD__u203B__uFEFF__u2014_();
            ((com.spire.presentation.packages.sprvuga)(recoveredValue12)).spr_u2525__u00AC_((java.lang.String)(recoveredValue9));
            return;
         }
      }
   }

   private java.lang.String spr_u203C__u203C__uFEFF__u2014_(com.spire.presentation.packages.sprhnga arg0) {
      com.spire.presentation.packages.sprkrga recoveredValue0 = this.spr_u254B__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
      com.spire.presentation.packages.sprkrga recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprujha recoveredValue2 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2026_;
      if (!(recoveredValue2 == null)) {
         com.spire.presentation.packages.sprujha recoveredValue3 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2026_;
         double recoveredValue4 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2584__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprujha)(recoveredValue3));
         double recoveredValue5 = recoveredValue4;
         java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprkrga)(recoveredValue1)).spr_u2555__u203B__uFEFF__u2014_((double)(recoveredValue4));
         return (java.lang.String)(recoveredValue6);
      }
      int recoveredValue7 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2020_;
      switch (recoveredValue7) {
         case 0: {
         com.spire.presentation.packages.sprekga recoveredValue8 = (com.spire.presentation.packages.sprekga)(this);
         looprecoveredValue9: while (true) {
            if (!(0 != 0)) {
               int recoveredValue10 = recoveredValue8.spr_u2540__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
               int recoveredValue11 = recoveredValue10;
               double recoveredValue12 = (double)(recoveredValue11);
               if (recoveredValue11 == 0) {
                  java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprkrga)(recoveredValue1)).spr_u2154__u203B__uFEFF__u2014_((double)(recoveredValue12), (boolean)(((0 & 1) != 0)));
                  return (java.lang.String)(recoveredValue13);
               } else {
                  java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprkrga)(recoveredValue1)).spr_u2154__u203B__uFEFF__u2014_((double)(recoveredValue12), (boolean)(((1 & 1) != 0)));
                  return (java.lang.String)(recoveredValue14);
               }
            }
            com.spire.presentation.packages.sprekga recoveredValue15 = (com.spire.presentation.packages.sprekga)(recoveredValue8);
            recoveredValue8 = recoveredValue15;
            continue looprecoveredValue9;
         }
         }
         case 1: {
         int[] recoveredValue16 = this.spr_u254B__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
         java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprkrga)(recoveredValue1)).spr_u2516__u203C__uFEFF__u2014_((int[])(recoveredValue16));
         return (java.lang.String)(recoveredValue17);
         }
         case 2: {
         int recoveredValue18 = this.spr_u2551__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
         int recoveredValue19 = recoveredValue18;
         double recoveredValue20 = (double)(recoveredValue19);
         if (recoveredValue19 == 0) {
            java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprkrga)(recoveredValue1)).spr_u2154__u203B__uFEFF__u2014_((double)(recoveredValue20), (boolean)(((0 & 1) != 0)));
            return (java.lang.String)(recoveredValue21);
         } else {
            java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprkrga)(recoveredValue1)).spr_u2154__u203B__uFEFF__u2014_((double)(recoveredValue20), (boolean)(((1 & 1) != 0)));
            return (java.lang.String)(recoveredValue22);
         }
         }
         default: {
         com.spire.presentation.packages.sprgiga recoveredValue27 = new com.spire.presentation.packages.sprgiga((java.lang.String)((com.spire.presentation.packages.sprzmq.spr_u2156__u201C_((java.lang.String)(("\u001eN\"S!BmH\"RmA(RmN(T("))))), (com.spire.presentation.packages.sprcqq)(null), (com.spire.presentation.packages.sprzzga)((((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_())));
         throw recoveredValue27;
         }
      }
   }

   private com.spire.presentation.packages.sprkrga spr_u254B__u203B__uFEFF__u2014_(com.spire.presentation.packages.sprhnga arg0) {
      java.lang.String recoveredValue0 = "1";
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = null;
      java.lang.Object recoveredValue3 = null;
      int recoveredValue4 = 0;
      com.spire.presentation.packages.sprxrja recoveredValue5 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
      com.spire.presentation.packages.sprxrja recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.spriiga recoveredValue7 = ((com.spire.presentation.packages.sprekga)(this)).spr_u00B6_;
      if (recoveredValue7 == null) {
         com.spire.presentation.packages.spriiga recoveredValue8 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201C_;
         if (recoveredValue8 == null) {
            com.spire.presentation.packages.spriiga recoveredValue9 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201D_;
            if (recoveredValue9 == null) {
               com.spire.presentation.packages.spriiga recoveredValue10 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
               if (recoveredValue10 == null) {
                  com.spire.presentation.packages.spriiga recoveredValue11 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue11 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue12 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue13 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue12));
                     if ((recoveredValue13 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue14 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue15 = recoveredValue14;
                        com.spire.presentation.packages.sprkrga recoveredValue18 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue15)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue18);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue19 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue20 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue19));
                        if ((recoveredValue20 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue23 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue23);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue24 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue25 = recoveredValue24;
                           com.spire.presentation.packages.sprkrga recoveredValue28 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue25)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue28);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue29 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue30 = ((com.spire.presentation.packages.spriiga)(recoveredValue29)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue31 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue32 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue30), (com.spire.presentation.packages.sprcta)(recoveredValue31));
                     com.spire.presentation.packages.sprxrja recoveredValue33 = recoveredValue32;
                     com.spire.presentation.packages.sprxrja recoveredValue34 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue35 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue33), (com.spire.presentation.packages.sprxrja)(recoveredValue34));
                     if ((recoveredValue35 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue36 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue37 = recoveredValue36;
                        com.spire.presentation.packages.sprkrga recoveredValue40 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue37)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue40);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue41 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue42 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue33), (com.spire.presentation.packages.sprxrja)(recoveredValue41));
                        if ((recoveredValue42 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue45 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue33)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue45);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue46 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue47 = recoveredValue46;
                           com.spire.presentation.packages.sprkrga recoveredValue50 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue47)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue50);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spriiga recoveredValue51 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
                  java.lang.String recoveredValue52 = ((com.spire.presentation.packages.spriiga)(recoveredValue51)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                  char recoveredValue53 = ((java.lang.String)(recoveredValue52)).charAt((int)(0));
                  char recoveredValue54 = recoveredValue53;
                  com.spire.presentation.packages.spriiga recoveredValue55 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue55 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue56 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue57 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue56));
                     if ((recoveredValue57 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue58 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue59 = recoveredValue58;
                        com.spire.presentation.packages.sprkrga recoveredValue62 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue54), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue59)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue62);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue63 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue64 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue63));
                        if ((recoveredValue64 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue67 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue54), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue67);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue68 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue69 = recoveredValue68;
                           com.spire.presentation.packages.sprkrga recoveredValue72 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue54), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue69)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue72);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue73 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue74 = ((com.spire.presentation.packages.spriiga)(recoveredValue73)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue75 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue76 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue74), (com.spire.presentation.packages.sprcta)(recoveredValue75));
                     com.spire.presentation.packages.sprxrja recoveredValue77 = recoveredValue76;
                     com.spire.presentation.packages.sprxrja recoveredValue78 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue79 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue77), (com.spire.presentation.packages.sprxrja)(recoveredValue78));
                     if ((recoveredValue79 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue80 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue81 = recoveredValue80;
                        com.spire.presentation.packages.sprkrga recoveredValue84 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue54), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue81)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue84);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue85 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue86 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue77), (com.spire.presentation.packages.sprxrja)(recoveredValue85));
                        if ((recoveredValue86 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue89 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue54), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue77)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue89);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue90 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue91 = recoveredValue90;
                           com.spire.presentation.packages.sprkrga recoveredValue94 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue54), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue91)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue94);
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spriiga recoveredValue95 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201D_;
               java.lang.String recoveredValue96 = ((com.spire.presentation.packages.spriiga)(recoveredValue95)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
               java.lang.String recoveredValue97 = recoveredValue96;
               com.spire.presentation.packages.spriiga recoveredValue98 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
               if (recoveredValue98 == null) {
                  com.spire.presentation.packages.spriiga recoveredValue99 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue99 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue100 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue101 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue100));
                     if ((recoveredValue101 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue102 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue103 = recoveredValue102;
                        com.spire.presentation.packages.sprkrga recoveredValue106 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue103)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue106);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue107 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue108 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue107));
                        if ((recoveredValue108 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue111 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue111);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue112 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue113 = recoveredValue112;
                           com.spire.presentation.packages.sprkrga recoveredValue116 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue113)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue116);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue117 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue118 = ((com.spire.presentation.packages.spriiga)(recoveredValue117)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue119 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue120 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue118), (com.spire.presentation.packages.sprcta)(recoveredValue119));
                     com.spire.presentation.packages.sprxrja recoveredValue121 = recoveredValue120;
                     com.spire.presentation.packages.sprxrja recoveredValue122 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue123 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue121), (com.spire.presentation.packages.sprxrja)(recoveredValue122));
                     if ((recoveredValue123 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue124 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue125 = recoveredValue124;
                        com.spire.presentation.packages.sprkrga recoveredValue128 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue125)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue128);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue129 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue130 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue121), (com.spire.presentation.packages.sprxrja)(recoveredValue129));
                        if ((recoveredValue130 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue133 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue121)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue133);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue134 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue135 = recoveredValue134;
                           com.spire.presentation.packages.sprkrga recoveredValue138 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue135)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue138);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spriiga recoveredValue139 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
                  java.lang.String recoveredValue140 = ((com.spire.presentation.packages.spriiga)(recoveredValue139)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                  char recoveredValue141 = ((java.lang.String)(recoveredValue140)).charAt((int)(0));
                  char recoveredValue142 = recoveredValue141;
                  com.spire.presentation.packages.spriiga recoveredValue143 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue143 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue144 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue145 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue144));
                     if ((recoveredValue145 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue146 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue147 = recoveredValue146;
                        com.spire.presentation.packages.sprkrga recoveredValue150 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)(recoveredValue142), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue147)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue150);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue151 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue152 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue151));
                        if ((recoveredValue152 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue155 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)(recoveredValue142), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue155);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue156 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue157 = recoveredValue156;
                           com.spire.presentation.packages.sprkrga recoveredValue160 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)(recoveredValue142), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue157)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue160);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue161 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue162 = ((com.spire.presentation.packages.spriiga)(recoveredValue161)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue163 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue164 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue162), (com.spire.presentation.packages.sprcta)(recoveredValue163));
                     com.spire.presentation.packages.sprxrja recoveredValue165 = recoveredValue164;
                     com.spire.presentation.packages.sprxrja recoveredValue166 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue167 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue165), (com.spire.presentation.packages.sprxrja)(recoveredValue166));
                     if ((recoveredValue167 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue168 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue169 = recoveredValue168;
                        com.spire.presentation.packages.sprkrga recoveredValue172 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)(recoveredValue142), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue169)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue172);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue173 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue174 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue165), (com.spire.presentation.packages.sprxrja)(recoveredValue173));
                        if ((recoveredValue174 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue177 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)(recoveredValue142), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue165)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue177);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue178 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue179 = recoveredValue178;
                           com.spire.presentation.packages.sprkrga recoveredValue182 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue97), (char)(recoveredValue142), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue179)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue182);
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.spriiga recoveredValue183 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201C_;
            java.lang.String recoveredValue184 = ((com.spire.presentation.packages.spriiga)(recoveredValue183)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
            java.lang.String recoveredValue185 = recoveredValue184;
            com.spire.presentation.packages.spriiga recoveredValue186 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201D_;
            if (recoveredValue186 == null) {
               com.spire.presentation.packages.spriiga recoveredValue187 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
               if (recoveredValue187 == null) {
                  com.spire.presentation.packages.spriiga recoveredValue188 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue188 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue189 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue190 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue189));
                     if ((recoveredValue190 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue191 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue192 = recoveredValue191;
                        com.spire.presentation.packages.sprkrga recoveredValue195 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue192)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue195);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue196 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue197 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue196));
                        if ((recoveredValue197 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue200 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue200);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue201 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue202 = recoveredValue201;
                           com.spire.presentation.packages.sprkrga recoveredValue205 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue202)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue205);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue206 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue207 = ((com.spire.presentation.packages.spriiga)(recoveredValue206)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue208 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue209 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue207), (com.spire.presentation.packages.sprcta)(recoveredValue208));
                     com.spire.presentation.packages.sprxrja recoveredValue210 = recoveredValue209;
                     com.spire.presentation.packages.sprxrja recoveredValue211 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue212 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue210), (com.spire.presentation.packages.sprxrja)(recoveredValue211));
                     if ((recoveredValue212 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue213 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue214 = recoveredValue213;
                        com.spire.presentation.packages.sprkrga recoveredValue217 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue214)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue217);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue218 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue219 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue210), (com.spire.presentation.packages.sprxrja)(recoveredValue218));
                        if ((recoveredValue219 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue222 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue210)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue222);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue223 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue224 = recoveredValue223;
                           com.spire.presentation.packages.sprkrga recoveredValue227 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue224)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue227);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spriiga recoveredValue228 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
                  java.lang.String recoveredValue229 = ((com.spire.presentation.packages.spriiga)(recoveredValue228)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                  char recoveredValue230 = ((java.lang.String)(recoveredValue229)).charAt((int)(0));
                  char recoveredValue231 = recoveredValue230;
                  com.spire.presentation.packages.spriiga recoveredValue232 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue232 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue233 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue234 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue233));
                     if ((recoveredValue234 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue235 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue236 = recoveredValue235;
                        com.spire.presentation.packages.sprkrga recoveredValue239 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue231), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue236)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue239);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue240 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue241 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue240));
                        if ((recoveredValue241 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue244 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue231), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue244);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue245 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue246 = recoveredValue245;
                           com.spire.presentation.packages.sprkrga recoveredValue249 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue231), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue246)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue249);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue250 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue251 = ((com.spire.presentation.packages.spriiga)(recoveredValue250)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue252 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue253 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue251), (com.spire.presentation.packages.sprcta)(recoveredValue252));
                     com.spire.presentation.packages.sprxrja recoveredValue254 = recoveredValue253;
                     com.spire.presentation.packages.sprxrja recoveredValue255 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue256 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue254), (com.spire.presentation.packages.sprxrja)(recoveredValue255));
                     if ((recoveredValue256 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue257 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue258 = recoveredValue257;
                        com.spire.presentation.packages.sprkrga recoveredValue261 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue231), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue258)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue261);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue262 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue263 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue254), (com.spire.presentation.packages.sprxrja)(recoveredValue262));
                        if ((recoveredValue263 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue266 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue231), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue254)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue266);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue267 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue268 = recoveredValue267;
                           com.spire.presentation.packages.sprkrga recoveredValue271 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue231), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue268)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue271);
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spriiga recoveredValue272 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201D_;
               java.lang.String recoveredValue273 = ((com.spire.presentation.packages.spriiga)(recoveredValue272)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
               java.lang.String recoveredValue274 = recoveredValue273;
               com.spire.presentation.packages.spriiga recoveredValue275 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
               if (recoveredValue275 == null) {
                  com.spire.presentation.packages.spriiga recoveredValue276 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue276 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue277 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue278 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue277));
                     if ((recoveredValue278 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue279 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue280 = recoveredValue279;
                        com.spire.presentation.packages.sprkrga recoveredValue283 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue280)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue283);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue284 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue285 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue284));
                        if ((recoveredValue285 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue288 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue288);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue289 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue290 = recoveredValue289;
                           com.spire.presentation.packages.sprkrga recoveredValue293 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue290)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue293);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue294 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue295 = ((com.spire.presentation.packages.spriiga)(recoveredValue294)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue296 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue297 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue295), (com.spire.presentation.packages.sprcta)(recoveredValue296));
                     com.spire.presentation.packages.sprxrja recoveredValue298 = recoveredValue297;
                     com.spire.presentation.packages.sprxrja recoveredValue299 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue300 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue298), (com.spire.presentation.packages.sprxrja)(recoveredValue299));
                     if ((recoveredValue300 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue301 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue302 = recoveredValue301;
                        com.spire.presentation.packages.sprkrga recoveredValue305 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue302)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue305);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue306 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue307 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue298), (com.spire.presentation.packages.sprxrja)(recoveredValue306));
                        if ((recoveredValue307 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue310 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue298)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue310);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue311 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue312 = recoveredValue311;
                           com.spire.presentation.packages.sprkrga recoveredValue315 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue312)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue315);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spriiga recoveredValue316 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
                  java.lang.String recoveredValue317 = ((com.spire.presentation.packages.spriiga)(recoveredValue316)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                  char recoveredValue318 = ((java.lang.String)(recoveredValue317)).charAt((int)(0));
                  char recoveredValue319 = recoveredValue318;
                  com.spire.presentation.packages.spriiga recoveredValue320 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue320 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue321 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue322 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue321));
                     if ((recoveredValue322 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue323 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue324 = recoveredValue323;
                        com.spire.presentation.packages.sprkrga recoveredValue327 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)(recoveredValue319), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue324)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue327);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue328 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue329 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue328));
                        if ((recoveredValue329 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue332 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)(recoveredValue319), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue332);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue333 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue334 = recoveredValue333;
                           com.spire.presentation.packages.sprkrga recoveredValue337 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)(recoveredValue319), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue334)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue337);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue338 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue339 = ((com.spire.presentation.packages.spriiga)(recoveredValue338)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue340 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue341 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue339), (com.spire.presentation.packages.sprcta)(recoveredValue340));
                     com.spire.presentation.packages.sprxrja recoveredValue342 = recoveredValue341;
                     com.spire.presentation.packages.sprxrja recoveredValue343 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue344 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue342), (com.spire.presentation.packages.sprxrja)(recoveredValue343));
                     if ((recoveredValue344 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue345 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue346 = recoveredValue345;
                        com.spire.presentation.packages.sprkrga recoveredValue349 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)(recoveredValue319), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue346)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue349);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue350 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue351 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue342), (com.spire.presentation.packages.sprxrja)(recoveredValue350));
                        if ((recoveredValue351 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue354 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)(recoveredValue319), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue342)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue354);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue355 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue356 = recoveredValue355;
                           com.spire.presentation.packages.sprkrga recoveredValue359 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue274), (char)(recoveredValue319), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue356)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue359);
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.spriiga recoveredValue360 = ((com.spire.presentation.packages.sprekga)(this)).spr_u00B6_;
         java.lang.String recoveredValue361 = ((com.spire.presentation.packages.spriiga)(recoveredValue360)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
         java.lang.String recoveredValue362 = recoveredValue361;
         com.spire.presentation.packages.spriiga recoveredValue363 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201C_;
         if (recoveredValue363 == null) {
            com.spire.presentation.packages.spriiga recoveredValue364 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201D_;
            if (recoveredValue364 == null) {
               com.spire.presentation.packages.spriiga recoveredValue365 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
               if (recoveredValue365 == null) {
                  com.spire.presentation.packages.spriiga recoveredValue366 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue366 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue367 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue368 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue367));
                     if ((recoveredValue368 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue369 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue370 = recoveredValue369;
                        com.spire.presentation.packages.sprkrga recoveredValue373 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue370)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue373);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue374 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue375 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue374));
                        if ((recoveredValue375 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue378 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue378);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue379 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue380 = recoveredValue379;
                           com.spire.presentation.packages.sprkrga recoveredValue383 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue380)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue383);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue384 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue385 = ((com.spire.presentation.packages.spriiga)(recoveredValue384)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue386 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue387 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue385), (com.spire.presentation.packages.sprcta)(recoveredValue386));
                     com.spire.presentation.packages.sprxrja recoveredValue388 = recoveredValue387;
                     com.spire.presentation.packages.sprxrja recoveredValue389 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue390 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue388), (com.spire.presentation.packages.sprxrja)(recoveredValue389));
                     if ((recoveredValue390 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue391 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue392 = recoveredValue391;
                        com.spire.presentation.packages.sprkrga recoveredValue395 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue392)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue395);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue396 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue397 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue388), (com.spire.presentation.packages.sprxrja)(recoveredValue396));
                        if ((recoveredValue397 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue400 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue388)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue400);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue401 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue402 = recoveredValue401;
                           com.spire.presentation.packages.sprkrga recoveredValue405 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue402)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue405);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spriiga recoveredValue406 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
                  java.lang.String recoveredValue407 = ((com.spire.presentation.packages.spriiga)(recoveredValue406)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                  char recoveredValue408 = ((java.lang.String)(recoveredValue407)).charAt((int)(0));
                  char recoveredValue409 = recoveredValue408;
                  com.spire.presentation.packages.spriiga recoveredValue410 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue410 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue411 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue412 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue411));
                     if ((recoveredValue412 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue413 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue414 = recoveredValue413;
                        com.spire.presentation.packages.sprkrga recoveredValue417 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue409), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue414)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue417);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue418 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue419 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue418));
                        if ((recoveredValue419 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue422 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue409), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue422);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue423 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue424 = recoveredValue423;
                           com.spire.presentation.packages.sprkrga recoveredValue427 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue409), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue424)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue427);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue428 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue429 = ((com.spire.presentation.packages.spriiga)(recoveredValue428)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue430 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue431 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue429), (com.spire.presentation.packages.sprcta)(recoveredValue430));
                     com.spire.presentation.packages.sprxrja recoveredValue432 = recoveredValue431;
                     com.spire.presentation.packages.sprxrja recoveredValue433 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue434 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue432), (com.spire.presentation.packages.sprxrja)(recoveredValue433));
                     if ((recoveredValue434 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue435 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue436 = recoveredValue435;
                        com.spire.presentation.packages.sprkrga recoveredValue439 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue409), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue436)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue439);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue440 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue441 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue432), (com.spire.presentation.packages.sprxrja)(recoveredValue440));
                        if ((recoveredValue441 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue444 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue409), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue432)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue444);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue445 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue446 = recoveredValue445;
                           com.spire.presentation.packages.sprkrga recoveredValue449 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue409), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue446)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue449);
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spriiga recoveredValue450 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201D_;
               java.lang.String recoveredValue451 = ((com.spire.presentation.packages.spriiga)(recoveredValue450)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
               java.lang.String recoveredValue452 = recoveredValue451;
               com.spire.presentation.packages.spriiga recoveredValue453 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
               if (recoveredValue453 == null) {
                  com.spire.presentation.packages.spriiga recoveredValue454 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue454 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue455 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue456 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue455));
                     if ((recoveredValue456 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue457 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue458 = recoveredValue457;
                        com.spire.presentation.packages.sprkrga recoveredValue461 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue458)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue461);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue462 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue463 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue462));
                        if ((recoveredValue463 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue466 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue466);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue467 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue468 = recoveredValue467;
                           com.spire.presentation.packages.sprkrga recoveredValue471 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue468)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue471);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue472 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue473 = ((com.spire.presentation.packages.spriiga)(recoveredValue472)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue474 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue475 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue473), (com.spire.presentation.packages.sprcta)(recoveredValue474));
                     com.spire.presentation.packages.sprxrja recoveredValue476 = recoveredValue475;
                     com.spire.presentation.packages.sprxrja recoveredValue477 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue478 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue476), (com.spire.presentation.packages.sprxrja)(recoveredValue477));
                     if ((recoveredValue478 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue479 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue480 = recoveredValue479;
                        com.spire.presentation.packages.sprkrga recoveredValue483 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue480)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue483);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue484 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue485 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue476), (com.spire.presentation.packages.sprxrja)(recoveredValue484));
                        if ((recoveredValue485 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue488 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue476)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue488);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue489 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue490 = recoveredValue489;
                           com.spire.presentation.packages.sprkrga recoveredValue493 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue490)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue493);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spriiga recoveredValue494 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
                  java.lang.String recoveredValue495 = ((com.spire.presentation.packages.spriiga)(recoveredValue494)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                  char recoveredValue496 = ((java.lang.String)(recoveredValue495)).charAt((int)(0));
                  char recoveredValue497 = recoveredValue496;
                  com.spire.presentation.packages.spriiga recoveredValue498 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue498 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue499 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue500 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue499));
                     if ((recoveredValue500 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue501 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue502 = recoveredValue501;
                        com.spire.presentation.packages.sprkrga recoveredValue505 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)(recoveredValue497), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue502)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue505);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue506 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue507 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue506));
                        if ((recoveredValue507 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue510 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)(recoveredValue497), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue510);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue511 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue512 = recoveredValue511;
                           com.spire.presentation.packages.sprkrga recoveredValue515 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)(recoveredValue497), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue512)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue515);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue516 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue517 = ((com.spire.presentation.packages.spriiga)(recoveredValue516)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue518 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue519 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue517), (com.spire.presentation.packages.sprcta)(recoveredValue518));
                     com.spire.presentation.packages.sprxrja recoveredValue520 = recoveredValue519;
                     com.spire.presentation.packages.sprxrja recoveredValue521 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue522 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue520), (com.spire.presentation.packages.sprxrja)(recoveredValue521));
                     if ((recoveredValue522 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue523 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue524 = recoveredValue523;
                        com.spire.presentation.packages.sprkrga recoveredValue527 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)(recoveredValue497), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue524)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue527);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue528 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue529 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue520), (com.spire.presentation.packages.sprxrja)(recoveredValue528));
                        if ((recoveredValue529 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue532 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)(recoveredValue497), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue520)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue532);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue533 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue534 = recoveredValue533;
                           com.spire.presentation.packages.sprkrga recoveredValue537 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)((java.lang.String)(recoveredValue2)), (java.lang.String)(recoveredValue452), (char)(recoveredValue497), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue534)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue537);
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.spriiga recoveredValue538 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201C_;
            java.lang.String recoveredValue539 = ((com.spire.presentation.packages.spriiga)(recoveredValue538)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
            java.lang.String recoveredValue540 = recoveredValue539;
            com.spire.presentation.packages.spriiga recoveredValue541 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201D_;
            if (recoveredValue541 == null) {
               com.spire.presentation.packages.spriiga recoveredValue542 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
               if (recoveredValue542 == null) {
                  com.spire.presentation.packages.spriiga recoveredValue543 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue543 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue544 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue545 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue544));
                     if ((recoveredValue545 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue546 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue547 = recoveredValue546;
                        com.spire.presentation.packages.sprkrga recoveredValue550 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue547)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue550);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue551 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue552 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue551));
                        if ((recoveredValue552 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue555 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue555);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue556 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue557 = recoveredValue556;
                           com.spire.presentation.packages.sprkrga recoveredValue560 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue557)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue560);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue561 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue562 = ((com.spire.presentation.packages.spriiga)(recoveredValue561)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue563 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue564 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue562), (com.spire.presentation.packages.sprcta)(recoveredValue563));
                     com.spire.presentation.packages.sprxrja recoveredValue565 = recoveredValue564;
                     com.spire.presentation.packages.sprxrja recoveredValue566 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue567 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue565), (com.spire.presentation.packages.sprxrja)(recoveredValue566));
                     if ((recoveredValue567 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue568 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue569 = recoveredValue568;
                        com.spire.presentation.packages.sprkrga recoveredValue572 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue569)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue572);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue573 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue574 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue565), (com.spire.presentation.packages.sprxrja)(recoveredValue573));
                        if ((recoveredValue574 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue577 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue565)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue577);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue578 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue579 = recoveredValue578;
                           com.spire.presentation.packages.sprkrga recoveredValue582 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue579)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue582);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spriiga recoveredValue583 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
                  java.lang.String recoveredValue584 = ((com.spire.presentation.packages.spriiga)(recoveredValue583)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                  char recoveredValue585 = ((java.lang.String)(recoveredValue584)).charAt((int)(0));
                  char recoveredValue586 = recoveredValue585;
                  com.spire.presentation.packages.spriiga recoveredValue587 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue587 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue588 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue589 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue588));
                     if ((recoveredValue589 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue590 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue591 = recoveredValue590;
                        com.spire.presentation.packages.sprkrga recoveredValue594 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue586), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue591)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue594);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue595 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue596 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue595));
                        if ((recoveredValue596 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue599 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue586), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue599);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue600 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue601 = recoveredValue600;
                           com.spire.presentation.packages.sprkrga recoveredValue604 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue586), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue601)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue604);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue605 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue606 = ((com.spire.presentation.packages.spriiga)(recoveredValue605)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue607 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue608 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue606), (com.spire.presentation.packages.sprcta)(recoveredValue607));
                     com.spire.presentation.packages.sprxrja recoveredValue609 = recoveredValue608;
                     com.spire.presentation.packages.sprxrja recoveredValue610 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue611 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue609), (com.spire.presentation.packages.sprxrja)(recoveredValue610));
                     if ((recoveredValue611 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue612 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue613 = recoveredValue612;
                        com.spire.presentation.packages.sprkrga recoveredValue616 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue586), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue613)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue616);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue617 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue618 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue609), (com.spire.presentation.packages.sprxrja)(recoveredValue617));
                        if ((recoveredValue618 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue621 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue586), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue609)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue621);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue622 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue623 = recoveredValue622;
                           com.spire.presentation.packages.sprkrga recoveredValue626 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)((java.lang.String)(recoveredValue3)), (char)(recoveredValue586), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue623)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue626);
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spriiga recoveredValue627 = ((com.spire.presentation.packages.sprekga)(this)).spr_u201D_;
               java.lang.String recoveredValue628 = ((com.spire.presentation.packages.spriiga)(recoveredValue627)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
               java.lang.String recoveredValue629 = recoveredValue628;
               com.spire.presentation.packages.spriiga recoveredValue630 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
               if (recoveredValue630 == null) {
                  com.spire.presentation.packages.spriiga recoveredValue631 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue631 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue632 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue633 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue632));
                     if ((recoveredValue633 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue634 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue635 = recoveredValue634;
                        com.spire.presentation.packages.sprkrga recoveredValue638 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue635)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue638);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue639 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue640 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue639));
                        if ((recoveredValue640 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue643 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue643);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue644 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue645 = recoveredValue644;
                           com.spire.presentation.packages.sprkrga recoveredValue648 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue645)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue648);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue649 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue650 = ((com.spire.presentation.packages.spriiga)(recoveredValue649)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue651 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue652 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue650), (com.spire.presentation.packages.sprcta)(recoveredValue651));
                     com.spire.presentation.packages.sprxrja recoveredValue653 = recoveredValue652;
                     com.spire.presentation.packages.sprxrja recoveredValue654 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue655 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue653), (com.spire.presentation.packages.sprxrja)(recoveredValue654));
                     if ((recoveredValue655 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue656 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue657 = recoveredValue656;
                        com.spire.presentation.packages.sprkrga recoveredValue660 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue657)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue660);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue661 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue662 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue653), (com.spire.presentation.packages.sprxrja)(recoveredValue661));
                        if ((recoveredValue662 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue665 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue653)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue665);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue666 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue667 = recoveredValue666;
                           com.spire.presentation.packages.sprkrga recoveredValue670 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)((char)(recoveredValue4)), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue667)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue670);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spriiga recoveredValue671 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2019_;
                  java.lang.String recoveredValue672 = ((com.spire.presentation.packages.spriiga)(recoveredValue671)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                  char recoveredValue673 = ((java.lang.String)(recoveredValue672)).charAt((int)(0));
                  char recoveredValue674 = recoveredValue673;
                  com.spire.presentation.packages.spriiga recoveredValue675 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                  if (recoveredValue675 == null) {
                     com.spire.presentation.packages.sprxrja recoveredValue676 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue677 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue676));
                     if ((recoveredValue677 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue678 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue679 = recoveredValue678;
                        com.spire.presentation.packages.sprkrga recoveredValue682 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)(recoveredValue674), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue679)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue682);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue683 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue684 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6), (com.spire.presentation.packages.sprxrja)(recoveredValue683));
                        if ((recoveredValue684 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue687 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)(recoveredValue674), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue6)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue687);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue688 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue689 = recoveredValue688;
                           com.spire.presentation.packages.sprkrga recoveredValue692 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)(recoveredValue674), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue689)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue692);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.spriiga recoveredValue693 = ((com.spire.presentation.packages.sprekga)(this)).spr_u203C_;
                     java.lang.String recoveredValue694 = ((com.spire.presentation.packages.spriiga)(recoveredValue693)).spr_u252E__u203B__uFEFF__u2014_((com.spire.presentation.packages.sprhnga)(arg0));
                     com.spire.presentation.packages.sprvfja recoveredValue695 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     com.spire.presentation.packages.sprxrja recoveredValue696 = com.spire.presentation.packages.sprxrja.spr_u258C__u215A_((java.lang.String)(recoveredValue694), (com.spire.presentation.packages.sprcta)(recoveredValue695));
                     com.spire.presentation.packages.sprxrja recoveredValue697 = recoveredValue696;
                     com.spire.presentation.packages.sprxrja recoveredValue698 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(2147483647));
                     boolean recoveredValue699 = com.spire.presentation.packages.sprxrja.spr_u2581__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue697), (com.spire.presentation.packages.sprxrja)(recoveredValue698));
                     if ((recoveredValue699 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprxrja recoveredValue700 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                        com.spire.presentation.packages.sprxrja recoveredValue701 = recoveredValue700;
                        com.spire.presentation.packages.sprkrga recoveredValue704 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)(recoveredValue674), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue701)))));
                        return (com.spire.presentation.packages.sprkrga)(recoveredValue704);
                     } else {
                        com.spire.presentation.packages.sprxrja recoveredValue705 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(1));
                        boolean recoveredValue706 = com.spire.presentation.packages.sprxrja.spr_u25A4__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue697), (com.spire.presentation.packages.sprxrja)(recoveredValue705));
                        if ((recoveredValue706 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprkrga recoveredValue709 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)(recoveredValue674), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue697)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue709);
                        } else {
                           com.spire.presentation.packages.sprxrja recoveredValue710 = com.spire.presentation.packages.sprxrja.spr_u2589__u2440__uFEFF__u2014_((int)(0));
                           com.spire.presentation.packages.sprxrja recoveredValue711 = recoveredValue710;
                           com.spire.presentation.packages.sprkrga recoveredValue714 = new com.spire.presentation.packages.sprkrga((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue540), (java.lang.String)(recoveredValue629), (char)(recoveredValue674), (int)((com.spire.presentation.packages.sprxrja.spr_u2582__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprxrja)(recoveredValue711)))));
                           return (com.spire.presentation.packages.sprkrga)(recoveredValue714);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int[] spr_u254B__u203C__uFEFF__u2014_(com.spire.presentation.packages.sprhnga arg0) {
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzzga recoveredValue3 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
      com.spire.presentation.packages.sprzzga recoveredValue4 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u2013_();
      com.spire.presentation.packages.sprzzga recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = this.spr_u2527__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue5), (com.spire.presentation.packages.sprhnga)(arg0));
         if ((recoveredValue9 ? 1 : 0) == 0) {
            boolean recoveredValue10 = this.spr_u2554__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue5), (com.spire.presentation.packages.sprhnga)(arg0));
            if ((recoveredValue10 ? 1 : 0) == 0) {
               boolean recoveredValue11 = ((com.spire.presentation.packages.sprzzga)(recoveredValue5)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
               if ((recoveredValue11 ? 1 : 0) != 0) {
                  int recoveredValue12 = (int)(recoveredValue7);
                  recoveredValue7 = recoveredValue12;
                  continue looprecoveredValue8;
               } else {
                  if (recoveredValue7 != 0) {
                     int recoveredValue13 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).size();
                     int[] recoveredValue14 = new int[recoveredValue13];
                     int[] recoveredValue15 = recoveredValue14;
                     int recoveredValue16 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).size();
                     int recoveredValue17 = recoveredValue16;
                     int recoveredValue18 = 0;
                     int recoveredValue19 = (int)(recoveredValue17);
                     int recoveredValue20 = (int)(recoveredValue18);
                     int recoveredValue21 = (int)(0);
                     looprecoveredValue22: while (true) {
                        int recoveredValue23 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).size();
                        if (recoveredValue21 >= recoveredValue23) {
                           return (int[])(recoveredValue15);
                        } else {
                           int recoveredValue24 = recoveredValue19 + (-1);
                           java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u232C__u00A9_((int)(recoveredValue20));
                           java.lang.Integer recoveredValue26 = (java.lang.Integer)((java.lang.Object)(recoveredValue25));
                           int recoveredValue27 = ((java.lang.Integer)(recoveredValue26)).intValue();
                           int recoveredValue28 = recoveredValue20 + (1);
                           recoveredValue15[recoveredValue24] = recoveredValue27;
                           int recoveredValue29 = (int)(recoveredValue24);
                           int recoveredValue30 = (int)(recoveredValue28);
                           int recoveredValue31 = (int)(recoveredValue28);
                           recoveredValue19 = recoveredValue29;
                           recoveredValue20 = recoveredValue30;
                           recoveredValue21 = recoveredValue31;
                           continue looprecoveredValue22;
                        }
                     }
                  } else {
                     int[] recoveredValue32 = new int[0];
                     return (int[])(recoveredValue32);
                  }
               }
            } else {
               int recoveredValue33 = 1;
               looprecoveredValue34: while (true) {
                  int recoveredValue35 = (int)(recoveredValue33);
                  com.spire.presentation.packages.sprzzga recoveredValue36 = (com.spire.presentation.packages.sprzzga)(recoveredValue5);
                  looprecoveredValue37: while (true) {
                     boolean recoveredValue38 = ((com.spire.presentation.packages.sprzzga)(recoveredValue36)).spr_u25A2__u06E9__uFEFF__u2014_();
                     if ((recoveredValue38 ? 1 : 0) == 0) {
                        java.lang.Integer recoveredValue39 = java.lang.Integer.valueOf((int)(recoveredValue35));
                        int recoveredValue40 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue39));
                        boolean recoveredValue41 = ((com.spire.presentation.packages.sprzzga)(recoveredValue5)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                        if ((recoveredValue41 ? 1 : 0) != 0) {
                           int recoveredValue42 = (int)(recoveredValue7);
                           recoveredValue7 = recoveredValue42;
                           continue looprecoveredValue8;
                        } else {
                           if (recoveredValue7 != 0) {
                              int recoveredValue43 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).size();
                              int[] recoveredValue44 = new int[recoveredValue43];
                              int[] recoveredValue45 = recoveredValue44;
                              int recoveredValue46 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).size();
                              int recoveredValue47 = recoveredValue46;
                              int recoveredValue48 = 0;
                              int recoveredValue49 = (int)(recoveredValue47);
                              int recoveredValue50 = (int)(recoveredValue48);
                              int recoveredValue51 = (int)(0);
                              looprecoveredValue52: while (true) {
                                 int recoveredValue53 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).size();
                                 if (recoveredValue51 >= recoveredValue53) {
                                    return (int[])(recoveredValue45);
                                 } else {
                                    int recoveredValue54 = recoveredValue49 + (-1);
                                    java.lang.Object recoveredValue55 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u232C__u00A9_((int)(recoveredValue50));
                                    java.lang.Integer recoveredValue56 = (java.lang.Integer)((java.lang.Object)(recoveredValue55));
                                    int recoveredValue57 = ((java.lang.Integer)(recoveredValue56)).intValue();
                                    int recoveredValue58 = recoveredValue50 + (1);
                                    recoveredValue45[recoveredValue54] = recoveredValue57;
                                    int recoveredValue59 = (int)(recoveredValue54);
                                    int recoveredValue60 = (int)(recoveredValue58);
                                    int recoveredValue61 = (int)(recoveredValue58);
                                    recoveredValue49 = recoveredValue59;
                                    recoveredValue50 = recoveredValue60;
                                    recoveredValue51 = recoveredValue61;
                                    continue looprecoveredValue52;
                                 }
                              }
                           } else {
                              int[] recoveredValue62 = new int[0];
                              return (int[])(recoveredValue62);
                           }
                        }
                     } else {
                        boolean recoveredValue63 = this.spr_u2554__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue5), (com.spire.presentation.packages.sprhnga)(arg0));
                        if ((recoveredValue63 ? 1 : 0) == 0) {
                           continue looprecoveredValue34;
                        } else {
                           int recoveredValue64 = recoveredValue35 + (1);
                           int recoveredValue65 = (int)(recoveredValue64);
                           com.spire.presentation.packages.sprzzga recoveredValue66 = (com.spire.presentation.packages.sprzzga)(recoveredValue5);
                           recoveredValue35 = recoveredValue65;
                           recoveredValue36 = recoveredValue66;
                           continue looprecoveredValue37;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue67 = 1;
            if (1 != 0) {
               int recoveredValue68 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).size();
               int[] recoveredValue69 = new int[recoveredValue68];
               int[] recoveredValue70 = recoveredValue69;
               int recoveredValue71 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).size();
               int recoveredValue72 = recoveredValue71;
               int recoveredValue73 = 0;
               int recoveredValue74 = (int)(recoveredValue72);
               int recoveredValue75 = (int)(recoveredValue73);
               int recoveredValue76 = (int)(0);
               looprecoveredValue77: while (true) {
                  int recoveredValue78 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).size();
                  if (recoveredValue76 >= recoveredValue78) {
                     return (int[])(recoveredValue70);
                  } else {
                     int recoveredValue79 = recoveredValue74 + (-1);
                     java.lang.Object recoveredValue80 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2)).spr_u232C__u00A9_((int)(recoveredValue75));
                     java.lang.Integer recoveredValue81 = (java.lang.Integer)((java.lang.Object)(recoveredValue80));
                     int recoveredValue82 = ((java.lang.Integer)(recoveredValue81)).intValue();
                     int recoveredValue83 = recoveredValue75 + (1);
                     recoveredValue70[recoveredValue79] = recoveredValue82;
                     int recoveredValue84 = (int)(recoveredValue79);
                     int recoveredValue85 = (int)(recoveredValue83);
                     int recoveredValue86 = (int)(recoveredValue83);
                     recoveredValue74 = recoveredValue84;
                     recoveredValue75 = recoveredValue85;
                     recoveredValue76 = recoveredValue86;
                     continue looprecoveredValue77;
                  }
               }
            } else {
               int[] recoveredValue87 = new int[0];
               return (int[])(recoveredValue87);
            }
         }
      }
   }

   private int spr_u2540__u203C__uFEFF__u2014_(com.spire.presentation.packages.sprhnga arg0) {
      com.spire.presentation.packages.sprzzga recoveredValue0 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
      com.spire.presentation.packages.sprzzga recoveredValue1 = ((com.spire.presentation.packages.sprzzga)(recoveredValue0)).spr_u322E__u20DE__u2013_();
      com.spire.presentation.packages.sprzzga recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = this.spr_u2554__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue2), (com.spire.presentation.packages.sprhnga)(arg0));
         if ((recoveredValue4 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprbtga recoveredValue5 = ((com.spire.presentation.packages.sprekga)(this)).spr_u00A9_;
            if (recoveredValue5 == null) {
               int recoveredValue6 = 1;
               looprecoveredValue7: while (true) {
                  int recoveredValue8 = (int)(recoveredValue6);
                  com.spire.presentation.packages.sprzzga recoveredValue9 = (com.spire.presentation.packages.sprzzga)(recoveredValue2);
                  looprecoveredValue10: while (true) {
                     boolean recoveredValue11 = ((com.spire.presentation.packages.sprzzga)(recoveredValue9)).spr_u25A2__u06E9__uFEFF__u2014_();
                     if ((recoveredValue11 ? 1 : 0) == 0) {
                        return (int)(recoveredValue8);
                     } else {
                        boolean recoveredValue12 = this.spr_u2554__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue2), (com.spire.presentation.packages.sprhnga)(arg0));
                        if ((recoveredValue12 ? 1 : 0) == 0) {
                           continue looprecoveredValue7;
                        } else {
                           int recoveredValue13 = recoveredValue8 + (1);
                           int recoveredValue14 = (int)(recoveredValue13);
                           com.spire.presentation.packages.sprzzga recoveredValue15 = (com.spire.presentation.packages.sprzzga)(recoveredValue2);
                           recoveredValue8 = recoveredValue14;
                           recoveredValue9 = recoveredValue15;
                           continue looprecoveredValue10;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprzzga recoveredValue16 = ((com.spire.presentation.packages.sprzzga)(recoveredValue2)).spr_u322E__u20DE__u2013_();
               com.spire.presentation.packages.sprzzga recoveredValue17 = recoveredValue16;
               boolean recoveredValue18 = this.spr_u2527__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue17), (com.spire.presentation.packages.sprhnga)(arg0));
               if ((recoveredValue18 ? 1 : 0) == 0) {
                  int recoveredValue19 = 0;
                  looprecoveredValue20: while (true) {
                     boolean recoveredValue21 = ((com.spire.presentation.packages.sprzzga)(recoveredValue17)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                     if ((recoveredValue21 ? 1 : 0) == 0) {
                        if (recoveredValue19 != 0) {
                           int recoveredValue22 = 1;
                           looprecoveredValue23: while (true) {
                              int recoveredValue24 = (int)(recoveredValue22);
                              com.spire.presentation.packages.sprzzga recoveredValue25 = (com.spire.presentation.packages.sprzzga)(recoveredValue2);
                              looprecoveredValue26: while (true) {
                                 boolean recoveredValue27 = ((com.spire.presentation.packages.sprzzga)(recoveredValue25)).spr_u25A2__u06E9__uFEFF__u2014_();
                                 if ((recoveredValue27 ? 1 : 0) == 0) {
                                    return (int)(recoveredValue24);
                                 } else {
                                    boolean recoveredValue28 = this.spr_u2554__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue2), (com.spire.presentation.packages.sprhnga)(arg0));
                                    if ((recoveredValue28 ? 1 : 0) == 0) {
                                       continue looprecoveredValue23;
                                    } else {
                                       int recoveredValue29 = recoveredValue24 + (1);
                                       int recoveredValue30 = (int)(recoveredValue29);
                                       com.spire.presentation.packages.sprzzga recoveredValue31 = (com.spire.presentation.packages.sprzzga)(recoveredValue2);
                                       recoveredValue24 = recoveredValue30;
                                       recoveredValue25 = recoveredValue31;
                                       continue looprecoveredValue26;
                                    }
                                 }
                              }
                           }
                        } else {
                           return (int)(0);
                        }
                     } else {
                        boolean recoveredValue32 = this.spr_u2527__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue17), (com.spire.presentation.packages.sprhnga)(arg0));
                        if ((recoveredValue32 ? 1 : 0) == 0) {
                           continue looprecoveredValue20;
                        } else {
                           int recoveredValue33 = 1;
                           if (1 != 0) {
                              int recoveredValue34 = 1;
                              looprecoveredValue35: while (true) {
                                 int recoveredValue36 = (int)(recoveredValue34);
                                 com.spire.presentation.packages.sprzzga recoveredValue37 = (com.spire.presentation.packages.sprzzga)(recoveredValue2);
                                 looprecoveredValue38: while (true) {
                                    boolean recoveredValue39 = ((com.spire.presentation.packages.sprzzga)(recoveredValue37)).spr_u25A2__u06E9__uFEFF__u2014_();
                                    if ((recoveredValue39 ? 1 : 0) == 0) {
                                       return (int)(recoveredValue36);
                                    } else {
                                       boolean recoveredValue40 = this.spr_u2554__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue2), (com.spire.presentation.packages.sprhnga)(arg0));
                                       if ((recoveredValue40 ? 1 : 0) == 0) {
                                          continue looprecoveredValue35;
                                       } else {
                                          int recoveredValue41 = recoveredValue36 + (1);
                                          int recoveredValue42 = (int)(recoveredValue41);
                                          com.spire.presentation.packages.sprzzga recoveredValue43 = (com.spire.presentation.packages.sprzzga)(recoveredValue2);
                                          recoveredValue36 = recoveredValue42;
                                          recoveredValue37 = recoveredValue43;
                                          continue looprecoveredValue38;
                                       }
                                    }
                                 }
                              }
                           } else {
                              return (int)(0);
                           }
                        }
                     }
                  }
               } else {
                  return (int)(0);
               }
            }
         } else {
            com.spire.presentation.packages.sprbtga recoveredValue44 = ((com.spire.presentation.packages.sprekga)(this)).spr_u00A9_;
            if (recoveredValue44 == null) {
               boolean recoveredValue45 = ((com.spire.presentation.packages.sprzzga)(recoveredValue2)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
               if ((recoveredValue45 ? 1 : 0) != 0) {
                  continue looprecoveredValue3;
               } else {
                  return (int)(0);
               }
            } else {
               boolean recoveredValue46 = this.spr_u2527__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue2), (com.spire.presentation.packages.sprhnga)(arg0));
               if ((recoveredValue46 ? 1 : 0) == 0) {
                  boolean recoveredValue47 = ((com.spire.presentation.packages.sprzzga)(recoveredValue2)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                  if ((recoveredValue47 ? 1 : 0) != 0) {
                     continue looprecoveredValue3;
                  } else {
                     return (int)(0);
                  }
               } else {
                  return (int)(0);
               }
            }
         }
      }
   }

   private boolean spr_u2554__u203C__uFEFF__u2014_(com.spire.presentation.packages.sprzzga arg0, com.spire.presentation.packages.sprhnga arg1) {
      com.spire.presentation.packages.sprbtga recoveredValue0 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2031_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprbtga recoveredValue1 = ((com.spire.presentation.packages.sprekga)(this)).spr_u2031_;
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprhnga)(arg1)).spr_u253B__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprbtga)(recoveredValue1), (com.spire.presentation.packages.sprzzga)(arg0));
         return recoveredValue2;
      } else {
         int recoveredValue3 = ((com.spire.presentation.packages.sprzzga)(arg0)).spr_u2586__u2122_();
         com.spire.presentation.packages.sprzzga recoveredValue4 = ((com.spire.presentation.packages.sprhnga)(arg1)).spr_u2541__u203B__uFEFF__u2014_();
         int recoveredValue5 = ((com.spire.presentation.packages.sprzzga)(recoveredValue4)).spr_u2586__u2122_();
         if (recoveredValue3 != recoveredValue5) {
            return ((0 & 1) != 0);
         } else {
            java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprzzga)(arg0)).spr_u25A7__u253B_();
            com.spire.presentation.packages.sprzzga recoveredValue7 = ((com.spire.presentation.packages.sprhnga)(arg1)).spr_u2541__u203B__uFEFF__u2014_();
            java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprzzga)(recoveredValue7)).spr_u25A7__u253B_();
            boolean recoveredValue9 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue8));
            if ((recoveredValue9 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprzzga)(arg0)).spr_u25A0__u250E_();
               com.spire.presentation.packages.sprzzga recoveredValue11 = ((com.spire.presentation.packages.sprhnga)(arg1)).spr_u2541__u203B__uFEFF__u2014_();
               java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprzzga)(recoveredValue11)).spr_u25A0__u250E_();
               boolean recoveredValue13 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue10), (java.lang.String)(recoveredValue12));
               if ((recoveredValue13 ? 1 : 0) == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private boolean spr_u2527__u203C__uFEFF__u2014_(com.spire.presentation.packages.sprzzga arg0, com.spire.presentation.packages.sprhnga arg1) {
      com.spire.presentation.packages.sprbtga recoveredValue0 = ((com.spire.presentation.packages.sprekga)(this)).spr_u00A9_;
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprbtga recoveredValue1 = ((com.spire.presentation.packages.sprekga)(this)).spr_u00A9_;
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprhnga)(arg1)).spr_u253B__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprbtga)(recoveredValue1), (com.spire.presentation.packages.sprzzga)(arg0));
         return recoveredValue2;
      } else {
         int recoveredValue3 = ((com.spire.presentation.packages.sprzzga)(arg0)).spr_u2586__u2122_();
         if (recoveredValue3 != 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private int spr_u2551__u203C__uFEFF__u2014_(com.spire.presentation.packages.sprhnga arg0) {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprzzga recoveredValue1 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
      com.spire.presentation.packages.sprzzga recoveredValue2 = ((com.spire.presentation.packages.sprzzga)(recoveredValue1)).spr_u322E__u20DE__u2013_();
      com.spire.presentation.packages.sprzzga recoveredValue3 = recoveredValue2;
      ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252B__u06E9__uFEFF__u2014_();
      com.spire.presentation.packages.sprbtga recoveredValue4 = ((com.spire.presentation.packages.sprekga)(this)).spr_u00A9_;
      if (recoveredValue4 != null) {
         int recoveredValue5 = 0;
         int recoveredValue6 = (int)(recoveredValue0);
         int recoveredValue7 = (int)(recoveredValue5);
         looprecoveredValue8: while (true) {
            com.spire.presentation.packages.sprbtga recoveredValue9 = ((com.spire.presentation.packages.sprekga)(this)).spr_u00A9_;
            if (recoveredValue9 == null) {
               if (recoveredValue7 == 0) {
                  com.spire.presentation.packages.sprzzga recoveredValue10 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                  boolean recoveredValue11 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue10));
                  if (!((recoveredValue11 ? 1 : 0) == 0)) {
                     return (int)(recoveredValue6);
                  }
                  boolean recoveredValue12 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                  if ((recoveredValue12 ? 1 : 0) != 0) {
                     int recoveredValue13 = (int)(recoveredValue6);
                     int recoveredValue14 = (int)(recoveredValue7);
                     recoveredValue6 = recoveredValue13;
                     recoveredValue7 = recoveredValue14;
                     continue looprecoveredValue8;
                  } else {
                     looprecoveredValue15: while (true) {
                        boolean recoveredValue16 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                        if ((recoveredValue16 ? 1 : 0) != 0) {
                           int recoveredValue17 = (int)(recoveredValue6);
                           int recoveredValue18 = (int)(recoveredValue7);
                           recoveredValue6 = recoveredValue17;
                           recoveredValue7 = recoveredValue18;
                           continue looprecoveredValue8;
                        } else {
                           boolean recoveredValue19 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                           if ((recoveredValue19 ? 1 : 0) != 0) {
                              continue looprecoveredValue15;
                           } else {
                              return (int)(0);
                           }
                        }
                     }
                  }
               } else {
                  boolean recoveredValue20 = this.spr_u2554__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue3), (com.spire.presentation.packages.sprhnga)(arg0));
                  if ((recoveredValue20 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprzzga recoveredValue21 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                     boolean recoveredValue22 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue21));
                     if (!((recoveredValue22 ? 1 : 0) == 0)) {
                        return (int)(recoveredValue6);
                     }
                     boolean recoveredValue23 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                     if ((recoveredValue23 ? 1 : 0) != 0) {
                        int recoveredValue24 = (int)(recoveredValue6);
                        int recoveredValue25 = (int)(recoveredValue7);
                        recoveredValue6 = recoveredValue24;
                        recoveredValue7 = recoveredValue25;
                        continue looprecoveredValue8;
                     } else {
                        looprecoveredValue26: while (true) {
                           boolean recoveredValue27 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                           if ((recoveredValue27 ? 1 : 0) != 0) {
                              int recoveredValue28 = (int)(recoveredValue6);
                              int recoveredValue29 = (int)(recoveredValue7);
                              recoveredValue6 = recoveredValue28;
                              recoveredValue7 = recoveredValue29;
                              continue looprecoveredValue8;
                           } else {
                              boolean recoveredValue30 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                              if ((recoveredValue30 ? 1 : 0) != 0) {
                                 continue looprecoveredValue26;
                              } else {
                                 return (int)(0);
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue31 = recoveredValue6 + (1);
                     com.spire.presentation.packages.sprzzga recoveredValue32 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                     boolean recoveredValue33 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue32));
                     if (!((recoveredValue33 ? 1 : 0) == 0)) {
                        return (int)(recoveredValue31);
                     }
                     boolean recoveredValue34 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                     if ((recoveredValue34 ? 1 : 0) != 0) {
                        int recoveredValue35 = (int)(recoveredValue31);
                        int recoveredValue36 = (int)(recoveredValue7);
                        recoveredValue6 = recoveredValue35;
                        recoveredValue7 = recoveredValue36;
                        continue looprecoveredValue8;
                     } else {
                        looprecoveredValue37: while (true) {
                           boolean recoveredValue38 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                           if ((recoveredValue38 ? 1 : 0) != 0) {
                              int recoveredValue39 = (int)(recoveredValue31);
                              int recoveredValue40 = (int)(recoveredValue7);
                              recoveredValue6 = recoveredValue39;
                              recoveredValue7 = recoveredValue40;
                              continue looprecoveredValue8;
                           } else {
                              boolean recoveredValue41 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                              if ((recoveredValue41 ? 1 : 0) != 0) {
                                 continue looprecoveredValue37;
                              } else {
                                 return (int)(0);
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               boolean recoveredValue42 = this.spr_u2527__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue3), (com.spire.presentation.packages.sprhnga)(arg0));
               if ((recoveredValue42 ? 1 : 0) == 0) {
                  if (recoveredValue7 == 0) {
                     com.spire.presentation.packages.sprzzga recoveredValue43 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                     boolean recoveredValue44 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue43));
                     if (!((recoveredValue44 ? 1 : 0) == 0)) {
                        return (int)(recoveredValue6);
                     }
                     boolean recoveredValue45 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                     if ((recoveredValue45 ? 1 : 0) != 0) {
                        int recoveredValue46 = (int)(recoveredValue6);
                        int recoveredValue47 = (int)(recoveredValue7);
                        recoveredValue6 = recoveredValue46;
                        recoveredValue7 = recoveredValue47;
                        continue looprecoveredValue8;
                     } else {
                        looprecoveredValue48: while (true) {
                           boolean recoveredValue49 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                           if ((recoveredValue49 ? 1 : 0) != 0) {
                              int recoveredValue50 = (int)(recoveredValue6);
                              int recoveredValue51 = (int)(recoveredValue7);
                              recoveredValue6 = recoveredValue50;
                              recoveredValue7 = recoveredValue51;
                              continue looprecoveredValue8;
                           } else {
                              boolean recoveredValue52 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                              if ((recoveredValue52 ? 1 : 0) != 0) {
                                 continue looprecoveredValue48;
                              } else {
                                 return (int)(0);
                              }
                           }
                        }
                     }
                  } else {
                     boolean recoveredValue53 = this.spr_u2554__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue3), (com.spire.presentation.packages.sprhnga)(arg0));
                     if ((recoveredValue53 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzzga recoveredValue54 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                        boolean recoveredValue55 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue54));
                        if (!((recoveredValue55 ? 1 : 0) == 0)) {
                           return (int)(recoveredValue6);
                        }
                        boolean recoveredValue56 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                        if ((recoveredValue56 ? 1 : 0) != 0) {
                           int recoveredValue57 = (int)(recoveredValue6);
                           int recoveredValue58 = (int)(recoveredValue7);
                           recoveredValue6 = recoveredValue57;
                           recoveredValue7 = recoveredValue58;
                           continue looprecoveredValue8;
                        } else {
                           looprecoveredValue59: while (true) {
                              boolean recoveredValue60 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                              if ((recoveredValue60 ? 1 : 0) != 0) {
                                 int recoveredValue61 = (int)(recoveredValue6);
                                 int recoveredValue62 = (int)(recoveredValue7);
                                 recoveredValue6 = recoveredValue61;
                                 recoveredValue7 = recoveredValue62;
                                 continue looprecoveredValue8;
                              } else {
                                 boolean recoveredValue63 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                                 if ((recoveredValue63 ? 1 : 0) != 0) {
                                    continue looprecoveredValue59;
                                 } else {
                                    return (int)(0);
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue64 = recoveredValue6 + (1);
                        com.spire.presentation.packages.sprzzga recoveredValue65 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                        boolean recoveredValue66 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue65));
                        if (!((recoveredValue66 ? 1 : 0) == 0)) {
                           return (int)(recoveredValue64);
                        }
                        boolean recoveredValue67 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                        if ((recoveredValue67 ? 1 : 0) != 0) {
                           int recoveredValue68 = (int)(recoveredValue64);
                           int recoveredValue69 = (int)(recoveredValue7);
                           recoveredValue6 = recoveredValue68;
                           recoveredValue7 = recoveredValue69;
                           continue looprecoveredValue8;
                        } else {
                           looprecoveredValue70: while (true) {
                              boolean recoveredValue71 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                              if ((recoveredValue71 ? 1 : 0) != 0) {
                                 int recoveredValue72 = (int)(recoveredValue64);
                                 int recoveredValue73 = (int)(recoveredValue7);
                                 recoveredValue6 = recoveredValue72;
                                 recoveredValue7 = recoveredValue73;
                                 continue looprecoveredValue8;
                              } else {
                                 boolean recoveredValue74 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                                 if ((recoveredValue74 ? 1 : 0) != 0) {
                                    continue looprecoveredValue70;
                                 } else {
                                    return (int)(0);
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue75 = 1;
                  int recoveredValue76 = 0;
                  com.spire.presentation.packages.sprzzga recoveredValue77 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                  boolean recoveredValue78 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue77));
                  if (!((recoveredValue78 ? 1 : 0) == 0)) {
                     return (int)(recoveredValue76);
                  }
                  boolean recoveredValue79 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                  if ((recoveredValue79 ? 1 : 0) != 0) {
                     int recoveredValue80 = (int)(recoveredValue76);
                     int recoveredValue81 = (int)(recoveredValue75);
                     recoveredValue6 = recoveredValue80;
                     recoveredValue7 = recoveredValue81;
                     continue looprecoveredValue8;
                  } else {
                     looprecoveredValue82: while (true) {
                        boolean recoveredValue83 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                        if ((recoveredValue83 ? 1 : 0) != 0) {
                           int recoveredValue84 = (int)(recoveredValue76);
                           int recoveredValue85 = (int)(recoveredValue75);
                           recoveredValue6 = recoveredValue84;
                           recoveredValue7 = recoveredValue85;
                           continue looprecoveredValue8;
                        } else {
                           boolean recoveredValue86 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                           if ((recoveredValue86 ? 1 : 0) != 0) {
                              continue looprecoveredValue82;
                           } else {
                              return (int)(0);
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue87 = 1;
         int recoveredValue88 = (int)(recoveredValue0);
         int recoveredValue89 = (int)(recoveredValue87);
         looprecoveredValue90: while (true) {
            com.spire.presentation.packages.sprbtga recoveredValue91 = ((com.spire.presentation.packages.sprekga)(this)).spr_u00A9_;
            if (recoveredValue91 == null) {
               if (recoveredValue89 == 0) {
                  com.spire.presentation.packages.sprzzga recoveredValue92 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                  boolean recoveredValue93 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue92));
                  if (!((recoveredValue93 ? 1 : 0) == 0)) {
                     return (int)(recoveredValue88);
                  }
                  boolean recoveredValue94 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                  if ((recoveredValue94 ? 1 : 0) != 0) {
                     int recoveredValue95 = (int)(recoveredValue88);
                     int recoveredValue96 = (int)(recoveredValue89);
                     recoveredValue88 = recoveredValue95;
                     recoveredValue89 = recoveredValue96;
                     continue looprecoveredValue90;
                  } else {
                     looprecoveredValue97: while (true) {
                        boolean recoveredValue98 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                        if ((recoveredValue98 ? 1 : 0) != 0) {
                           int recoveredValue99 = (int)(recoveredValue88);
                           int recoveredValue100 = (int)(recoveredValue89);
                           recoveredValue88 = recoveredValue99;
                           recoveredValue89 = recoveredValue100;
                           continue looprecoveredValue90;
                        } else {
                           boolean recoveredValue101 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                           if ((recoveredValue101 ? 1 : 0) != 0) {
                              continue looprecoveredValue97;
                           } else {
                              return (int)(0);
                           }
                        }
                     }
                  }
               } else {
                  boolean recoveredValue102 = this.spr_u2554__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue3), (com.spire.presentation.packages.sprhnga)(arg0));
                  if ((recoveredValue102 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprzzga recoveredValue103 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                     boolean recoveredValue104 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue103));
                     if (!((recoveredValue104 ? 1 : 0) == 0)) {
                        return (int)(recoveredValue88);
                     }
                     boolean recoveredValue105 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                     if ((recoveredValue105 ? 1 : 0) != 0) {
                        int recoveredValue106 = (int)(recoveredValue88);
                        int recoveredValue107 = (int)(recoveredValue89);
                        recoveredValue88 = recoveredValue106;
                        recoveredValue89 = recoveredValue107;
                        continue looprecoveredValue90;
                     } else {
                        looprecoveredValue108: while (true) {
                           boolean recoveredValue109 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                           if ((recoveredValue109 ? 1 : 0) != 0) {
                              int recoveredValue110 = (int)(recoveredValue88);
                              int recoveredValue111 = (int)(recoveredValue89);
                              recoveredValue88 = recoveredValue110;
                              recoveredValue89 = recoveredValue111;
                              continue looprecoveredValue90;
                           } else {
                              boolean recoveredValue112 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                              if ((recoveredValue112 ? 1 : 0) != 0) {
                                 continue looprecoveredValue108;
                              } else {
                                 return (int)(0);
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue113 = recoveredValue88 + (1);
                     com.spire.presentation.packages.sprzzga recoveredValue114 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                     boolean recoveredValue115 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue114));
                     if (!((recoveredValue115 ? 1 : 0) == 0)) {
                        return (int)(recoveredValue113);
                     }
                     boolean recoveredValue116 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                     if ((recoveredValue116 ? 1 : 0) != 0) {
                        int recoveredValue117 = (int)(recoveredValue113);
                        int recoveredValue118 = (int)(recoveredValue89);
                        recoveredValue88 = recoveredValue117;
                        recoveredValue89 = recoveredValue118;
                        continue looprecoveredValue90;
                     } else {
                        looprecoveredValue119: while (true) {
                           boolean recoveredValue120 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                           if ((recoveredValue120 ? 1 : 0) != 0) {
                              int recoveredValue121 = (int)(recoveredValue113);
                              int recoveredValue122 = (int)(recoveredValue89);
                              recoveredValue88 = recoveredValue121;
                              recoveredValue89 = recoveredValue122;
                              continue looprecoveredValue90;
                           } else {
                              boolean recoveredValue123 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                              if ((recoveredValue123 ? 1 : 0) != 0) {
                                 continue looprecoveredValue119;
                              } else {
                                 return (int)(0);
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               boolean recoveredValue124 = this.spr_u2527__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue3), (com.spire.presentation.packages.sprhnga)(arg0));
               if ((recoveredValue124 ? 1 : 0) == 0) {
                  if (recoveredValue89 == 0) {
                     com.spire.presentation.packages.sprzzga recoveredValue125 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                     boolean recoveredValue126 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue125));
                     if (!((recoveredValue126 ? 1 : 0) == 0)) {
                        return (int)(recoveredValue88);
                     }
                     boolean recoveredValue127 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                     if ((recoveredValue127 ? 1 : 0) != 0) {
                        int recoveredValue128 = (int)(recoveredValue88);
                        int recoveredValue129 = (int)(recoveredValue89);
                        recoveredValue88 = recoveredValue128;
                        recoveredValue89 = recoveredValue129;
                        continue looprecoveredValue90;
                     } else {
                        looprecoveredValue130: while (true) {
                           boolean recoveredValue131 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                           if ((recoveredValue131 ? 1 : 0) != 0) {
                              int recoveredValue132 = (int)(recoveredValue88);
                              int recoveredValue133 = (int)(recoveredValue89);
                              recoveredValue88 = recoveredValue132;
                              recoveredValue89 = recoveredValue133;
                              continue looprecoveredValue90;
                           } else {
                              boolean recoveredValue134 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                              if ((recoveredValue134 ? 1 : 0) != 0) {
                                 continue looprecoveredValue130;
                              } else {
                                 return (int)(0);
                              }
                           }
                        }
                     }
                  } else {
                     boolean recoveredValue135 = this.spr_u2554__u203C__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue3), (com.spire.presentation.packages.sprhnga)(arg0));
                     if ((recoveredValue135 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzzga recoveredValue136 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                        boolean recoveredValue137 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue136));
                        if (!((recoveredValue137 ? 1 : 0) == 0)) {
                           return (int)(recoveredValue88);
                        }
                        boolean recoveredValue138 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                        if ((recoveredValue138 ? 1 : 0) != 0) {
                           int recoveredValue139 = (int)(recoveredValue88);
                           int recoveredValue140 = (int)(recoveredValue89);
                           recoveredValue88 = recoveredValue139;
                           recoveredValue89 = recoveredValue140;
                           continue looprecoveredValue90;
                        } else {
                           looprecoveredValue141: while (true) {
                              boolean recoveredValue142 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                              if ((recoveredValue142 ? 1 : 0) != 0) {
                                 int recoveredValue143 = (int)(recoveredValue88);
                                 int recoveredValue144 = (int)(recoveredValue89);
                                 recoveredValue88 = recoveredValue143;
                                 recoveredValue89 = recoveredValue144;
                                 continue looprecoveredValue90;
                              } else {
                                 boolean recoveredValue145 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                                 if ((recoveredValue145 ? 1 : 0) != 0) {
                                    continue looprecoveredValue141;
                                 } else {
                                    return (int)(0);
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue146 = recoveredValue88 + (1);
                        com.spire.presentation.packages.sprzzga recoveredValue147 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                        boolean recoveredValue148 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue147));
                        if (!((recoveredValue148 ? 1 : 0) == 0)) {
                           return (int)(recoveredValue146);
                        }
                        boolean recoveredValue149 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                        if ((recoveredValue149 ? 1 : 0) != 0) {
                           int recoveredValue150 = (int)(recoveredValue146);
                           int recoveredValue151 = (int)(recoveredValue89);
                           recoveredValue88 = recoveredValue150;
                           recoveredValue89 = recoveredValue151;
                           continue looprecoveredValue90;
                        } else {
                           looprecoveredValue152: while (true) {
                              boolean recoveredValue153 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                              if ((recoveredValue153 ? 1 : 0) != 0) {
                                 int recoveredValue154 = (int)(recoveredValue146);
                                 int recoveredValue155 = (int)(recoveredValue89);
                                 recoveredValue88 = recoveredValue154;
                                 recoveredValue89 = recoveredValue155;
                                 continue looprecoveredValue90;
                              } else {
                                 boolean recoveredValue156 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                                 if ((recoveredValue156 ? 1 : 0) != 0) {
                                    continue looprecoveredValue152;
                                 } else {
                                    return (int)(0);
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue157 = 1;
                  int recoveredValue158 = 0;
                  com.spire.presentation.packages.sprzzga recoveredValue159 = ((com.spire.presentation.packages.sprhnga)(arg0)).spr_u2541__u203B__uFEFF__u2014_();
                  boolean recoveredValue160 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u2523__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprzzga)(recoveredValue159));
                  if (!((recoveredValue160 ? 1 : 0) == 0)) {
                     return (int)(recoveredValue158);
                  }
                  boolean recoveredValue161 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322E__u20DE__u06E9__uFEFF__u2014_();
                  if ((recoveredValue161 ? 1 : 0) != 0) {
                     int recoveredValue162 = (int)(recoveredValue158);
                     int recoveredValue163 = (int)(recoveredValue157);
                     recoveredValue88 = recoveredValue162;
                     recoveredValue89 = recoveredValue163;
                     continue looprecoveredValue90;
                  } else {
                     looprecoveredValue164: while (true) {
                        boolean recoveredValue165 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u252F__uFE3B__uFEFF__u2014_();
                        if ((recoveredValue165 ? 1 : 0) != 0) {
                           int recoveredValue166 = (int)(recoveredValue158);
                           int recoveredValue167 = (int)(recoveredValue157);
                           recoveredValue88 = recoveredValue166;
                           recoveredValue89 = recoveredValue167;
                           continue looprecoveredValue90;
                        } else {
                           boolean recoveredValue168 = ((com.spire.presentation.packages.sprzzga)(recoveredValue3)).spr_u322B__u20E1__u06E9__uFEFF__u2014_();
                           if ((recoveredValue168 ? 1 : 0) != 0) {
                              continue looprecoveredValue164;
                           } else {
                              return (int)(0);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
