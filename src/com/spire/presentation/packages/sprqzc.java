package com.spire.presentation.packages;


import com.spire.presentation.packages.spraed;
import com.spire.presentation.packages.sprajd;
import com.spire.presentation.packages.sprdlg;
import com.spire.presentation.packages.sprh;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprmtc;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprta;
import com.spire.presentation.packages.sprvmd;
import java.security.SecureRandom;

public class sprqzc implements sprta {
   private int spr_u2021_;
   private sprh spr_u2022_;
   private byte[] spr_u00AE_;
   private int spr_u00A9_;
   private sprlc spr_u2019_;
   private int spr_u00B6_;
   private sprlc spr_u201C_;
   private byte[] spr_u2018_;
   private SecureRandom spr_u2020_;
   public static final byte spr_u2026_ = -68;
   private int spr_u203C_;
   private byte spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      sprt sprtx;
      sprqzc sprqzc;
      if (sprt instanceof spraed) {
         spraed spraed;
         sprtx = (spraed = (spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
         sprqzc = this;
         this.spr_u2020_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         sprtx = sprt;
         if (i) {
            this.spr_u2020_ = new SecureRandom();
         }

         sprqzc = this;
      }

      sprqzc.spr_u2022_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprtx);
      sprmtc sprmtc;
      if (sprtx instanceof sprajd) {
         sprmtc = ((sprajd)sprtx).spr_u2157_/* $VF was: spr⅗ */();
         sprqzc = this;
      } else {
         sprmtc = (sprmtc)sprtx;
         sprqzc = this;
      }

      sprqzc.spr_u203C_ = sprmtc.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength() - 1;
      if (this.spr_u203C_ < 8 * this.spr_u2021_ + 8 * this.spr_u00B6_ + 9) {
         throw new IllegalArgumentException(sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("mw\u007f2r}i2u\u007fg~j2`}t2ubcqotowb2nsuz&shv&ag~r2jwhurzu"));
      }

      byte[] abyte = new byte[(this.spr_u203C_ + 7) / 8];
      boolean flag = true;
      this.spr_u00AE_ = abyte;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2031_, this.spr_u2031_.length - this.spr_u2021_ - this.spr_u00B6_);

