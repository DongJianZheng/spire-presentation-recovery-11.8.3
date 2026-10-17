package com.spire.presentation.packages;

public class sprknd extends sprxdd {
   public sprmf spr_u2031_;

   public sprknd(sprff sprff, sprmf sprmf) {
      this.spr_u203C_ = sprff;
      this.spr_u2031_ = sprmf;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      super.spr_u2031_ = abyte;
      this.spr_u201D_ = 0;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j;
      int k;
      if ((k = (j = i + this.spr_u201D_) % super.spr_u2031_.length) == 0) {
         return this.spr_u2018_ ? j + super.spr_u2031_.length : j;
      } else {
         return j - k + super.spr_u2031_.length;
      }
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd, IllegalStateException {
      if (j < 0) {
         throw new IllegalArgumentException(sproqj.spr_u2156__u201C_/* $VF was: spr⅖“ */("f%KcQdM%S!\u0005%\u0005*@#D0L2@dL*U1QdI!K#Q,\u0004"));
      }

      int l = this.spr_u257C_/* $VF was: spr╼ */();
      int i1;
      if ((i1 = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0 && k + i1 > abyte1.length) {
         throw new spreid(sprgmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("K.P+Q/\u00049Q=B>V{P4K{W3K)P"));
      }

      int j1 = 0;
      int k1 = super.spr_u2031_.length - this.spr_u201D_;
      if (j > k1) {
         System.arraycopy(abyte, i, super.spr_u2031_, this.spr_u201D_, k1);
         j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte1, k);
         this.spr_u201D_ = 0;
         j -= k1;
         i += k1;

         for (int l1 = j; l1 > super.spr_u2031_.length; l1 = j) {
            j1 += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte, i, abyte1, k + j1);
            j -= l;
            i += l;
         }
      }

      System.arraycopy(abyte, i, super.spr_u2031_, this.spr_u201D_, j);
      this.spr_u201D_ += j;
      return j1;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int spr_u257E_(byte[] arg0, int arg1) throws com.spire.presentation.packages.sprjkd, java.lang.IllegalStateException, com.spire.presentation.packages.sprpjd {
      com.spire.presentation.packages.sprff recoveredValue0 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprff)(recoveredValue0)).spr_u257C_();
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u2018_;
      if (!((recoveredValue4 ? 1 : 0) == 0)) {
         int recoveredValue5 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u201D_;
         if (recoveredValue5 != recoveredValue2) {
            com.spire.presentation.packages.sprmf recoveredValue6 = ((com.spire.presentation.packages.sprknd)(this)).spr_u2031_;
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u2031_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u201D_;
            int recoveredValue9 = ((com.spire.presentation.packages.sprmf)(recoveredValue6)).spr_u253B__uFEFF__u2014_((byte[])(recoveredValue7), (int)(recoveredValue8));
            com.spire.presentation.packages.sprff recoveredValue10 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u203C_;
            byte[] recoveredValue11 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u2031_;
            int recoveredValue12 = (arg1 + recoveredValue3);
            int recoveredValue13 = ((com.spire.presentation.packages.sprff)(recoveredValue10)).spr_u2543_((byte[])(recoveredValue11), (int)(0), (byte[])(arg0), (int)(recoveredValue12));
            int recoveredValue14 = (recoveredValue3 + recoveredValue13);
            int recoveredValue15 = recoveredValue14;
            ((com.spire.presentation.packages.sprknd)(this)).spr_u2504_();
            return (int)(recoveredValue15);
         } else {
            int recoveredValue16 = (2 * recoveredValue2);
            int recoveredValue17 = (arg1 + recoveredValue16);
            int recoveredValue18 = arg0.length;
            if (!(recoveredValue17 <= recoveredValue18)) {
               ((com.spire.presentation.packages.sprknd)(this)).spr_u2504_();
               com.spire.presentation.packages.spreid recoveredValue22 = new com.spire.presentation.packages.spreid((java.lang.String)((com.spire.presentation.packages.sproqj.spr_u2156__u201C_((java.lang.String)(("J1Q4P0\u0005&P\"C!WdQ+JdV,J6Q"))))));
               throw recoveredValue22;
            }
            com.spire.presentation.packages.sprff recoveredValue23 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u203C_;
            byte[] recoveredValue24 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u2031_;
            int recoveredValue25 = ((com.spire.presentation.packages.sprff)(recoveredValue23)).spr_u2543_((byte[])(recoveredValue24), (int)(0), (byte[])(arg0), (int)(arg1));
            int recoveredValue26 = recoveredValue25;
            ((com.spire.presentation.packages.sprxdd)(this)).spr_u201D_ = 0;
            com.spire.presentation.packages.sprmf recoveredValue27 = ((com.spire.presentation.packages.sprknd)(this)).spr_u2031_;
            byte[] recoveredValue28 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u2031_;
            int recoveredValue29 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u201D_;
            int recoveredValue30 = ((com.spire.presentation.packages.sprmf)(recoveredValue27)).spr_u253B__uFEFF__u2014_((byte[])(recoveredValue28), (int)(recoveredValue29));
            com.spire.presentation.packages.sprff recoveredValue31 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u203C_;
            byte[] recoveredValue32 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u2031_;
            int recoveredValue33 = (arg1 + recoveredValue26);
            int recoveredValue34 = ((com.spire.presentation.packages.sprff)(recoveredValue31)).spr_u2543_((byte[])(recoveredValue32), (int)(0), (byte[])(arg0), (int)(recoveredValue33));
            int recoveredValue35 = (recoveredValue26 + recoveredValue34);
            int recoveredValue36 = recoveredValue35;
            ((com.spire.presentation.packages.sprknd)(this)).spr_u2504_();
            return (int)(recoveredValue36);
         }
      }
      int recoveredValue37 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u201D_;
      if (recoveredValue37 != recoveredValue2) {
         ((com.spire.presentation.packages.sprknd)(this)).spr_u2504_();
         com.spire.presentation.packages.sprjkd recoveredValue41 = new com.spire.presentation.packages.sprjkd((java.lang.String)((com.spire.presentation.packages.sprgmg.spr_u2156__u201C_((java.lang.String)(("H:W/\u00049H4G0\u00042J8K6T7A/A{M5\u0004?A8V\"T/M4J"))))));
         throw recoveredValue41;
      } else {
         com.spire.presentation.packages.sprff recoveredValue42 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u203C_;
         byte[] recoveredValue43 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u2031_;
         byte[] recoveredValue44 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u2031_;
         int recoveredValue45 = ((com.spire.presentation.packages.sprff)(recoveredValue42)).spr_u2543_((byte[])(recoveredValue43), (int)(0), (byte[])(recoveredValue44), (int)(0));
         int recoveredValue46 = recoveredValue45;
         ((com.spire.presentation.packages.sprxdd)(this)).spr_u201D_ = 0;
         int recoveredValue56;
         tryExitrecoveredValue47: {
   try {
            com.spire.presentation.packages.sprmf recoveredValue48 = ((com.spire.presentation.packages.sprknd)(this)).spr_u2031_;
            byte[] recoveredValue49 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u2031_;
            int recoveredValue50 = ((com.spire.presentation.packages.sprmf)(recoveredValue48)).spr_u2581_((byte[])(recoveredValue49));
            int recoveredValue51 = (recoveredValue46 - recoveredValue50);
            int recoveredValue52 = recoveredValue51;
            byte[] recoveredValue53 = ((com.spire.presentation.packages.sprxdd)(this)).spr_u2031_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue53), (int)(0), (java.lang.Object)(arg0), (int)(arg1), (int)(recoveredValue52));
            recoveredValue56 = (int)(recoveredValue52);
            break tryExitrecoveredValue47;
         } catch (java.lang.Throwable recoveredValue55) {
            ((com.spire.presentation.packages.sprknd)(this)).spr_u2504_();
            throw recoveredValue55;
         }
         }
         ((com.spire.presentation.packages.sprknd)(this)).spr_u2504_();
         return (int)(recoveredValue56);
      }
   }

   public sprknd(sprff sprff) {
      this(sprff, new sprwfd());
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd, IllegalStateException {
      int k = 0;
      if (this.spr_u201D_ == super.spr_u2031_.length) {
         k = this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(super.spr_u2031_, 0, abyte, j);
         this.spr_u201D_ = 0;
      }

      super.spr_u2031_[this.spr_u201D_++] = (byte)i;
      return k;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u2018_ = (boolean)i;
      this.spr_u2504_/* $VF was: spr┄ */();
      if (sprt instanceof spraed) {
         spraed spraed = (spraed)sprt;
         this.spr_u2031_.spr_u2578_/* $VF was: spr╸ */(spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */());
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, spraed.spr_u25D1_/* $VF was: spr◑ */());
      } else {
         this.spr_u2031_.spr_u2578_/* $VF was: spr╸ */(null);
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
      }
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j;
      int k;
      return (k = (j = i + this.spr_u201D_) % super.spr_u2031_.length) == 0 ? Math.max(0, j - super.spr_u2031_.length) : j - k;
   }
}
