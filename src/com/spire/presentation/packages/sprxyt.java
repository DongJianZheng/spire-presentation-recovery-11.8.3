package com.spire.presentation.packages;

public class sprxyt extends sprvzs {
   public sprzdu spr_u00B6_;
   private static final String spr_u201C_ = "v";
   public sproyt spr_u2018_;
   private sprvzt spr_u2020_;
   private static final String spr_u2026_ = "urn:schemas-microsoft-com:vml";
   public sproyt spr_u203C_;
   private sprvzt spr_u201D_;
   public sprzdu spr_u2031_;

   @Override
   public void spr_u25A9__u2556_/* $VF was: spr▩╖ */(String s, sprnmga sprnmga, String s1) {
      if (this.spr_u201D_ != null) {
         sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(
            sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("/J"), "AlternateContent", "http://schemas.openxmlformats.org/markup-compatibility/2006"
         );
         if (this.spr_u201D_ != null) {
            sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("P`"), "Choice", null);
            sprnmga.spr_u2532__u25A8_/* $VF was: spr┲▨ */("xmlns", "v", null, "urn:schemas-microsoft-com:vml");
            sprnmga.spr_u253B__u00A9_/* $VF was: spr┻© */("Requires", "v");
            this.spr_u201D_.spr_u25A9__u2556_/* $VF was: spr▩╖ */("p", sprnmga, "control");
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         if (this.spr_u2020_ != null) {
            sprnmga.spr_u2529__u25A7_/* $VF was: spr┩▧ */(sprklga.spr_u2156__u201C_/* $VF was: spr⅖“ */("/J"), "Fallback", null);
            this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */(s, sprnmga, "control");
            sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
         }

         sprnmga.spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      } else {
         if (this.spr_u2020_ != null) {
            this.spr_u2020_.spr_u25A9__u2556_/* $VF was: spr▩╖ */(s, sprnmga, "control");
         }
      }
   }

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
            this.spr_u2020_ = new sprvzt(sprlnga);
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }
      }
   }

   public sprvzt spr_u2247__u253D_/* $VF was: spr≇┽ */() {
      return this.spr_u2020_;
   }

   public sprvzt spr_u2500__u2550_/* $VF was: spr─═ */() {
      return this.spr_u201D_;
   }

   public sprxyt(sprlnga sprlnga) throws Exception {
      super(sprlnga);
   }

   @Override
   public void spr_u25D0__u2556_/* $VF was: spr◐╖ */() {
   }

   @Override
   public void spr_u2593__u2556_/* $VF was: spr▓╖ */() {
      this.spr_u00B6_ = new sprxhu(this);
      this.spr_u203C_ = new sprfhu(this);
      this.spr_u2031_ = new sprsbu(this);
      this.spr_u2018_ = new sprxau(this);
   }

   public sprxyt() {
   }

   @Override
   public void spr_u2591__u2556_/* $VF was: spr░╖ */() {
   }

   public static void spr_u250E__u254B_(com.spire.presentation.packages.sprxyt arg0, com.spire.presentation.packages.sprvzt arg1) {
      arg0.spr_u2516__u254B_((com.spire.presentation.packages.sprvzt)(arg1));
      return;
   }

   public static com.spire.presentation.packages.sprvzt spr_u2539__u2550_(com.spire.presentation.packages.sprxyt arg0) {
      com.spire.presentation.packages.sprvzt recoveredValue0 = arg0.spr_u25A6__u2550_();
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprvzt spr_u2543__u254B_(com.spire.presentation.packages.sprxyt arg0) {
      com.spire.presentation.packages.sprvzt recoveredValue0 = arg0.spr_u2444__u254B_();
      return recoveredValue0;
   }

   private void spr_u3181__u2550_(com.spire.presentation.packages.sprvzt arg0) {
      this.spr_u2020_ = arg0;
      return;
   }

   public static void spr_u257B__u2550_(com.spire.presentation.packages.sprxyt arg0, com.spire.presentation.packages.sprvzt arg1) {
      arg0.spr_u3181__u2550_((com.spire.presentation.packages.sprvzt)(arg1));
      return;
   }

   private void spr_u2516__u254B_(com.spire.presentation.packages.sprvzt arg0) {
      this.spr_u201D_ = arg0;
      return;
   }

   private com.spire.presentation.packages.sprvzt spr_u2444__u254B_() {
      com.spire.presentation.packages.sprvzt recoveredValue0 = ((com.spire.presentation.packages.sprxyt)(this)).spr_u2020_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.spreyc.spr_u2156__u201C_((java.lang.String)(("rmQz\u001dlSf\u001d?^lSwOlQ=\u001dfQfPfSw\u001d`\\m\u001daX#\\gYfY-"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprvzt recoveredValue6 = new com.spire.presentation.packages.sprvzt();
      ((com.spire.presentation.packages.sprxyt)(this)).spr_u2020_ = recoveredValue6;
      com.spire.presentation.packages.sprvzt recoveredValue7 = ((com.spire.presentation.packages.sprxyt)(this)).spr_u2020_;
      return (com.spire.presentation.packages.sprvzt)(recoveredValue7);
   }

   private com.spire.presentation.packages.sprvzt spr_u25A6__u2550_() {
      com.spire.presentation.packages.sprvzt recoveredValue0 = ((com.spire.presentation.packages.sprxyt)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         com.spire.presentation.packages.sprcqq recoveredValue4 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprklga.spr_u2156__u201C_((java.lang.String)(("\rG.PbF,Lb\u0015!F,]0F.\u0017bL.L/L,]bJ#GbK'\t#M&L&\u0007"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprvzt recoveredValue6 = new com.spire.presentation.packages.sprvzt();
      ((com.spire.presentation.packages.sprxyt)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprvzt recoveredValue7 = ((com.spire.presentation.packages.sprxyt)(this)).spr_u201D_;
      return (com.spire.presentation.packages.sprvzt)(recoveredValue7);
   }
}