      try {
         byte[] abyte1;
         System.arraycopy(abyte1 = this.spr_u2022_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length), 0, this.spr_u00AE_, this.spr_u00AE_.length - abyte1.length, abyte1.length);
      } catch (Exception exception) {
         return false;
      }

      if (this.spr_u00AE_[this.spr_u00AE_.length - 1] != this.spr_u201D_) {
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00AE_);
         return false;
      }

      byte[] abyte2 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(this.spr_u00AE_, this.spr_u00AE_.length - this.spr_u2021_ - 1, this.spr_u2021_, this.spr_u00AE_.length - this.spr_u2021_ - 1);

      int i;
      for (int i1 = i = 0; i1 != abyte2.length; i1 = i) {
         int j1 = i;
         byte b0 = (byte)(this.spr_u00AE_[i] ^ abyte2[i]);
         i++;
         this.spr_u00AE_[j1] = b0;
      }

      this.spr_u00AE_[0] = (byte)(this.spr_u00AE_[0] & 255 >> this.spr_u00AE_.length * 8 - this.spr_u203C_);

      for (int k = i = 0; k != this.spr_u00AE_.length - this.spr_u2021_ - this.spr_u00B6_ - 2; k = ++i) {
         if (this.spr_u00AE_[i] != 0) {
            this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00AE_);
            return false;
         }
      }

      if (this.spr_u00AE_[this.spr_u00AE_.length - this.spr_u2021_ - this.spr_u00B6_ - 2] != 1) {
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00AE_);
         return false;
      }

      System.arraycopy(this.spr_u00AE_, this.spr_u00AE_.length - this.spr_u00B6_ - this.spr_u2021_ - 1, this.spr_u2031_, this.spr_u2031_.length - this.spr_u00B6_, this.spr_u00B6_);
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2031_, this.spr_u2031_.length - this.spr_u2021_);
      i = this.spr_u00AE_.length - this.spr_u2021_ - 1;

      int j;
      for (int l = j = this.spr_u2031_.length - this.spr_u2021_; l != this.spr_u2031_.length; l = ++j) {
         if ((this.spr_u00AE_[i] ^ this.spr_u2031_[j]) != 0) {
            this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2031_);
            this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00AE_);
            return false;
         }

         i++;
      }

      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2031_);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00AE_);
      return true;
   }

      public sprqzc(com.spire.presentation.packages.sprh arg0, com.spire.presentation.packages.sprlc arg1, com.spire.presentation.packages.sprlc arg2, int arg3) {
      this((com.spire.presentation.packages.sprh)(arg0), (com.spire.presentation.packages.sprlc)(arg1), (com.spire.presentation.packages.sprlc)(arg2), (int)(arg3), (byte)((byte)(-68)));
      return;
   }


      public sprqzc(com.spire.presentation.packages.sprh arg0, com.spire.presentation.packages.sprlc arg1, com.spire.presentation.packages.sprlc arg2, int arg3, byte arg4) {
      super();
      this.spr_u2022_ = arg0;
      this.spr_u201C_ = arg1;
      this.spr_u2019_ = arg2;
      int recoveredValue0 = ((com.spire.presentation.packages.sprlc)(arg1)).spr_u2522__uFEFF__u2014_();
      this.spr_u2021_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprlc)(arg2)).spr_u2522__uFEFF__u2014_();
      this.spr_u00A9_ = recoveredValue1;
      this.spr_u00B6_ = arg3;
      byte[] recoveredValue2 = new byte[arg3];
      this.spr_u2018_ = recoveredValue2;
      int recoveredValue3 = (8 + arg3);
      int recoveredValue4 = ((com.spire.presentation.packages.sprqzc)(this)).spr_u2021_;
      int recoveredValue5 = (recoveredValue3 + recoveredValue4);
      byte[] recoveredValue6 = new byte[recoveredValue5];
      this.spr_u2031_ = recoveredValue6;
      this.spr_u201D_ = arg4;
      return;
   }


      public sprqzc(com.spire.presentation.packages.sprh arg0, com.spire.presentation.packages.sprlc arg1, int arg2) {
      this((com.spire.presentation.packages.sprh)(arg0), (com.spire.presentation.packages.sprlc)(arg1), (int)(arg2), (byte)((byte)(-68)));
      return;
   }


      public sprqzc(com.spire.presentation.packages.sprh arg0, com.spire.presentation.packages.sprlc arg1, int arg2, byte arg3) {
      this((com.spire.presentation.packages.sprh)(arg0), (com.spire.presentation.packages.sprlc)(arg1), (com.spire.presentation.packages.sprlc)(arg1), (int)(arg2), (byte)(arg3));
      return;
   }


   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() throws sprvmd, sprjkd {
      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2031_, this.spr_u2031_.length - this.spr_u2021_ - this.spr_u00B6_);
      if (this.spr_u00B6_ != 0) {
         this.spr_u2020_.nextBytes(this.spr_u2018_);
         System.arraycopy(this.spr_u2018_, 0, this.spr_u2031_, this.spr_u2031_.length - this.spr_u00B6_, this.spr_u00B6_);
      }

      byte[] abyte3 = new byte[this.spr_u2021_];
      boolean flag = true;
      byte[] abyte = abyte3;
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      this.spr_u00AE_[this.spr_u00AE_.length - this.spr_u00B6_ - 1 - this.spr_u2021_ - 1] = 1;
      System.arraycopy(this.spr_u2018_, 0, this.spr_u00AE_, this.spr_u00AE_.length - this.spr_u00B6_ - this.spr_u2021_ - 1, this.spr_u00B6_);
      byte[] abyte1 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte, 0, abyte.length, this.spr_u00AE_.length - this.spr_u2021_ - 1);

      int i;
      for (int k = i = 0; k != abyte1.length; k = i) {
         int j = i;
         byte b0 = (byte)(this.spr_u00AE_[i] ^ abyte1[i]);
         i++;
         this.spr_u00AE_[j] = b0;
      }

      this.spr_u00AE_[0] = (byte)(this.spr_u00AE_[0] & 255 >> this.spr_u00AE_.length * 8 - this.spr_u203C_);
      System.arraycopy(abyte, 0, this.spr_u00AE_, this.spr_u00AE_.length - this.spr_u2021_ - 1, this.spr_u2021_);
      this.spr_u00AE_[this.spr_u00AE_.length - 1] = this.spr_u201D_;
      byte[] abyte2 = this.spr_u2022_.spr_u250A_/* $VF was: spr┊ */(this.spr_u00AE_, 0, this.spr_u00AE_.length);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00AE_);
      return abyte2;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   private void spr_u322E__u20DE__uFE34_(byte[] data) {
      int i;
      int cursor = i = 0;
      while (cursor != data.length) {
         data[i++] = 0;
         cursor = i;
      }
   }

   private /* synthetic */ byte[] spr_u258C__uFE34_(byte[] arg0, int arg1, int arg2, int arg3) {
        byte[] byArray = new byte[arg3];
        sprqzc sprqzc2 = this;
        byte[] byArray2 = new byte[sprqzc2.spr_u00A9_];
        byte[] byArray3 = new byte[4];
        int n = 0;
        sprqzc2.spr_u2019_.spr_u2504_();
        int n2 = n;
        while (n2 < arg3 / this.spr_u00A9_) {
            sprqzc sprqzc3 = this;
            sprqzc3.spr_u253F__uFE34_(n, byArray3);
            sprqzc3.spr_u2019_.spr_u2449_(arg0, arg1, arg2);
            sprqzc3.spr_u2019_.spr_u2449_(byArray3, 0, byArray3.length);
            this.spr_u2019_.spr_u257E_(byArray2, 0);
            int n3 = n * this.spr_u00A9_;
            System.arraycopy(byArray2, 0, byArray, n3, this.spr_u00A9_);
            n2 = ++n;
        }
        if (n * this.spr_u00A9_ < arg3) {
            sprqzc sprqzc4 = this;
            sprqzc4.spr_u253F__uFE34_(n, byArray3);
            sprqzc4.spr_u2019_.spr_u2449_(arg0, arg1, arg2);
            sprqzc4.spr_u2019_.spr_u2449_(byArray3, 0, byArray3.length);
            this.spr_u2019_.spr_u257E_(byArray2, 0);
            System.arraycopy(byArray2, 0, byArray, n * this.spr_u00A9_, byArray.length - n * this.spr_u00A9_);
        }
        return byArray;
    }


   private /* synthetic */ void spr_u253F__uFE34_(int value, byte[] bytes) {
      bytes[0] = (byte)(value >>> 24);
      bytes[1] = (byte)(value >>> 16);
      bytes[2] = (byte)(value >>> 8);
      bytes[3] = (byte)(value >>> 0);
   }
}
