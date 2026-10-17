package com.spire.presentation.packages;


import com.spire.presentation.packages.sprtea;
@sprtea
public class sprvjp {
   private long spr_u2021_;
   private long spr_u2022_;
   private int spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_ = 16;
   private long spr_u00B6_ = 4129L;
   private int spr_u201C_;
   private long[] spr_u2018_;
   private long spr_u2020_;
   private long spr_u2026_;
   private long spr_u203C_;
   private int spr_u201D_ = 1;
   private long spr_u2031_;

   public int spr_u2122__u00AE_/* $VF was: spr™® */() {
      return this.spr_u00AE_;
   }

   public sprvjp() {
      this.spr_u2021_ = 65535L;
      this.spr_u2031_ = 0L;
      this.spr_u201C_ = 0;
      this.spr_u00A9_ = 0;
      long[] along = new long[256];
      boolean flag = true;
      this.spr_u2018_ = along;
      this.spr_u25A6__u21C6_/* $VF was: spr▦⇆ */(1);
   }

   public int spr_u2532__u2528_/* $VF was: spr┲┨ */(byte[] abyte) {
      long i = this.spr_u2026_;
      if (this.spr_u201C_ != 0) {
         i = this.spr_u3027__u2520_/* $VF was: spr〧┠ */(i, this.spr_u2019_);
      }

      int j;
      if (this.spr_u201C_ == 0) {
         for (int l1 = j = 0; l1 < abyte.length; l1 = j) {
            long l = i << 8;
            int i2 = (int)(i >> this.spr_u2019_ - 8 & 255L ^ abyte[j] & 0xFF);
            j++;
            i = l ^ this.spr_u2018_[i2];
         }
      } else {
         for (int i1 = j = 0; i1 < abyte.length; i1 = j) {
            long j1 = i >> 8;
            int k1 = (int)(i & 255L ^ abyte[j] & 0xFF);
            j++;
            i = j1 ^ this.spr_u2018_[k1];
         }
      }

      if ((this.spr_u00A9_ ^ this.spr_u201C_) != 0) {
         i = this.spr_u3027__u2520_/* $VF was: spr〧┠ */(i, this.spr_u2019_);
      }

      long k;
      return (int)((k = i ^ this.spr_u2031_) & this.spr_u203C_);
   }

   public sprvjp(int i) {
      this.spr_u2021_ = 65535L;
      this.spr_u2031_ = 0L;
      this.spr_u201C_ = 0;
      this.spr_u00A9_ = 0;
      long[] along = new long[256];
      boolean flag = true;
      this.spr_u2018_ = along;
      this.spr_u25A6__u21C6_/* $VF was: spr▦⇆ */(i);
   }

   private /* synthetic */ void spr_u25A6__u21C6_(int arg0) {
        int n;
        this.spr_u00AE_ = arg0;
        switch (this.spr_u00AE_) {
            case 0: {
                sprvjp sprvjp2 = this;
                sprvjp sprvjp3 = this;
                sprvjp sprvjp4 = this;
                sprvjp sprvjp5 = this;
                this.spr_u2019_ = 16;
                sprvjp5.spr_u201D_ = 1;
                sprvjp5.spr_u00B6_ = 32773L;
                sprvjp4.spr_u2021_ = 0L;
                sprvjp4.spr_u2031_ = 0L;
                sprvjp3.spr_u201C_ = 1;
                sprvjp3.spr_u00A9_ = 1;
                break;
            }
            case 3: {
                sprvjp sprvjp2 = this;
                sprvjp sprvjp6 = this;
                sprvjp sprvjp7 = this;
                sprvjp sprvjp8 = this;
                this.spr_u2019_ = 16;
                sprvjp8.spr_u201D_ = 1;
                sprvjp8.spr_u00B6_ = 4129L;
                sprvjp7.spr_u2021_ = 0L;
                sprvjp7.spr_u2031_ = 0L;
                sprvjp6.spr_u201C_ = 1;
                sprvjp6.spr_u00A9_ = 1;
                break;
            }
            case 2: {
                sprvjp sprvjp2 = this;
                sprvjp sprvjp9 = this;
                sprvjp sprvjp10 = this;
                sprvjp sprvjp11 = this;
                this.spr_u2019_ = 16;
                sprvjp11.spr_u201D_ = 1;
                sprvjp11.spr_u00B6_ = 4129L;
                sprvjp10.spr_u2021_ = 65535L;
                sprvjp10.spr_u2031_ = 0L;
                sprvjp9.spr_u201C_ = 0;
                sprvjp9.spr_u00A9_ = 0;
                break;
            }
            default: {
                sprvjp sprvjp2 = this;
                sprvjp sprvjp12 = this;
                sprvjp sprvjp13 = this;
                sprvjp sprvjp14 = this;
                this.spr_u2019_ = 32;
                sprvjp14.spr_u201D_ = 1;
                sprvjp14.spr_u00B6_ = 79764919L;
                sprvjp13.spr_u2021_ = 0xFFFFFFFFL;
                sprvjp13.spr_u2031_ = 0xFFFFFFFFL;
                sprvjp12.spr_u201C_ = 1;
                sprvjp12.spr_u00A9_ = 1;
            }
        }
        this.spr_u203C_ = (1L << this.spr_u2019_ - 1) - 1L << 1 | 1L;
        sprvjp sprvjp15 = this;
        this.spr_u2022_ = 1L << this.spr_u2019_ - 1;
        sprvjp15.spr_u2585__u2520_();
        if (sprvjp15.spr_u201D_ == 0) {
            int n2;
            sprvjp sprvjp16 = this;
            sprvjp16.spr_u2020_ = sprvjp16.spr_u2021_;
            long l = sprvjp16.spr_u2021_;
            int n3 = n2 = 0;
            while (n3 < this.spr_u2019_) {
                long l2 = l & this.spr_u2022_;
                l <<= 1;
                if (l2 != 0L) {
                    l ^= this.spr_u00B6_;
                }
                n3 = ++n2;
            }
            this.spr_u2026_ = l &= this.spr_u203C_;
            return;
        }
        sprvjp sprvjp17 = this;
        sprvjp17.spr_u2026_ = sprvjp17.spr_u2021_;
        long l = sprvjp17.spr_u2021_;
        int n4 = n = 0;
        while (n4 < this.spr_u2019_) {
            long l3 = l & 1L;
            if (l3 != 0L) {
                l ^= this.spr_u00B6_;
            }
            l >>= 1;
            if (l3 != 0L) {
                l |= this.spr_u2022_;
            }
            n4 = ++n;
        }
        this.spr_u2020_ = l;
    }

