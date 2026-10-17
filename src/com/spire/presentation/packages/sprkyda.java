package com.spire.presentation.packages;

public class sprkyda extends sprplda {
   private byte[] spr_u2031_;

   @Override
   public String toString() {
      sprghha sprghha = new sprghha();
      if (this.spr_u2031_ != null) {
         int i;
         int j = i = 0;
         sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprjhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("glU@h4"));

         for (; j < this.spr_u2031_.length; j = ++i) {
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(
               sprlyja.spr_u2026__u222E__uFEFF__u2014_/* $VF was: spr…∮﻿— */(this.spr_u2031_[i], sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("|&"), sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
            );
            if (i % 2 == 1) {
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(" ");
            }
         }
      }

      return sprghha.toString();
   }

   @Override
   public void spr_u258C__u215D_() {
      com.spire.presentation.packages.sprosda recoveredValue3 = new com.spire.presentation.packages.sprosda((byte[])((((com.spire.presentation.packages.sprosda)((((com.spire.presentation.packages.sprplda)(this)).spr_u201D_))).spr_u2540_())));
      com.spire.presentation.packages.sprosda recoveredValue4 = recoveredValue3;
      byte recoveredValue5 = ((com.spire.presentation.packages.sprosda)(recoveredValue3)).spr_u232E__u00AC_();
      java.lang.Byte recoveredValue6 = java.lang.Byte.valueOf((byte)(recoveredValue5));
      int recoveredValue7 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue6), (int)(6));
      if (!(recoveredValue7 == 48)) {
         com.spire.presentation.packages.sprquha recoveredValue11 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprjhb.spr_u2156__u201C_((java.lang.String)(("egZh@`H)m|XaC{E}UBIpemIgX`J`I{\flT}Ig_`Cg"))))));
         throw recoveredValue11;
      }
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue12);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         int recoveredValue16 = ((com.spire.presentation.packages.sprosda)(recoveredValue4)).spr_u2593__u00AC_();
         if (recoveredValue14 >= recoveredValue16) {
            return;
         } else {
            com.spire.presentation.packages.sprosda recoveredValue17 = ((com.spire.presentation.packages.sprosda)(recoveredValue4)).spr_u232C__u00A9_((int)(recoveredValue13));
            com.spire.presentation.packages.sprosda recoveredValue18 = recoveredValue17;
            byte recoveredValue19 = ((com.spire.presentation.packages.sprosda)(recoveredValue17)).spr_u232E__u00AC_();
            switch (recoveredValue19) {
               case -128: {
               com.spire.presentation.packages.sprkyda recoveredValue20 = (com.spire.presentation.packages.sprkyda)(this);
               looprecoveredValue21: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprkyda recoveredValue22 = (com.spire.presentation.packages.sprkyda)(recoveredValue20);
                     recoveredValue20 = recoveredValue22;
                     continue looprecoveredValue21;
                  } else {
                     byte[] recoveredValue23 = ((com.spire.presentation.packages.sprosda)(recoveredValue18)).spr_u2540_();
                     ((com.spire.presentation.packages.sprkyda)(recoveredValue20)).spr_u2031_ = recoveredValue23;
                     int recoveredValue24 = recoveredValue13 + (1);
                     int recoveredValue25 = (int)(recoveredValue24);
                     int recoveredValue26 = (int)(recoveredValue24);
                     recoveredValue13 = recoveredValue25;
                     recoveredValue14 = recoveredValue26;
                     continue looprecoveredValue15;
                  }
               }
               }
               default: {
               int recoveredValue27 = recoveredValue13 + (1);
               int recoveredValue28 = (int)(recoveredValue27);
               int recoveredValue29 = (int)(recoveredValue27);
               recoveredValue13 = recoveredValue28;
               recoveredValue14 = recoveredValue29;
               continue looprecoveredValue15;
               }
            }
         }
      }
   }

   public byte[] spr_u2503__u21AE_/* $VF was: spr┃↮ */() {
      return this.spr_u2031_ == null ? null : (byte[])this.spr_u2031_.clone();
   }

   public sprkyda(sprplda sprplda) {
      super(sprplda);
   }

   public sprkyda(sprosda sprosda) {
      super(sprosda);
   }

   public sprkyda() {
      this.spr_u203C_ = "2.5.29.35";
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("eaP|KfM`]4oq]4mpAzP}B}Af");
   }
}
