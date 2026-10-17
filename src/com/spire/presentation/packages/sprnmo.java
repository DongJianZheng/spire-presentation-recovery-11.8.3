package com.spire.presentation.packages;

@sprtea
public class sprnmo implements sprrt {
   private int[] spr_u00B6_;
   private int spr_u201C_;
   private float spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private sprwbp spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_ = 0;

   @Override
   public int spr_u2157__u00AC_/* $VF was: spr⅗¬ */() {
      return this.spr_u2020_;
   }

   @sprtea
   public void spr_u2532__u2509_/* $VF was: spr┲┉ */(sprwbp sprwbp) {
      this.spr_u203C_ = sprwbp;
   }

   @sprtea
   public sprnmo() {
      this.spr_u2018_ = 1.0F;
      this.spr_u203C_ = sprwbp.spr_u251D_;
      this.spr_u201C_ = 0;
      this.spr_u2026_ = 1;
   }

   @Override
   public int spr_u2583_/* $VF was: spr▃ */() {
      return 2;
   }

   @sprtea
   public sprtbp spr_u2585__u250F_/* $VF was: spr▅┏ */(sprwbp sprwbp) {
      sprtbp sprtbpx;
      sprtbp sprtbp;
      switch (this.spr_u2026_) {
         case 0:

            return null;
         case 1:
         default:
            sprtbp = sprtbpx = new sprtbp(this.spr_u203C_, this.spr_u2018_);
            break;
         case 2:
            sprhlp sprhlp = new sprhlp(this.spr_u201C_, this.spr_u203C_, sprwbp);
            sprtbp = sprtbpx = new sprtbp(sprhlp, this.spr_u2018_);
            break;
         case 3:
            sprpip sprpip = new sprpip(this.spr_u201D_, 0);
            sprtbp = sprtbpx = new sprtbp(sprpip, this.spr_u2018_);
      }

      spr_u2159__u250F_/* $VF was: spr⅙┏ */(sprtbp, this.spr_u2031_ & 15, this.spr_u00B6_);
      spr_u2524__u2513_/* $VF was: spr┤┓ */(sprtbpx, this.spr_u2031_ & 3840);
      spr_u3180__u250F_/* $VF was: sprㆀ┏ */(sprtbpx, this.spr_u2031_ & 61440);
      return sprtbpx;
   }

   @Override
   public void spr_u2555__u00A9_/* $VF was: spr╕© */(int i) {
      this.spr_u2020_ = i;
   }

   @sprtea
   public void spr_u258E__u2513_/* $VF was: spr▎┓ */(sprhio sprhio) {
      this.spr_u2020_ = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      int i = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      int j = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2031_ = (int)(sprhio.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L);
      this.spr_u2018_ = sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */(), 1);
      int k = (int)(sprhio.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L);
      sprnmo sprnmo;
      if (k != 0 && k != 2) {
         sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         sprnmo = this;
      } else {
         sprnmo = this;
         this.spr_u203C_ = sprhio.spr_u2247__u2515_/* $VF was: spr≇┕ */();
      }

      sprnmo.spr_u201C_ = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      if ((k & 2) == 2) {
         this.spr_u2026_ = 2;
      }

      this.spr_u00B6_ = sprhio.spr_u2595__u2514_/* $VF was: spr▕└ */();
      if (k == 6) {
         this.spr_u2026_ = 3;
         sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         this.spr_u201D_ = sprsto.spr_u25A7__u251B_/* $VF was: spr▧┛ */(sprhio, i, j);
      }

