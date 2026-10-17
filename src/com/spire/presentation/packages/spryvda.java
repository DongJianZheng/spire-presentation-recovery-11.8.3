package com.spire.presentation.packages;

public class spryvda extends spryhda {
   private boolean spr_u203C_;
   private spryhda spr_u201D_ ;
   private spryhda spr_u2031_ ;

   public byte[] spr_u244A__u215D_/* $VF was: spr⑊⅝ */(sprrtda sprrtda) {
      if (sprrtda == null) {
         throw new sprvlia(sprgxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0015o\u000fu\u0012{\\w\u0019e"));
      }

      sprnxda sprnxda = new sprnxda(sprrtda);
      sprnxda.spr_u2500__u215F_/* $VF was: spr─⅟ */(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007E\u007fR\u0002@{"));
      return sprnxda.spr_uFE3B__u215E_/* $VF was: spr︻⅞ */(this.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */());
   }

   

   @Override
   public void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j) {
      if (!this.spr_u203C_) {
         this.spr_u203C_ = true;
      }

      this.spr_u201D_.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, i, j, abyte, i);
      this.spr_u2031_.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, i, j, abyte, i);
   }

   @Override
   public byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */() {
      if (!this.spr_u203C_) {
         this.spr_u203C_ = true;
      }

      byte[] abyte1 = new byte[0];
      boolean flag = true;
      this.spr_u201D_.spr_u222D__u2019_/* $VF was: spr∭’ */(abyte1, 0, 0);
      byte[] abyte2 = new byte[0];
      boolean flag1 = true;
      this.spr_u2031_.spr_u222D__u2019_/* $VF was: spr∭’ */(abyte2, 0, 0);
      abyte2 = new byte[36];
      flag1 = true;
      byte[] abyte = abyte2;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */()), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, 16
      );
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */()), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 16, 20
      );
      return abyte;
   }

   @Override
   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      this.spr_u201D_.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      this.spr_u2031_.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      this.spr_u203C_ = false;
   }

   public boolean spr_u25D1__u215B_/* $VF was: spr◑⅛ */(sprrtda sprrtda, byte[] abyte) {
      if (sprrtda == null) {
         throw new sprvlia(sprgxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0015o\u000fu\u0012{\\w\u0019e"));
      }

      if (abyte == null) {
         throw new sprkyja(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("s-c\u0019h-o+u?s/"));
      }

      sprsqda sprsqda = new sprsqda(sprrtda);
      sprsqda.spr_u2500__u215F_/* $VF was: spr─⅟ */(sprgxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q8)/T=-"));
      return sprsqda.spr_u2506_/* $VF was: spr┆ */(this.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */(), abyte);
   }


   public spryvda() {
      super();
      com.spire.presentation.packages.sprbbia recoveredValue0 = com.spire.presentation.packages.sprbbia.spr_u2447__u203B_();
      this.spr_u201D_ = recoveredValue0;
      com.spire.presentation.packages.sprwtha recoveredValue1 = com.spire.presentation.packages.sprwtha.spr_u2447__u203B_();
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.spryhda recoveredValue2 = ((com.spire.presentation.packages.spryvda)(this)).spr_u201D_;
      int recoveredValue3 = ((com.spire.presentation.packages.spryhda)(recoveredValue2)).spr_u2122__u2446_();
      com.spire.presentation.packages.spryhda recoveredValue4 = ((com.spire.presentation.packages.spryvda)(this)).spr_u2031_;
      int recoveredValue5 = ((com.spire.presentation.packages.spryhda)(recoveredValue4)).spr_u2122__u2446_();
      int recoveredValue6 = (recoveredValue3 + recoveredValue5);
      ((com.spire.presentation.packages.spryhda)(this)).spr_u2031_ = recoveredValue6;
      return;
   }
}
