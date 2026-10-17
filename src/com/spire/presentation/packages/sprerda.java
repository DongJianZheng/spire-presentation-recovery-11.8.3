package com.spire.presentation.packages;

public class sprerda extends sprzuda {
   private boolean spr_u2018_;
   private spryhda spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;

   @Override
   public void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j) {
      if (!this.spr_u2018_) {
         this.spr_u2020_.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u203C_, 0, this.spr_u203C_.length, this.spr_u203C_, 0);
         this.spr_u2018_ = true;
      }

      this.spr_u2020_.spr_u2555__u2019_/* $VF was: spr╕’ */(abyte, i, j, abyte, i);
   }

   @Override
   public void spr_u250A__u2018_() {
      com.spire.presentation.packages.spryhda recoveredValue0 = this.spr_u2020_;
      ((com.spire.presentation.packages.spryhda)(recoveredValue0)).spr_u250A__u2018_();
      this.spr_u2579__u215B_();
      this.spr_u2018_ = ((0 & 1) != 0);
      return;
   }

   @Override
   public void spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      if (this.spr_u2018_) {
         throw new sprcqq(
            spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7G\u001aH\u001bRTE\u001cG\u001aA\u0011\u0006\u001fC\r\u0006\u0010S\u0006O\u001aATN\u0015U\u001c\u0006\u001bV\u0011T\u0015R\u001dI\u001a\b"
            )
         );
      }

      sprerda sprerda;
      if (abyte.length > 64) {
         sprerda = this;
         this.spr_u2031_ = this.spr_u2020_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte);
      } else {
         this.spr_u2031_ = spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), byte[].class);
         sprerda = this;
      }

      sprerda.spr_u2579__u215B_/* $VF was: spr╹⅛ */();
   }

   

   @Override
   public byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */() {
      if (!this.spr_u2018_) {
         this.spr_u2020_.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u203C_, 0, this.spr_u203C_.length, this.spr_u203C_, 0);
         this.spr_u2018_ = true;
      }

      byte[] abyte1 = new byte[0];
      boolean flag = true;
      this.spr_u2020_.spr_u222D__u2019_/* $VF was: spr∭’ */(abyte1, 0, 0);
      byte[] abyte = this.spr_u2020_.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
      this.spr_u2020_.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      this.spr_u2020_.spr_u2555__u2019_/* $VF was: spr╕’ */(this.spr_u2026_, 0, this.spr_u2026_.length, this.spr_u2026_, 0);
      this.spr_u2020_.spr_u222D__u2019_/* $VF was: spr∭’ */(abyte, 0, abyte.length);
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      return this.spr_u2020_.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
   }

   

   @Override
   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return spresca.spr_u2502__u2158_/* $VF was: spr│⅘ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), byte[].class);
   }

   private void spr_u2579__u215B_() {
      byte[] recoveredValue0 = new byte[64];
      ((com.spire.presentation.packages.sprerda)(this)).spr_u203C_ = recoveredValue0;
      byte[] recoveredValue1 = new byte[64];
      ((com.spire.presentation.packages.sprerda)(this)).spr_u2026_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_;
         int recoveredValue7 = recoveredValue6.length;
         if (recoveredValue4 >= recoveredValue7) {
            byte[] recoveredValue8 = ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_;
            int recoveredValue9 = recoveredValue8.length;
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue9);
            looprecoveredValue13: while (true) {
               if (recoveredValue12 >= 64) {
                  return;
               } else {
                  byte[] recoveredValue14 = ((com.spire.presentation.packages.sprerda)(this)).spr_u203C_;
                  recoveredValue14[recoveredValue11] = (byte)(54);
                  byte[] recoveredValue15 = ((com.spire.presentation.packages.sprerda)(this)).spr_u2026_;
                  int recoveredValue16 = recoveredValue11 + (1);
                  recoveredValue15[recoveredValue11] = (byte)(92);
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue16);
                  recoveredValue11 = recoveredValue17;
                  recoveredValue12 = recoveredValue18;
                  continue looprecoveredValue13;
               }
            }
         } else {
            byte[] recoveredValue19 = ((com.spire.presentation.packages.sprerda)(this)).spr_u203C_;
            byte[] recoveredValue20 = ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_;
            byte recoveredValue21 = recoveredValue20[recoveredValue3];
            java.lang.Byte recoveredValue22 = java.lang.Byte.valueOf((byte)(recoveredValue21));
            int recoveredValue23 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue22), (int)(6));
            int recoveredValue24 = (recoveredValue23 ^ 54);
            java.lang.Integer recoveredValue25 = java.lang.Integer.valueOf((int)(recoveredValue24));
            byte recoveredValue26 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue25), (int)(9));
            recoveredValue19[recoveredValue3] = recoveredValue26;
            byte[] recoveredValue27 = ((com.spire.presentation.packages.sprerda)(this)).spr_u2026_;
            byte[] recoveredValue28 = ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_;
            byte recoveredValue29 = recoveredValue28[recoveredValue3];
            java.lang.Byte recoveredValue30 = java.lang.Byte.valueOf((byte)(recoveredValue29));
            int recoveredValue31 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue30), (int)(6));
            int recoveredValue32 = (recoveredValue31 ^ 92);
            java.lang.Integer recoveredValue33 = java.lang.Integer.valueOf((int)(recoveredValue32));
            byte recoveredValue34 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue33), (int)(9));
            int recoveredValue35 = recoveredValue3 + (1);
            recoveredValue27[recoveredValue3] = recoveredValue34;
            int recoveredValue36 = (int)(recoveredValue35);
            int recoveredValue37 = (int)(recoveredValue35);
            recoveredValue3 = recoveredValue36;
            recoveredValue4 = recoveredValue37;
            continue looprecoveredValue5;
         }
      }
   }


   public sprerda() {
      super();
      com.spire.presentation.packages.sprbbia recoveredValue0 = com.spire.presentation.packages.sprbbia.spr_u2447__u203B_();
      this.spr_u2020_ = recoveredValue0;
      com.spire.presentation.packages.spryhda recoveredValue1 = ((com.spire.presentation.packages.sprerda)(this)).spr_u2020_;
      int recoveredValue2 = ((com.spire.presentation.packages.spryhda)(recoveredValue1)).spr_u2122__u2446_();
      ((com.spire.presentation.packages.spryhda)(this)).spr_u2031_ = recoveredValue2;
      byte[] recoveredValue3 = new byte[64];
      byte[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprbqha recoveredValue6 = new com.spire.presentation.packages.sprbqha();
      ((com.spire.presentation.packages.sprbqha)(recoveredValue6)).spr_u2550__u222D__uFEFF__u2014_((byte[])(recoveredValue4));
      com.spire.presentation.packages.sprvvja recoveredValue7 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue4));
      java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprvvja)(recoveredValue7)).spr_u322E__u20DE__u2013_();
      java.lang.Class recoveredValue9 = byte[].class;
      java.lang.Object recoveredValue10 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue8), (java.lang.Class)(recoveredValue9));
      byte[] recoveredValue11 = (byte[])((java.lang.Object)(recoveredValue10));
      ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_ = recoveredValue11;
      ((com.spire.presentation.packages.sprerda)(this)).spr_u250A__u2018_();
      return;
   }

   public sprerda(com.spire.presentation.packages.spryhda arg0, byte[] arg1) {
      super();
      this.spr_u2020_ = arg0;
      com.spire.presentation.packages.spryhda recoveredValue0 = ((com.spire.presentation.packages.sprerda)(this)).spr_u2020_;
      int recoveredValue1 = ((com.spire.presentation.packages.spryhda)(recoveredValue0)).spr_u2122__u2446_();
      ((com.spire.presentation.packages.spryhda)(this)).spr_u2031_ = recoveredValue1;
      int recoveredValue2 = arg1.length;
      if (recoveredValue2 <= 64) {
         com.spire.presentation.packages.sprvvja recoveredValue3 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg1));
         java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sprvvja)(recoveredValue3)).spr_u322E__u20DE__u2013_();
         java.lang.Class recoveredValue5 = byte[].class;
         java.lang.Object recoveredValue6 = com.spire.presentation.packages.spresca.spr_u2502__u2158_((java.lang.Object)(recoveredValue4), (java.lang.Class)(recoveredValue5));
         byte[] recoveredValue7 = (byte[])((java.lang.Object)(recoveredValue6));
         ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_ = recoveredValue7;
         ((com.spire.presentation.packages.sprerda)(this)).spr_u250A__u2018_();
         return;
      } else {
         com.spire.presentation.packages.spryhda recoveredValue8 = ((com.spire.presentation.packages.sprerda)(this)).spr_u2020_;
         byte[] recoveredValue9 = ((com.spire.presentation.packages.spryhda)(recoveredValue8)).spr_u2518__u215C_((byte[])(arg1));
         ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_ = recoveredValue9;
         ((com.spire.presentation.packages.sprerda)(this)).spr_u250A__u2018_();
         return;
      }
   }
}
