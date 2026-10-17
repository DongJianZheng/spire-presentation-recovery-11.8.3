package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprhnk implements sprvm {
   private sprkik spr_u2046_;
   /** @deprecated */
   public static final int spr_u2122_ = 13516;
   /** @deprecated */
   public static final int spr_u2021_ = 14540;
   private sprwn spr_u2022_;
   private int spr_u00AE_;
   /** @deprecated */
   public static final int spr_u00A9_ = 14028;
   /** @deprecated */
   public static final int spr_u2019_ = 14284;
   private byte[] spr_u00B6_;
   /** @deprecated */
   public static final int spr_u201C_ = 188;
   /** @deprecated */
   public static final int spr_u2018_ = 13004;
   private sprgf spr_u2020_;
   /** @deprecated */
   public static final int spr_u2026_ = 12748;
   private int spr_u203C_;
   /** @deprecated */
   public static final int spr_u201D_ = 13260;
   /** @deprecated */
   public static final int spr_u2031_ = 13772;

   public sprhnk(sprwn sprwn, sprgf sprgf) {
      this(sprwn, sprgf, false);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u2046_ = (sprkik)sprbj;
      this.spr_u2022_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, this.spr_u2046_);
      this.spr_u203C_ = this.spr_u2046_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength();
      byte[] abyte = new byte[(this.spr_u203C_ + 7) / 8];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      try {
         this.spr_u00B6_ = this.spr_u2022_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
      } catch (Exception exception) {
         return false;
      }

      BigInteger biginteger;
      BigInteger biginteger1;
      sprhnk sprhnk;
      if (((biginteger = new BigInteger(1, this.spr_u00B6_)).intValue() & 15) == 12) {
         biginteger1 = biginteger;
         sprhnk = this;
      } else {
         if (((biginteger = this.spr_u2046_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().subtract(biginteger)).intValue() & 15) != 12) {
            return false;
         }

         biginteger1 = biginteger;
         sprhnk = this;
      }

      sprhnk.spr_u258E__u2446_/* $VF was: spr▎⑆ */(this.spr_u00AE_);
      byte[] abyte1 = sprhdf.spr_u2517__u201D_/* $VF was: spr┗” */(this.spr_u00B6_.length, biginteger1);
      boolean flag = sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u00B6_, abyte1);
      if (this.spr_u00AE_ == 15052 && !flag) {
         this.spr_u00B6_[this.spr_u00B6_.length - 2] = 64;
         flag = sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u00B6_, abyte1);
      }

      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00B6_);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(abyte1);
      return flag;
   }

   @Override
   public byte[] spr_u2511_() throws com.spire.presentation.packages.sprmml {
      int recoveredValue0 = this.spr_u00AE_;
      this.spr_u258E__u2446_((int)(recoveredValue0));
      java.math.BigInteger recoveredValue7 = new java.math.BigInteger((int)(1), (byte[])((((com.spire.presentation.packages.sprwn)((this.spr_u2022_))).spr_u250A_((byte[])((this.spr_u00B6_)), (int)(0), (int)(((this.spr_u00B6_).length))))));
      java.math.BigInteger recoveredValue8 = recoveredValue7;
      byte[] recoveredValue9 = this.spr_u00B6_;
      this.spr_u322E__u20DE__uFE34_((byte[])(recoveredValue9));
      com.spire.presentation.packages.sprkik recoveredValue10 = this.spr_u2046_;
      java.math.BigInteger recoveredValue11 = ((com.spire.presentation.packages.sprkik)(recoveredValue10)).spr_u2542__uFE3B_();
      java.math.BigInteger recoveredValue12 = ((java.math.BigInteger)(recoveredValue11)).subtract((java.math.BigInteger)(recoveredValue8));
      java.math.BigInteger recoveredValue13 = ((java.math.BigInteger)(recoveredValue7)).min((java.math.BigInteger)(recoveredValue12));
      java.math.BigInteger recoveredValue14 = recoveredValue13;
      com.spire.presentation.packages.sprkik recoveredValue15 = this.spr_u2046_;
      java.math.BigInteger recoveredValue16 = ((com.spire.presentation.packages.sprkik)(recoveredValue15)).spr_u2542__uFE3B_();
      int recoveredValue17 = com.spire.presentation.packages.sprhdf.spr_u25A2__u222C_((java.math.BigInteger)(recoveredValue16));
      byte[] recoveredValue18 = com.spire.presentation.packages.sprhdf.spr_u2517__u201D_((int)(recoveredValue17), (java.math.BigInteger)(recoveredValue14));
      return (byte[])(recoveredValue18);
   }

   public sprhnk(sprwn sprwn, sprgf sprgf, boolean i) {
      this.spr_u2022_ = sprwn;
      this.spr_u2020_ = sprgf;
      if (i) {
         this.spr_u00AE_ = 188;
      } else {
         Integer integer;
         if ((integer = sprygk.spr_u2546__u2446_/* $VF was: spr╆⑆ */(sprgf)) != null) {
            this.spr_u00AE_ = integer;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprkbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("mN#WbMjE#Uq@jMfS#GlS#EjFfRw\u001b#"))
                  .append(sprgf.spr_u2589_/* $VF was: spr▉ */())
                  .toString()
            );
         }
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2020_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2020_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   private void spr_u322E__u20DE__uFE34_(byte[] data) {
      int i;
      int cursor = i = 0;
      while (cursor != data.length) {
         data[i++] = 0;
         cursor = i;
      }
   }

   private void spr_u258E__u2446_(int arg0) {
      com.spire.presentation.packages.sprgf recoveredValue0 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u2020_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2522__uFEFF__u2014_();
      int recoveredValue2 = recoveredValue1;
      if (arg0 != 188) {
         byte[] recoveredValue3 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         int recoveredValue4 = recoveredValue3.length;
         int recoveredValue5 = (recoveredValue4 - recoveredValue2);
         int recoveredValue6 = (recoveredValue5 - 2);
         int recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprgf recoveredValue8 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u2020_;
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprgf)(recoveredValue8)).spr_u257E_((byte[])(recoveredValue9), (int)(recoveredValue7));
         byte[] recoveredValue11 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         byte[] recoveredValue12 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         int recoveredValue13 = recoveredValue12.length;
         int recoveredValue14 = (recoveredValue13 - 2);
         int recoveredValue15 = (arg0 >>> 8);
         byte recoveredValue16 = (byte)(recoveredValue15);
         recoveredValue11[recoveredValue14] = recoveredValue16;
         byte[] recoveredValue17 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         byte[] recoveredValue18 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         int recoveredValue19 = recoveredValue18.length;
         int recoveredValue20 = (recoveredValue19 - 1);
         byte recoveredValue21 = (byte)(arg0);
         recoveredValue17[recoveredValue20] = recoveredValue21;
         byte[] recoveredValue22 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         recoveredValue22[0] = (byte)(107);
         int recoveredValue23 = (recoveredValue7 - 2);
         int recoveredValue24 = recoveredValue23;
         int recoveredValue25 = (int)(recoveredValue24);
         int recoveredValue26 = (int)(recoveredValue23);
         looprecoveredValue27: while (true) {
            if (recoveredValue26 == 0) {
               byte[] recoveredValue28 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
               int recoveredValue29 = (recoveredValue7 - 1);
               recoveredValue28[recoveredValue29] = (byte)(-70);
               return;
            } else {
               byte[] recoveredValue30 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
               int recoveredValue31 = recoveredValue25 + (-1);
               recoveredValue30[recoveredValue25] = (byte)(-69);
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue31);
               recoveredValue25 = recoveredValue32;
               recoveredValue26 = recoveredValue33;
               continue looprecoveredValue27;
            }
         }
      } else {
         byte[] recoveredValue34 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         int recoveredValue35 = recoveredValue34.length;
         int recoveredValue36 = (recoveredValue35 - recoveredValue2);
         int recoveredValue37 = (recoveredValue36 - 1);
         int recoveredValue38 = recoveredValue37;
         com.spire.presentation.packages.sprgf recoveredValue39 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u2020_;
         byte[] recoveredValue40 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         int recoveredValue41 = ((com.spire.presentation.packages.sprgf)(recoveredValue39)).spr_u257E_((byte[])(recoveredValue40), (int)(recoveredValue38));
         byte[] recoveredValue42 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         byte[] recoveredValue43 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         int recoveredValue44 = recoveredValue43.length;
         int recoveredValue45 = (recoveredValue44 - 1);
         recoveredValue42[recoveredValue45] = (byte)(-68);
         byte[] recoveredValue46 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
         recoveredValue46[0] = (byte)(107);
         int recoveredValue47 = (recoveredValue38 - 2);
         int recoveredValue48 = recoveredValue47;
         int recoveredValue49 = (int)(recoveredValue48);
         int recoveredValue50 = (int)(recoveredValue47);
         looprecoveredValue51: while (true) {
            if (recoveredValue50 == 0) {
               byte[] recoveredValue52 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
               int recoveredValue53 = (recoveredValue38 - 1);
               recoveredValue52[recoveredValue53] = (byte)(-70);
               return;
            } else {
               byte[] recoveredValue54 = ((com.spire.presentation.packages.sprhnk)(this)).spr_u00B6_;
               int recoveredValue55 = recoveredValue49 + (-1);
               recoveredValue54[recoveredValue49] = (byte)(-69);
               int recoveredValue56 = (int)(recoveredValue55);
               int recoveredValue57 = (int)(recoveredValue55);
               recoveredValue49 = recoveredValue56;
               recoveredValue50 = recoveredValue57;
               continue looprecoveredValue51;
            }
         }
      }
   }
}
