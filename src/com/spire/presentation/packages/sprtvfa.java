package com.spire.presentation.packages;

import javax.print.PrintService;
import javax.print.attribute.standard.Media;

public class sprtvfa {
   private String spr_u2026_;
   private sprjhq spr_u203C_;
   private Media[] spr_u201D_;
   private PrintService spr_u2031_;

   public static com.spire.presentation.packages.sprtvfa spr_u2026__u201D__uFEFF__u2014_(javax.print.PrintService arg0) {
      com.spire.presentation.packages.sprtvfa recoveredValue1 = new com.spire.presentation.packages.sprtvfa((javax.print.PrintService)(arg0));
      return (com.spire.presentation.packages.sprtvfa)(recoveredValue1);
   }

   public void spr_u215F__u201D__uFEFF__u2014_/* $VF was: spr⅟”﻿— */(sprjhq sprjhq) {
      this.spr_u203C_ = sprjhq;
      this.spr_u201D_ = this.spr_u2328__u2021__uFEFF__u2014_/* $VF was: spr⌨‡﻿— */(Media.class);
      this.spr_u00B6__u2021__uFEFF__u2014_/* $VF was: spr¶‡﻿— */();
      this.spr_u2544__u201D__uFEFF__u2014_/* $VF was: spr╄”﻿— */();
      this.spr_u2022__u2021__uFEFF__u2014_/* $VF was: spr•‡﻿— */();
      this.spr_u2046__u201D__uFEFF__u2014_/* $VF was: spr⁆”﻿— */();
      this.spr_uFE3C__u2021__uFEFF__u2014_/* $VF was: spr︼‡﻿— */();
      this.spr_u2023__u2021__uFEFF__u2014_/* $VF was: spr‣‡﻿— */();
      this.spr_u2515__u201D__uFEFF__u2014_/* $VF was: spr┕”﻿— */();
      this.spr_u06E9__u201D__uFEFF__u2014_/* $VF was: spr۩”﻿— */();
      this.spr_u2536__u201D__uFEFF__u2014_/* $VF was: spr┶”﻿— */();
      this.spr_u3027__u201D__uFEFF__u2014_/* $VF was: spr〧”﻿— */();
   }

   public static com.spire.presentation.packages.sprtvfa spr_u250E__u201D__uFEFF__u2014_(java.lang.String arg0) {
      com.spire.presentation.packages.sprtvfa recoveredValue1 = new com.spire.presentation.packages.sprtvfa((java.lang.String)(arg0));
      return (com.spire.presentation.packages.sprtvfa)(recoveredValue1);
   }

   private void spr_u2022__u2021__uFEFF__u2014_() {
      com.spire.presentation.packages.sprjhq recoveredValue0 = this.spr_u203C_;
      ((com.spire.presentation.packages.sprjhq)(recoveredValue0)).setCopies((short)((short)1));
      return;
   }

   private <T extends javax.print.attribute.Attribute> T[] spr_u2328__u2021__uFEFF__u2014_(java.lang.Class<T> arg0) {
      javax.print.PrintService recoveredValue0 = this.spr_u2031_;
      java.lang.Object recoveredValue1 = ((javax.print.PrintService)(recoveredValue0)).getSupportedAttributeValues((java.lang.Class)(arg0), (javax.print.DocFlavor)(null), (javax.print.attribute.AttributeSet)(null));
      javax.print.attribute.Attribute[] recoveredValue2 = (javax.print.attribute.Attribute[])(recoveredValue1);
      javax.print.attribute.Attribute[] recoveredValue3 = (javax.print.attribute.Attribute[])(recoveredValue2);
      return (T[])((javax.print.attribute.Attribute[])(recoveredValue3));
   }

