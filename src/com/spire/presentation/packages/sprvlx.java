package com.spire.presentation.packages;

import com.spire.presentation.converter.equation.word.dls.collections.entityCollection.ObjectMethod;

public class sprvlx extends sprvzs {
   private spruwt spr_u2021_;
   public sprgux spr_u2022_;
   private spruwt spr_u00AE_;
   public sprgux spr_u00A9_;
   private static final String spr_u2019_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
   private spruwt spr_u00B6_;
   public sprssx spr_u201C_;
   public sprssx spr_u2018_;
   public sprssx spr_u2020_;
   private static final String spr_u2026_ = "p14";
   public sprgux spr_u203C_;
   private static final String spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2012/main";
   private static final String spr_u2031_ = "p15";

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public spruwt spr_uFE3B__u2584_/* $VF was: spr︻▄ */() {
      return this.spr_u00B6_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      if (this.spr_u00B6_ == null && this.spr_u2021_ == null) {
         if (this.spr_u00AE_ != null) {
            this.spr_u00AE_.spr_u25A9__u2556_/* $VF was: spr▩╖ */(s, sprnmga, "transition");
         }
      } else {
         sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(
            ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0016"), "AlternateContent", "http://schemas.openxmlformats.org/markup-compatibility/2006"
         );
         if (this.spr_u00B6_ != null) {
            sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(sprejk.spr_u2156__u201C_/* $VF was: spr⅖“ */("l|"), "Choice", null);
            sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "p15", null, "http://schemas.microsoft.com/office/powerpoint/2012/main");
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("Requires", "p15");
            this.spr_u00B6_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "transition");
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         if (this.spr_u2021_ != null) {
            sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0016"), "Choice", null);
            sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "p14", null, "http://schemas.microsoft.com/office/powerpoint/2010/main");
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("Requires", "p14");
            this.spr_u2021_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "transition");
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         if (this.spr_u00AE_ != null) {
            sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(sprejk.spr_u2156__u201C_/* $VF was: spr⅖“ */("l|"), "Fallback", null);
            this.spr_u00AE_.spr_u25A9__u2556_/* $VF was: spr▩╖ */(s, sprnmga, "transition");
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      }
   }

   public sprvlx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public spruwt spr_u201D__u2583_/* $VF was: spr”▃ */() {
      return this.spr_u2021_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      if (sprnsx.spr_u2020_.contains("http://schemas.microsoft.com/office/powerpoint/2012/main")) {
         try {
            this.spr_u00B6_ = new spruwt(sprlnga);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      } else if (sprnsx.spr_u2020_.contains("http://schemas.microsoft.com/office/powerpoint/2010/main")) {
         try {
            this.spr_u2021_ = new spruwt(sprlnga);
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }
      } else {
         try {
            this.spr_u00AE_ = new spruwt(sprlnga);
         } catch (Exception exception2) {
            exception2.printStackTrace();
         }
      }
   }

   public sprvlx() {
   }

   public spruwt spr_u2247__u253D_/* $VF was: spr≇┽ */() {
      return this.spr_u00AE_;
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new spruox(this);
      this.spr_u2022_ = new sprnnx(this);
      this.spr_u2020_ = new sprinx(this);
      this.spr_u203C_ = new sprlpx(this);
      this.spr_u201C_ = new sprhpx(this);
      this.spr_u00A9_ = new sprvox(this);
   }

   public static com.spire.presentation.packages.spruwt spr_u2447__u2583_(com.spire.presentation.packages.sprvlx arg0) {
      com.spire.presentation.packages.spruwt recoveredValue0 = arg0.spr_u2122__u2582_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.spruwt spr_u253E__u2583_(com.spire.presentation.packages.sprvlx arg0) {
      com.spire.presentation.packages.spruwt recoveredValue0 = arg0.spr_u21A0__u2583_();
      return recoveredValue0;
   }

   private void spr_u25CF__u2583_(com.spire.presentation.packages.spruwt arg0) {
      this.spr_u00AE_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.spruwt spr_u2584__u2583_(com.spire.presentation.packages.sprvlx arg0) {
      com.spire.presentation.packages.spruwt recoveredValue0 = arg0.spr_u2444__u254B_();
      return recoveredValue0;
   }

   public static void spr_u2026__u2584_(com.spire.presentation.packages.sprvlx arg0, com.spire.presentation.packages.spruwt arg1) {
      arg0.spr_u25CF__u2583_((com.spire.presentation.packages.spruwt)(arg1));
      return;
   }

   private void spr_u3004__u2582_(com.spire.presentation.packages.spruwt arg0) {
      this.spr_u2021_ = arg0;
      return;
   }

   public static void spr_uFE34__u2583_(com.spire.presentation.packages.sprvlx arg0, com.spire.presentation.packages.spruwt arg1) {
      arg0.spr_u3004__u2582_((com.spire.presentation.packages.spruwt)(arg1));
      return;
   }

   private void spr_u3004__u2583_(com.spire.presentation.packages.spruwt arg0) {
      this.spr_u00B6_ = arg0;
      return;
   }

   public static void spr_u2578__u2583_(com.spire.presentation.packages.sprvlx arg0, com.spire.presentation.packages.spruwt arg1) {
      arg0.spr_u3004__u2583_((com.spire.presentation.packages.spruwt)(arg1));
      return;
   }

   private com.spire.presentation.packages.spruwt spr_u2444__u254B_() {
      com.spire.presentation.packages.spruwt recoveredValue0 = ((com.spire.presentation.packages.sprvlx)(this)).spr_u00AE_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprejk.spr_u2156__u201C_((java.lang.String)(("Posx?nqd?=ks~olhkhpo!!zmzlzok!|`q!}d?`{eze1"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.spruwt recoveredValue6 = new com.spire.presentation.packages.spruwt();
      ((com.spire.presentation.packages.sprvlx)(this)).spr_u00AE_ = recoveredValue6;
      com.spire.presentation.packages.spruwt recoveredValue7 = ((com.spire.presentation.packages.sprvlx)(this)).spr_u00AE_;
      return (com.spire.presentation.packages.spruwt)(recoveredValue7);
   }

   private com.spire.presentation.packages.spruwt spr_u21A0__u2583_() {
      com.spire.presentation.packages.spruwt recoveredValue0 = ((com.spire.presentation.packages.sprvlx)(this)).spr_u00B6_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.converter.equation.word.dls.collections.entityCollection.ObjectMethod.spr_u2156__u201C_((java.lang.String)((":-\u0019:U,\u001b&U\u007f\u00011\u0014-\u0006*\u0001*\u001a-Kc\u0010/\u0010.\u0010-\u0001c\u0016\"\u001bc\u0017&U\"\u0011'\u0010'["))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.spruwt recoveredValue6 = new com.spire.presentation.packages.spruwt();
      ((com.spire.presentation.packages.sprvlx)(this)).spr_u00B6_ = recoveredValue6;
      com.spire.presentation.packages.spruwt recoveredValue7 = ((com.spire.presentation.packages.sprvlx)(this)).spr_u00B6_;
      return (com.spire.presentation.packages.spruwt)(recoveredValue7);
   }

   private com.spire.presentation.packages.spruwt spr_u2122__u2582_() {
      com.spire.presentation.packages.spruwt recoveredValue0 = ((com.spire.presentation.packages.sprvlx)(this)).spr_u2021_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprejk.spr_u2156__u201C_((java.lang.String)(("Posx?nqd?=ks~olhkhpo!!zmzlzok!|`q!}d?`{eze1"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.spruwt recoveredValue6 = new com.spire.presentation.packages.spruwt();
      ((com.spire.presentation.packages.sprvlx)(this)).spr_u2021_ = recoveredValue6;
      com.spire.presentation.packages.spruwt recoveredValue7 = ((com.spire.presentation.packages.sprvlx)(this)).spr_u2021_;
      return (com.spire.presentation.packages.spruwt)(recoveredValue7);
   }
}
