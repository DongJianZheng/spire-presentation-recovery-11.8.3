package com.spire.presentation.packages;

public class sprrvx extends sprvzs {
   private static final String spr_u00B6_ = "v";
   private sprsau spr_u201C_;
   private static final String spr_u2018_ = "urn:schemas-microsoft-com:vml";
   private sprsau spr_u2020_;
   public sprcmx spr_u2026_;
   public spripx spr_u203C_;
   public sprcmx spr_u201D_;
   public spripx spr_u2031_;

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u201D_ = new sprdmx(this);
      this.spr_u2031_ = new sprqux(this);
      this.spr_u2026_ = new sproux(this);
      this.spr_u203C_ = new sprsox(this);
   }

   public sprsau spr_u2500__u2550_/* $VF was: spr─═ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public sprrvx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      if (sprnsx.spr_u2020_.contains("urn:schemas-microsoft-com:vml")) {
         try {
            this.spr_u2020_ = new sprsau(sprlnga);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      } else {
         try {
            this.spr_u201C_ = new sprsau(sprlnga);
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }
      }
   }

   public sprsau spr_u2247__u253D_/* $VF was: spr≇┽ */() {
      return this.spr_u201C_;
   }

   public sprrvx() {
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      if (this.spr_u2020_ != null) {
         sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(
            sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y?"), "AlternateContent", "http://schemas.openxmlformats.org/markup-compatibility/2006"
         );
         if (this.spr_u2020_ != null) {
            sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("KT"), "Choice", null);
            sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "v", null, "urn:schemas-microsoft-com:vml");
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("Requires", "v");
            this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "oleObj");
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         if (this.spr_u201C_ != null) {
            sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y?"), "Fallback", null);
            this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */(s, sprnmga, "oleObj");
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      } else {
         if (this.spr_u201C_ != null) {
            this.spr_u201C_.spr_u25A9__u2556_/* $VF was: spr▩╖ */(s, sprnmga, "oleObj");
         }
      }
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   private void spr_u252B__u2583_(com.spire.presentation.packages.sprsau arg0) {
      this.spr_u201C_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprsau spr_u25A1__u2582_(com.spire.presentation.packages.sprrvx arg0) {
      com.spire.presentation.packages.sprsau recoveredValue0 = arg0.spr_u2444__u254B_();
      return recoveredValue0;
   }

   public static void spr_u3180__u2582_(com.spire.presentation.packages.sprrvx arg0, com.spire.presentation.packages.sprsau arg1) {
      arg0.spr_u252B__u2583_((com.spire.presentation.packages.sprsau)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprsau spr_u2156__u2582_(com.spire.presentation.packages.sprrvx arg0) {
      com.spire.presentation.packages.sprsau recoveredValue0 = arg0.spr_u25A6__u2550_();
      return recoveredValue0;
   }

   private void spr_u2030__u2583_(com.spire.presentation.packages.sprsau arg0) {
      this.spr_u2020_ = arg0;
      return;
   }

   public static void spr_u2021__u2584_(com.spire.presentation.packages.sprrvx arg0, com.spire.presentation.packages.sprsau arg1) {
      arg0.spr_u2030__u2583_((com.spire.presentation.packages.sprsau)(arg1));
      return;
   }

   private com.spire.presentation.packages.sprsau spr_u2444__u254B_() {
      com.spire.presentation.packages.sprsau recoveredValue0 = ((com.spire.presentation.packages.sprrvx)(this)).spr_u201C_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprdin.spr_u2156__u201C_((java.lang.String)(("\u0013Z0M|[2Q|\b3X9{>^b\u00149X9Y9Z(\u0014?U2\u0014>Q|U8P9Pr"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprsau recoveredValue6 = new com.spire.presentation.packages.sprsau();
      ((com.spire.presentation.packages.sprrvx)(this)).spr_u201C_ = recoveredValue6;
      com.spire.presentation.packages.sprsau recoveredValue7 = ((com.spire.presentation.packages.sprrvx)(this)).spr_u201C_;
      return (com.spire.presentation.packages.sprsau)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprsau spr_u25A6__u2550_() {
      com.spire.presentation.packages.sprsau recoveredValue0 = ((com.spire.presentation.packages.sprrvx)(this)).spr_u2020_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprrgo.spr_u2156__u201C_((java.lang.String)(("xH[_\u0017IYC\u0017\u001aXJRiUL\t\u0006RJRKRHC\u0006TGY\u0006UC\u0017GSBRB\u0019"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprsau recoveredValue6 = new com.spire.presentation.packages.sprsau();
      ((com.spire.presentation.packages.sprrvx)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprsau recoveredValue7 = ((com.spire.presentation.packages.sprrvx)(this)).spr_u2020_;
      return (com.spire.presentation.packages.sprsau)(recoveredValue7);
   }
}
