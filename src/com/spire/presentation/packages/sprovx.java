package com.spire.presentation.packages;

public class sprovx extends sprvzs {
   private static final String spr_u00B6_ = "v";
   public sproyt spr_u201C_;
   public sprzdu spr_u2018_;
   public sproyt spr_u2020_;
   private static final String spr_u2026_ = "urn:schemas-microsoft-com:vml";
   public sprzdu spr_u203C_;
   private sprvzt spr_u201D_;
   private sprvzt spr_u2031_;

   @Override
   public void spr_u2513__u2556_/* $VF was: spr┓╖ */(sprlnga sprlnga) {
      if (sprnsx.spr_u2020_.contains("urn:schemas-microsoft-com:vml")) {
         try {
            this.spr_u201D_ = new sprvzt(sprlnga);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      } else {
         try {
            this.spr_u2031_ = new sprvzt(sprlnga);
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }
      }
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u2018_ = new sprplx(this);
      this.spr_u2020_ = new sproyt() {
         @Override
         public void spr_u222B__u254B_/* $VF was: spr∫╋ */(sprvzt sprvzt) {
            sprovx.this.spr_u3181__u2550_/* $VF was: sprㆁ═ */(sprvzt);
         }
      };
      this.spr_u203C_ = new sprbqx(this);
      this.spr_u201C_ = new sprjsx(this);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   public sprovx(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   public sprvzt spr_u2247__u253D_/* $VF was: spr≇┽ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      if (this.spr_u201D_ != null) {
         sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(
            sprtwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("r;"), "AlternateContent", "http://schemas.openxmlformats.org/markup-compatibility/2006"
         );
         if (this.spr_u201D_ != null) {
            sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(sprcwda.spr_u2156__u201C_/* $VF was: spr⅖“ */("TK"), "Choice", null);
            sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "v", null, "urn:schemas-microsoft-com:vml");
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("Requires", "v");
            this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "control");
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         if (this.spr_u2031_ != null) {
            sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(sprtwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("r;"), "Fallback", null);
            this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */(s, sprnmga, "control");
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      } else {
         if (this.spr_u2031_ != null) {
            this.spr_u2031_.spr_u25A9__u2556_/* $VF was: spr▩╖ */(s, sprnmga, "control");
         }
      }
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public sprvzt spr_u2500__u2550_/* $VF was: spr─═ */() {
      return this.spr_u201D_;
   }

   public sprovx() {
   }

   private void spr_u3181__u2550_(com.spire.presentation.packages.sprvzt arg0) {
      this.spr_u2031_ = arg0;
      return;
   }

   public static com.spire.presentation.packages.sprvzt spr_u215B__u2583_(com.spire.presentation.packages.sprovx arg0) {
      com.spire.presentation.packages.sprvzt recoveredValue0 = arg0.spr_u25A6__u2550_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprvzt spr_u222E__u2583_(com.spire.presentation.packages.sprovx arg0) {
      com.spire.presentation.packages.sprvzt recoveredValue0 = arg0.spr_u2444__u254B_();
      return recoveredValue0;
   }

   public static void spr_u253F__u2583_(com.spire.presentation.packages.sprovx arg0, com.spire.presentation.packages.sprvzt arg1) {
      arg0.spr_u3181__u2550_((com.spire.presentation.packages.sprvzt)(arg1));
      return;
   }

   public static void spr_u2156__u2583_(com.spire.presentation.packages.sprovx arg0, com.spire.presentation.packages.sprvzt arg1) {
      arg0.spr_u2516__u254B_((com.spire.presentation.packages.sprvzt)(arg1));
      return;
   }

   private void spr_u2516__u254B_(com.spire.presentation.packages.sprvzt arg0) {
      this.spr_u201D_ = arg0;
      return;
   }

   private com.spire.presentation.packages.sprvzt spr_u2444__u254B_() {
      com.spire.presentation.packages.sprvzt recoveredValue0 = ((com.spire.presentation.packages.sprovx)(this)).spr_u2031_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprtwn.spr_u2156__u201C_((java.lang.String)(("P6s!?7q=?d|7q,m7sf?=s=r=q,?;~6?:zx~<{={v"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprvzt recoveredValue6 = new com.spire.presentation.packages.sprvzt();
      ((com.spire.presentation.packages.sprovx)(this)).spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprvzt recoveredValue7 = ((com.spire.presentation.packages.sprovx)(this)).spr_u2031_;
      return (com.spire.presentation.packages.sprvzt)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprvzt spr_u25A6__u2550_() {
      com.spire.presentation.packages.sprvzt recoveredValue0 = ((com.spire.presentation.packages.sprovx)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprcwda.spr_u2156__u201C_((java.lang.String)(("vFUQ\u0019GWM\u0019\u0014ZGW\\KGU\u0016\u0019MUMTMW\\\u0019KXF\u0019J\\\bXL]M]\u0006"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprvzt recoveredValue6 = new com.spire.presentation.packages.sprvzt();
      ((com.spire.presentation.packages.sprovx)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprvzt recoveredValue7 = ((com.spire.presentation.packages.sprovx)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprvzt)(recoveredValue7);
   }
}