      this.spr_u2507__u2513_/* $VF was: spr┇┓ */();
   }

   @sprtea
   public void spr_u2531__u2513_/* $VF was: spr┱┓ */(sprhio sprhio) {
      this.spr_u2020_ = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2031_ = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2018_ = sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */(), 1);
      sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u203C_ = sprhio.spr_u2247__u2515_/* $VF was: spr≇┕ */();
      this.spr_u2507__u2513_/* $VF was: spr┇┓ */();
   }

   @sprtea
   public void spr_u2554__u2513_/* $VF was: spr╔┓ */(sprkko sprkko) {
      this.spr_u2031_ = sprkko.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      this.spr_u2018_ = sprrgga.spr_u2556__u2042__uFEFF__u2014_/* $VF was: spr╖⁂﻿— */(sprkko.spr_u2592__u2503_/* $VF was: spr▒┃ */(), (short)1);
      sprkko.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      this.spr_u203C_ = sprkko.spr_u2247__u2515_/* $VF was: spr≇┕ */();
      this.spr_u2507__u2513_/* $VF was: spr┇┓ */();
   }

   @sprtea
   public void spr_u2243__u2513_/* $VF was: spr≃┓ */(int i) {
      this.spr_u2031_ = i;
      this.spr_u2507__u2513_/* $VF was: spr┇┓ */();
   }

   private void spr_u2507__u2513_() {
      if ((this.spr_u2031_ & 15) == 5) {
         this.spr_u2026_ = 0;
      }

   }

   private static void spr_u2159__u250F_(com.spire.presentation.packages.sprtbp arg0, int arg1, int[] arg2) {
      switch (arg1) {
         case 0: {
         com.spire.presentation.packages.sprtbp recoveredValue0 = (com.spire.presentation.packages.sprtbp)(arg0);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprtbp recoveredValue2 = (com.spire.presentation.packages.sprtbp)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               ((com.spire.presentation.packages.sprtbp)(recoveredValue0)).spr_u2022__u2520_((int)(0));
               return;
            }
         }
         }
         case 1: {
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u2022__u2520_((int)(1));
         return;
         }
         case 2: {
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u2022__u2520_((int)(2));
         return;
         }
         case 3: {
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u2022__u2520_((int)(3));
         return;
         }
         case 4: {
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u2022__u2520_((int)(4));
         return;
         }
         case 5: case 6: default: {
         return;
         }
         case 7: {
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u2022__u2520_((int)(5));
         float recoveredValue3 = ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u222B__u00AC_();
         float[] recoveredValue4 = com.spire.presentation.packages.sprnmo.spr_u25A5__u2513_((int[])(arg2), (float)(recoveredValue3));
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u232D__u2520_((float[])(recoveredValue4));
         return;
         }
      }
   }

   private static void spr_u3180__u250F_(com.spire.presentation.packages.sprtbp arg0, int arg1) {
      switch (arg1) {
         case 0: {
         com.spire.presentation.packages.sprtbp recoveredValue0 = (com.spire.presentation.packages.sprtbp)(arg0);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprtbp recoveredValue2 = (com.spire.presentation.packages.sprtbp)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               ((com.spire.presentation.packages.sprtbp)(recoveredValue0)).spr_u2589__u00AC_((int)(2));
               return;
            }
         }
         }
         case 4096: {
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u2589__u00AC_((int)(1));
         return;
         }
         case 8192: {
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u2589__u00AC_((int)(0));
         return;
         }
         default: {
         java.lang.IllegalStateException recoveredValue6 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.spruuc.spr_u2156__u201C_((java.lang.String)(("<\u001f\u0002\u001f\u0006\u0006\u0007Q\u0019\u0014\u0007Q\u0003\u001e\u0000\u001fI\u0002\u001d\b\u0005\u0014G"))))));
         throw recoveredValue6;
         }
      }
   }

   private static void spr_u2524__u2513_(com.spire.presentation.packages.sprtbp arg0, int arg1) {
      switch (arg1) {
         case 0: {
         int recoveredValue0 = (int)(2);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               int recoveredValue3 = recoveredValue0;
               ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u2504__u2527_((int)(recoveredValue3));
               ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u257C__u2520_((int)(recoveredValue3));
               return;
            }
         }
         }
         case 256: {
         int recoveredValue4 = 1;
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u2504__u2527_((int)(recoveredValue4));
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u257C__u2520_((int)(recoveredValue4));
         return;
         }
         case 512: {
         int recoveredValue5 = 0;
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u2504__u2527_((int)(recoveredValue5));
         ((com.spire.presentation.packages.sprtbp)(arg0)).spr_u257C__u2520_((int)(recoveredValue5));
         return;
         }
         default: {
         java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprqqo.spr_u2156__u201C_((java.lang.String)(("\u0013_-_)F(\u00116T(\u0011#_\"\u0011%P6\u00115E?]#\u001f"))))));
         throw recoveredValue9;
         }
      }
   }

   private static float[] spr_u25A5__u2513_(int[] arg0, float arg1) {
      if (arg0 == null) {
         float[] recoveredValue0 = new float[0];
         return (float[])(recoveredValue0);
      } else {
         int recoveredValue1 = arg0.length;
         if (recoveredValue1 != 0) {
            int recoveredValue2 = arg0.length;
            float[] recoveredValue3 = new float[recoveredValue2];
            float[] recoveredValue4 = recoveredValue3;
            int recoveredValue5 = 0;
            int recoveredValue6 = (int)(recoveredValue5);
            int recoveredValue7 = (int)(0);
            looprecoveredValue8: while (true) {
               int recoveredValue9 = arg0.length;
               if (recoveredValue7 >= recoveredValue9) {
                  return (float[])(recoveredValue4);
               } else {
                  int recoveredValue10 = arg0[recoveredValue6];
                  float recoveredValue11 = (float)(recoveredValue10);
                  float recoveredValue12 = (recoveredValue11 / arg1);
                  int recoveredValue13 = recoveredValue6 + (1);
                  recoveredValue4[recoveredValue6] = recoveredValue12;
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(recoveredValue13);
                  recoveredValue6 = recoveredValue14;
                  recoveredValue7 = recoveredValue15;
                  continue looprecoveredValue8;
               }
            }
         } else {
            float[] recoveredValue16 = new float[0];
            return (float[])(recoveredValue16);
         }
      }
   }
}
