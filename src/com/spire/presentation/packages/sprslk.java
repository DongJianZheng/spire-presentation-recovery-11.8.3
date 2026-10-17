package com.spire.presentation.packages;

public class sprslk implements sprbp {
   /** @deprecated */
   public static final int spr_u00AC_ = 13260;
   private byte[] spr_uFE3B_;
   private int spr_u203B_;
   private sprwn spr_u00A7_;
   private byte[] spr_u2046_;
   private byte[] spr_u2122_;
   /** @deprecated */
   public static final int spr_u2021_ = 14028;
   /** @deprecated */
   public static final int spr_u2022_ = 12748;
   /** @deprecated */
   public static final int spr_u00AE_ = 13772;
   /** @deprecated */
   public static final int spr_u00A9_ = 13004;
   private byte[] spr_u2019_;
   /** @deprecated */
   public static final int spr_u00B6_ = 188;
   private byte[] spr_u201C_;
   /** @deprecated */
   public static final int spr_u2018_ = 14284;
   private int spr_u2020_;
   private int spr_u2026_;
   private sprgf spr_u203C_;
   /** @deprecated */
   public static final int spr_u201D_ = 13516;
   private boolean spr_u2031_;

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      for (int k = j; k > 0 && this.spr_u2020_ < this.spr_u2019_.length; k = --j) {
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
      }

      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      this.spr_u2020_ += j;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      sprkik sprkik = (sprkik)sprbj;
      this.spr_u00A7_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprkik);
      this.spr_u2026_ = sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength();
      byte[] abyte2 = new byte[(this.spr_u2026_ + 7) / 8];
      boolean flag2 = true;
      this.spr_u2122_ = abyte2;
      sprslk sprslk;
      if (this.spr_u203B_ == 188) {
         byte[] abyte1 = new byte[this.spr_u2122_.length - this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() - 2];
         boolean flag1 = true;
         this.spr_u2019_ = abyte1;
         sprslk = this;
      } else {
         byte[] abyte = new byte[this.spr_u2122_.length - this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() - 3];
         boolean flag = true;
         this.spr_u2019_ = abyte;
         sprslk = this;
      }

      sprslk.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() throws sprmml {
      int i = this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      byte b0 = 0;
      int j = 0;
      if (this.spr_u203B_ == 188) {
         b0 = 8;
         j = this.spr_u2122_.length - i - 1;
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2122_, j);
         this.spr_u2122_[this.spr_u2122_.length - 1] = -68;
      } else {
         b0 = 16;
         j = this.spr_u2122_.length - i - 2;
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2122_, j);
         this.spr_u2122_[this.spr_u2122_.length - 2] = (byte)(this.spr_u203B_ >>> 8);
         this.spr_u2122_[this.spr_u2122_.length - 1] = (byte)this.spr_u203B_;
      }

      byte b1 = 0;
      int k;
      int k1;
      if ((k = (i + this.spr_u2020_) * 8 + b0 + 4 - this.spr_u2026_) > 0) {
         int l = this.spr_u2020_ - (k + 7) / 8;
         b1 = 96;
         j -= l;
         System.arraycopy(this.spr_u2019_, 0, this.spr_u2122_, j, l);
         byte[] abyte1 = new byte[l];
         boolean flag = true;
         this.spr_u201C_ = abyte1;
         k1 = j;
      } else {
         b1 = 64;
         k1 = j = j - this.spr_u2020_;
         System.arraycopy(this.spr_u2019_, 0, this.spr_u2122_, j, this.spr_u2020_);
         byte[] abyte2 = new byte[this.spr_u2020_];
         boolean flag1 = true;
         this.spr_u201C_ = abyte2;
      }

      sprslk sprslk;
      if (k1 - 1 > 0) {
         int i1;
         for (int j1 = i1 = j - 1; j1 != 0; j1 = i1) {
            this.spr_u2122_[i1--] = -69;
         }

         sprslk = this;
         this.spr_u2122_[j - 1] = (byte)(this.spr_u2122_[j - 1] ^ 1);
         this.spr_u2122_[0] = 11;
         this.spr_u2122_[0] = (byte)(this.spr_u2122_[0] | b1);
      } else {
         sprslk = this;
         this.spr_u2122_[0] = 10;
         this.spr_u2122_[0] = (byte)(this.spr_u2122_[0] | b1);
      }

      byte[] abyte = sprslk.spr_u00A7_.spr_u250A_/* $VF was: spr┊ */(this.spr_u2122_, 0, this.spr_u2122_.length);
      this.spr_u2031_ = (b1 & 32) == 0;
      System.arraycopy(this.spr_u2019_, 0, this.spr_u201C_, 0, this.spr_u201C_.length);
      this.spr_u2020_ = 0;
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2019_);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2122_);
      return abyte;
   }

   @Override
   public void spr_u25A1_/* $VF was: spr□ */(byte[] abyte) throws sprull {
      byte[] abyte1;
      if (((abyte1 = this.spr_u00A7_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length))[0] & 192 ^ 64) != 0) {
         throw new sprull(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u0010^\u0013J\u0011]\u0018\u0018\u000fQ\u001bV\u001dL\tJ\u0019"));
      }

      if ((abyte1[abyte1.length - 1] & 15 ^ 12) != 0) {
         throw new sprull(sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u000bC\f@\u0018B\u000fKJ\\\u0003H\u0004N\u001eZ\u0018J"));
      }

      byte b0 = 0;
      if ((abyte1[abyte1.length - 1] & 255 ^ 188) == 0) {
         b0 = 1;
      } else {
         int i = (abyte1[abyte1.length - 2] & 255) << 8 | abyte1[abyte1.length - 1] & 255;
         Integer integer;
         if ((integer = sprygk.spr_u2546__u2446_/* $VF was: spr╆⑆ */(this.spr_u203C_)) == null) {
            throw new IllegalArgumentException(
               sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fA\u0018J\t@\rA\u0003\\\u000fKJG\u000b\\\u0002\u000f\u0003AJ\\\u0003H\u0004N\u001eZ\u0018J")
            );
         }

         int j = integer;
         if (i != j && (j != 15052 || i != 16588)) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(
                     0,
                     sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u000fQ\u001bV\u0019J\\Q\u0012Q\bQ\u001dT\u0015K\u0019\\\\O\u0015L\u0014\u0018\u000bJ\u0013V\u001b\u0018\u0018Q\u001b]\u000fL\\^\u0013J\\L\u000eY\u0015T\u0019J\\"
                     )
                  )
                  .append(i)
                  .toString()
            );
         }

         b0 = 2;
      }

      int k = 0;
      int i1 = k = 0;

      while (i1 != abyte1.length && (abyte1[k] & 15 ^ 10) != 0) {
         i1 = ++k;
      }

      int l;
      if ((l = abyte1.length - b0 - this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()) - ++k <= 0) {
         throw new sprull(sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y\u0010^\u0013J\u0011]\u0018\u0018\u001eT\u0013[\u0017"));
      }

      sprslk sprslk;
      if ((abyte1[0] & 32) == 0) {
         this.spr_u2031_ = true;
         byte[] abyte3 = new byte[l - k];
         boolean flag1 = true;
         this.spr_u201C_ = abyte3;
         System.arraycopy(abyte1, k, this.spr_u201C_, 0, this.spr_u201C_.length);
         sprslk = this;
      } else {
         this.spr_u2031_ = false;
         byte[] abyte2 = new byte[l - k];
         boolean flag = true;
         this.spr_u201C_ = abyte2;
         System.arraycopy(abyte1, k, this.spr_u201C_, 0, this.spr_u201C_.length);
         sprslk = this;
      }

      sprslk.spr_u2046_ = abyte;
      this.spr_uFE3B_ = abyte1;
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201C_, 0, this.spr_u201C_.length);
      this.spr_u2020_ = this.spr_u201C_.length;
      System.arraycopy(this.spr_u201C_, 0, this.spr_u2019_, 0, this.spr_u201C_.length);
   }

   public sprslk(sprwn sprwn, sprgf sprgf) {
      this(sprwn, sprgf, false);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
      if (this.spr_u2020_ < this.spr_u2019_.length) {
         this.spr_u2019_[this.spr_u2020_] = (byte)i;
      }

      this.spr_u2020_++;
   }

   public sprslk(sprwn sprwn, sprgf sprgf, boolean i) {
      this.spr_u00A7_ = sprwn;
      this.spr_u203C_ = sprgf;
      if (i) {
         this.spr_u203B_ = 188;
      } else {
         Integer integer;
         if ((integer = sprygk.spr_u2546__u2446_/* $VF was: spr╆⑆ */(sprgf)) != null) {
            this.spr_u203B_ = integer;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "A\u0005\u000f\u001cN\u0006F\u000e\u000f\u001e]\u000bF\u0006J\u0018\u000f\f@\u0018\u000f\u000eF\rJ\u0019[P\u000f"
                     )
                  )
                  .append(sprgf.spr_u2589_/* $VF was: spr▉ */())
                  .toString()
            );
         }
      }
   }

   @Override
   public boolean spr_u2582_/* $VF was: spr▂ */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u253E__uFEFF__u2014_/* $VF was: spr┾﻿— */() {
      return this.spr_u201C_;
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      byte[] abyte1 = null;
      byte[] abyte4;
      if (this.spr_u2046_ == null) {
         try {
            abyte1 = this.spr_u00A7_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
         } catch (Exception exception) {
            return false;
         }

         abyte4 = abyte1;
      } else {
         if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2046_, abyte)) {
            throw new IllegalStateException(
               sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "M\f\\\u001dL\u0019o\u0015L\u0014j\u0019[\u0013N\u0019J\u0019\\1]\u000fK\u001d_\u0019\u0018\u001fY\u0010T\u0019\\\\W\u0012\u0018\u0018Q\u001a^\u0019J\u0019V\b\u0018\u000fQ\u001bV\u001dL\tJ\u0019"
               )
            );
         }

         abyte1 = this.spr_uFE3B_;
         this.spr_u2046_ = null;
         this.spr_uFE3B_ = null;
         abyte4 = abyte1;
      }

      if ((abyte4[0] & 192 ^ 64) != 0) {
         return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
      }

      if ((abyte1[abyte1.length - 1] & 15 ^ 12) != 0) {
         return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
      }

      byte b0 = 0;
      if ((abyte1[abyte1.length - 1] & 255 ^ 188) == 0) {
         b0 = 1;
      } else {
         int i = (abyte1[abyte1.length - 2] & 255) << 8 | abyte1[abyte1.length - 1] & 255;
         Integer integer;
         if ((integer = sprygk.spr_u2546__u2446_/* $VF was: spr╆⑆ */(this.spr_u203C_)) == null) {
            throw new IllegalArgumentException(
               sprzsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0012J\u0019[\u0013_\u0012Q\u000f]\u0018\u0018\u0014Y\u000fP\\Q\u0012\u0018\u000fQ\u001bV\u001dL\tJ\u0019")
            );
         }

         int j = integer;
         if (i != j && (j != 15052 || i != 16588)) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(
                     0,
                     sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\\\u0003H\u0004J\u0018\u000f\u0003A\u0003[\u0003N\u0006F\u0019J\u000e\u000f\u001dF\u001eGJX\u0018@\u0004HJK\u0003H\u000f\\\u001e\u000f\f@\u0018\u000f\u001e]\u000bF\u0006J\u0018\u000f"
                     )
                  )
                  .append(i)
                  .toString()
            );
         }

         b0 = 2;
      }

      int l = 0;
      int k1 = l = 0;

      while (k1 != abyte1.length && (abyte1[l] & 15 ^ 10) != 0) {
         k1 = ++l;
      }

      l++;
      abyte4 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag3 = true;
      byte[] abyte2 = abyte4;
      int i1;
      if ((i1 = abyte1.length - b0 - abyte2.length) - l <= 0) {
         return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
      }

      sprslk sprslk;
      if ((abyte1[0] & 32) == 0) {
         this.spr_u2031_ = true;
         if (this.spr_u2020_ > i1 - l) {
            return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
         }

         this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte1, l, i1 - l);
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         boolean flag = true;
         int k = 0;

         for (int l1 = k; l1 != abyte2.length; l1 = ++k) {
            abyte1[i1 + k] = (byte)(abyte1[i1 + k] ^ abyte2[k]);
            if (abyte1[i1 + k] != 0) {
               flag = false;
            }
         }

         if (!flag) {
            return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
         }

         byte[] abyte5 = new byte[i1 - l];
         boolean flag4 = true;
         this.spr_u201C_ = abyte5;
         System.arraycopy(abyte1, l, this.spr_u201C_, 0, this.spr_u201C_.length);
         sprslk = this;
      } else {
         this.spr_u2031_ = false;
         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         boolean flag1 = true;
         int j1 = 0;

         for (int i2 = j1; i2 != abyte2.length; i2 = ++j1) {
            abyte1[i1 + j1] = (byte)(abyte1[i1 + j1] ^ abyte2[j1]);
            if (abyte1[i1 + j1] != 0) {
               flag1 = false;
            }
         }

         if (!flag1) {
            return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
         }

         byte[] abyte3 = new byte[i1 - l];
         boolean flag2 = true;
         this.spr_u201C_ = abyte3;
         System.arraycopy(abyte1, l, this.spr_u201C_, 0, this.spr_u201C_.length);
         sprslk = this;
      }

      if (sprslk.spr_u2020_ != 0 && !this.spr_u250E__uFE3B_/* $VF was: spr┎︻ */(this.spr_u2019_, this.spr_u201C_)) {
         return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
      }

      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2019_);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(abyte1);
      this.spr_u2020_ = 0;
      return true;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2020_ = 0;
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2019_);
      if (this.spr_u201C_ != null) {
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u201C_);
      }

      this.spr_u201C_ = null;
      this.spr_u2031_ = false;
      if (this.spr_u2046_ != null) {
         this.spr_u2046_ = null;
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_uFE3B_);
         this.spr_uFE3B_ = null;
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

   private boolean spr_u253C__uFE3B_(byte[] arg0) {
      this.spr_u2020_ = 0;
      this.spr_u322E__u20DE__uFE34_(this.spr_u2019_);
      this.spr_u322E__u20DE__uFE34_(arg0);
      return false;
   }

   private boolean spr_u250E__uFE3B_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = 1;
      int recoveredValue1 = ((com.spire.presentation.packages.sprslk)(this)).spr_u2020_;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprslk)(this)).spr_u2019_;
      int recoveredValue3 = recoveredValue2.length;
      if (recoveredValue1 <= recoveredValue3) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprslk)(this)).spr_u2020_;
         int recoveredValue5 = arg1.length;
         if (recoveredValue4 == recoveredValue5) {
            int recoveredValue6 = 0;
            int recoveredValue7 = (int)(recoveredValue0);
            int recoveredValue8 = (int)(recoveredValue6);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               int recoveredValue11 = arg1.length;
               if (recoveredValue9 == recoveredValue11) {
                  return ((recoveredValue7 & 1) != 0);
               } else {
                  byte recoveredValue12 = arg0[recoveredValue8];
                  byte recoveredValue13 = arg1[recoveredValue8];
                  if (recoveredValue12 == recoveredValue13) {
                     int recoveredValue14 = recoveredValue8 + (1);
                     int recoveredValue15 = (int)(recoveredValue7);
                     int recoveredValue16 = (int)(recoveredValue14);
                     int recoveredValue17 = (int)(recoveredValue14);
                     recoveredValue7 = recoveredValue15;
                     recoveredValue8 = recoveredValue16;
                     recoveredValue9 = recoveredValue17;
                     continue looprecoveredValue10;
                  } else {
                     int recoveredValue18 = 0;
                     int recoveredValue19 = recoveredValue8 + (1);
                     int recoveredValue20 = (int)(recoveredValue18);
                     int recoveredValue21 = (int)(recoveredValue19);
                     int recoveredValue22 = (int)(recoveredValue19);
                     recoveredValue7 = recoveredValue20;
                     recoveredValue8 = recoveredValue21;
                     recoveredValue9 = recoveredValue22;
                     continue looprecoveredValue10;
                  }
               }
            }
         } else {
            int recoveredValue23 = 0;
            int recoveredValue24 = 0;
            int recoveredValue25 = (int)(recoveredValue23);
            int recoveredValue26 = (int)(recoveredValue24);
            int recoveredValue27 = (int)(0);
            looprecoveredValue28: while (true) {
               int recoveredValue29 = arg1.length;
               if (recoveredValue27 == recoveredValue29) {
                  return ((recoveredValue25 & 1) != 0);
               } else {
                  byte recoveredValue30 = arg0[recoveredValue26];
                  byte recoveredValue31 = arg1[recoveredValue26];
                  if (recoveredValue30 == recoveredValue31) {
                     int recoveredValue32 = recoveredValue26 + (1);
                     int recoveredValue33 = (int)(recoveredValue25);
                     int recoveredValue34 = (int)(recoveredValue32);
                     int recoveredValue35 = (int)(recoveredValue32);
                     recoveredValue25 = recoveredValue33;
                     recoveredValue26 = recoveredValue34;
                     recoveredValue27 = recoveredValue35;
                     continue looprecoveredValue28;
                  } else {
                     int recoveredValue36 = 0;
                     int recoveredValue37 = recoveredValue26 + (1);
                     int recoveredValue38 = (int)(recoveredValue36);
                     int recoveredValue39 = (int)(recoveredValue37);
                     int recoveredValue40 = (int)(recoveredValue37);
                     recoveredValue25 = recoveredValue38;
                     recoveredValue26 = recoveredValue39;
                     recoveredValue27 = recoveredValue40;
                     continue looprecoveredValue28;
                  }
               }
            }
         }
      } else {
         byte[] recoveredValue41 = ((com.spire.presentation.packages.sprslk)(this)).spr_u2019_;
         int recoveredValue42 = recoveredValue41.length;
         int recoveredValue43 = arg1.length;
         if (recoveredValue42 <= recoveredValue43) {
            int recoveredValue44 = 0;
            int recoveredValue45 = (int)(recoveredValue0);
            int recoveredValue46 = (int)(recoveredValue44);
            int recoveredValue47 = (int)(0);
            looprecoveredValue48: while (true) {
               byte[] recoveredValue49 = ((com.spire.presentation.packages.sprslk)(this)).spr_u2019_;
               int recoveredValue50 = recoveredValue49.length;
               if (recoveredValue47 == recoveredValue50) {
                  return ((recoveredValue45 & 1) != 0);
               } else {
                  byte recoveredValue51 = arg0[recoveredValue46];
                  byte recoveredValue52 = arg1[recoveredValue46];
                  if (recoveredValue51 == recoveredValue52) {
                     int recoveredValue53 = recoveredValue46 + (1);
                     int recoveredValue54 = (int)(recoveredValue45);
                     int recoveredValue55 = (int)(recoveredValue53);
                     int recoveredValue56 = (int)(recoveredValue53);
                     recoveredValue45 = recoveredValue54;
                     recoveredValue46 = recoveredValue55;
                     recoveredValue47 = recoveredValue56;
                     continue looprecoveredValue48;
                  } else {
                     int recoveredValue57 = 0;
                     int recoveredValue58 = recoveredValue46 + (1);
                     int recoveredValue59 = (int)(recoveredValue57);
                     int recoveredValue60 = (int)(recoveredValue58);
                     int recoveredValue61 = (int)(recoveredValue58);
                     recoveredValue45 = recoveredValue59;
                     recoveredValue46 = recoveredValue60;
                     recoveredValue47 = recoveredValue61;
                     continue looprecoveredValue48;
                  }
               }
            }
         } else {
            int recoveredValue62 = 0;
            int recoveredValue63 = 0;
            int recoveredValue64 = (int)(recoveredValue62);
            int recoveredValue65 = (int)(recoveredValue63);
            int recoveredValue66 = (int)(0);
            looprecoveredValue67: while (true) {
               byte[] recoveredValue68 = ((com.spire.presentation.packages.sprslk)(this)).spr_u2019_;
               int recoveredValue69 = recoveredValue68.length;
               if (recoveredValue66 == recoveredValue69) {
                  return ((recoveredValue64 & 1) != 0);
               } else {
                  byte recoveredValue70 = arg0[recoveredValue65];
                  byte recoveredValue71 = arg1[recoveredValue65];
                  if (recoveredValue70 == recoveredValue71) {
                     int recoveredValue72 = recoveredValue65 + (1);
                     int recoveredValue73 = (int)(recoveredValue64);
                     int recoveredValue74 = (int)(recoveredValue72);
                     int recoveredValue75 = (int)(recoveredValue72);
                     recoveredValue64 = recoveredValue73;
                     recoveredValue65 = recoveredValue74;
                     recoveredValue66 = recoveredValue75;
                     continue looprecoveredValue67;
                  } else {
                     int recoveredValue76 = 0;
                     int recoveredValue77 = recoveredValue65 + (1);
                     int recoveredValue78 = (int)(recoveredValue76);
                     int recoveredValue79 = (int)(recoveredValue77);
                     int recoveredValue80 = (int)(recoveredValue77);
                     recoveredValue64 = recoveredValue78;
                     recoveredValue65 = recoveredValue79;
                     recoveredValue66 = recoveredValue80;
                     continue looprecoveredValue67;
                  }
               }
            }
         }
      }
   }
}
