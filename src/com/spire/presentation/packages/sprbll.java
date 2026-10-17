package com.spire.presentation.packages;

public abstract class sprbll implements sprpl, sprud {
   private final int spr_u2122_;
   private static final byte[] spr_u2021_;
   private byte[] spr_u2022_;
   private final sprbjl spr_u00AE_;
   private final sprbjl spr_u00A9_;
   private int spr_u2019_;
   private static final int spr_u00B6_ = 8192;
   private int spr_u201C_;
   private static final byte[] spr_u2018_;
   private static final byte[] spr_u2020_;
   private static final byte[] spr_u2026_;
   private boolean spr_u203C_;
   private final spriil spr_u201D_;
   private final byte[] spr_u2031_;

   static {
      byte[] abyte = new byte[1];
      boolean flag = true;
      abyte[0] = 7;
      spr_u2020_ = abyte;
      abyte = new byte[1];
      flag = true;
      abyte[0] = 11;
      spr_u2021_ = abyte;
      abyte = new byte[3];
      flag = true;
      abyte[0] = -1;
      abyte[1] = -1;
      abyte[2] = 6;
      spr_u2026_ = abyte;
      abyte = new byte[8];
      flag = true;
      abyte[0] = 3;
      abyte[1] = 0;
      abyte[2] = 0;
      abyte[3] = 0;
      abyte[4] = 0;
      abyte[5] = 0;
      abyte[6] = 0;
      abyte[7] = 0;
      spr_u2018_ = abyte;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2031_[0] = (byte)i;
      this.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, 1);
   }

   @Override
   public void spr_u2449_(byte[] arg0, int arg1, int arg2) {
      this.spr_u322E__u20DE__u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
      return;
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return sprbjl.spr_u2538__u2449_/* $VF was: spr┸⑉ */(this.spr_u00AE_);
   }

   @Override
   public int spr_u2511__u2013_/* $VF was: spr┑– */(byte[] abyte, int i, int j) {
      if (!this.spr_u203C_) {
         this.spr_u2527__u2449_/* $VF was: spr┧⑉ */();
      }

      if (j < 0) {
         throw new IllegalArgumentException(sprsnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("m7R8H0@yK,P)Q-\u00045A7C-L"));
      }

      sprbjl.spr_u2592__u2449_/* $VF was: spr▒⑉ */(this.spr_u00AE_, abyte, i, j);
      return j;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2122_ >> 1;
   }

   public void spr_u2502__u244A_(com.spire.presentation.packages.sprkhl arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprkhl)(arg0)).spr_u257C__u2031_();
      this.spr_u257C__u2449_((byte[])(recoveredValue0));
      ((com.spire.presentation.packages.sprbll)(this)).spr_u2504_();
      return;
   }

   @Override
   public int spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_) {
         throw new IllegalStateException("Already outputting");
      }

      int k = this.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sprbjl.spr_u2243__u244A_/* $VF was: spr≃⑊ */(this.spr_u00AE_);
      sprbjl.spr_u2243__u244A_/* $VF was: spr≃⑊ */(this.spr_u00A9_);
      this.spr_u201C_ = 0;
      this.spr_u2019_ = 0;
      this.spr_u203C_ = false;
   }

   public sprbll(int i, int j, int k, spriil spriil) {
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u00AE_ = new sprbjl(i, j);
      this.spr_u00A9_ = new sprbjl(i, j);
      this.spr_u2122_ = i >> 2;
      this.spr_u257C__u2449_/* $VF was: spr╼⑉ */(null);
      this.spr_u201D_ = spriil;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, i, spriil));
   }

   private void spr_u2527__u2449_() {
      byte[] recoveredValue0 = this.spr_u2022_;
      byte[] recoveredValue1 = this.spr_u2022_;
      int recoveredValue2 = recoveredValue1.length;
      this.spr_u322E__u20DE__u2449_((byte[])(recoveredValue0), (int)(0), (int)(recoveredValue2));
      int recoveredValue3 = this.spr_u201C_;
      if (recoveredValue3 != 0) {
         this.spr_u2511__u2449_();
         return;
      } else {
         this.spr_u251A__u2449_();
         return;
      }
   }

   private void spr_u257C__u2449_(byte[] arg0) {
      if (arg0 != null) {
         int recoveredValue0 = arg0.length;
         int recoveredValue1 = recoveredValue0;
         long recoveredValue2 = (long)(recoveredValue1);
         byte[] recoveredValue3 = com.spire.presentation.packages.sprbll.spr_u00A7__u244A_((long)(recoveredValue2));
         byte[] recoveredValue4 = recoveredValue3;
         if (arg0 != null) {
            int recoveredValue5 = recoveredValue4.length;
            int recoveredValue6 = (recoveredValue1 + recoveredValue5);
            byte[] recoveredValue7 = com.spire.presentation.packages.sproze.spr_u2023__u201D_((byte[])(arg0), (int)(recoveredValue6));
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2022_ = recoveredValue7;
            byte[] recoveredValue8 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2022_;
            int recoveredValue9 = recoveredValue4.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue8), (int)(recoveredValue1), (int)(recoveredValue9));
            return;
         } else {
            int recoveredValue10 = recoveredValue4.length;
            int recoveredValue11 = (recoveredValue1 + recoveredValue10);
            byte[] recoveredValue12 = new byte[recoveredValue11];
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2022_ = recoveredValue12;
            byte[] recoveredValue13 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2022_;
            int recoveredValue14 = recoveredValue4.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue13), (int)(recoveredValue1), (int)(recoveredValue14));
            return;
         }
      } else {
         int recoveredValue15 = 0;
         long recoveredValue16 = (long)(recoveredValue15);
         byte[] recoveredValue17 = com.spire.presentation.packages.sprbll.spr_u00A7__u244A_((long)(recoveredValue16));
         byte[] recoveredValue18 = recoveredValue17;
         if (arg0 != null) {
            int recoveredValue19 = recoveredValue18.length;
            int recoveredValue20 = (recoveredValue15 + recoveredValue19);
            byte[] recoveredValue21 = com.spire.presentation.packages.sproze.spr_u2023__u201D_((byte[])(arg0), (int)(recoveredValue20));
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2022_ = recoveredValue21;
            byte[] recoveredValue22 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2022_;
            int recoveredValue23 = recoveredValue18.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue18), (int)(0), (java.lang.Object)(recoveredValue22), (int)(recoveredValue15), (int)(recoveredValue23));
            return;
         } else {
            int recoveredValue24 = recoveredValue18.length;
            int recoveredValue25 = (recoveredValue15 + recoveredValue24);
            byte[] recoveredValue26 = new byte[recoveredValue25];
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2022_ = recoveredValue26;
            byte[] recoveredValue27 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2022_;
            int recoveredValue28 = recoveredValue18.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue18), (int)(0), (java.lang.Object)(recoveredValue27), (int)(recoveredValue15), (int)(recoveredValue28));
            return;
         }
      }
   }

   private void spr_u251A__u2449_() {
      com.spire.presentation.packages.sprbjl recoveredValue0 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00AE_;
      byte[] recoveredValue1 = com.spire.presentation.packages.sprbll.spr_u2020_;
      com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue0), (byte[])(recoveredValue1), (int)(0), (int)(1));
      com.spire.presentation.packages.sprbjl recoveredValue2 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00AE_;
      com.spire.presentation.packages.sprbjl.spr_u2525__u244A_((com.spire.presentation.packages.sprbjl)(recoveredValue2));
      return;
   }

   private void spr_u2511__u2449_() {
      this.spr_u2242__u2449_((boolean)(((0 & 1) != 0)));
      int recoveredValue0 = ((com.spire.presentation.packages.sprbll)(this)).spr_u201C_;
      long recoveredValue1 = (long)(recoveredValue0);
      byte[] recoveredValue2 = com.spire.presentation.packages.sprbll.spr_u00A7__u244A_((long)(recoveredValue1));
      byte[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprbjl recoveredValue4 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00AE_;
      int recoveredValue5 = recoveredValue3.length;
      com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue4), (byte[])(recoveredValue3), (int)(0), (int)(recoveredValue5));
      com.spire.presentation.packages.sprbjl recoveredValue6 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00AE_;
      byte[] recoveredValue7 = com.spire.presentation.packages.sprbll.spr_u2026_;
      byte[] recoveredValue8 = com.spire.presentation.packages.sprbll.spr_u2026_;
      int recoveredValue9 = recoveredValue8.length;
      com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue6), (byte[])(recoveredValue7), (int)(0), (int)(recoveredValue9));
      com.spire.presentation.packages.sprbjl recoveredValue10 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00AE_;
      com.spire.presentation.packages.sprbjl.spr_u2525__u244A_((com.spire.presentation.packages.sprbjl)(recoveredValue10));
      return;
   }

   private void spr_u2242__u2449_(boolean arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbll)(this)).spr_u201C_;
      if (recoveredValue0 != 0) {
         com.spire.presentation.packages.sprbjl recoveredValue1 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
         byte[] recoveredValue2 = com.spire.presentation.packages.sprbll.spr_u2021_;
         byte[] recoveredValue3 = com.spire.presentation.packages.sprbll.spr_u2021_;
         int recoveredValue4 = recoveredValue3.length;
         com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue1), (byte[])(recoveredValue2), (int)(0), (int)(recoveredValue4));
         int recoveredValue5 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2122_;
         byte[] recoveredValue6 = new byte[recoveredValue5];
         byte[] recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprbjl recoveredValue8 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
         int recoveredValue9 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2122_;
         com.spire.presentation.packages.sprbjl.spr_u2592__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue8), (byte[])(recoveredValue7), (int)(0), (int)(recoveredValue9));
         com.spire.presentation.packages.sprbjl recoveredValue10 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00AE_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2122_;
         com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue10), (byte[])(recoveredValue7), (int)(0), (int)(recoveredValue11));
         com.spire.presentation.packages.sprbjl recoveredValue12 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
         com.spire.presentation.packages.sprbjl.spr_u2243__u244A_((com.spire.presentation.packages.sprbjl)(recoveredValue12));
         if ((arg0 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = 0;
            return;
         } else {
            int recoveredValue13 = ((com.spire.presentation.packages.sprbll)(this)).spr_u201C_;
            int recoveredValue14 = (recoveredValue13 + 1);
            ((com.spire.presentation.packages.sprbll)(this)).spr_u201C_ = recoveredValue14;
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = 0;
            return;
         }
      } else {
         com.spire.presentation.packages.sprbjl recoveredValue15 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00AE_;
         byte[] recoveredValue16 = com.spire.presentation.packages.sprbll.spr_u2018_;
         byte[] recoveredValue17 = com.spire.presentation.packages.sprbll.spr_u2018_;
         int recoveredValue18 = recoveredValue17.length;
         com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue15), (byte[])(recoveredValue16), (int)(0), (int)(recoveredValue18));
         if ((arg0 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = 0;
            return;
         } else {
            int recoveredValue19 = ((com.spire.presentation.packages.sprbll)(this)).spr_u201C_;
            int recoveredValue20 = (recoveredValue19 + 1);
            ((com.spire.presentation.packages.sprbll)(this)).spr_u201C_ = recoveredValue20;
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = 0;
            return;
         }
      }
   }

   private static byte[] spr_u00A7__u244A_(long arg0) {
      int recoveredValue0 = 0;
      long recoveredValue1 = arg0;
      int recoveredValue2 = (arg0 > 0L ? 1 : arg0 == 0L ? 0 : -1);
      if (recoveredValue2 == 0) {
         int recoveredValue3 = (recoveredValue0 + 1);
         byte[] recoveredValue4 = new byte[recoveredValue3];
         byte[] recoveredValue5 = recoveredValue4;
         recoveredValue5[recoveredValue0] = (byte)(recoveredValue0);
         int recoveredValue6 = 0;
         int recoveredValue7 = (int)(recoveredValue6);
         int recoveredValue8 = (int)(0);
         looprecoveredValue9: while (true) {
            if (recoveredValue8 >= recoveredValue0) {
               return (byte[])(recoveredValue5);
            } else {
               int recoveredValue10 = (recoveredValue0 - recoveredValue7);
               int recoveredValue11 = (recoveredValue10 - 1);
               int recoveredValue12 = (8 * recoveredValue11);
               long recoveredValue13 = (arg0 >> recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue13);
               byte recoveredValue15 = (byte)(recoveredValue14);
               int recoveredValue16 = recoveredValue7 + (1);
               recoveredValue5[recoveredValue7] = recoveredValue15;
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(recoveredValue16);
               recoveredValue7 = recoveredValue17;
               recoveredValue8 = recoveredValue18;
               continue looprecoveredValue9;
            }
         }
      } else {
         int recoveredValue19 = 1;
         int recoveredValue20 = (int)(recoveredValue19);
         long recoveredValue21 = (long)(recoveredValue1);
         long recoveredValue22 = (long)(recoveredValue1);
         looprecoveredValue23: while (true) {
            long recoveredValue24 = (recoveredValue22 >> 8);
            long recoveredValue25 = recoveredValue24;
            int recoveredValue26 = (recoveredValue24 > 0L ? 1 : recoveredValue24 == 0L ? 0 : -1);
            if (recoveredValue26 == 0) {
               int recoveredValue27 = (recoveredValue20 + 1);
               byte[] recoveredValue28 = new byte[recoveredValue27];
               byte[] recoveredValue29 = recoveredValue28;
               recoveredValue29[recoveredValue20] = (byte)(recoveredValue20);
               int recoveredValue30 = 0;
               int recoveredValue31 = (int)(recoveredValue30);
               int recoveredValue32 = (int)(0);
               looprecoveredValue33: while (true) {
                  if (recoveredValue32 >= recoveredValue20) {
                     return (byte[])(recoveredValue29);
                  } else {
                     int recoveredValue34 = (recoveredValue20 - recoveredValue31);
                     int recoveredValue35 = (recoveredValue34 - 1);
                     int recoveredValue36 = (8 * recoveredValue35);
                     long recoveredValue37 = (arg0 >> recoveredValue36);
                     int recoveredValue38 = (int)(recoveredValue37);
                     byte recoveredValue39 = (byte)(recoveredValue38);
                     int recoveredValue40 = recoveredValue31 + (1);
                     recoveredValue29[recoveredValue31] = recoveredValue39;
                     int recoveredValue41 = (int)(recoveredValue40);
                     int recoveredValue42 = (int)(recoveredValue40);
                     recoveredValue31 = recoveredValue41;
                     recoveredValue32 = recoveredValue42;
                     continue looprecoveredValue33;
                  }
               }
            } else {
               int recoveredValue43 = (recoveredValue20 + 1);
               byte recoveredValue44 = (byte)(recoveredValue43);
               byte recoveredValue45 = recoveredValue44;
               int recoveredValue46 = (int)(recoveredValue45);
               long recoveredValue47 = (long)(recoveredValue25);
               long recoveredValue48 = (long)(recoveredValue25);
               recoveredValue20 = recoveredValue46;
               recoveredValue21 = recoveredValue47;
               recoveredValue22 = recoveredValue48;
               continue looprecoveredValue23;
            }
         }
      }
   }

   private void spr_u322E__u20DE__u2449_(byte[] arg0, int arg1, int arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprbll)(this)).spr_u203C_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprppy.spr_u2156__u201C_((java.lang.String)(("d-q<h)qyq6%8g*j+gyr1l5`yv(p<`#l7b"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = ((com.spire.presentation.packages.sprbll)(this)).spr_u201C_;
      if (recoveredValue5 != 0) {
         com.spire.presentation.packages.sprbjl recoveredValue6 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
         com.spire.presentation.packages.sprbjl recoveredValue7 = recoveredValue6;
         int recoveredValue8 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
         int recoveredValue9 = (8192 - recoveredValue8);
         int recoveredValue10 = recoveredValue9;
         if (!(recoveredValue9 < arg2)) {
            com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue7), (byte[])(arg0), (int)(arg1), (int)(arg2));
            int recoveredValue11 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
            int recoveredValue12 = (recoveredValue11 + arg2);
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue12;
            return;
         }
         if (recoveredValue10 <= 0) {
            int recoveredValue13 = recoveredValue10;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue10);
            looprecoveredValue16: while (true) {
               if (recoveredValue15 >= arg2) {
                  return;
               } else {
                  int recoveredValue17 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                  if (recoveredValue17 != 8192) {
                     int recoveredValue18 = (arg2 - recoveredValue14);
                     int recoveredValue19 = java.lang.Math.min((int)(recoveredValue18), (int)(8192));
                     int recoveredValue20 = recoveredValue19;
                     com.spire.presentation.packages.sprbjl recoveredValue21 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
                     int recoveredValue22 = (arg1 + recoveredValue14);
                     com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue21), (byte[])(arg0), (int)(recoveredValue22), (int)(recoveredValue20));
                     int recoveredValue23 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                     int recoveredValue24 = (recoveredValue23 + recoveredValue20);
                     ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue24;
                     int recoveredValue25 = (recoveredValue14 + recoveredValue20);
                     int recoveredValue26 = recoveredValue25;
                     int recoveredValue27 = (int)(recoveredValue26);
                     int recoveredValue28 = (int)(recoveredValue25);
                     recoveredValue14 = recoveredValue27;
                     recoveredValue15 = recoveredValue28;
                     continue looprecoveredValue16;
                  } else {
                     this.spr_u2242__u2449_((boolean)(((1 & 1) != 0)));
                     int recoveredValue29 = (arg2 - recoveredValue14);
                     int recoveredValue30 = java.lang.Math.min((int)(recoveredValue29), (int)(8192));
                     int recoveredValue31 = recoveredValue30;
                     com.spire.presentation.packages.sprbjl recoveredValue32 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
                     int recoveredValue33 = (arg1 + recoveredValue14);
                     com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue32), (byte[])(arg0), (int)(recoveredValue33), (int)(recoveredValue31));
                     int recoveredValue34 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                     int recoveredValue35 = (recoveredValue34 + recoveredValue31);
                     ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue35;
                     int recoveredValue36 = (recoveredValue14 + recoveredValue31);
                     int recoveredValue37 = recoveredValue36;
                     int recoveredValue38 = (int)(recoveredValue37);
                     int recoveredValue39 = (int)(recoveredValue36);
                     recoveredValue14 = recoveredValue38;
                     recoveredValue15 = recoveredValue39;
                     continue looprecoveredValue16;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue7), (byte[])(arg0), (int)(arg1), (int)(recoveredValue10));
            int recoveredValue40 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
            int recoveredValue41 = (recoveredValue40 + recoveredValue10);
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue41;
            int recoveredValue42 = recoveredValue10;
            int recoveredValue43 = (int)(recoveredValue42);
            int recoveredValue44 = (int)(recoveredValue10);
            looprecoveredValue45: while (true) {
               if (recoveredValue44 >= arg2) {
                  return;
               } else {
                  int recoveredValue46 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                  if (recoveredValue46 != 8192) {
                     int recoveredValue47 = (arg2 - recoveredValue43);
                     int recoveredValue48 = java.lang.Math.min((int)(recoveredValue47), (int)(8192));
                     int recoveredValue49 = recoveredValue48;
                     com.spire.presentation.packages.sprbjl recoveredValue50 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
                     int recoveredValue51 = (arg1 + recoveredValue43);
                     com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue50), (byte[])(arg0), (int)(recoveredValue51), (int)(recoveredValue49));
                     int recoveredValue52 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                     int recoveredValue53 = (recoveredValue52 + recoveredValue49);
                     ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue53;
                     int recoveredValue54 = (recoveredValue43 + recoveredValue49);
                     int recoveredValue55 = recoveredValue54;
                     int recoveredValue56 = (int)(recoveredValue55);
                     int recoveredValue57 = (int)(recoveredValue54);
                     recoveredValue43 = recoveredValue56;
                     recoveredValue44 = recoveredValue57;
                     continue looprecoveredValue45;
                  } else {
                     this.spr_u2242__u2449_((boolean)(((1 & 1) != 0)));
                     int recoveredValue58 = (arg2 - recoveredValue43);
                     int recoveredValue59 = java.lang.Math.min((int)(recoveredValue58), (int)(8192));
                     int recoveredValue60 = recoveredValue59;
                     com.spire.presentation.packages.sprbjl recoveredValue61 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
                     int recoveredValue62 = (arg1 + recoveredValue43);
                     com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue61), (byte[])(arg0), (int)(recoveredValue62), (int)(recoveredValue60));
                     int recoveredValue63 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                     int recoveredValue64 = (recoveredValue63 + recoveredValue60);
                     ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue64;
                     int recoveredValue65 = (recoveredValue43 + recoveredValue60);
                     int recoveredValue66 = recoveredValue65;
                     int recoveredValue67 = (int)(recoveredValue66);
                     int recoveredValue68 = (int)(recoveredValue65);
                     recoveredValue43 = recoveredValue67;
                     recoveredValue44 = recoveredValue68;
                     continue looprecoveredValue45;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprbjl recoveredValue69 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00AE_;
         com.spire.presentation.packages.sprbjl recoveredValue70 = recoveredValue69;
         int recoveredValue71 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
         int recoveredValue72 = (8192 - recoveredValue71);
         int recoveredValue73 = recoveredValue72;
         if (!(recoveredValue72 < arg2)) {
            com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue70), (byte[])(arg0), (int)(arg1), (int)(arg2));
            int recoveredValue74 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
            int recoveredValue75 = (recoveredValue74 + arg2);
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue75;
            return;
         }
         if (recoveredValue73 <= 0) {
            int recoveredValue76 = recoveredValue73;
            int recoveredValue77 = (int)(recoveredValue76);
            int recoveredValue78 = (int)(recoveredValue73);
            looprecoveredValue79: while (true) {
               if (recoveredValue78 >= arg2) {
                  return;
               } else {
                  int recoveredValue80 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                  if (recoveredValue80 != 8192) {
                     int recoveredValue81 = (arg2 - recoveredValue77);
                     int recoveredValue82 = java.lang.Math.min((int)(recoveredValue81), (int)(8192));
                     int recoveredValue83 = recoveredValue82;
                     com.spire.presentation.packages.sprbjl recoveredValue84 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
                     int recoveredValue85 = (arg1 + recoveredValue77);
                     com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue84), (byte[])(arg0), (int)(recoveredValue85), (int)(recoveredValue83));
                     int recoveredValue86 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                     int recoveredValue87 = (recoveredValue86 + recoveredValue83);
                     ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue87;
                     int recoveredValue88 = (recoveredValue77 + recoveredValue83);
                     int recoveredValue89 = recoveredValue88;
                     int recoveredValue90 = (int)(recoveredValue89);
                     int recoveredValue91 = (int)(recoveredValue88);
                     recoveredValue77 = recoveredValue90;
                     recoveredValue78 = recoveredValue91;
                     continue looprecoveredValue79;
                  } else {
                     this.spr_u2242__u2449_((boolean)(((1 & 1) != 0)));
                     int recoveredValue92 = (arg2 - recoveredValue77);
                     int recoveredValue93 = java.lang.Math.min((int)(recoveredValue92), (int)(8192));
                     int recoveredValue94 = recoveredValue93;
                     com.spire.presentation.packages.sprbjl recoveredValue95 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
                     int recoveredValue96 = (arg1 + recoveredValue77);
                     com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue95), (byte[])(arg0), (int)(recoveredValue96), (int)(recoveredValue94));
                     int recoveredValue97 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                     int recoveredValue98 = (recoveredValue97 + recoveredValue94);
                     ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue98;
                     int recoveredValue99 = (recoveredValue77 + recoveredValue94);
                     int recoveredValue100 = recoveredValue99;
                     int recoveredValue101 = (int)(recoveredValue100);
                     int recoveredValue102 = (int)(recoveredValue99);
                     recoveredValue77 = recoveredValue101;
                     recoveredValue78 = recoveredValue102;
                     continue looprecoveredValue79;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue70), (byte[])(arg0), (int)(arg1), (int)(recoveredValue73));
            int recoveredValue103 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
            int recoveredValue104 = (recoveredValue103 + recoveredValue73);
            ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue104;
            int recoveredValue105 = recoveredValue73;
            int recoveredValue106 = (int)(recoveredValue105);
            int recoveredValue107 = (int)(recoveredValue73);
            looprecoveredValue108: while (true) {
               if (recoveredValue107 >= arg2) {
                  return;
               } else {
                  int recoveredValue109 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                  if (recoveredValue109 != 8192) {
                     int recoveredValue110 = (arg2 - recoveredValue106);
                     int recoveredValue111 = java.lang.Math.min((int)(recoveredValue110), (int)(8192));
                     int recoveredValue112 = recoveredValue111;
                     com.spire.presentation.packages.sprbjl recoveredValue113 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
                     int recoveredValue114 = (arg1 + recoveredValue106);
                     com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue113), (byte[])(arg0), (int)(recoveredValue114), (int)(recoveredValue112));
                     int recoveredValue115 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                     int recoveredValue116 = (recoveredValue115 + recoveredValue112);
                     ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue116;
                     int recoveredValue117 = (recoveredValue106 + recoveredValue112);
                     int recoveredValue118 = recoveredValue117;
                     int recoveredValue119 = (int)(recoveredValue118);
                     int recoveredValue120 = (int)(recoveredValue117);
                     recoveredValue106 = recoveredValue119;
                     recoveredValue107 = recoveredValue120;
                     continue looprecoveredValue108;
                  } else {
                     this.spr_u2242__u2449_((boolean)(((1 & 1) != 0)));
                     int recoveredValue121 = (arg2 - recoveredValue106);
                     int recoveredValue122 = java.lang.Math.min((int)(recoveredValue121), (int)(8192));
                     int recoveredValue123 = recoveredValue122;
                     com.spire.presentation.packages.sprbjl recoveredValue124 = ((com.spire.presentation.packages.sprbll)(this)).spr_u00A9_;
                     int recoveredValue125 = (arg1 + recoveredValue106);
                     com.spire.presentation.packages.sprbjl.spr_u253C__u2449_((com.spire.presentation.packages.sprbjl)(recoveredValue124), (byte[])(arg0), (int)(recoveredValue125), (int)(recoveredValue123));
                     int recoveredValue126 = ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_;
                     int recoveredValue127 = (recoveredValue126 + recoveredValue123);
                     ((com.spire.presentation.packages.sprbll)(this)).spr_u2019_ = recoveredValue127;
                     int recoveredValue128 = (recoveredValue106 + recoveredValue123);
                     int recoveredValue129 = recoveredValue128;
                     int recoveredValue130 = (int)(recoveredValue129);
                     int recoveredValue131 = (int)(recoveredValue128);
                     recoveredValue106 = recoveredValue130;
                     recoveredValue107 = recoveredValue131;
                     continue looprecoveredValue108;
                  }
               }
            }
         }
      }
   }
}
