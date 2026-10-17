package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprfhk implements sprvm {
   private int spr_u2046_;
   private byte[] spr_u2122_;
   private sprwn spr_u2021_;
   private sprgf spr_u2022_;
   private SecureRandom spr_u00AE_;
   private byte[] spr_u00A9_;
   private sprgf spr_u2019_;
   private int spr_u00B6_;
   private sprgf spr_u201C_;
   public static final byte spr_u2018_ = -68;
   private int spr_u2020_;
   private int spr_u2026_;
   private boolean spr_u203C_;
   private byte[] spr_u201D_;
   private byte spr_u2031_;

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public static com.spire.presentation.packages.sprfhk spr_u2121__u2444_(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, com.spire.presentation.packages.sprgf arg2, byte[] arg3, byte arg4) {
      com.spire.presentation.packages.sprfhk recoveredValue3 = new com.spire.presentation.packages.sprfhk((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)((new com.spire.presentation.packages.spreml())), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg2), (byte[])(arg3), (byte)(arg4));
      return (com.spire.presentation.packages.sprfhk)(recoveredValue3);
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (this.spr_u201C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() != this.spr_u2046_) {
         throw new IllegalStateException();
      }

      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u00A9_, this.spr_u00A9_.length - this.spr_u2046_ - this.spr_u2020_);

      try {
         byte[] abyte1 = this.spr_u2021_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
         sproze.spr_u2557__u222C_/* $VF was: spr╗∬ */(this.spr_u201D_, 0, this.spr_u201D_.length - abyte1.length, (byte)0);
         System.arraycopy(abyte1, 0, this.spr_u201D_, this.spr_u201D_.length - abyte1.length, abyte1.length);
      } catch (Exception exception) {
         return false;
      }

      int k = 255 >>> this.spr_u201D_.length * 8 - this.spr_u2026_;
      if ((this.spr_u201D_[0] & 255) == (this.spr_u201D_[0] & k) && this.spr_u201D_[this.spr_u201D_.length - 1] == this.spr_u2031_) {
         byte[] abyte2 = this.spr_u2514__u2444_/* $VF was: spr└⑄ */(this.spr_u201D_, this.spr_u201D_.length - this.spr_u2046_ - 1, this.spr_u2046_, this.spr_u201D_.length - this.spr_u2046_ - 1);

         int i;
         for (int j1 = i = 0; j1 != abyte2.length; j1 = i) {
            int k1 = i;
            byte b0 = (byte)(this.spr_u201D_[i] ^ abyte2[i]);
            i++;
            this.spr_u201D_[k1] = b0;
         }

         this.spr_u201D_[0] = (byte)(this.spr_u201D_[0] & k);

         for (int l = i = 0; l != this.spr_u201D_.length - this.spr_u2046_ - this.spr_u2020_ - 2; l = ++i) {
            if (this.spr_u201D_[i] != 0) {
               this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u201D_);
               return false;
            }
         }

         if (this.spr_u201D_[this.spr_u201D_.length - this.spr_u2046_ - this.spr_u2020_ - 2] != 1) {
            this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u201D_);
            return false;
         }

         sprfhk sprfhk;
         if (this.spr_u203C_) {
            System.arraycopy(this.spr_u2122_, 0, this.spr_u00A9_, this.spr_u00A9_.length - this.spr_u2020_, this.spr_u2020_);
            sprfhk = this;
         } else {
            System.arraycopy(this.spr_u201D_, this.spr_u201D_.length - this.spr_u2020_ - this.spr_u2046_ - 1, this.spr_u00A9_, this.spr_u00A9_.length - this.spr_u2020_, this.spr_u2020_);
            sprfhk = this;
         }

         sprfhk.spr_u2022_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u00A9_, 0, this.spr_u00A9_.length);
         this.spr_u2022_.spr_u257E_/* $VF was: spr╾ */(this.spr_u00A9_, this.spr_u00A9_.length - this.spr_u2046_);
         i = this.spr_u201D_.length - this.spr_u2046_ - 1;

         int j;
         for (int i1 = j = this.spr_u00A9_.length - this.spr_u2046_; i1 != this.spr_u00A9_.length; i1 = ++j) {
            if ((this.spr_u201D_[i] ^ this.spr_u00A9_[j]) != 0) {
               this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00A9_);
               this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u201D_);
               return false;
            }

            i++;
         }

         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00A9_);
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u201D_);
         return true;
      } else {
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u201D_);
         return false;
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201C_.spr_u2504_/* $VF was: spr┄ */();
   }

   

   

   

   public static com.spire.presentation.packages.sprfhk spr_u253A__u2446_(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, com.spire.presentation.packages.sprgf arg2, int arg3, byte arg4) {
      com.spire.presentation.packages.sprfhk recoveredValue3 = new com.spire.presentation.packages.sprfhk((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)((new com.spire.presentation.packages.spreml())), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg2), (int)(arg3), (byte)(arg4));
      return (com.spire.presentation.packages.sprfhk)(recoveredValue3);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      sprbj sprbjxx;
      sprbj sprbjx;
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk;
         sprbjx = sprbjxx = (sprbgk = (sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
         this.spr_u00AE_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         sprbjxx = sprbj;
         if (i) {
            this.spr_u00AE_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         }

         sprbjx = sprbjxx;
      }

      sprkik sprkik;
      sprfhk sprfhk;
      if (sprbjx instanceof sprvjk) {
         sprkik = ((sprvjk)sprbjxx).spr_u2157_/* $VF was: spr⅗ */();
         sprfhk = this;
         this.spr_u2021_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
      } else {
         sprkik = (sprkik)sprbjxx;
         sprfhk = this;
         this.spr_u2021_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbjxx);
      }

      sprfhk.spr_u2026_ = sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength() - 1;
      if (this.spr_u2026_ < 8 * this.spr_u2046_ + 8 * this.spr_u2020_ + 9) {
         throw new IllegalArgumentException(
            sprnyn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "g\u000buNx\u0001cN\u007f\u0003m\u0002`Nj\u0001~N\u007f\u001ei\re\be\u000bhNd\u000f\u007f\u0006,\u000fb\n,\u001dm\u0002xN`\u000bb\tx\u0006\u007f"
            )
         );
      }

      byte[] abyte = new byte[(this.spr_u2026_ + 7) / 8];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() throws sprmml, sprddl {
      if (this.spr_u201C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() != this.spr_u2046_) {
         throw new IllegalStateException();
      }

      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u00A9_, this.spr_u00A9_.length - this.spr_u2046_ - this.spr_u2020_);
      if (this.spr_u2020_ != 0) {
         if (!this.spr_u203C_) {
            this.spr_u00AE_.nextBytes(this.spr_u2122_);
         }

         System.arraycopy(this.spr_u2122_, 0, this.spr_u00A9_, this.spr_u00A9_.length - this.spr_u2020_, this.spr_u2020_);
      }

      byte[] abyte3 = new byte[this.spr_u2046_];
      boolean flag = true;
      byte[] abyte = abyte3;
      this.spr_u2022_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u00A9_, 0, this.spr_u00A9_.length);
      this.spr_u2022_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      this.spr_u201D_[this.spr_u201D_.length - this.spr_u2020_ - 1 - this.spr_u2046_ - 1] = 1;
      System.arraycopy(this.spr_u2122_, 0, this.spr_u201D_, this.spr_u201D_.length - this.spr_u2020_ - this.spr_u2046_ - 1, this.spr_u2020_);
      byte[] abyte1 = this.spr_u2514__u2444_/* $VF was: spr└⑄ */(abyte, 0, abyte.length, this.spr_u201D_.length - this.spr_u2046_ - 1);

      int i;
      for (int k = i = 0; k != abyte1.length; k = i) {
         int j = i;
         byte b0 = (byte)(this.spr_u201D_[i] ^ abyte1[i]);
         i++;
         this.spr_u201D_[j] = b0;
      }

      System.arraycopy(abyte, 0, this.spr_u201D_, this.spr_u201D_.length - this.spr_u2046_ - 1, this.spr_u2046_);
      i = 255 >>> this.spr_u201D_.length * 8 - this.spr_u2026_;
      this.spr_u201D_[0] = (byte)(this.spr_u201D_[0] & i);
      this.spr_u201D_[this.spr_u201D_.length - 1] = this.spr_u2031_;
      byte[] abyte2 = this.spr_u2021_.spr_u250A_/* $VF was: spr┊ */(this.spr_u201D_, 0, this.spr_u201D_.length);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u201D_);
      return abyte2;
   }

   

   

   

   private void spr_u322E__u20DE__uFE34_(byte[] data) {
      int i;
      int cursor = i = 0;
      while (cursor != data.length) {
         data[i++] = 0;
         cursor = i;
      }
   }

   private byte[] spr_u2514__u2444_(byte[] arg0, int arg1, int arg2, int arg3) {
      com.spire.presentation.packages.sprgf recoveredValue0 = this.spr_u2019_;
      boolean recoveredValue1 = (recoveredValue0 instanceof com.spire.presentation.packages.sprud);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         byte[] recoveredValue2 = this.spr_u258C__uFE34_((byte[])(arg0), (int)(arg1), (int)(arg2), (int)(arg3));
         return (byte[])(recoveredValue2);
      } else {
         byte[] recoveredValue3 = new byte[arg3];
         byte[] recoveredValue4 = recoveredValue3;
         com.spire.presentation.packages.sprgf recoveredValue5 = this.spr_u2019_;
         ((com.spire.presentation.packages.sprgf)(recoveredValue5)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
         com.spire.presentation.packages.sprgf recoveredValue6 = this.spr_u2019_;
         com.spire.presentation.packages.sprud recoveredValue7 = (com.spire.presentation.packages.sprud)(recoveredValue6);
         int recoveredValue8 = recoveredValue4.length;
         int recoveredValue9 = ((com.spire.presentation.packages.sprud)(recoveredValue7)).spr_u2543__u2013_((byte[])(recoveredValue4), (int)(0), (int)(recoveredValue8));
         return (byte[])(recoveredValue4);
      }
   }

   private byte[] spr_u258C__uFE34_(byte[] arg0, int arg1, int arg2, int arg3) {
      byte[] recoveredValue0 = new byte[arg3];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u00B6_;
      byte[] recoveredValue3 = new byte[recoveredValue2];
      byte[] recoveredValue4 = recoveredValue3;
      byte[] recoveredValue5 = new byte[4];
      byte[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      com.spire.presentation.packages.sprgf recoveredValue8 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u2019_;
      ((com.spire.presentation.packages.sprgf)(recoveredValue8)).spr_u2504_();
      int recoveredValue9 = (int)(recoveredValue7);
      int recoveredValue10 = (int)(recoveredValue7);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u00B6_;
         int recoveredValue13 = (arg3 / recoveredValue12);
         if (recoveredValue10 >= recoveredValue13) {
            int recoveredValue14 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u00B6_;
            int recoveredValue15 = (recoveredValue9 * recoveredValue14);
            if (recoveredValue15 >= arg3) {
               return (byte[])(recoveredValue1);
            } else {
               this.spr_u253F__uFE34_((int)(recoveredValue9), (byte[])(recoveredValue6));
               com.spire.presentation.packages.sprgf recoveredValue16 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u2019_;
               ((com.spire.presentation.packages.sprgf)(recoveredValue16)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
               com.spire.presentation.packages.sprgf recoveredValue17 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u2019_;
               int recoveredValue18 = recoveredValue6.length;
               ((com.spire.presentation.packages.sprgf)(recoveredValue17)).spr_u2449_((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue18));
               com.spire.presentation.packages.sprgf recoveredValue19 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u2019_;
               int recoveredValue20 = ((com.spire.presentation.packages.sprgf)(recoveredValue19)).spr_u257E_((byte[])(recoveredValue4), (int)(0));
               int recoveredValue21 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u00B6_;
               int recoveredValue22 = (recoveredValue9 * recoveredValue21);
               int recoveredValue23 = recoveredValue1.length;
               int recoveredValue24 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u00B6_;
               int recoveredValue25 = (recoveredValue9 * recoveredValue24);
               int recoveredValue26 = (recoveredValue23 - recoveredValue25);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue1), (int)(recoveredValue22), (int)(recoveredValue26));
               return (byte[])(recoveredValue1);
            }
         } else {
            this.spr_u253F__uFE34_((int)(recoveredValue9), (byte[])(recoveredValue6));
            com.spire.presentation.packages.sprgf recoveredValue27 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u2019_;
            ((com.spire.presentation.packages.sprgf)(recoveredValue27)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
            com.spire.presentation.packages.sprgf recoveredValue28 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u2019_;
            int recoveredValue29 = recoveredValue6.length;
            ((com.spire.presentation.packages.sprgf)(recoveredValue28)).spr_u2449_((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue29));
            com.spire.presentation.packages.sprgf recoveredValue30 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u2019_;
            int recoveredValue31 = ((com.spire.presentation.packages.sprgf)(recoveredValue30)).spr_u257E_((byte[])(recoveredValue4), (int)(0));
            int recoveredValue32 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u00B6_;
            int recoveredValue33 = (recoveredValue9 * recoveredValue32);
            int recoveredValue34 = recoveredValue9 + (1);
            int recoveredValue35 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u00B6_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue1), (int)(recoveredValue33), (int)(recoveredValue35));
            int recoveredValue36 = (int)(recoveredValue34);
            int recoveredValue37 = (int)(recoveredValue34);
            recoveredValue9 = recoveredValue36;
            recoveredValue10 = recoveredValue37;
            continue looprecoveredValue11;
         }
      }
   }

   private void spr_u253F__uFE34_(int arg0, byte[] arg1) {
      int recoveredValue0 = (arg0 >>> 24);
      byte recoveredValue1 = (byte)(recoveredValue0);
      arg1[0] = recoveredValue1;
      int recoveredValue2 = (arg0 >>> 16);
      byte recoveredValue3 = (byte)(recoveredValue2);
      arg1[1] = recoveredValue3;
      int recoveredValue4 = (arg0 >>> 8);
      byte recoveredValue5 = (byte)(recoveredValue4);
      arg1[2] = recoveredValue5;
      int recoveredValue6 = (arg0 >>> 0);
      byte recoveredValue7 = (byte)(recoveredValue6);
      arg1[3] = recoveredValue7;
      return;
   }


   private sprfhk(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, com.spire.presentation.packages.sprgf arg2, com.spire.presentation.packages.sprgf arg3, byte[] arg4, byte arg5) {
      super();
      this.spr_u2021_ = arg0;
      this.spr_u201C_ = arg1;
      this.spr_u2022_ = arg2;
      this.spr_u2019_ = arg3;
      int recoveredValue0 = ((com.spire.presentation.packages.sprgf)(arg2)).spr_u2522__uFEFF__u2014_();
      this.spr_u2046_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgf)(arg3)).spr_u2522__uFEFF__u2014_();
      this.spr_u00B6_ = recoveredValue1;
      this.spr_u203C_ = ((1 & 1) != 0);
      int recoveredValue2 = arg4.length;
      this.spr_u2020_ = recoveredValue2;
      this.spr_u2122_ = arg4;
      int recoveredValue3 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u2020_;
      int recoveredValue4 = (8 + recoveredValue3);
      int recoveredValue5 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u2046_;
      int recoveredValue6 = (recoveredValue4 + recoveredValue5);
      byte[] recoveredValue7 = new byte[recoveredValue6];
      this.spr_u00A9_ = recoveredValue7;
      this.spr_u2031_ = arg5;
      return;
   }

   public sprfhk(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, com.spire.presentation.packages.sprgf arg2, int arg3, byte arg4) {
      this((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg2), (int)(arg3), (byte)(arg4));
      return;
   }

   public sprfhk(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, int arg2) {
      this((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)(arg1), (int)(arg2), (byte)((byte)(-68)));
      return;
   }

   public sprfhk(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, com.spire.presentation.packages.sprgf arg2, byte[] arg3, byte arg4) {
      this((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg2), (byte[])(arg3), (byte)(arg4));
      return;
   }

   private sprfhk(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, com.spire.presentation.packages.sprgf arg2, com.spire.presentation.packages.sprgf arg3, int arg4, byte arg5) {
      super();
      this.spr_u2021_ = arg0;
      this.spr_u201C_ = arg1;
      this.spr_u2022_ = arg2;
      this.spr_u2019_ = arg3;
      int recoveredValue0 = ((com.spire.presentation.packages.sprgf)(arg2)).spr_u2522__uFEFF__u2014_();
      this.spr_u2046_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgf)(arg3)).spr_u2522__uFEFF__u2014_();
      this.spr_u00B6_ = recoveredValue1;
      this.spr_u203C_ = ((0 & 1) != 0);
      this.spr_u2020_ = arg4;
      byte[] recoveredValue2 = new byte[arg4];
      this.spr_u2122_ = recoveredValue2;
      int recoveredValue3 = (8 + arg4);
      int recoveredValue4 = ((com.spire.presentation.packages.sprfhk)(this)).spr_u2046_;
      int recoveredValue5 = (recoveredValue3 + recoveredValue4);
      byte[] recoveredValue6 = new byte[recoveredValue5];
      this.spr_u00A9_ = recoveredValue6;
      this.spr_u2031_ = arg5;
      return;
   }

   public sprfhk(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, com.spire.presentation.packages.sprgf arg2, byte[] arg3) {
      this((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg2), (byte[])(arg3), (byte)((byte)(-68)));
      return;
   }

   public sprfhk(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, com.spire.presentation.packages.sprgf arg2, int arg3) {
      this((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg2), (int)(arg3), (byte)((byte)(-68)));
      return;
   }

   public sprfhk(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, int arg2, byte arg3) {
      this((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg1), (int)(arg2), (byte)(arg3));
      return;
   }

   public sprfhk(com.spire.presentation.packages.sprwn arg0, com.spire.presentation.packages.sprgf arg1, byte[] arg2) {
      this((com.spire.presentation.packages.sprwn)(arg0), (com.spire.presentation.packages.sprgf)(arg1), (com.spire.presentation.packages.sprgf)(arg1), (byte[])(arg2), (byte)((byte)(-68)));
      return;
   }
}