   private void spr_u3027__u201D__uFEFF__u2014_() {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      javax.print.attribute.standard.Media[] recoveredValue3 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u201D_;
      if (recoveredValue3 != null) {
         javax.print.attribute.standard.Media[] recoveredValue4 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u201D_;
         javax.print.attribute.standard.Media[] recoveredValue5 = recoveredValue4;
         int recoveredValue6 = recoveredValue4.length;
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = 0;
         int recoveredValue9 = (int)(recoveredValue8);
         int recoveredValue10 = (int)(0);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 >= recoveredValue7) {
               int recoveredValue12 = ((java.util.List)(recoveredValue2)).size();
               com.spire.presentation.packages.sprdaka[] recoveredValue13 = new com.spire.presentation.packages.sprdaka[recoveredValue12];
               com.spire.presentation.packages.sprdaka[] recoveredValue14 = recoveredValue13;
               java.lang.Object[] recoveredValue15 = ((java.util.List)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue14));
               com.spire.presentation.packages.sprdaka[] recoveredValue16 = (com.spire.presentation.packages.sprdaka[])(recoveredValue15);
               com.spire.presentation.packages.sprdaka[] recoveredValue17 = recoveredValue16;
               com.spire.presentation.packages.sprjhq recoveredValue18 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
               com.spire.presentation.packages.sprseka recoveredValue20 = new com.spire.presentation.packages.sprseka((com.spire.presentation.packages.sprdaka[])(recoveredValue17));
               ((com.spire.presentation.packages.sprjhq)(recoveredValue18)).spr_u00B6__u252E_((com.spire.presentation.packages.sprseka)(recoveredValue20));
               return;
            } else {
               javax.print.attribute.standard.Media recoveredValue21 = recoveredValue5[recoveredValue9];
               javax.print.attribute.standard.Media recoveredValue22 = recoveredValue21;
               boolean recoveredValue23 = (recoveredValue21 instanceof javax.print.attribute.standard.MediaTray);
               if ((recoveredValue23 ? 1 : 0) == 0) {
                  int recoveredValue24 = recoveredValue9 + (1);
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue9 = recoveredValue25;
                  recoveredValue10 = recoveredValue26;
                  continue looprecoveredValue11;
               } else {
                  javax.print.attribute.standard.MediaTray recoveredValue27 = (javax.print.attribute.standard.MediaTray)(recoveredValue22);
                  com.spire.presentation.packages.sprdaka recoveredValue28 = com.spire.presentation.packages.sprylfa.spr_u00A7__u2021__uFEFF__u2014_((javax.print.attribute.standard.MediaTray)(recoveredValue27));
                  com.spire.presentation.packages.sprdaka recoveredValue29 = recoveredValue28;
                  if (recoveredValue28 == null) {
                     int recoveredValue30 = recoveredValue9 + (1);
                     int recoveredValue31 = (int)(recoveredValue30);
                     int recoveredValue32 = (int)(recoveredValue30);
                     recoveredValue9 = recoveredValue31;
                     recoveredValue10 = recoveredValue32;
                     continue looprecoveredValue11;
                  } else {
                     boolean recoveredValue33 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue29));
                     int recoveredValue34 = recoveredValue9 + (1);
                     int recoveredValue35 = (int)(recoveredValue34);
                     int recoveredValue36 = (int)(recoveredValue34);
                     recoveredValue9 = recoveredValue35;
                     recoveredValue10 = recoveredValue36;
                     continue looprecoveredValue11;
                  }
               }
            }
         }
      } else {
         return;
      }
   }

   private void spr_u2536__u201D__uFEFF__u2014_() {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      javax.print.attribute.standard.Media[] recoveredValue3 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u201D_;
      if (recoveredValue3 != null) {
         javax.print.attribute.standard.Media[] recoveredValue4 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u201D_;
         javax.print.attribute.standard.Media[] recoveredValue5 = recoveredValue4;
         int recoveredValue6 = recoveredValue4.length;
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = 0;
         int recoveredValue9 = (int)(recoveredValue8);
         int recoveredValue10 = (int)(0);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 >= recoveredValue7) {
               int recoveredValue12 = ((java.util.List)(recoveredValue2)).size();
               com.spire.presentation.packages.sprbjq[] recoveredValue13 = new com.spire.presentation.packages.sprbjq[recoveredValue12];
               com.spire.presentation.packages.sprbjq[] recoveredValue14 = recoveredValue13;
               java.lang.Object[] recoveredValue15 = ((java.util.List)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue14));
               com.spire.presentation.packages.sprbjq[] recoveredValue16 = (com.spire.presentation.packages.sprbjq[])(recoveredValue15);
               com.spire.presentation.packages.sprbjq[] recoveredValue17 = recoveredValue16;
               com.spire.presentation.packages.sprjhq recoveredValue18 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
               com.spire.presentation.packages.sprwgka recoveredValue20 = new com.spire.presentation.packages.sprwgka((com.spire.presentation.packages.sprbjq[])(recoveredValue17));
               ((com.spire.presentation.packages.sprjhq)(recoveredValue18)).spr_u2539__u252F_((com.spire.presentation.packages.sprwgka)(recoveredValue20));
               return;
            } else {
               javax.print.attribute.standard.Media recoveredValue21 = recoveredValue5[recoveredValue9];
               javax.print.attribute.standard.Media recoveredValue22 = recoveredValue21;
               boolean recoveredValue23 = (recoveredValue21 instanceof javax.print.attribute.standard.MediaSizeName);
               if ((recoveredValue23 ? 1 : 0) == 0) {
                  int recoveredValue24 = recoveredValue9 + (1);
                  int recoveredValue25 = (int)(recoveredValue24);
                  int recoveredValue26 = (int)(recoveredValue24);
                  recoveredValue9 = recoveredValue25;
                  recoveredValue10 = recoveredValue26;
                  continue looprecoveredValue11;
               } else {
                  javax.print.attribute.standard.MediaSizeName recoveredValue27 = (javax.print.attribute.standard.MediaSizeName)(recoveredValue22);
                  com.spire.presentation.packages.sprbjq recoveredValue28 = com.spire.presentation.packages.sprgpfa.spr_u2121__u201C__uFEFF__u2014_((javax.print.attribute.standard.MediaSizeName)(recoveredValue27));
                  com.spire.presentation.packages.sprbjq recoveredValue29 = recoveredValue28;
                  if (recoveredValue28 == null) {
                     int recoveredValue30 = recoveredValue9 + (1);
                     int recoveredValue31 = (int)(recoveredValue30);
                     int recoveredValue32 = (int)(recoveredValue30);
                     recoveredValue9 = recoveredValue31;
                     recoveredValue10 = recoveredValue32;
                     continue looprecoveredValue11;
                  } else {
                     boolean recoveredValue33 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue29));
                     int recoveredValue34 = recoveredValue9 + (1);
                     int recoveredValue35 = (int)(recoveredValue34);
                     int recoveredValue36 = (int)(recoveredValue34);
                     recoveredValue9 = recoveredValue35;
                     recoveredValue10 = recoveredValue36;
                     continue looprecoveredValue11;
                  }
               }
            }
         }
      } else {
         return;
      }
   }

   private void spr_u00B6__u2021__uFEFF__u2014_() {
      int recoveredValue0 = 0;
      java.lang.Class recoveredValue1 = javax.print.attribute.standard.Sides.class;
      com.spire.presentation.packages.sprjhq recoveredValue2 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
      ((com.spire.presentation.packages.sprjhq)(recoveredValue2)).spr_u257A__u2530_((int)(-1));
      javax.print.attribute.Attribute[] recoveredValue3 = this.spr_u2328__u2021__uFEFF__u2014_((java.lang.Class)(recoveredValue1));
      javax.print.attribute.standard.Sides[] recoveredValue4 = (javax.print.attribute.standard.Sides[])((java.lang.Object)(recoveredValue3));
      javax.print.attribute.standard.Sides[] recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = com.spire.presentation.packages.sprzofa.spr_u2242__u2021__uFEFF__u2014_((javax.print.attribute.standard.Sides[])(recoveredValue4));
      if (!((recoveredValue6 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprjhq recoveredValue7 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprjhq)(recoveredValue7)).spr_u21AE__u252F_((boolean)(((recoveredValue0 & 1) != 0)));
         return;
      }
      javax.print.attribute.standard.Sides[] recoveredValue8 = recoveredValue5;
      int recoveredValue9 = recoveredValue5.length;
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int recoveredValue12 = (int)(recoveredValue0);
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 >= recoveredValue10) {
            com.spire.presentation.packages.sprjhq recoveredValue16 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprjhq)(recoveredValue16)).spr_u21AE__u252F_((boolean)(((recoveredValue12 & 1) != 0)));
            com.spire.presentation.packages.sprjhq recoveredValue17 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprjhq)(recoveredValue17)).spr_u257A__u2530_((int)(-1));
            return;
         } else {
            javax.print.attribute.standard.Sides recoveredValue18 = recoveredValue8[recoveredValue13];
            javax.print.attribute.standard.Sides recoveredValue19 = recoveredValue18;
            javax.print.attribute.standard.Sides recoveredValue20 = javax.print.attribute.standard.Sides.DUPLEX;
            boolean recoveredValue21 = ((java.lang.Object)(recoveredValue18)).equals((java.lang.Object)(recoveredValue20));
            if ((recoveredValue21 ? 1 : 0) != 0) {
               int recoveredValue22 = 1;
               com.spire.presentation.packages.sprjhq recoveredValue23 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprjhq)(recoveredValue23)).spr_u21AE__u252F_((boolean)(((recoveredValue22 & 1) != 0)));
               com.spire.presentation.packages.sprjhq recoveredValue24 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprjhq)(recoveredValue24)).spr_u257A__u2530_((int)(-1));
               return;
            } else {
               javax.print.attribute.standard.Sides recoveredValue25 = javax.print.attribute.standard.Sides.TWO_SIDED_LONG_EDGE;
               boolean recoveredValue26 = ((java.lang.Object)(recoveredValue19)).equals((java.lang.Object)(recoveredValue25));
               if ((recoveredValue26 ? 1 : 0) != 0) {
                  int recoveredValue27 = 1;
                  com.spire.presentation.packages.sprjhq recoveredValue28 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprjhq)(recoveredValue28)).spr_u21AE__u252F_((boolean)(((recoveredValue27 & 1) != 0)));
                  com.spire.presentation.packages.sprjhq recoveredValue29 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprjhq)(recoveredValue29)).spr_u257A__u2530_((int)(-1));
                  return;
               } else {
                  javax.print.attribute.standard.Sides recoveredValue30 = javax.print.attribute.standard.Sides.TWO_SIDED_SHORT_EDGE;
                  boolean recoveredValue31 = ((java.lang.Object)(recoveredValue19)).equals((java.lang.Object)(recoveredValue30));
                  if ((recoveredValue31 ? 1 : 0) == 0) {
                     int recoveredValue32 = recoveredValue13 + (1);
                     int recoveredValue33 = (int)(recoveredValue12);
                     int recoveredValue34 = (int)(recoveredValue32);
                     int recoveredValue35 = (int)(recoveredValue32);
                     recoveredValue12 = recoveredValue33;
                     recoveredValue13 = recoveredValue34;
                     recoveredValue14 = recoveredValue35;
                     continue looprecoveredValue15;
                  } else {
                     int recoveredValue36 = 1;
                     com.spire.presentation.packages.sprjhq recoveredValue37 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprjhq)(recoveredValue37)).spr_u21AE__u252F_((boolean)(((recoveredValue36 & 1) != 0)));
                     com.spire.presentation.packages.sprjhq recoveredValue38 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprjhq)(recoveredValue38)).spr_u257A__u2530_((int)(-1));
                     return;
                  }
               }
            }
         }
      }
   }

   private void spr_uFE3C__u2021__uFEFF__u2014_() {
      javax.print.PrintService recoveredValue0 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u2031_;
      java.lang.Class recoveredValue1 = javax.print.attribute.standard.Copies.class;
      java.lang.Object recoveredValue2 = ((javax.print.PrintService)(recoveredValue0)).getSupportedAttributeValues((java.lang.Class)(recoveredValue1), (javax.print.DocFlavor)(null), (javax.print.attribute.AttributeSet)(null));
      javax.print.attribute.standard.CopiesSupported recoveredValue3 = (javax.print.attribute.standard.CopiesSupported)((java.lang.Object)(recoveredValue2));
      int recoveredValue4 = com.spire.presentation.packages.sprjpfa.spr_u232B__u2021__uFEFF__u2014_((javax.print.attribute.standard.CopiesSupported)(recoveredValue3));
      int recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprjhq recoveredValue6 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
      ((com.spire.presentation.packages.sprjhq)(recoveredValue6)).spr_u232C__u252F_((int)(recoveredValue5));
      return;
   }

   private void spr_u2515__u201D__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = javax.print.attribute.standard.Destination.class;
      javax.print.attribute.Attribute recoveredValue1 = this.spr_u251E__u201D__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      javax.print.attribute.standard.Destination recoveredValue2 = (javax.print.attribute.standard.Destination)((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprjhq recoveredValue3 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
      ((com.spire.presentation.packages.sprjhq)(recoveredValue3)).setPrintToFile((boolean)(((0 & 1) != 0)));
      java.net.URI recoveredValue4 = ((javax.print.attribute.standard.Destination)(recoveredValue2)).getURI();
      java.net.URI recoveredValue5 = recoveredValue4;
      java.io.File recoveredValue8 = new java.io.File((java.lang.String)((((java.net.URI)(recoveredValue5)).getSchemeSpecificPart())));
      java.io.File recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprjhq recoveredValue10 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
      java.lang.String recoveredValue11 = ((java.io.File)(recoveredValue9)).getAbsolutePath();
      ((com.spire.presentation.packages.sprjhq)(recoveredValue10)).setPrintFileName((java.lang.String)(recoveredValue11));
      return;
   }

   private com.spire.presentation.packages.sprjhq spr_u2023__u2021__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = javax.print.attribute.standard.JobName.class;
      javax.print.attribute.Attribute recoveredValue1 = this.spr_u251E__u201D__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      javax.print.attribute.standard.JobName recoveredValue2 = (javax.print.attribute.standard.JobName)((java.lang.Object)(recoveredValue1));
      javax.print.attribute.standard.JobName recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprjhq recoveredValue4 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
      return (com.spire.presentation.packages.sprjhq)(recoveredValue4);
   }

   private com.spire.presentation.packages.sprjhq spr_u06E9__u201D__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = javax.print.attribute.standard.PrinterResolution.class;
      javax.print.attribute.Attribute[] recoveredValue1 = this.spr_u2328__u2021__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      javax.print.attribute.standard.PrinterResolution[] recoveredValue2 = (javax.print.attribute.standard.PrinterResolution[])((java.lang.Object)(recoveredValue1));
      javax.print.attribute.standard.PrinterResolution[] recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 != null)) {
         com.spire.presentation.packages.sprjhq recoveredValue4 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
         return (com.spire.presentation.packages.sprjhq)(recoveredValue4);
      }
      int recoveredValue5 = recoveredValue3.length;
      com.spire.presentation.packages.sprixja[] recoveredValue6 = new com.spire.presentation.packages.sprixja[recoveredValue5];
      com.spire.presentation.packages.sprixja[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = recoveredValue3.length;
         if (recoveredValue10 >= recoveredValue12) {
            com.spire.presentation.packages.sprjhq recoveredValue13 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
            com.spire.presentation.packages.sprjwja recoveredValue15 = new com.spire.presentation.packages.sprjwja((com.spire.presentation.packages.sprixja[])(recoveredValue7));
            ((com.spire.presentation.packages.sprjhq)(recoveredValue13)).spr_u2517__u252F_((com.spire.presentation.packages.sprjwja)(recoveredValue15));
            com.spire.presentation.packages.sprjhq recoveredValue16 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
            return (com.spire.presentation.packages.sprjhq)(recoveredValue16);
         } else {
            javax.print.attribute.standard.PrinterResolution recoveredValue17 = recoveredValue3[recoveredValue9];
            javax.print.attribute.standard.PrinterResolution recoveredValue18 = recoveredValue17;
            int[] recoveredValue19 = ((javax.print.attribute.standard.PrinterResolution)(recoveredValue18)).getResolution((int)(100));
            int recoveredValue20 = recoveredValue19[0];
            int recoveredValue21 = recoveredValue20;
            int[] recoveredValue22 = ((javax.print.attribute.standard.PrinterResolution)(recoveredValue18)).getResolution((int)(100));
            int recoveredValue23 = recoveredValue22[1];
            int recoveredValue24 = recoveredValue23;
            com.spire.presentation.packages.sprixja recoveredValue26 = new com.spire.presentation.packages.sprixja((int)(recoveredValue21), (int)(recoveredValue24), (int)(0));
            int recoveredValue27 = recoveredValue9 + (1);
            ((java.lang.Object[])(recoveredValue7))[recoveredValue9] = recoveredValue26;
            int recoveredValue28 = (int)(recoveredValue27);
            int recoveredValue29 = (int)(recoveredValue27);
            recoveredValue9 = recoveredValue28;
            recoveredValue10 = recoveredValue29;
            continue looprecoveredValue11;
         }
      }
   }

   private void spr_u2544__u201D__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = javax.print.attribute.standard.SheetCollate.class;
      javax.print.attribute.Attribute[] recoveredValue1 = this.spr_u2328__u2021__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      javax.print.attribute.standard.SheetCollate[] recoveredValue2 = (javax.print.attribute.standard.SheetCollate[])((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprjhq recoveredValue3 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
      ((com.spire.presentation.packages.sprjhq)(recoveredValue3)).spr_u2536__u252F_((boolean)(((0 & 1) != 0)));
      javax.print.attribute.standard.SheetCollate[] recoveredValue4 = recoveredValue2;
      int recoveredValue5 = recoveredValue2.length;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue6) {
            return;
         } else {
            javax.print.attribute.standard.SheetCollate recoveredValue11 = recoveredValue4[recoveredValue8];
            javax.print.attribute.standard.SheetCollate recoveredValue12 = javax.print.attribute.standard.SheetCollate.COLLATED;
            if (!(((java.lang.Object)(recoveredValue11)) != ((java.lang.Object)(recoveredValue12)))) {
               com.spire.presentation.packages.sprjhq recoveredValue13 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprjhq)(recoveredValue13)).spr_u2536__u252F_((boolean)(((1 & 1) != 0)));
               return;
            }
            int recoveredValue14 = recoveredValue8 + (1);
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(recoveredValue14);
            recoveredValue8 = recoveredValue15;
            recoveredValue9 = recoveredValue16;
            continue looprecoveredValue10;
         }
      }
   }

   private com.spire.presentation.packages.sprjhq spr_u2046__u201D__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = javax.print.attribute.standard.Chromaticity.class;
      javax.print.attribute.Attribute[] recoveredValue1 = this.spr_u2328__u2021__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      javax.print.attribute.standard.Chromaticity[] recoveredValue2 = (javax.print.attribute.standard.Chromaticity[])((java.lang.Object)(recoveredValue1));
      javax.print.attribute.standard.Chromaticity[] recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 != null)) {
         com.spire.presentation.packages.sprjhq recoveredValue4 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprjhq)(recoveredValue4)).spr_u201C__u252F_((boolean)(((0 & 1) != 0)));
         com.spire.presentation.packages.sprjhq recoveredValue5 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
         return (com.spire.presentation.packages.sprjhq)(recoveredValue5);
      }
      int recoveredValue6 = recoveredValue3.length;
      if (recoveredValue6 <= 1) {
         javax.print.attribute.standard.Chromaticity[] recoveredValue7 = recoveredValue3;
         int recoveredValue8 = recoveredValue3.length;
         int recoveredValue9 = recoveredValue8;
         int recoveredValue10 = 0;
         int recoveredValue11 = (int)(recoveredValue10);
         int recoveredValue12 = (int)(0);
         looprecoveredValue13: while (true) {
            if (recoveredValue12 >= recoveredValue9) {
               com.spire.presentation.packages.sprjhq recoveredValue14 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
               return (com.spire.presentation.packages.sprjhq)(recoveredValue14);
            } else {
               javax.print.attribute.standard.Chromaticity recoveredValue15 = recoveredValue7[recoveredValue11];
               javax.print.attribute.standard.Chromaticity recoveredValue16 = javax.print.attribute.standard.Chromaticity.COLOR;
               boolean recoveredValue17 = ((java.lang.Object)(recoveredValue15)).equals((java.lang.Object)(recoveredValue16));
               if ((recoveredValue17 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprjhq recoveredValue18 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
                  int recoveredValue19 = recoveredValue11 + (1);
                  ((com.spire.presentation.packages.sprjhq)(recoveredValue18)).spr_u201C__u252F_((boolean)(((0 & 1) != 0)));
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = (int)(recoveredValue19);
                  recoveredValue11 = recoveredValue20;
                  recoveredValue12 = recoveredValue21;
                  continue looprecoveredValue13;
               } else {
                  com.spire.presentation.packages.sprjhq recoveredValue22 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprjhq)(recoveredValue22)).spr_u201C__u252F_((boolean)(((1 & 1) != 0)));
                  com.spire.presentation.packages.sprjhq recoveredValue23 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
                  return (com.spire.presentation.packages.sprjhq)(recoveredValue23);
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprjhq recoveredValue24 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprjhq)(recoveredValue24)).spr_u201C__u252F_((boolean)(((1 & 1) != 0)));
         com.spire.presentation.packages.sprjhq recoveredValue25 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u203C_;
         return (com.spire.presentation.packages.sprjhq)(recoveredValue25);
      }
   }

   private <T extends javax.print.attribute.Attribute> T spr_u251E__u201D__uFEFF__u2014_(java.lang.Class<T> arg0) {
      javax.print.PrintService recoveredValue0 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u2031_;
      java.lang.Object recoveredValue1 = ((javax.print.PrintService)(recoveredValue0)).getSupportedAttributeValues((java.lang.Class)(arg0), (javax.print.DocFlavor)(null), (javax.print.attribute.AttributeSet)(null));
      javax.print.attribute.Attribute recoveredValue2 = (javax.print.attribute.Attribute)((java.lang.Object)(recoveredValue1));
      return (T)((javax.print.attribute.Attribute)(recoveredValue2));
   }


   private sprtvfa(javax.print.PrintService arg0) {
      super();
      this.spr_u2031_ = arg0;
      java.lang.String recoveredValue0 = ((javax.print.PrintService)(arg0)).getName();
      this.spr_u2026_ = recoveredValue0;
      return;
   }

   private sprtvfa(java.lang.String arg0) {
      super();
      this.spr_u2026_ = arg0;
      javax.print.PrintService recoveredValue0 = com.spire.presentation.packages.sprjpfa.spr_u2524_((java.lang.String)(arg0));
      this.spr_u2031_ = recoveredValue0;
      javax.print.PrintService recoveredValue1 = ((com.spire.presentation.packages.sprtvfa)(this)).spr_u2031_;
      if (!(recoveredValue1 != null)) {
         com.spire.presentation.packages.sprobka recoveredValue13 = new com.spire.presentation.packages.sprobka((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spreym.spr_u2156__u201C_((java.lang.String)(("Y1`-}&{\u0010l1\u007f*j&)%f1)"))))))))).append((java.lang.String)(arg0))))).append((java.lang.String)((com.spire.presentation.packages.sproci.spr_u2156__u201C_((java.lang.String)(("/\f`\u0016/\u0004`\u0017a\u0006"))))))))).toString())));
         throw recoveredValue13;
      }
      java.lang.Class recoveredValue14 = javax.print.attribute.standard.Media.class;
      javax.print.attribute.Attribute[] recoveredValue15 = this.spr_u2328__u2021__uFEFF__u2014_((java.lang.Class)(recoveredValue14));
      javax.print.attribute.standard.Media[] recoveredValue16 = (javax.print.attribute.standard.Media[])((java.lang.Object)(recoveredValue15));
      this.spr_u201D_ = recoveredValue16;
      return;
   }
}
