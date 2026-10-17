package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfvd;
import com.spire.presentation.packages.sprhzz;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqs;
import com.spire.presentation.packages.sprsrk;
import com.spire.presentation.packages.sprwjl;
public class sprswk extends sprsrk implements sprqs {
   private byte[] spr_u2018_;
   private final sprmr spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private final int spr_u201D_;
   private int spr_u2031_;

   @Override
   public long spr_u21A1__uFEFF__u2014_(long arg0) {
      this.spr_u2512__uFE3C_((long)(arg0));
      this.spr_u2514__u2447_();
      com.spire.presentation.packages.sprmr recoveredValue0 = this.spr_u2020_;
      byte[] recoveredValue1 = this.spr_u2018_;
      byte[] recoveredValue2 = this.spr_u203C_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprmr)(recoveredValue0)).spr_u2543_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue2), (int)(0));
      return (long)(arg0);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */()).append(sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("0oV\u007f")).toString();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2018_, (byte)0);
      System.arraycopy(this.spr_u2026_, 0, this.spr_u2018_, 0, this.spr_u2026_.length);
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_ = 0;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpk = (sprkpk)sprbj;
         this.spr_u2026_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprkpk.spr_u252A_/* $VF was: spr┪ */());
         if (this.spr_u201D_ < this.spr_u2026_.length) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0016\\m]\u000bMbc-j'.0k3{+|'}bG\u0014.,abi0k#z'|bz*o,4b"))
                  .append(this.spr_u201D_)
                  .append(sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c}EkYl\u0012"))
                  .toString()
            );
         }

         int j = 8 > this.spr_u201D_ / 2 ? this.spr_u201D_ / 2 : 8;
         if (this.spr_u201D_ - this.spr_u2026_.length > j) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0016\\m]\u000bMbc-j'.0k3{+|'}bG\u0014.-hbo6..k#}64b"))
                  .append(this.spr_u201D_ - j)
                  .append(sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c}EkYl\u0012"))
                  .toString()
            );
         }

         if (sprkpk.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk.spr_u25D1_/* $VF was: spr◑ */());
         }

         this.spr_u2504_/* $VF was: spr┄ */();
      } else {
         throw new IllegalArgumentException(sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0016\\m]\u000bMbc-j'.0k3{+|'}b^#|#c'z'|1Y+z*G\u0014"));
      }
   }

   public sprswk(sprmr sprmr) {
      super(sprmr);
      this.spr_u2020_ = sprmr;
      this.spr_u201D_ = this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte2 = new byte[this.spr_u201D_];
      boolean flag2 = true;
      this.spr_u2026_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u201D_];
      boolean flag1 = true;
      this.spr_u2018_ = abyte1;
      byte[] abyte = new byte[this.spr_u201D_];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u2031_ = 0;
   }

   @Override
   public long spr_u2156_/* $VF was: spr⅖ */(long i) {
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(i);
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      if (i + j > abyte.length) {
         throw new sprddl(sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("vRoIk\u001c}IyZzN?HpS?Or]sP"));
      }

      if (k + j > abyte1.length) {
         throw new sprwjl(sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("-{6~7zbl7h$k0.6a-.1f-|6"));
      }

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         byte b0;
         byte[] abyte2;
         if (this.spr_u2031_ == 0) {
            this.spr_u251B__u2447_/* $VF was: spr┛⑇ */();
            this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u203C_, 0);
            b0 = (byte)(abyte[i + l] ^ this.spr_u203C_[this.spr_u2031_++]);
            abyte2 = abyte1;
         } else {
            b0 = (byte)(abyte[i + l] ^ this.spr_u203C_[this.spr_u2031_++]);
            if (this.spr_u2031_ == this.spr_u2018_.length) {
               this.spr_u2031_ = 0;
               this.spr_u2444__uFE3C_/* $VF was: spr⑄︼ */();
            }

            abyte2 = abyte1;
         }

         int j1 = k + l;
         l++;
         abyte2[j1] = b0;
      }

      return j;
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) throws sprddl, IllegalStateException {
      if (this.spr_u2031_ == 0) {
         this.spr_u251B__u2447_/* $VF was: spr┛⑇ */();
         this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u203C_, 0);
         return (byte)(this.spr_u203C_[this.spr_u2031_++] ^ i);
      }

      byte b0 = (byte)(this.spr_u203C_[this.spr_u2031_++] ^ i);
      if (this.spr_u2031_ == this.spr_u2018_.length) {
         this.spr_u2031_ = 0;
         this.spr_u2444__uFE3C_/* $VF was: spr⑄︼ */();
      }

      return b0;
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      byte[] abyte1 = new byte[this.spr_u2018_.length];
      byte b0 = 1;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2018_, 0, abyte, 0, abyte.length);

      int i;
      for (int k = i = abyte.length - 1; k >= 1; k = i) {
         int j;
         if ((i < this.spr_u2026_.length ? (j = (abyte[i] & 255) - (this.spr_u2026_[i] & 255)) : (j = abyte[i] & 0xFF)) < 0) {
            int i1 = i - 1;
            b0 = (byte)(abyte[i - 1] - 1);
            j += 256;
            abyte[i1] = b0;
         }

         int l = i;
         b0 = (byte)j;
         i--;
         abyte[l] = b0;
      }

      return sprpxe.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte, abyte.length - 8) * this.spr_u201D_ + this.spr_u2031_;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      if (this.spr_u2031_ != 0) {
         this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u201D_, abyte1, j);
         return this.spr_u201D_;
      }

      if (i + this.spr_u201D_ > abyte.length) {
         throw new sprddl(sprhzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("vRoIk\u001c}IyZzN?HpS?Or]sP"));
      }

      if (j + this.spr_u201D_ > abyte1.length) {
         throw new sprwjl(sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("-{6~7zbl7h$k0.6a-.1f-|6"));
      }

      this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u203C_, 0);
      int k = 0;

      for (int l = k; l < this.spr_u201D_; l = k) {
         int i1 = j + k;
         byte b0 = (byte)(abyte[i + k] ^ this.spr_u203C_[k]);
         k++;
         abyte1[i1] = b0;
      }

      this.spr_u2444__uFE3C_/* $VF was: spr⑄︼ */();
      return this.spr_u201D_;
   }

   private void spr_u2444__uFE3C_() {
      int var1 = this.spr_u2018_.length;

      do {
         --var1;
         if (var1 < 0) {
            return;
         }
      } while(++this.spr_u2018_[var1] == 0);

   }

   private /* synthetic */ void spr_u251B__u2447_() {
        if (this.spr_u2026_.length < this.spr_u201D_) {
            sprswk sprswk2 = this;
            sprswk sprswk3 = this;
            if (sprswk2.spr_u2018_[sprswk2.spr_u2026_.length - 1] != sprswk3.spr_u2026_[sprswk3.spr_u2026_.length - 1]) {
                throw new IllegalStateException(sprfvd.spr_u2156__u201C_((String)"\u0001a7`6k0.+`bM\u0016\\m]\u000bMbc-j'.-{6.-hb|#`%kl"));
            }
        }
    }

   private void spr_u2512__uFE3C_(long arg0) {
      int recoveredValue0 = (arg0 > 0L ? 1 : arg0 == 0L ? 0 : -1);
      if (recoveredValue0 < 0) {
         long recoveredValue1 = -(arg0);
         int recoveredValue2 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_;
         long recoveredValue3 = (long)(recoveredValue2);
         long recoveredValue4 = (recoveredValue1 - recoveredValue3);
         int recoveredValue5 = ((com.spire.presentation.packages.sprswk)(this)).spr_u201D_;
         long recoveredValue6 = (long)(recoveredValue5);
         long recoveredValue7 = (recoveredValue4 / recoveredValue6);
         long recoveredValue8 = recoveredValue7;
         long recoveredValue9 = recoveredValue7;
         int recoveredValue10 = (recoveredValue9 > 255L ? 1 : recoveredValue9 == 255L ? 0 : -1);
         if (recoveredValue10 <= 0) {
            long recoveredValue11 = 0L;
            long recoveredValue12 = (long)(recoveredValue11);
            long recoveredValue13 = (long)(0L);
            looprecoveredValue14: while (true) {
               int recoveredValue15 = (recoveredValue13 > recoveredValue9 ? 1 : recoveredValue13 == recoveredValue9 ? 0 : -1);
               if (recoveredValue15 == 0) {
                  int recoveredValue16 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_;
                  long recoveredValue17 = (long)(recoveredValue16);
                  long recoveredValue18 = (recoveredValue17 + arg0);
                  int recoveredValue19 = ((com.spire.presentation.packages.sprswk)(this)).spr_u201D_;
                  long recoveredValue20 = (long)(recoveredValue19);
                  long recoveredValue21 = (recoveredValue20 * recoveredValue8);
                  long recoveredValue22 = (recoveredValue18 + recoveredValue21);
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = recoveredValue23;
                  if (recoveredValue23 < 0) {
                     this.spr_u2509__u2447_((int)(0));
                     int recoveredValue25 = ((com.spire.presentation.packages.sprswk)(this)).spr_u201D_;
                     int recoveredValue26 = (recoveredValue25 + recoveredValue24);
                     ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_ = recoveredValue26;
                     return;
                  } else {
                     ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_ = 0;
                     return;
                  }
               } else {
                  this.spr_u2509__u2447_((int)(0));
                  long recoveredValue27 = (recoveredValue12 + 1L);
                  long recoveredValue28 = recoveredValue27;
                  long recoveredValue29 = (long)(recoveredValue28);
                  long recoveredValue30 = (long)(recoveredValue27);
                  recoveredValue12 = recoveredValue29;
                  recoveredValue13 = recoveredValue30;
                  continue looprecoveredValue14;
               }
            }
         } else {
            int recoveredValue31 = 5;
            long recoveredValue32 = (long)(recoveredValue9);
            int recoveredValue33 = (int)(recoveredValue31);
            int recoveredValue34 = (int)(5);
            looprecoveredValue35: while (true) {
               if (recoveredValue34 < 1) {
                  long recoveredValue36 = 0L;
                  long recoveredValue37 = (long)(recoveredValue36);
                  long recoveredValue38 = (long)(0L);
                  looprecoveredValue39: while (true) {
                     int recoveredValue40 = (recoveredValue38 > recoveredValue32 ? 1 : recoveredValue38 == recoveredValue32 ? 0 : -1);
                     if (recoveredValue40 == 0) {
                        int recoveredValue41 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_;
                        long recoveredValue42 = (long)(recoveredValue41);
                        long recoveredValue43 = (recoveredValue42 + arg0);
                        int recoveredValue44 = ((com.spire.presentation.packages.sprswk)(this)).spr_u201D_;
                        long recoveredValue45 = (long)(recoveredValue44);
                        long recoveredValue46 = (recoveredValue45 * recoveredValue8);
                        long recoveredValue47 = (recoveredValue43 + recoveredValue46);
                        int recoveredValue48 = (int)(recoveredValue47);
                        int recoveredValue49 = recoveredValue48;
                        if (recoveredValue48 < 0) {
                           this.spr_u2509__u2447_((int)(0));
                           int recoveredValue50 = ((com.spire.presentation.packages.sprswk)(this)).spr_u201D_;
                           int recoveredValue51 = (recoveredValue50 + recoveredValue49);
                           ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_ = recoveredValue51;
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_ = 0;
                           return;
                        }
                     } else {
                        this.spr_u2509__u2447_((int)(0));
                        long recoveredValue52 = (recoveredValue37 + 1L);
                        long recoveredValue53 = recoveredValue52;
                        long recoveredValue54 = (long)(recoveredValue53);
                        long recoveredValue55 = (long)(recoveredValue52);
                        recoveredValue37 = recoveredValue54;
                        recoveredValue38 = recoveredValue55;
                        continue looprecoveredValue39;
                     }
                  }
               } else {
                  int recoveredValue56 = (8 * recoveredValue33);
                  long recoveredValue57 = (1L << recoveredValue56);
                  long recoveredValue58 = recoveredValue57;
                  long recoveredValue59 = (long)(recoveredValue32);
                  long recoveredValue60 = (long)(recoveredValue32);
                  looprecoveredValue61: while (true) {
                     int recoveredValue62 = (recoveredValue60 > recoveredValue58 ? 1 : recoveredValue60 == recoveredValue58 ? 0 : -1);
                     if (recoveredValue62 <= 0) {
                        int recoveredValue63 = recoveredValue33 + (-1);
                        long recoveredValue64 = (long)(recoveredValue59);
                        int recoveredValue65 = (int)(recoveredValue63);
                        int recoveredValue66 = (int)(recoveredValue63);
                        recoveredValue32 = recoveredValue64;
                        recoveredValue33 = recoveredValue65;
                        recoveredValue34 = recoveredValue66;
                        continue looprecoveredValue35;
                     } else {
                        this.spr_u2509__u2447_((int)(recoveredValue33));
                        long recoveredValue67 = (recoveredValue59 - recoveredValue58);
                        long recoveredValue68 = recoveredValue67;
                        long recoveredValue69 = (long)(recoveredValue68);
                        long recoveredValue70 = (long)(recoveredValue67);
                        recoveredValue59 = recoveredValue69;
                        recoveredValue60 = recoveredValue70;
                        continue looprecoveredValue61;
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue71 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_;
         long recoveredValue72 = (long)(recoveredValue71);
         long recoveredValue73 = (arg0 + recoveredValue72);
         int recoveredValue74 = ((com.spire.presentation.packages.sprswk)(this)).spr_u201D_;
         long recoveredValue75 = (long)(recoveredValue74);
         long recoveredValue76 = (recoveredValue73 / recoveredValue75);
         long recoveredValue77 = recoveredValue76;
         long recoveredValue78 = recoveredValue76;
         int recoveredValue79 = (recoveredValue78 > 255L ? 1 : recoveredValue78 == 255L ? 0 : -1);
         if (recoveredValue79 <= 0) {
            int recoveredValue80 = (int)(recoveredValue78);
            this.spr_u2529__u2447_((int)(recoveredValue80));
            int recoveredValue81 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_;
            long recoveredValue82 = (long)(recoveredValue81);
            long recoveredValue83 = (arg0 + recoveredValue82);
            int recoveredValue84 = ((com.spire.presentation.packages.sprswk)(this)).spr_u201D_;
            long recoveredValue85 = (long)(recoveredValue84);
            long recoveredValue86 = (recoveredValue85 * recoveredValue77);
            long recoveredValue87 = (recoveredValue83 - recoveredValue86);
            int recoveredValue88 = (int)(recoveredValue87);
            ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_ = recoveredValue88;
            return;
         } else {
            int recoveredValue89 = 5;
            long recoveredValue90 = (long)(recoveredValue78);
            int recoveredValue91 = (int)(recoveredValue89);
            int recoveredValue92 = (int)(5);
            looprecoveredValue93: while (true) {
               if (recoveredValue92 < 1) {
                  int recoveredValue94 = (int)(recoveredValue90);
                  this.spr_u2529__u2447_((int)(recoveredValue94));
                  int recoveredValue95 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_;
                  long recoveredValue96 = (long)(recoveredValue95);
                  long recoveredValue97 = (arg0 + recoveredValue96);
                  int recoveredValue98 = ((com.spire.presentation.packages.sprswk)(this)).spr_u201D_;
                  long recoveredValue99 = (long)(recoveredValue98);
                  long recoveredValue100 = (recoveredValue99 * recoveredValue77);
                  long recoveredValue101 = (recoveredValue97 - recoveredValue100);
                  int recoveredValue102 = (int)(recoveredValue101);
                  ((com.spire.presentation.packages.sprswk)(this)).spr_u2031_ = recoveredValue102;
                  return;
               } else {
                  int recoveredValue103 = (8 * recoveredValue91);
                  long recoveredValue104 = (1L << recoveredValue103);
                  long recoveredValue105 = recoveredValue104;
                  long recoveredValue106 = (long)(recoveredValue90);
                  long recoveredValue107 = (long)(recoveredValue90);
                  looprecoveredValue108: while (true) {
                     int recoveredValue109 = (recoveredValue107 > recoveredValue105 ? 1 : recoveredValue107 == recoveredValue105 ? 0 : -1);
                     if (recoveredValue109 < 0) {
                        int recoveredValue110 = recoveredValue91 + (-1);
                        long recoveredValue111 = (long)(recoveredValue106);
                        int recoveredValue112 = (int)(recoveredValue110);
                        int recoveredValue113 = (int)(recoveredValue110);
                        recoveredValue90 = recoveredValue111;
                        recoveredValue91 = recoveredValue112;
                        recoveredValue92 = recoveredValue113;
                        continue looprecoveredValue93;
                     } else {
                        this.spr_u257A__u2447_((int)(recoveredValue91));
                        long recoveredValue114 = (recoveredValue106 - recoveredValue105);
                        long recoveredValue115 = recoveredValue114;
                        long recoveredValue116 = (long)(recoveredValue115);
                        long recoveredValue117 = (long)(recoveredValue114);
                        recoveredValue106 = recoveredValue116;
                        recoveredValue107 = recoveredValue117;
                        continue looprecoveredValue108;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2514__u2447_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2026_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = ((com.spire.presentation.packages.sprswk)(this)).spr_u201D_;
      if (recoveredValue1 >= recoveredValue2) {
         return;
      } else {
         byte[] recoveredValue3 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2026_;
         int recoveredValue4 = recoveredValue3.length;
         int recoveredValue5 = (recoveredValue4 - 1);
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = (int)(recoveredValue6);
         int recoveredValue8 = (int)(recoveredValue5);
         looprecoveredValue9: while (true) {
            if (recoveredValue8 < 0) {
               return;
            } else {
               byte[] recoveredValue10 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
               byte recoveredValue11 = recoveredValue10[recoveredValue7];
               byte[] recoveredValue12 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2026_;
               byte recoveredValue13 = recoveredValue12[recoveredValue7];
               if (!(recoveredValue11 == recoveredValue13)) {
                  java.lang.IllegalStateException recoveredValue17 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhzz.spr_u2156__u201C_((java.lang.String)(("\u007fpIqHzN?Uq\u001c\\hM\u0013Lu\\\u001crS{Y?SjH?Sy\u001cm]q[z\u0012"))))));
                  throw recoveredValue17;
               }
               int recoveredValue18 = recoveredValue7 + (-1);
               int recoveredValue19 = (int)(recoveredValue18);
               int recoveredValue20 = (int)(recoveredValue18);
               recoveredValue7 = recoveredValue19;
               recoveredValue8 = recoveredValue20;
               continue looprecoveredValue9;
            }
         }
      }
   }

   private void spr_u2529__u2447_(int arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
      int recoveredValue2 = recoveredValue1.length;
      int recoveredValue3 = (recoveredValue2 - 1);
      byte recoveredValue4 = recoveredValue0[recoveredValue3];
      byte recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
      byte[] recoveredValue7 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
      int recoveredValue8 = recoveredValue7.length;
      int recoveredValue9 = (recoveredValue8 - 1);
      byte recoveredValue10 = recoveredValue6[recoveredValue9];
      int recoveredValue11 = (recoveredValue10 + arg0);
      byte recoveredValue12 = (byte)(recoveredValue11);
      recoveredValue6[recoveredValue9] = recoveredValue12;
      if (recoveredValue5 == 0) {
         return;
      } else {
         byte[] recoveredValue13 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
         byte[] recoveredValue14 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
         int recoveredValue15 = recoveredValue14.length;
         int recoveredValue16 = (recoveredValue15 - 1);
         byte recoveredValue17 = recoveredValue13[recoveredValue16];
         if (recoveredValue17 >= recoveredValue5) {
            return;
         } else {
            this.spr_u257A__u2447_((int)(1));
            return;
         }
      }
   }

   private void spr_u2509__u2447_(int arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = (recoveredValue1 - arg0);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue3);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = recoveredValue4 + (-1);
         if (recoveredValue6 < 0) {
            return;
         } else {
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
            byte recoveredValue8 = recoveredValue7[recoveredValue6];
            int recoveredValue9 = (recoveredValue8 - 1);
            byte recoveredValue10 = (byte)(recoveredValue9);
            recoveredValue7[recoveredValue6] = recoveredValue10;
            if (recoveredValue10 == -1) {
               int recoveredValue11 = (int)(recoveredValue6);
               recoveredValue4 = recoveredValue11;
               continue looprecoveredValue5;
            } else {
               return;
            }
         }
      }
   }

   private void spr_u257A__u2447_(int arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = (recoveredValue1 - arg0);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue3);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = recoveredValue4 + (-1);
         if (recoveredValue6 < 0) {
            return;
         } else {
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sprswk)(this)).spr_u2018_;
            byte recoveredValue8 = recoveredValue7[recoveredValue6];
            int recoveredValue9 = (recoveredValue8 + 1);
            byte recoveredValue10 = (byte)(recoveredValue9);
            recoveredValue7[recoveredValue6] = recoveredValue10;
            if (recoveredValue10 == 0) {
               int recoveredValue11 = (int)(recoveredValue6);
               recoveredValue4 = recoveredValue11;
               continue looprecoveredValue5;
            } else {
               return;
            }
         }
      }
   }
}
