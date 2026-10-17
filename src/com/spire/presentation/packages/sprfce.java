package com.spire.presentation.packages;

public class sprfce extends sprkra {
   private sprnhe spr_u2026_;
   private sprmee spr_u203C_;
   private sprice spr_u201D_;
   private String spr_u2031_;

   public sprmee spr_u2541__u21C7_/* $VF was: spr╁⇇ */() {
      return this.spr_u203C_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, new spraoe(this.spr_u2031_, true)));
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 2, this.spr_u201D_));
      }

      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 3, this.spr_u203C_));
      } else {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 3, this.spr_u2026_));
      }

      return new sprpse(sprlre);
   }

   public String spr_u2589__u21C7_/* $VF was: spr▉⇇ */() {
      return this.spr_u2031_;
   }

   public sprice spr_u246B__u21C7_/* $VF was: spr⑫⇇ */() {
      return this.spr_u201D_;
   }

   

   public sprnhe spr_u2534__u21C7_/* $VF was: spr┴⇇ */() {
      return this.spr_u2026_;
   }

   public static com.spire.presentation.packages.sprfce spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprfce recoveredValue0 = (com.spire.presentation.packages.sprfce)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprfce)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprfce);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprfce recoveredValue2 = (com.spire.presentation.packages.sprfce)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprfce)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprbne);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprfce recoveredValue6 = new com.spire.presentation.packages.sprfce((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprfce)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(("j\ro\u0004d\u0000oAl\u0003i\u0004`\u0015#\bmAd\u0004w(m\u0012w\u0000m\u0002f[#"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }


   public sprfce(java.lang.String arg0, com.spire.presentation.packages.sprice arg1, com.spire.presentation.packages.sprmee arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u203C_ = arg2;
      this.spr_u2026_ = null;
      return;
   }

   private sprfce(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(("A\u0000gAp\u0004r\u0014f\u000f`\u0004#\u0012j\u001bf[#"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 3)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjxl.spr_u2156__u201C_((java.lang.String)(("A\u0000gAp\u0004r\u0014f\u000f`\u0004#\u0012j\u001bf[#"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         java.util.Enumeration recoveredValue22 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
         java.util.Enumeration recoveredValue23 = recoveredValue22;
         looprecoveredValue24: while (true) {
            boolean recoveredValue25 = ((java.util.Enumeration)(recoveredValue23)).hasMoreElements();
            if ((recoveredValue25 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue26 = ((java.util.Enumeration)(recoveredValue23)).nextElement();
               com.spire.presentation.packages.spryte recoveredValue27 = com.spire.presentation.packages.spryte.spr_u2531__u201C_((java.lang.Object)(recoveredValue26));
               com.spire.presentation.packages.spryte recoveredValue28 = recoveredValue27;
               int recoveredValue29 = ((com.spire.presentation.packages.spryte)(recoveredValue27)).spr_u2502__uFEFF__u2014_();
               switch (recoveredValue29) {
                  case 1: {
                  com.spire.presentation.packages.sprfce recoveredValue30 = (com.spire.presentation.packages.sprfce)(this);
                  looprecoveredValue31: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprfce recoveredValue32 = (com.spire.presentation.packages.sprfce)(recoveredValue30);
                        recoveredValue30 = recoveredValue32;
                        continue looprecoveredValue31;
                     } else {
                        com.spire.presentation.packages.spraoe recoveredValue33 = com.spire.presentation.packages.spraoe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue28), (boolean)(((1 & 1) != 0)));
                        java.lang.String recoveredValue34 = ((com.spire.presentation.packages.spraoe)(recoveredValue33)).spr_u2327_();
                        ((com.spire.presentation.packages.sprfce)(recoveredValue30)).spr_u2031_ = recoveredValue34;
                        continue looprecoveredValue24;
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.packages.sprice recoveredValue35 = com.spire.presentation.packages.sprice.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue28), (boolean)(((1 & 1) != 0)));
                  this.spr_u201D_ = recoveredValue35;
                  continue looprecoveredValue24;
                  }
                  case 3: {
                  com.spire.presentation.packages.sprvva recoveredValue36 = ((com.spire.presentation.packages.spryte)(recoveredValue28)).spr_u2514__u2022_();
                  com.spire.presentation.packages.sprvva recoveredValue37 = recoveredValue36;
                  boolean recoveredValue38 = ((java.lang.Object)(recoveredValue36) instanceof com.spire.presentation.packages.spryte);
                  if ((recoveredValue38 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprnhe recoveredValue39 = com.spire.presentation.packages.sprnhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue37));
                     this.spr_u2026_ = recoveredValue39;
                     continue looprecoveredValue24;
                  } else {
                     com.spire.presentation.packages.sprmee recoveredValue40 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue37));
                     this.spr_u203C_ = recoveredValue40;
                     continue looprecoveredValue24;
                  }
                  }
                  default: {
                  java.lang.IllegalArgumentException recoveredValue50 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdgha.spr_u2156__u201C_((java.lang.String)((" O\u0006\u000e\u0016O\u0005\u000e\f[\u000fL\u0007\\X\u000e"))))))))).append((int)((((com.spire.presentation.packages.spryte)(recoveredValue28)).spr_u2502__uFEFF__u2014_())))))).toString())));
                  throw recoveredValue50;
                  }
               }
            }
         }
      }
   }

   public sprfce(java.lang.String arg0, com.spire.presentation.packages.sprice arg1, com.spire.presentation.packages.sprnhe arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u203C_ = null;
      this.spr_u2026_ = arg2;
      return;
   }
}
