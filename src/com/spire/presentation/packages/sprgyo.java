package com.spire.presentation.packages;

@sprtea
public class sprgyo extends sprgxo {
   public boolean spr_u2019_;
   private static final int spr_u00B6_ = 1;
   private static final int spr_u201C_ = 64;
   private static final int spr_u2018_ = 128;
   private static final int spr_u2020_ = 8;
   public byte[] spr_u2026_;
   public byte[] spr_u203C_;
   private static final int spr_u201D_ = 256;
   private static final int spr_u2031_ = 32;

   public void spr_u2587__u2524_/* $VF was: spr▇┤ */(sprmzo sprmzo) {
      sprpdja sprpdja = new sprpdja();

      try {
         sprruo sprruo = new sprruo(sprpdja);

         int i;
         do {
            i = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
            int j = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
            byte[] abyte;
            byte[] abyte1 = abyte = sprmzo.spr_u2046__u2514_/* $VF was: spr⁆└ */(spr_u2155__u251D_/* $VF was: spr⅕┝ */(i));
            sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(i & 65535);
            sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(j & 65535);
            sprruo.spr_u2581__u2513_/* $VF was: spr▁┓ */(abyte1, 0, abyte.length);
         } while (spr_u258B__u251D_/* $VF was: spr▋┝ */(i));

         this.spr_u2019_ = spr_u25D0__u251D_/* $VF was: spr◐┝ */(i);
         this.spr_u2026_ = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static com.spire.presentation.packages.sprgyo spr_u2510__u251D_(com.spire.presentation.packages.sprmzo arg0) {
      com.spire.presentation.packages.sprgyo recoveredValue1 = new com.spire.presentation.packages.sprgyo();
      com.spire.presentation.packages.sprgyo recoveredValue2 = recoveredValue1;
      short recoveredValue3 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2592__u2503_();
      ((com.spire.presentation.packages.sprgxo)(recoveredValue1)).spr_u2026_ = recoveredValue3;
      short recoveredValue4 = ((com.spire.presentation.packages.sprgxo)(recoveredValue1)).spr_u2026_;
      if (!(recoveredValue4 < 0)) {
         java.lang.IllegalStateException recoveredValue8 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprnra.spr_u2156__u201C_((java.lang.String)(("x\u0000G\u000f]\u0007UNR\u0001_\u001a^\u001bC\u001d\u0011\u0000D\u0003S\u000bC@"))))));
         throw recoveredValue8;
      }
      short recoveredValue9 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2592__u2503_();
      ((com.spire.presentation.packages.sprgxo)(recoveredValue2)).spr_u2031_ = recoveredValue9;
      short recoveredValue10 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2592__u2503_();
      ((com.spire.presentation.packages.sprgxo)(recoveredValue2)).spr_u201D_ = recoveredValue10;
      short recoveredValue11 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2592__u2503_();
      ((com.spire.presentation.packages.sprgxo)(recoveredValue2)).spr_u2020_ = recoveredValue11;
      short recoveredValue12 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2592__u2503_();
      ((com.spire.presentation.packages.sprgxo)(recoveredValue2)).spr_u203C_ = recoveredValue12;
      ((com.spire.presentation.packages.sprgyo)(recoveredValue2)).spr_u2587__u2524_((com.spire.presentation.packages.sprmzo)(arg0));
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprgyo)(recoveredValue2)).spr_u2019_;
      if ((recoveredValue13 ? 1 : 0) == 0) {
         return (com.spire.presentation.packages.sprgyo)(recoveredValue2);
      } else {
         int recoveredValue14 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u201C__u2514_();
         int recoveredValue15 = recoveredValue14;
         int recoveredValue16 = (recoveredValue15 & 65535);
         byte[] recoveredValue17 = ((com.spire.presentation.packages.sprmzo)(arg0)).spr_u2046__u2514_((int)(recoveredValue16));
         ((com.spire.presentation.packages.sprgyo)(recoveredValue2)).spr_u203C_ = recoveredValue17;
         return (com.spire.presentation.packages.sprgyo)(recoveredValue2);
      }
   }

   @Override
   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      super.spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo);
      sprruo.spr_u2581__u2513_/* $VF was: spr▁┓ */(this.spr_u2026_, 0, this.spr_u2026_.length);
      if (this.spr_u2019_) {
         sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u203C_.length);
         sprruo.spr_u2581__u2513_/* $VF was: spr▁┓ */(this.spr_u203C_, 0, this.spr_u203C_.length);
      }
   }

   private static boolean spr_u25D0__u251D_(int arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sproup.spr_u203C__u252B_((int)(arg0), (int)(256));
      return recoveredValue0;
   }

   private static boolean spr_u258B__u251D_(int arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sproup.spr_u203C__u252B_((int)(arg0), (int)(32));
      return recoveredValue0;
   }

   private static int spr_u2155__u251D_(int arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sproup.spr_u203C__u252B_((int)(arg0), (int)(1));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         int recoveredValue1 = 2;
         boolean recoveredValue2 = com.spire.presentation.packages.sproup.spr_u203C__u252B_((int)(arg0), (int)(8));
         if ((recoveredValue2 ? 1 : 0) == 0) {
            boolean recoveredValue3 = com.spire.presentation.packages.sproup.spr_u203C__u252B_((int)(arg0), (int)(64));
            if ((recoveredValue3 ? 1 : 0) == 0) {
               boolean recoveredValue4 = com.spire.presentation.packages.sproup.spr_u203C__u252B_((int)(arg0), (int)(128));
               if ((recoveredValue4 ? 1 : 0) == 0) {
                  return (int)(recoveredValue1);
               } else {
                  int recoveredValue5 = recoveredValue1 + (8);
                  return (int)(recoveredValue5);
               }
            } else {
               int recoveredValue6 = recoveredValue1 + (4);
               return (int)(recoveredValue6);
            }
         } else {
            int recoveredValue7 = recoveredValue1 + (2);
            return (int)(recoveredValue7);
         }
      } else {
         int recoveredValue8 = 4;
         boolean recoveredValue9 = com.spire.presentation.packages.sproup.spr_u203C__u252B_((int)(arg0), (int)(8));
         if ((recoveredValue9 ? 1 : 0) == 0) {
            boolean recoveredValue10 = com.spire.presentation.packages.sproup.spr_u203C__u252B_((int)(arg0), (int)(64));
            if ((recoveredValue10 ? 1 : 0) == 0) {
               boolean recoveredValue11 = com.spire.presentation.packages.sproup.spr_u203C__u252B_((int)(arg0), (int)(128));
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  return (int)(recoveredValue8);
               } else {
                  int recoveredValue12 = recoveredValue8 + (8);
                  return (int)(recoveredValue12);
               }
            } else {
               int recoveredValue13 = recoveredValue8 + (4);
               return (int)(recoveredValue13);
            }
         } else {
            int recoveredValue14 = recoveredValue8 + (2);
            return (int)(recoveredValue14);
         }
      }
   }
}
