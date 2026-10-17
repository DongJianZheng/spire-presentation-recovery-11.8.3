package com.spire.presentation.packages;

import java.util.Hashtable;

public class sprwzc implements sprqd {
   private sprh spr_uFEFF__u2014_;
   private byte[] spr_u00AC_;
   private static Hashtable spr_uFE3B_ = new Hashtable();
   private int spr_u203B_;
   private byte[] spr_u00A7_;
   private byte[] spr_u2046_;
   private boolean spr_u2122_;
   private byte[] spr_u2021_;
   public static final int spr_u2022_ = 14284;
   public static final int spr_u00AE_ = 188;
   public static final int spr_u00A9_ = 14028;
   private sprlc spr_u2019_;
   public static final int spr_u00B6_ = 13516;
   public static final int spr_u201C_ = 13004;
   private byte[] spr_u2018_;
   public static final int spr_u2020_ = 13772;
   public static final int spr_u2026_ = 13260;
   private int spr_u203C_;
   public static final int spr_u201D_ = 12748;
   private int spr_u2031_;

   @Override
   public void spr_u25A1_/* $VF was: spr□ */(byte[] abyte) throws sprpjd {
      byte[] abyte1;
      if (((abyte1 = this.spr_uFEFF__u2014_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length))[0] & 192 ^ 64) != 0) {
         throw new sprpjd(sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u00107\u00174\u00036\u0014?Q(\u0018<\u001f:\u0005.\u0003>"));
      }

      if ((abyte1[abyte1.length - 1] & 15 ^ 12) != 0) {
         throw new sprpjd(sproqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zi[nXzZmS(DaPfV|BzR"));
      }

      byte b0 = 0;
      if ((abyte1[abyte1.length - 1] & 255 ^ 188) == 0) {
         b0 = 1;
      } else {
         int i = (abyte1[abyte1.length - 2] & 255) << 8 | abyte1[abyte1.length - 1] & 255;
         Integer integer;
         if ((integer = (Integer)spr_uFE3B_.get(this.spr_u2019_.spr_u2589_/* $VF was: spr▉ */())) == null) {
            throw new IllegalArgumentException(sproqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("}YzRkXoYaDmS(_iD`\u0017aY(DaPfV|BzR"));
         }

         if (i != integer) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(
                     0,
                     sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "(\u0018<\u001f>\u0003{\u00185\u0018/\u0018:\u001d2\u0002>\u0015{\u00062\u00053Q,\u00034\u001f<Q?\u0018<\u0014(\u0005{\u00174\u0003{\u0005)\u00102\u001d>\u0003{"
                     )
                  )
                  .append(i)
                  .toString()
            );
         }

         b0 = 2;
      }

      int j = 0;
      int l = j = 0;

      while (l != abyte1.length && (abyte1[j] & 15 ^ 10) != 0) {
         l = ++j;
      }

      int k;
      if ((k = abyte1.length - b0 - this.spr_u2019_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()) - ++j <= 0) {
         throw new sprpjd(sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u00107\u00174\u00036\u0014?Q9\u001d4\u00120"));
      }

      sprwzc sprwzc;
      if ((abyte1[0] & 32) == 0) {
         this.spr_u2122_ = true;
         byte[] abyte3 = new byte[k - j];
         boolean flag1 = true;
         this.spr_u2046_ = abyte3;
         System.arraycopy(abyte1, j, this.spr_u2046_, 0, this.spr_u2046_.length);
         sprwzc = this;
      } else {
         this.spr_u2122_ = false;
         byte[] abyte2 = new byte[k - j];
         boolean flag = true;
         this.spr_u2046_ = abyte2;
         System.arraycopy(abyte1, j, this.spr_u2046_, 0, this.spr_u2046_.length);
         sprwzc = this;
      }

      sprwzc.spr_u2021_ = abyte;
      this.spr_u00A7_ = abyte1;
      this.spr_u2019_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2046_, 0, this.spr_u2046_.length);
      this.spr_u203C_ = this.spr_u2046_.length;
      System.arraycopy(this.spr_u2046_, 0, this.spr_u2018_, 0, this.spr_u2046_.length);
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() throws sprvmd {
      int i = this.spr_u2019_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      byte b0 = 0;
      int j = 0;
      if (this.spr_u2031_ == 188) {
         b0 = 8;
         j = this.spr_u00AC_.length - i - 1;
         this.spr_u2019_.spr_u257E_/* $VF was: spr╾ */(this.spr_u00AC_, j);
         this.spr_u00AC_[this.spr_u00AC_.length - 1] = -68;
      } else {
         b0 = 16;
         j = this.spr_u00AC_.length - i - 2;
         this.spr_u2019_.spr_u257E_/* $VF was: spr╾ */(this.spr_u00AC_, j);
         this.spr_u00AC_[this.spr_u00AC_.length - 2] = (byte)(this.spr_u2031_ >>> 8);
         this.spr_u00AC_[this.spr_u00AC_.length - 1] = (byte)this.spr_u2031_;
      }

      byte b1 = 0;
      int k;
      int k1;
      if ((k = (i + this.spr_u203C_) * 8 + b0 + 4 - this.spr_u203B_) > 0) {
         int l = this.spr_u203C_ - (k + 7) / 8;
         b1 = 96;
         j -= l;
         System.arraycopy(this.spr_u2018_, 0, this.spr_u00AC_, j, l);
         k1 = j;
      } else {
         b1 = 64;
         k1 = j = j - this.spr_u203C_;
         System.arraycopy(this.spr_u2018_, 0, this.spr_u00AC_, j, this.spr_u203C_);
      }

      sprwzc sprwzc;
      if (k1 - 1 > 0) {
         int i1;
         for (int j1 = i1 = j - 1; j1 != 0; j1 = i1) {
            this.spr_u00AC_[i1--] = -69;
         }

         sprwzc = this;
         this.spr_u00AC_[j - 1] = (byte)(this.spr_u00AC_[j - 1] ^ 1);
         this.spr_u00AC_[0] = 11;
         this.spr_u00AC_[0] = (byte)(this.spr_u00AC_[0] | b1);
      } else {
         sprwzc = this;
         this.spr_u00AC_[0] = 10;
         this.spr_u00AC_[0] = (byte)(this.spr_u00AC_[0] | b1);
      }

      byte[] abyte = sprwzc.spr_uFEFF__u2014_.spr_u250A_/* $VF was: spr┊ */(this.spr_u00AC_, 0, this.spr_u00AC_.length);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2018_);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00AC_);
      return abyte;
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      byte[] abyte1 = null;
      byte[] abyte4;
      if (this.spr_u2021_ == null) {
         try {
            abyte1 = this.spr_uFEFF__u2014_.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
         } catch (Exception exception) {
            return false;
         }

         abyte4 = abyte1;
      } else {
         if (!sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2021_, abyte)) {
            throw new IllegalStateException(sproqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("}GlV|R_^|_ZRkX~RzRlzmD{VoR(Ti[dRl\u0017gY(SaQnRzRfC(DaPfV|BzR"));
         }

         abyte1 = this.spr_u00A7_;
         this.spr_u2021_ = null;
         this.spr_u00A7_ = null;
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
         if ((integer = (Integer)spr_uFE3B_.get(this.spr_u2019_.spr_u2589_/* $VF was: spr▉ */())) == null) {
            throw new IllegalArgumentException(sproqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("}YzRkXoYaDmS(_iD`\u0017aY(DaPfV|BzR"));
         }

         if (i != integer) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(
                     0,
                     sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "(\u0018<\u001f>\u0003{\u00185\u0018/\u0018:\u001d2\u0002>\u0015{\u00062\u00053Q,\u00034\u001f<Q?\u0018<\u0014(\u0005{\u00174\u0003{\u0005)\u00102\u001d>\u0003{"
                     )
                  )
                  .append(i)
                  .toString()
            );
         }

         b0 = 2;
      }

      int l = 0;
      int j1 = l = 0;

      while (j1 != abyte1.length && (abyte1[l] & 15 ^ 10) != 0) {
         j1 = ++l;
      }

      l++;
      abyte4 = new byte[this.spr_u2019_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag3 = true;
      byte[] abyte2 = abyte4;
      int j;
      if ((j = abyte1.length - b0 - abyte2.length) - l <= 0) {
         return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
      }

      sprwzc sprwzc;
      if ((abyte1[0] & 32) == 0) {
         this.spr_u2122_ = true;
         if (this.spr_u203C_ > j - l) {
            return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
         }

         this.spr_u2019_.spr_u2504_/* $VF was: spr┄ */();
         this.spr_u2019_.spr_u2449_/* $VF was: spr⑉ */(abyte1, l, j - l);
         this.spr_u2019_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         boolean flag = true;
         int k = 0;

         for (int k1 = k; k1 != abyte2.length; k1 = ++k) {
            abyte1[j + k] = (byte)(abyte1[j + k] ^ abyte2[k]);
            if (abyte1[j + k] != 0) {
               flag = false;
            }
         }

         if (!flag) {
            return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
         }

         byte[] abyte5 = new byte[j - l];
         boolean flag4 = true;
         this.spr_u2046_ = abyte5;
         System.arraycopy(abyte1, l, this.spr_u2046_, 0, this.spr_u2046_.length);
         sprwzc = this;
      } else {
         this.spr_u2122_ = false;
         this.spr_u2019_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         boolean flag1 = true;
         int i1 = 0;

         for (int l1 = i1; l1 != abyte2.length; l1 = ++i1) {
            abyte1[j + i1] = (byte)(abyte1[j + i1] ^ abyte2[i1]);
            if (abyte1[j + i1] != 0) {
               flag1 = false;
            }
         }

         if (!flag1) {
            return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
         }

         byte[] abyte3 = new byte[j - l];
         boolean flag2 = true;
         this.spr_u2046_ = abyte3;
         System.arraycopy(abyte1, l, this.spr_u2046_, 0, this.spr_u2046_.length);
         sprwzc = this;
      }

      if (sprwzc.spr_u203C_ != 0 && !this.spr_u250E__uFE3B_/* $VF was: spr┎︻ */(this.spr_u2018_, this.spr_u2046_)) {
         return this.spr_u253C__uFE3B_/* $VF was: spr┼︻ */(abyte1);
      }

      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2018_);
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(abyte1);
      return true;
   }

   @Override
   public byte[] spr_u253E__uFEFF__u2014_/* $VF was: spr┾﻿— */() {
      return this.spr_u2046_;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      sprmtc sprmtc = (sprmtc)sprt;
      this.spr_uFEFF__u2014_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprmtc);
      this.spr_u203B_ = sprmtc.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength();
      byte[] abyte2 = new byte[(this.spr_u203B_ + 7) / 8];
      boolean flag2 = true;
      this.spr_u00AC_ = abyte2;
      sprwzc sprwzc;
      if (this.spr_u2031_ == 188) {
         byte[] abyte1 = new byte[this.spr_u00AC_.length - this.spr_u2019_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() - 2];
         boolean flag1 = true;
         this.spr_u2018_ = abyte1;
         sprwzc = this;
      } else {
         byte[] abyte = new byte[this.spr_u00AC_.length - this.spr_u2019_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() - 3];
         boolean flag = true;
         this.spr_u2018_ = abyte;
         sprwzc = this;
      }

      sprwzc.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean spr_u2582_/* $VF was: spr▂ */() {
      return this.spr_u2122_;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      for (int k = j; k > 0 && this.spr_u203C_ < this.spr_u2018_.length; k = --j) {
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
      }

      this.spr_u2019_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      this.spr_u203C_ += j;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2019_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
      if (this.spr_u203C_ < this.spr_u2018_.length) {
         this.spr_u2018_[this.spr_u203C_] = (byte)i;
      }

      this.spr_u203C_++;
   }

   public sprwzc(sprh sprh, sprlc sprlc, boolean i) {
      this.spr_uFEFF__u2014_ = sprh;
      this.spr_u2019_ = sprlc;
      if (i) {
         this.spr_u2031_ = 188;
      } else {
         Integer integer;
         if ((integer = (Integer)spr_uFE3B_.get(sprlc.spr_u2589_/* $VF was: spr▉ */())) != null) {
            this.spr_u2031_ = integer;
         } else {
            throw new IllegalArgumentException(
               sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u001e{\u0007:\u001d2\u0015{\u0005)\u00102\u001d>\u0003{\u00174\u0003{\u00152\u0016>\u0002/")
            );
         }
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2019_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_ = 0;
      this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2018_);
      if (this.spr_u2046_ != null) {
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u2046_);
      }

      this.spr_u2046_ = null;
      this.spr_u2122_ = false;
      if (this.spr_u2021_ != null) {
         this.spr_u2021_ = null;
         this.spr_u322E__u20DE__uFE34_/* $VF was: spr㈮⃞︴ */(this.spr_u00A7_);
         this.spr_u00A7_ = null;
      }
   }

   public sprwzc(sprh sprh, sprlc sprlc) {
      this(sprh, sprlc, false);
   }

   static {
      spr_uFE3B_.put(sproqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("eAgMzL\u0006:\u000f"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(13004));
      spr_uFE3B_.put("RIPEMD160", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(12748));
      spr_uFE3B_.put("SHA-1", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(13260));
      spr_uFE3B_.put("SHA-256", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(13516));
      spr_uFE3B_.put("SHA-384", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(14028));
      spr_uFE3B_.put("SHA-512", spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(13772));
      spr_uFE3B_.put(sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u00192\u00037\u00014\u001e7"), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(14284));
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
      this.spr_u322E__u20DE__uFE34_(this.spr_u2018_);
      this.spr_u322E__u20DE__uFE34_(arg0);
      return false;
   }

   private boolean spr_u250E__uFE3B_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = 1;
      int recoveredValue1 = ((com.spire.presentation.packages.sprwzc)(this)).spr_u203C_;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprwzc)(this)).spr_u2018_;
      int recoveredValue3 = recoveredValue2.length;
      if (recoveredValue1 <= recoveredValue3) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprwzc)(this)).spr_u203C_;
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
         byte[] recoveredValue41 = ((com.spire.presentation.packages.sprwzc)(this)).spr_u2018_;
         int recoveredValue42 = recoveredValue41.length;
         int recoveredValue43 = arg1.length;
         if (recoveredValue42 <= recoveredValue43) {
            int recoveredValue44 = 0;
            int recoveredValue45 = (int)(recoveredValue0);
            int recoveredValue46 = (int)(recoveredValue44);
            int recoveredValue47 = (int)(0);
            looprecoveredValue48: while (true) {
               byte[] recoveredValue49 = ((com.spire.presentation.packages.sprwzc)(this)).spr_u2018_;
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
               byte[] recoveredValue68 = ((com.spire.presentation.packages.sprwzc)(this)).spr_u2018_;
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
