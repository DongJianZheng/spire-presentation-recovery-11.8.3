package com.spire.presentation.packages;

public class sprptf {
   private static final byte[] spr_u2026_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(
      sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("]'H>V;\u0018l\nrZ&L:\u0018+W\u007f\u000ek\u0015=A+]\u007fK+Y+]~")
   );
   private final sprgf spr_u203C_;
   private final sprgf spr_u201D_;
   private final sprzag spr_u2031_ ;

   public int spr_u250B__u2243_/* $VF was: spr┋≃ */(byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, int k) {
      byte[] abyte4 = new byte[32];
      byte b0 = 1;
      byte[] abyte3 = abyte4;

      int l;
      for (int i1 = l = 0; i1 < 32; i1 = l) {
         int j1 = l;
         b0 = (byte)(abyte1[j + l] ^ abyte2[k + l]);
         l++;
         abyte3[j1] = b0;
      }

      return this.spr_u2530__u2242_/* $VF was: spr┰≂ */(abyte, i, abyte3, 0);
   }

   public int spr_u2022__u2243_/* $VF was: spr•≃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      byte[] abyte3 = new byte[64];
      byte b0 = 1;
      byte[] abyte2 = abyte3;

      int k;
      for (int l = k = 0; l < 32; l = k) {
         abyte2[k] = abyte1[j + k];
         int i2 = k + 32;
         b0 = spr_u2026_[k];
         k++;
         abyte2[i2] = b0;
      }

      this.spr_u2031_.spr_u25A4__u2242_/* $VF was: spr▤≂ */(abyte2, abyte2);

      for (int i1 = k = 0; i1 < 32; i1 = k) {
         int k1 = k;
         b0 = (byte)(abyte2[k] ^ abyte1[j + k + 32]);
         k++;
         abyte2[k1] = b0;
      }

      this.spr_u2031_.spr_u25A4__u2242_/* $VF was: spr▤≂ */(abyte2, abyte2);

      for (int j1 = k = 0; j1 < 32; j1 = k) {
         int l1 = i + k;
         b0 = abyte2[k];
         k++;
         abyte[l1] = b0;
      }

      return 0;
   }

      public sprptf(com.spire.presentation.packages.sprgf arg0, com.spire.presentation.packages.sprgf arg1) {
      super();
      com.spire.presentation.packages.sprzag recoveredValue1 = new com.spire.presentation.packages.sprzag();
      this.spr_u2031_ = recoveredValue1;
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }


   public int spr_u2503__u2242_/* $VF was: spr┃≂ */(byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, int k) {
      byte[] abyte4 = new byte[64];
      byte b0 = 1;
      byte[] abyte3 = abyte4;

      int l;
      for (int i1 = l = 0; i1 < 64; i1 = l) {
         int j1 = l;
         b0 = (byte)(abyte1[j + l] ^ abyte2[k + l]);
         l++;
         abyte3[j1] = b0;
      }

      return this.spr_u2022__u2243_/* $VF was: spr•≃ */(abyte, i, abyte3, 0);
   }

   public sprgf spr_u2544__u2242_/* $VF was: spr╄≂ */() {
      return this.spr_u201D_;
   }

   public int spr_u2530__u2242_/* $VF was: spr┰≂ */(byte[] abyte, int i, byte[] abyte1, int j) {
      byte[] abyte3 = new byte[64];
      byte b0 = 1;
      byte[] abyte2 = abyte3;

      int k;
      for (int l = k = 0; l < 32; l = k) {
         abyte2[k] = abyte1[j + k];
         int k1 = k + 32;
         b0 = spr_u2026_[k];
         k++;
         abyte2[k1] = b0;
      }

      this.spr_u2031_.spr_u25A4__u2242_/* $VF was: spr▤≂ */(abyte2, abyte2);

      for (int i1 = k = 0; i1 < 32; i1 = k) {
         int j1 = i + k;
         b0 = abyte2[k];
         k++;
         abyte[j1] = b0;
      }

      return 0;
   }

   public int spr_u2591__u2242_/* $VF was: spr░≂ */(byte[] abyte, int i, byte[] abyte1, int j) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, j);
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      return 0;
   }

      public sprptf(com.spire.presentation.packages.sprgf arg0) {
      this((com.spire.presentation.packages.sprgf)(arg0), (com.spire.presentation.packages.sprgf)(null));
      return;
   }

}
