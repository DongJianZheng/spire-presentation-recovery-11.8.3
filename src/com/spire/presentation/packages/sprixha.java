package com.spire.presentation.packages;

public class sprixha extends sprzuda {
   private boolean spr_u203C_;
   private spruqda spr_u201D_;
   private spruwha spr_u2031_;

   public sprixha(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprukz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&J6f1T"));
      }

      this.spr_u253E__u222D__uFEFF__u2014_/* $VF was: spr┾∭﻿— */("TripleDES", abyte);
   }

   public void spr_u2242__u2592_/* $VF was: spr≂▒ */(int i) {
      this.spr_u2031_.spr_u2242__u2592_/* $VF was: spr≂▒ */(i);
   }

   @Override
   public byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */() {
      if (this.spr_u203C_) {
         throw new sprofia("MACTripleDES");
      }

      this.spr_u203C_ = false;
      return this.spr_u201D_.spr_u2502__u00AE_/* $VF was: spr│® */();
   }

   public int spr_u322C__u20DD__u222F_/* $VF was: spr㈬⃝∯ */() {
      return this.spr_u2031_.spr_u322C__u20DD__u222F_/* $VF was: spr㈬⃝∯ */();
   }

   @Override
   public void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_) {
         throw new sprofia("MACTripleDES");
      }

      if (!this.spr_u203C_) {
         this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
         this.spr_u203C_ = true;
      }

      this.spr_u201D_.spr_u222F__u215E_/* $VF was: spr∯⅞ */(abyte, i, j);
   }

   @Override
   public void spr_u250A__u2018_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprofia recoveredValue3 = new com.spire.presentation.packages.sprofia((java.lang.String)(("MACTripleDES")));
         throw recoveredValue3;
      }
      ((com.spire.presentation.packages.spryhda)(this)).spr_u203C_ = 0;
      com.spire.presentation.packages.spruqda recoveredValue4 = ((com.spire.presentation.packages.sprixha)(this)).spr_u201D_;
      byte[] recoveredValue5 = ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_;
      ((com.spire.presentation.packages.spruqda)(recoveredValue4)).spr_u224B__u215F_((byte[])(recoveredValue5));
      return;
   }

   @Override
   public void spr_u257A__u2502_(boolean arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return;
      } else {
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_;
         if (recoveredValue1 == null) {
            com.spire.presentation.packages.spruwha recoveredValue2 = ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_;
            if (recoveredValue2 == null) {
               if ((arg0 ? 1 : 0) == 0) {
                  super.spr_u257A__u2502_((boolean)(arg0));
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_ = ((1 & 1) != 0);
                  return;
               } else {
                  ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_ = null;
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_ = null;
                  super.spr_u257A__u2502_((boolean)(arg0));
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_ = ((1 & 1) != 0);
                  return;
               }
            } else {
               com.spire.presentation.packages.spruwha recoveredValue3 = ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_;
               ((com.spire.presentation.packages.spruwha)(recoveredValue3)).spr_u222D_();
               if ((arg0 ? 1 : 0) == 0) {
                  super.spr_u257A__u2502_((boolean)(arg0));
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_ = ((1 & 1) != 0);
                  return;
               } else {
                  ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_ = null;
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_ = null;
                  super.spr_u257A__u2502_((boolean)(arg0));
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_ = ((1 & 1) != 0);
                  return;
               }
            }
         } else {
            byte[] recoveredValue4 = ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_;
            byte[] recoveredValue5 = ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_;
            int recoveredValue6 = recoveredValue5.length;
            com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue4), (int)(0), (int)(recoveredValue6));
            com.spire.presentation.packages.spruwha recoveredValue7 = ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_;
            if (recoveredValue7 == null) {
               if ((arg0 ? 1 : 0) == 0) {
                  super.spr_u257A__u2502_((boolean)(arg0));
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_ = ((1 & 1) != 0);
                  return;
               } else {
                  ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_ = null;
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_ = null;
                  super.spr_u257A__u2502_((boolean)(arg0));
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_ = ((1 & 1) != 0);
                  return;
               }
            } else {
               com.spire.presentation.packages.spruwha recoveredValue8 = ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_;
               ((com.spire.presentation.packages.spruwha)(recoveredValue8)).spr_u222D_();
               if ((arg0 ? 1 : 0) == 0) {
                  super.spr_u257A__u2502_((boolean)(arg0));
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_ = ((1 & 1) != 0);
                  return;
               } else {
                  ((com.spire.presentation.packages.sprzuda)(this)).spr_u2031_ = null;
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_ = null;
                  super.spr_u257A__u2502_((boolean)(arg0));
                  ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_ = ((1 & 1) != 0);
                  return;
               }
            }
         }
      }
   }

   public sprixha(String s, byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprsxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("XXHtOF"));
      }

      if (s == null) {
         this.spr_u253E__u222D__uFEFF__u2014_/* $VF was: spr┾∭﻿— */("TripleDES", abyte);
      } else {
         this.spr_u253E__u222D__uFEFF__u2014_/* $VF was: spr┾∭﻿— */(s, abyte);
      }
   }

   public sprixha() {
      this.spr_u253E__u222D__uFEFF__u2014_/* $VF was: spr┾∭﻿— */("TripleDES", null);
   }

   private void spr_u253E__u222D__uFEFF__u2014_(java.lang.String arg0, byte[] arg1) {
      com.spire.presentation.packages.spruwha recoveredValue0 = com.spire.presentation.packages.spruwha.spr_u252D__u215B_((java.lang.String)(arg0));
      ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.spruwha recoveredValue1 = ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_;
      ((com.spire.presentation.packages.spruwha)(recoveredValue1)).spr_u2242__u2592_((int)(3));
      if (arg1 == null) {
         com.spire.presentation.packages.spruwha recoveredValue2 = ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_;
         int recoveredValue3 = ((com.spire.presentation.packages.spruwha)(recoveredValue2)).spr_u257C_();
         ((com.spire.presentation.packages.spryhda)(this)).spr_u2031_ = recoveredValue3;
         com.spire.presentation.packages.spruwha recoveredValue4 = ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_;
         byte[] recoveredValue5 = ((com.spire.presentation.packages.spruwha)(recoveredValue4)).spr_u2447_();
         ((com.spire.presentation.packages.sprixha)(this)).spr_u2501__u2022_((byte[])(recoveredValue5));
         com.spire.presentation.packages.spruqda recoveredValue8 = new com.spire.presentation.packages.spruqda((com.spire.presentation.packages.sprpzda)((((com.spire.presentation.packages.sprixha)(this)).spr_u2031_)));
         ((com.spire.presentation.packages.sprixha)(this)).spr_u201D_ = recoveredValue8;
         ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_ = ((0 & 1) != 0);
         return;
      } else {
         com.spire.presentation.packages.spruwha recoveredValue9 = ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_;
         ((com.spire.presentation.packages.spruwha)(recoveredValue9)).spr_u2501__u2022_((byte[])(arg1));
         com.spire.presentation.packages.spruwha recoveredValue10 = ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_;
         int recoveredValue11 = ((com.spire.presentation.packages.spruwha)(recoveredValue10)).spr_u257C_();
         ((com.spire.presentation.packages.spryhda)(this)).spr_u2031_ = recoveredValue11;
         com.spire.presentation.packages.spruwha recoveredValue12 = ((com.spire.presentation.packages.sprixha)(this)).spr_u2031_;
         byte[] recoveredValue13 = ((com.spire.presentation.packages.spruwha)(recoveredValue12)).spr_u2447_();
         ((com.spire.presentation.packages.sprixha)(this)).spr_u2501__u2022_((byte[])(recoveredValue13));
         com.spire.presentation.packages.spruqda recoveredValue16 = new com.spire.presentation.packages.spruqda((com.spire.presentation.packages.sprpzda)((((com.spire.presentation.packages.sprixha)(this)).spr_u2031_)));
         ((com.spire.presentation.packages.sprixha)(this)).spr_u201D_ = recoveredValue16;
         ((com.spire.presentation.packages.sprixha)(this)).spr_u203C_ = ((0 & 1) != 0);
         return;
      }
   }
}
