package com.spire.presentation.packages;


import com.spire.presentation.packages.spraed;
import com.spire.presentation.packages.sprh;
import com.spire.presentation.packages.spriwa;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprmtc;
import com.spire.presentation.packages.sprpjd;
import com.spire.presentation.packages.sprqd;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprtcz;
import com.spire.presentation.packages.sprufd;
import com.spire.presentation.packages.sprukq;
import com.spire.presentation.packages.sprvmd;
import com.spire.presentation.packages.sprzra;
import java.security.SecureRandom;
import java.util.Hashtable;

public class sprutc implements sprqd {
   private byte[] spr_uFE34_;
   public static final int spr_u2042_ = 188;
   public static final int spr_u2030_ = 14284;
   private int spr_uFE3C_;
   private int spr_u2023_;
   private boolean spr_u2013_;
   public static final int spr_uFEFF__u2014_ = 13004;
   public static final int spr_u00AC_ = 13772;
   private byte[] spr_uFE3B_;
   private int spr_u203B_;
   public static final int spr_u00A7_ = 14028;
   private int spr_u2046_;
   private sprlc spr_u2122_;
   private static Hashtable spr_u2021_ = new Hashtable();
   private int spr_u2022_;
   private sprh spr_u00AE_;
   private byte[] spr_u00A9_;
   public static final int spr_u2019_ = 12748;
   private SecureRandom spr_u00B6_;
   private int spr_u201C_;
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private int spr_u2026_;
   public static final int spr_u203C_ = 13516;
   private byte[] spr_u201D_;
   public static final int spr_u2031_ = 13260;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2122_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2046_ = 0;
      if (this.spr_uFE34_ != null) {
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_uFE34_);
      }

      if (this.spr_u2020_ != null) {
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2020_);
         this.spr_u2020_ = null;
      }

      this.spr_u2013_ = false;
      if (this.spr_u00A9_ != null) {
         this.spr_u00A9_ = null;
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2018_);
         this.spr_u2018_ = null;
      }
   }

   public sprutc(sprh sprh, sprlc sprlc, int i) {
      this(sprh, sprlc, i, false);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      int j = this.spr_u2022_;
      sprmtc sprmtc;
      if (sprt instanceof spraed) {
         spraed spraed;
         sprmtc = (sprmtc)(spraed = (spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
         if (i) {
            this.spr_u00B6_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         }
      } else if (sprt instanceof sprufd) {
         sprufd sprufd;
         sprmtc = (sprmtc)(sprufd = (sprufd)sprt).spr_u25D1_/* $VF was: spr◑ */();
         this.spr_u201D_ = sprufd.spr_u2501__u2031_/* $VF was: spr━‱ */();
         j = this.spr_u201D_.length;
         if (this.spr_u201D_.length != this.spr_u2022_) {
            throw new IllegalArgumentException(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("}LC@_\u0005HDWQ\u001bLH\u0005TC\u001bRIJUB\u001bI^K\\QS"));
         }
      } else {
         sprmtc = (sprmtc)sprt;
         if (i) {
            this.spr_u00B6_ = new SecureRandom();
         }
      }

      this.spr_u00AE_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprmtc);
      this.spr_uFE3C_ = sprmtc.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength();
      byte[] abyte2 = new byte[(this.spr_uFE3C_ + 7) / 8];
      boolean flag2 = true;
      this.spr_uFE3B_ = abyte2;
      sprutc sprutc;
      if (this.spr_u201C_ == 188) {
         byte[] abyte1 = new byte[this.spr_uFE3B_.length - this.spr_u2122_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() - j - 1 - 1];
         boolean flag1 = true;
         this.spr_uFE34_ = abyte1;
         sprutc = this;
      } else {
         byte[] abyte = new byte[this.spr_uFE3B_.length - this.spr_u2122_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() - j - 1 - 2];
         boolean flag = true;
         this.spr_uFE34_ = abyte;
         sprutc = this;
      }

      sprutc.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      byte[] abyte6 = new byte[this.spr_u203B_];
      boolean flag2 = true;
      byte[] abyte1 = abyte6;
      this.spr_u2122_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      int j = 0;
      sprutc sprutc;
      if (this.spr_u00A9_ == null) {
         try {
            this.spr_u25A1_/* $VF was: spr□ */(abyte);
         } catch (Exception exception) {
            return false;
         }

         sprutc = this;
      } else {
         if (!sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u00A9_, abyte)) {
            throw new IllegalStateException(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#g2v\"r\u0001~\"\u007f\u0004r5x r$r2Z3d%v1rvt7{:r279yvs?q0r$r8cvd?p8v\"b$r"));
         }

         sprutc = this;
      }

      byte[] abyte2 = sprutc.spr_u2018_;
      j = this.spr_u2023_;
      int i = this.spr_u2026_;
      this.spr_u00A9_ = null;
      this.spr_u2018_ = null;
      abyte6 = new byte[8];
      flag2 = true;
      byte[] abyte3 = abyte6;
      this.spr_u258D__uFE34_/* $VF was: spr▍︴ */(this.spr_u2020_.length * 8, abyte3);
      this.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      if (this.spr_u2020_.length != 0) {
         this.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
      }

      this.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(abyte2, j + this.spr_u2020_.length, this.spr_u2022_);
      byte[] abyte5 = new byte[this.spr_u2122_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte4 = abyte5;
      this.spr_u2122_.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
      int k = abyte2.length - i - abyte4.length;
      boolean flag = true;

      int l;
      for (int i1 = l = 0; i1 != abyte4.length; i1 = ++l) {
         if (abyte4[l] != abyte2[k + l]) {
            flag = false;
         }
      }

      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(abyte2);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(abyte4);
      if (!flag) {
         this.spr_u2013_ = false;
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2020_);
         return false;
      }

      if (this.spr_u2046_ != 0) {
         if (!this.spr_u250E__uFE3B_/* $VF was: spr┎︻ */(this.spr_uFE34_, this.spr_u2020_)) {
            this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_uFE34_);
            return false;
         }

         this.spr_u2046_ = 0;
      }

      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_uFE34_);
      return true;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (this.spr_u00A9_ == null) {
         for (int k = j; k > 0 && this.spr_u2046_ < this.spr_uFE34_.length; k = --j) {
            this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
         }
      }

      if (j > 0) {
         this.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      }
   }

   static {
      spr_u2021_.put(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("ilk`va\n\u0017\u0003"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(13004));
      spr_u2021_.put("RIPEMD160", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(12748));
      spr_u2021_.put("SHA-1", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(13260));
      spr_u2021_.put("SHA-256", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(13516));
      spr_u2021_.put("SHA-384", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(14028));
      spr_u2021_.put("SHA-512", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(13772));
      spr_u2021_.put(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("@>~${&x9{"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(14284));
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() throws sprvmd {
      byte[] abyte7 = new byte[this.spr_u2122_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte = abyte7;
      this.spr_u2122_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      abyte7 = new byte[8];
      flag1 = true;
      byte[] abyte1 = abyte7;
      this.spr_u258D__uFE34_/* $VF was: spr▍︴ */(this.spr_u2046_ * 8, abyte1);
      this.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(this.spr_uFE34_, 0, this.spr_u2046_);
      this.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      byte[] abyte2;
      sprutc sprutc;
      if (this.spr_u201D_ != null) {
         sprutc = this;
         abyte2 = this.spr_u201D_;
      } else {
         sprutc = this;
         byte[] abyte8 = new byte[this.spr_u2022_];
         boolean flag2 = true;
         abyte2 = abyte8;
         this.spr_u00B6_.nextBytes(abyte2);
      }

      sprutc.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      byte[] abyte6 = new byte[this.spr_u2122_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte3 = abyte6;
      this.spr_u2122_.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      byte b0 = 2;
      if (this.spr_u201C_ == 188) {
         b0 = 1;
      }

      int i = this.spr_uFE3B_.length - this.spr_u2046_ - abyte2.length - this.spr_u203B_ - b0 - 1;
      this.spr_uFE3B_[i] = 1;
      System.arraycopy(this.spr_uFE34_, 0, this.spr_uFE3B_, i + 1, this.spr_u2046_);
      System.arraycopy(abyte2, 0, this.spr_uFE3B_, i + 1 + this.spr_u2046_, abyte2.length);
      byte[] abyte4 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte3, 0, abyte3.length, this.spr_uFE3B_.length - this.spr_u203B_ - b0);

      int j;
      for (int k = j = 0; k != abyte4.length; k = j) {
         int l = j;
         byte b1 = (byte)(this.spr_uFE3B_[j] ^ abyte4[j]);
         j++;
         this.spr_uFE3B_[l] = b1;
      }

      System.arraycopy(abyte3, 0, this.spr_uFE3B_, this.spr_uFE3B_.length - this.spr_u203B_ - b0, this.spr_u203B_);
      if (this.spr_u201C_ == 188) {
         this.spr_uFE3B_[this.spr_uFE3B_.length - 1] = -68;
         sprutc = this;
      } else {
         this.spr_uFE3B_[this.spr_uFE3B_.length - 2] = (byte)(this.spr_u201C_ >>> 8);
         this.spr_uFE3B_[this.spr_uFE3B_.length - 1] = (byte)this.spr_u201C_;
         sprutc = this;
      }

      sprutc.spr_uFE3B_[0] = (byte)(sprutc.spr_uFE3B_[0] & 127);
      byte[] abyte5 = this.spr_u00AE_.spr_u250A_/* $VF was: spr┊ */(this.spr_uFE3B_, 0, this.spr_uFE3B_.length);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_uFE34_);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_uFE3B_);
      this.spr_u2046_ = 0;
      return abyte5;
   }

   @Override
   public void spr_u25A1_/* $VF was: spr□ */(byte[] abyte) throws sprpjd {
      byte[] abyte1;
      if ((abyte1 = this.spr_u00AE_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length)).length < (this.spr_uFE3C_ + 7) / 8) {
         byte[] abyte7 = new byte[(this.spr_uFE3C_ + 7) / 8];
         boolean flag = true;
         byte[] abyte2 = abyte7;
         System.arraycopy(abyte1, 0, abyte2, abyte2.length - abyte1.length, abyte1.length);
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(abyte1);
         abyte1 = abyte2;
      }

      byte b0;
      sprutc sprutc;
      if ((abyte1[abyte1.length - 1] & 255 ^ 188) == 0) {
         b0 = 1;
         sprutc = this;
      } else {
         int i = (abyte1[abyte1.length - 2] & 255) << 8 | abyte1[abyte1.length - 1] & 255;
         Integer integer;
         if ((integer = (Integer)spr_u2021_.get(this.spr_u2122_.spr_u2589_/* $VF was: spr▉ */())) == null) {
            throw new IllegalArgumentException(sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#y$r5x1y?d3sv\u007f7d>7?yvd?p8v\"b$r"));
         }

         if (i != integer) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("HL\\K^W\u001bLULOLZIRV^A\u001bRRQS\u0005LWTK\\\u0005_L\\@HQ\u001bCTW\u001bQIDRI^W\u001b"))
                  .append(i)
                  .toString()
            );
         }

         b0 = 2;
         sprutc = this;
      }

      byte[] abyte5 = new byte[sprutc.spr_u203B_];
      byte b1 = 1;
      byte[] abyte3 = abyte5;
      this.spr_u2122_.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      byte[] abyte4 = this.spr_u258C__uFE34_/* $VF was: spr▌︴ */(abyte1, abyte1.length - this.spr_u203B_ - b0, this.spr_u203B_, abyte1.length - this.spr_u203B_ - b0);

      int j;
      for (int k = j = 0; k != abyte4.length; k = j) {
         int i1 = j;
         b1 = (byte)(abyte1[j] ^ abyte4[j]);
         j++;
         abyte1[i1] = b1;
      }

      abyte1[0] = (byte)(abyte1[0] & 127);
      int l = j = 0;

      while (l != abyte1.length && abyte1[j] != 1) {
         l = ++j;
      }

      if (++j >= abyte1.length) {
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(abyte1);
      }

      this.spr_u2013_ = j > 1;
      byte[] abyte6 = new byte[abyte4.length - j - this.spr_u2022_];
      boolean flag1 = true;
      this.spr_u2020_ = abyte6;
      System.arraycopy(abyte1, j, this.spr_u2020_, 0, this.spr_u2020_.length);
      System.arraycopy(this.spr_u2020_, 0, this.spr_uFE34_, 0, this.spr_u2020_.length);
      this.spr_u00A9_ = abyte;
      this.spr_u2018_ = abyte1;
      this.spr_u2023_ = j;
      this.spr_u2026_ = b0;
   }

   @Override
   public byte[] spr_u253E__uFEFF__u2014_/* $VF was: spr┾﻿— */() {
      return this.spr_u2020_;
   }

   @Override
   public boolean spr_u2582_/* $VF was: spr▂ */() {
      return this.spr_u2013_;
   }

   public sprutc(sprh sprh, sprlc sprlc, int i, boolean j) {
      this.spr_u00AE_ = sprh;
      this.spr_u2122_ = sprlc;
      this.spr_u203B_ = sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u2022_ = i;
      if (j) {
         this.spr_u201C_ = 188;
      } else {
         Integer integer;
         if ((integer = (Integer)spr_u2021_.get(sprlc.spr_u2589_/* $VF was: spr▉ */())) != null) {
            this.spr_u201C_ = integer;
         } else {
            throw new IllegalArgumentException(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("UJ\u001bSZIRA\u001bQIDRI^W\u001bCTW\u001bARB^VO"));
         }
      }
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u00A9_ == null && this.spr_u2046_ < this.spr_uFE34_.length) {
         this.spr_uFE34_[this.spr_u2046_++] = (byte)i;
      } else {
         this.spr_u2122_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
      }
   }

   private void spr_u322E__u20DE__uFE34_(byte[] data) {
      int i;
      int cursor = i = 0;
      while (cursor != data.length) {
         data[i++] = 0;
         cursor = i;
      }
   }


   private void spr_u258D__uFE34_(long arg0, byte[] arg1) {
      long recoveredValue0 = (arg0 >>> 56);
      int recoveredValue1 = (int)(recoveredValue0);
      byte recoveredValue2 = (byte)(recoveredValue1);
      arg1[0] = recoveredValue2;
      long recoveredValue4 = (arg0 >>> 48);
      int recoveredValue5 = (int)(recoveredValue4);
      byte recoveredValue6 = (byte)(recoveredValue5);
      arg1[1] = recoveredValue6;
      long recoveredValue8 = (arg0 >>> 40);
      int recoveredValue9 = (int)(recoveredValue8);
      byte recoveredValue10 = (byte)(recoveredValue9);
      arg1[2] = recoveredValue10;
      long recoveredValue12 = (arg0 >>> 32);
      int recoveredValue13 = (int)(recoveredValue12);
      byte recoveredValue14 = (byte)(recoveredValue13);
      arg1[3] = recoveredValue14;
      long recoveredValue16 = (arg0 >>> 24);
      int recoveredValue17 = (int)(recoveredValue16);
      byte recoveredValue18 = (byte)(recoveredValue17);
      arg1[4] = recoveredValue18;
      long recoveredValue20 = (arg0 >>> 16);
      int recoveredValue21 = (int)(recoveredValue20);
      byte recoveredValue22 = (byte)(recoveredValue21);
      arg1[5] = recoveredValue22;
      long recoveredValue24 = (arg0 >>> 8);
      int recoveredValue25 = (int)(recoveredValue24);
      byte recoveredValue26 = (byte)(recoveredValue25);
      arg1[6] = recoveredValue26;
      long recoveredValue28 = (arg0 >>> 0);
      int recoveredValue29 = (int)(recoveredValue28);
      byte recoveredValue30 = (byte)(recoveredValue29);
      arg1[7] = recoveredValue30;
      return;
   }

   private boolean spr_u250E__uFE3B_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = 1;
      int recoveredValue1 = ((com.spire.presentation.packages.sprutc)(this)).spr_u2046_;
      int recoveredValue2 = arg1.length;
      if (recoveredValue1 == recoveredValue2) {
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue0);
         int recoveredValue5 = (int)(recoveredValue3);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = arg1.length;
            if (recoveredValue6 == recoveredValue8) {
               return ((recoveredValue4 & 1) != 0);
            } else {
               byte recoveredValue9 = arg0[recoveredValue5];
               byte recoveredValue10 = arg1[recoveredValue5];
               if (recoveredValue9 == recoveredValue10) {
                  int recoveredValue11 = recoveredValue5 + (1);
                  int recoveredValue12 = (int)(recoveredValue4);
                  int recoveredValue13 = (int)(recoveredValue11);
                  int recoveredValue14 = (int)(recoveredValue11);
                  recoveredValue4 = recoveredValue12;
                  recoveredValue5 = recoveredValue13;
                  recoveredValue6 = recoveredValue14;
                  continue looprecoveredValue7;
               } else {
                  int recoveredValue15 = 0;
                  int recoveredValue16 = recoveredValue5 + (1);
                  int recoveredValue17 = (int)(recoveredValue15);
                  int recoveredValue18 = (int)(recoveredValue16);
                  int recoveredValue19 = (int)(recoveredValue16);
                  recoveredValue4 = recoveredValue17;
                  recoveredValue5 = recoveredValue18;
                  recoveredValue6 = recoveredValue19;
                  continue looprecoveredValue7;
               }
            }
         }
      } else {
         int recoveredValue20 = 0;
         int recoveredValue21 = 0;
         int recoveredValue22 = (int)(recoveredValue20);
         int recoveredValue23 = (int)(recoveredValue21);
         int recoveredValue24 = (int)(0);
         looprecoveredValue25: while (true) {
            int recoveredValue26 = arg1.length;
            if (recoveredValue24 == recoveredValue26) {
               return ((recoveredValue22 & 1) != 0);
            } else {
               byte recoveredValue27 = arg0[recoveredValue23];
               byte recoveredValue28 = arg1[recoveredValue23];
               if (recoveredValue27 == recoveredValue28) {
                  int recoveredValue29 = recoveredValue23 + (1);
                  int recoveredValue30 = (int)(recoveredValue22);
                  int recoveredValue31 = (int)(recoveredValue29);
                  int recoveredValue32 = (int)(recoveredValue29);
                  recoveredValue22 = recoveredValue30;
                  recoveredValue23 = recoveredValue31;
                  recoveredValue24 = recoveredValue32;
                  continue looprecoveredValue25;
               } else {
                  int recoveredValue33 = 0;
                  int recoveredValue34 = recoveredValue23 + (1);
                  int recoveredValue35 = (int)(recoveredValue33);
                  int recoveredValue36 = (int)(recoveredValue34);
                  int recoveredValue37 = (int)(recoveredValue34);
                  recoveredValue22 = recoveredValue35;
                  recoveredValue23 = recoveredValue36;
                  recoveredValue24 = recoveredValue37;
                  continue looprecoveredValue25;
               }
            }
         }
      }
   }

   private byte[] spr_u258C__uFE34_(byte[] arg0, int arg1, int arg2, int arg3) {
      byte[] recoveredValue0 = new byte[arg3];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprutc)(this)).spr_u203B_;
      byte[] recoveredValue3 = new byte[recoveredValue2];
      byte[] recoveredValue4 = recoveredValue3;
      byte[] recoveredValue5 = new byte[4];
      byte[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      com.spire.presentation.packages.sprlc recoveredValue8 = ((com.spire.presentation.packages.sprutc)(this)).spr_u2122_;
      ((com.spire.presentation.packages.sprlc)(recoveredValue8)).spr_u2504_();
      int recoveredValue9 = (int)(recoveredValue7);
      int recoveredValue10 = (int)(recoveredValue7);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = ((com.spire.presentation.packages.sprutc)(this)).spr_u203B_;
         int recoveredValue13 = (arg3 / recoveredValue12);
         if (recoveredValue10 >= recoveredValue13) {
            int recoveredValue14 = ((com.spire.presentation.packages.sprutc)(this)).spr_u203B_;
            int recoveredValue15 = (recoveredValue9 * recoveredValue14);
            if (recoveredValue15 >= arg3) {
               return (byte[])(recoveredValue1);
            } else {
               this.spr_u253F__uFE34_((int)(recoveredValue9), (byte[])(recoveredValue6));
               com.spire.presentation.packages.sprlc recoveredValue16 = ((com.spire.presentation.packages.sprutc)(this)).spr_u2122_;
               ((com.spire.presentation.packages.sprlc)(recoveredValue16)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
               com.spire.presentation.packages.sprlc recoveredValue17 = ((com.spire.presentation.packages.sprutc)(this)).spr_u2122_;
               int recoveredValue18 = recoveredValue6.length;
               ((com.spire.presentation.packages.sprlc)(recoveredValue17)).spr_u2449_((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue18));
               com.spire.presentation.packages.sprlc recoveredValue19 = ((com.spire.presentation.packages.sprutc)(this)).spr_u2122_;
               int recoveredValue20 = ((com.spire.presentation.packages.sprlc)(recoveredValue19)).spr_u257E_((byte[])(recoveredValue4), (int)(0));
               int recoveredValue21 = ((com.spire.presentation.packages.sprutc)(this)).spr_u203B_;
               int recoveredValue22 = (recoveredValue9 * recoveredValue21);
               int recoveredValue23 = recoveredValue1.length;
               int recoveredValue24 = ((com.spire.presentation.packages.sprutc)(this)).spr_u203B_;
               int recoveredValue25 = (recoveredValue9 * recoveredValue24);
               int recoveredValue26 = (recoveredValue23 - recoveredValue25);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue1), (int)(recoveredValue22), (int)(recoveredValue26));
               return (byte[])(recoveredValue1);
            }
         } else {
            this.spr_u253F__uFE34_((int)(recoveredValue9), (byte[])(recoveredValue6));
            com.spire.presentation.packages.sprlc recoveredValue27 = ((com.spire.presentation.packages.sprutc)(this)).spr_u2122_;
            ((com.spire.presentation.packages.sprlc)(recoveredValue27)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
            com.spire.presentation.packages.sprlc recoveredValue28 = ((com.spire.presentation.packages.sprutc)(this)).spr_u2122_;
            int recoveredValue29 = recoveredValue6.length;
            ((com.spire.presentation.packages.sprlc)(recoveredValue28)).spr_u2449_((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue29));
            com.spire.presentation.packages.sprlc recoveredValue30 = ((com.spire.presentation.packages.sprutc)(this)).spr_u2122_;
            int recoveredValue31 = ((com.spire.presentation.packages.sprlc)(recoveredValue30)).spr_u257E_((byte[])(recoveredValue4), (int)(0));
            int recoveredValue32 = ((com.spire.presentation.packages.sprutc)(this)).spr_u203B_;
            int recoveredValue33 = (recoveredValue9 * recoveredValue32);
            int recoveredValue34 = recoveredValue9 + (1);
            int recoveredValue35 = ((com.spire.presentation.packages.sprutc)(this)).spr_u203B_;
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
}