   private /* synthetic */ long spr_u3027__u2520_(long arg0, int arg1) {
        long l;
        long l2 = 1L;
        long l3 = 0L;
        long l4 = l = 1L << arg1 - 1;
        while (l4 != 0L) {
            if ((arg0 & l) != 0L) {
                l3 |= l2;
            }
            l2 <<= 1;
            l4 = l >> 1;
        }
        return l3;
    }

   private void spr_u2585__u2520_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 256) {
            return;
         } else {
            long recoveredValue4 = (long)(recoveredValue1);
            long recoveredValue5 = recoveredValue4;
            int recoveredValue6 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u201C_;
            if (recoveredValue6 == 0) {
               int recoveredValue7 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u2019_;
               int recoveredValue8 = (recoveredValue7 - 8);
               long recoveredValue9 = (recoveredValue5 << recoveredValue8);
               long recoveredValue10 = recoveredValue9;
               int recoveredValue11 = 0;
               int recoveredValue12 = (int)(recoveredValue11);
               long recoveredValue13 = (long)(recoveredValue10);
               int recoveredValue14 = (int)(0);
               looprecoveredValue15: while (true) {
                  if (recoveredValue14 >= 8) {
                     int recoveredValue16 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u201C_;
                     if (recoveredValue16 == 0) {
                        long recoveredValue17 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u203C_;
                        long recoveredValue18 = (recoveredValue13 & recoveredValue17);
                        long recoveredValue19 = recoveredValue18;
                        long[] recoveredValue20 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u2018_;
                        int recoveredValue21 = recoveredValue1 + (1);
                        recoveredValue20[recoveredValue1] = recoveredValue19;
                        int recoveredValue22 = (int)(recoveredValue21);
                        int recoveredValue23 = (int)(recoveredValue21);
                        recoveredValue1 = recoveredValue22;
                        recoveredValue2 = recoveredValue23;
                        continue looprecoveredValue3;
                     } else {
                        int recoveredValue24 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u2019_;
                        long recoveredValue25 = this.spr_u3027__u2520_((long)(recoveredValue13), (int)(recoveredValue24));
                        long recoveredValue26 = recoveredValue25;
                        long recoveredValue27 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u203C_;
                        long recoveredValue28 = (recoveredValue26 & recoveredValue27);
                        long recoveredValue29 = recoveredValue28;
                        long[] recoveredValue30 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u2018_;
                        int recoveredValue31 = recoveredValue1 + (1);
                        recoveredValue30[recoveredValue1] = recoveredValue29;
                        int recoveredValue32 = (int)(recoveredValue31);
                        int recoveredValue33 = (int)(recoveredValue31);
                        recoveredValue1 = recoveredValue32;
                        recoveredValue2 = recoveredValue33;
                        continue looprecoveredValue3;
                     }
                  } else {
                     long recoveredValue34 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u2022_;
                     long recoveredValue35 = (recoveredValue13 & recoveredValue34);
                     long recoveredValue36 = recoveredValue35;
                     long recoveredValue37 = (recoveredValue13 << 1);
                     long recoveredValue38 = recoveredValue37;
                     int recoveredValue39 = (recoveredValue36 > 0L ? 1 : recoveredValue36 == 0L ? 0 : -1);
                     if (recoveredValue39 == 0) {
                        int recoveredValue40 = recoveredValue12 + (1);
                        int recoveredValue41 = (int)(recoveredValue40);
                        long recoveredValue42 = (long)(recoveredValue38);
                        int recoveredValue43 = (int)(recoveredValue40);
                        recoveredValue12 = recoveredValue41;
                        recoveredValue13 = recoveredValue42;
                        recoveredValue14 = recoveredValue43;
                        continue looprecoveredValue15;
                     } else {
                        long recoveredValue44 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u00B6_;
                        long recoveredValue45 = (recoveredValue38 ^ recoveredValue44);
                        long recoveredValue46 = recoveredValue45;
                        int recoveredValue47 = recoveredValue12 + (1);
                        int recoveredValue48 = (int)(recoveredValue47);
                        long recoveredValue49 = (long)(recoveredValue46);
                        int recoveredValue50 = (int)(recoveredValue47);
                        recoveredValue12 = recoveredValue48;
                        recoveredValue13 = recoveredValue49;
                        recoveredValue14 = recoveredValue50;
                        continue looprecoveredValue15;
                     }
                  }
               }
            } else {
               long recoveredValue51 = this.spr_u3027__u2520_((long)(recoveredValue5), (int)(8));
               long recoveredValue52 = recoveredValue51;
               int recoveredValue53 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u2019_;
               int recoveredValue54 = (recoveredValue53 - 8);
               long recoveredValue55 = (recoveredValue52 << recoveredValue54);
               long recoveredValue56 = recoveredValue55;
               int recoveredValue57 = 0;
               int recoveredValue58 = (int)(recoveredValue57);
               long recoveredValue59 = (long)(recoveredValue56);
               int recoveredValue60 = (int)(0);
               looprecoveredValue61: while (true) {
                  if (recoveredValue60 >= 8) {
                     int recoveredValue62 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u201C_;
                     if (recoveredValue62 == 0) {
                        long recoveredValue63 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u203C_;
                        long recoveredValue64 = (recoveredValue59 & recoveredValue63);
                        long recoveredValue65 = recoveredValue64;
                        long[] recoveredValue66 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u2018_;
                        int recoveredValue67 = recoveredValue1 + (1);
                        recoveredValue66[recoveredValue1] = recoveredValue65;
                        int recoveredValue68 = (int)(recoveredValue67);
                        int recoveredValue69 = (int)(recoveredValue67);
                        recoveredValue1 = recoveredValue68;
                        recoveredValue2 = recoveredValue69;
                        continue looprecoveredValue3;
                     } else {
                        int recoveredValue70 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u2019_;
                        long recoveredValue71 = this.spr_u3027__u2520_((long)(recoveredValue59), (int)(recoveredValue70));
                        long recoveredValue72 = recoveredValue71;
                        long recoveredValue73 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u203C_;
                        long recoveredValue74 = (recoveredValue72 & recoveredValue73);
                        long recoveredValue75 = recoveredValue74;
                        long[] recoveredValue76 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u2018_;
                        int recoveredValue77 = recoveredValue1 + (1);
                        recoveredValue76[recoveredValue1] = recoveredValue75;
                        int recoveredValue78 = (int)(recoveredValue77);
                        int recoveredValue79 = (int)(recoveredValue77);
                        recoveredValue1 = recoveredValue78;
                        recoveredValue2 = recoveredValue79;
                        continue looprecoveredValue3;
                     }
                  } else {
                     long recoveredValue80 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u2022_;
                     long recoveredValue81 = (recoveredValue59 & recoveredValue80);
                     long recoveredValue82 = recoveredValue81;
                     long recoveredValue83 = (recoveredValue59 << 1);
                     long recoveredValue84 = recoveredValue83;
                     int recoveredValue85 = (recoveredValue82 > 0L ? 1 : recoveredValue82 == 0L ? 0 : -1);
                     if (recoveredValue85 == 0) {
                        int recoveredValue86 = recoveredValue58 + (1);
                        int recoveredValue87 = (int)(recoveredValue86);
                        long recoveredValue88 = (long)(recoveredValue84);
                        int recoveredValue89 = (int)(recoveredValue86);
                        recoveredValue58 = recoveredValue87;
                        recoveredValue59 = recoveredValue88;
                        recoveredValue60 = recoveredValue89;
                        continue looprecoveredValue61;
                     } else {
                        long recoveredValue90 = ((com.spire.presentation.packages.sprvjp)(this)).spr_u00B6_;
                        long recoveredValue91 = (recoveredValue84 ^ recoveredValue90);
                        long recoveredValue92 = recoveredValue91;
                        int recoveredValue93 = recoveredValue58 + (1);
                        int recoveredValue94 = (int)(recoveredValue93);
                        long recoveredValue95 = (long)(recoveredValue92);
                        int recoveredValue96 = (int)(recoveredValue93);
                        recoveredValue58 = recoveredValue94;
                        recoveredValue59 = recoveredValue95;
                        recoveredValue60 = recoveredValue96;
                        continue looprecoveredValue61;
                     }
                  }
               }
            }
         }
      }
   }
}
