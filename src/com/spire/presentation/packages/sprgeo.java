package com.spire.presentation.packages;

@sprtea
public class sprgeo extends sprflo {
   private int spr_u203C_;
   private sprpdja spr_u201D_ ;
   private boolean spr_u2031_;

   public static byte[] spr_u2513__u2514_/* $VF was: spr┓└ */(sprdfo sprdfo, sprlmo sprlmo) {
      sprgeo sprgeo = new sprgeo(sprdfo, sprlmo);

      try {
         return sprgeo.spr_u00A7__u2518_/* $VF was: spr§┘ */();
      } finally {
         if (sprgeo != null) {
            sprgeo.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         }
      }
   }

   @Override
   public boolean spr_u215F__u2513_/* $VF was: spr⅟┓ */() {
      if (this.spr_u25A8__u2514_/* $VF was: spr▨└ */().spr_u2583_/* $VF was: spr▃ */() == 1574) {
         if (this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u2592__u2503_/* $VF was: spr▒┃ */() != 15) {
            return false;
         } else {
            this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u201C__u2514_/* $VF was: spr“└ */();
            int i = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u232C__u2503_/* $VF was: spr⌬┃ */();
            int j = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u232C__u2503_/* $VF was: spr⌬┃ */();
            int k = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u232C__u2503_/* $VF was: spr⌬┃ */();
            if (i == 1128680791 && j == 1 && k == 65536) {
               this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u201C__u2514_/* $VF was: spr“└ */();
               this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u232C__u2503_/* $VF was: spr⌬┃ */();
               int l = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u232C__u2503_/* $VF was: spr⌬┃ */();
               int i1 = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u232C__u2503_/* $VF was: spr⌬┃ */();
               int j1 = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u232C__u2503_/* $VF was: spr⌬┃ */();
               int k1 = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u232C__u2503_/* $VF was: spr⌬┃ */();
               byte[] abyte = this.spr_u2447__u2514_/* $VF was: spr⑇└ */().spr_u2046__u2514_/* $VF was: spr⁆└ */(i1);
               this.spr_u201D_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
               this.spr_u203C_++;
               this.spr_u2031_ = k1 == this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */() && j1 == 0 && l == this.spr_u203C_;
               return this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */() < k1;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.dispose();
         this.spr_u201D_ = null;
      }
   }

   private byte[] spr_u00A7__u2518_() {
      com.spire.presentation.packages.sprmrn recoveredValue0 = ((com.spire.presentation.packages.sprgeo)(this)).spr_u2589__u2514_((boolean)(((0 & 1) != 0)));
      com.spire.presentation.packages.sprpdja recoveredValue1 = this.spr_u201D_;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprpdja)(recoveredValue1)).spr_u2584__u222B_();
      byte[] recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = this.spr_u2031_;
      if ((recoveredValue4 ? 1 : 0) == 0) {
         return (byte[])(null);
      } else {
         int recoveredValue5 = recoveredValue3.length;
         if (recoveredValue5 <= 0) {
            return (byte[])(null);
         } else {
            return (byte[])(recoveredValue3);
         }
      }
   }


   private sprgeo(com.spire.presentation.packages.sprdfo arg0, com.spire.presentation.packages.sprlmo arg1) {
      super((com.spire.presentation.packages.sprdfo)(arg0), (com.spire.presentation.packages.sprlmo)(arg1));
      com.spire.presentation.packages.sprpdja recoveredValue1 = new com.spire.presentation.packages.sprpdja();
      this.spr_u201D_ = recoveredValue1;
      return;
   }
}
