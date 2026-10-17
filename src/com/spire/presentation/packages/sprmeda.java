package com.spire.presentation.packages;

public class sprmeda {
   private boolean spr_u2018_;
   private long spr_u2020_ = 4294967295L;
   private long spr_u2026_;
   private long[] spr_u203C_;
   private long spr_u201D_;
   private static final int spr_u2031_ = 8192;

   public int spr_u21C6__u2505_/* $VF was: spr⇆┅ */(int i, byte j) {
      return this.spr_u2539__u2505_/* $VF was: spr┹┅ */(i, (byte)j);
   }

   public int spr_u2550__u2504_/* $VF was: spr═┄ */(spreen spreen) {
      return this.spr_u2122__u2505_/* $VF was: spr™┅ */(spreen, null);
   }

   public void spr_u253C__u2158_(int arg0, int arg1) {
      long[] recoveredValue0 = new long[32];
      long[] recoveredValue1 = recoveredValue0;
      long[] recoveredValue2 = new long[32];
      long[] recoveredValue3 = recoveredValue2;
      if (arg1 != 0) {
         long recoveredValue4 = ((com.spire.presentation.packages.sprmeda)(this)).spr_u2020_;
         long recoveredValue5 = (recoveredValue4 & 4294967295L);
         long recoveredValue6 = (recoveredValue5 ^ -1L);
         long recoveredValue7 = recoveredValue6;
         long recoveredValue8 = (long)(arg0);
         long recoveredValue9 = recoveredValue8;
         long recoveredValue10 = ((com.spire.presentation.packages.sprmeda)(this)).spr_u201D_;
         recoveredValue3[0] = recoveredValue10;
         long recoveredValue11 = 1L;
         int recoveredValue12 = 1;
         long recoveredValue13 = (long)(recoveredValue11);
         int recoveredValue14 = (int)(recoveredValue12);
         int recoveredValue15 = (int)(1);
         looprecoveredValue16: while (true) {
            if (recoveredValue15 >= 32) {
               this.spr_u2529__u2159_((long[])(recoveredValue1), (long[])(recoveredValue3));
               this.spr_u2529__u2159_((long[])(recoveredValue3), (long[])(recoveredValue1));
               long recoveredValue17 = (long)(arg1);
               long recoveredValue18 = recoveredValue17;
               long recoveredValue19 = (long)(recoveredValue7);
               long recoveredValue20 = (long)(recoveredValue18);
               looprecoveredValue21: while (true) {
                  this.spr_u2529__u2159_((long[])(recoveredValue1), (long[])(recoveredValue3));
                  long recoveredValue22 = (recoveredValue20 & 4294967295L);
                  long recoveredValue23 = (recoveredValue22 & 1L);
                  int recoveredValue24 = (recoveredValue23 > 1L ? 1 : recoveredValue23 == 1L ? 0 : -1);
                  if (recoveredValue24 != 0) {
                     long recoveredValue25 = (recoveredValue20 & 4294967295L);
                     long recoveredValue26 = (recoveredValue25 >> 1);
                     long recoveredValue27 = recoveredValue26;
                     long recoveredValue28 = (recoveredValue26 & 4294967295L);
                     int recoveredValue29 = (recoveredValue28 > 0L ? 1 : recoveredValue28 == 0L ? 0 : -1);
                     if (recoveredValue29 != 0) {
                        this.spr_u2529__u2159_((long[])(recoveredValue3), (long[])(recoveredValue1));
                        long recoveredValue30 = (recoveredValue27 & 4294967295L);
                        long recoveredValue31 = (recoveredValue30 & 1L);
                        int recoveredValue32 = (recoveredValue31 > 1L ? 1 : recoveredValue31 == 1L ? 0 : -1);
                        if (recoveredValue32 != 0) {
                           long recoveredValue33 = (recoveredValue27 & 4294967295L);
                           long recoveredValue34 = (recoveredValue33 >> 1);
                           long recoveredValue35 = recoveredValue34;
                           long recoveredValue36 = (recoveredValue34 & 4294967295L);
                           int recoveredValue37 = (recoveredValue36 > 0L ? 1 : recoveredValue36 == 0L ? 0 : -1);
                           if (recoveredValue37 != 0) {
                              long recoveredValue38 = (long)(recoveredValue19);
                              long recoveredValue39 = (long)(recoveredValue35);
                              recoveredValue19 = recoveredValue38;
                              recoveredValue20 = recoveredValue39;
                              continue looprecoveredValue21;
                           } else {
                              long recoveredValue40 = (recoveredValue19 ^ recoveredValue9);
                              long recoveredValue41 = recoveredValue40;
                              long recoveredValue42 = (recoveredValue41 & 4294967295L);
                              long recoveredValue43 = (recoveredValue42 ^ -1L);
                              ((com.spire.presentation.packages.sprmeda)(this)).spr_u2020_ = recoveredValue43;
                              return;
                           }
                        } else {
                           long recoveredValue44 = this.spr_u2534__u2158_((long[])(recoveredValue3), (long)(recoveredValue19));
                           long recoveredValue45 = recoveredValue44;
                           long recoveredValue46 = (recoveredValue27 & 4294967295L);
                           long recoveredValue47 = (recoveredValue46 >> 1);
                           long recoveredValue48 = recoveredValue47;
                           long recoveredValue49 = (recoveredValue47 & 4294967295L);
                           int recoveredValue50 = (recoveredValue49 > 0L ? 1 : recoveredValue49 == 0L ? 0 : -1);
                           if (recoveredValue50 != 0) {
                              long recoveredValue51 = (long)(recoveredValue45);
                              long recoveredValue52 = (long)(recoveredValue48);
                              recoveredValue19 = recoveredValue51;
                              recoveredValue20 = recoveredValue52;
                              continue looprecoveredValue21;
                           } else {
                              long recoveredValue53 = (recoveredValue45 ^ recoveredValue9);
                              long recoveredValue54 = recoveredValue53;
                              long recoveredValue55 = (recoveredValue54 & 4294967295L);
                              long recoveredValue56 = (recoveredValue55 ^ -1L);
                              ((com.spire.presentation.packages.sprmeda)(this)).spr_u2020_ = recoveredValue56;
                              return;
                           }
                        }
                     } else {
                        long recoveredValue57 = (recoveredValue19 ^ recoveredValue9);
                        long recoveredValue58 = recoveredValue57;
                        long recoveredValue59 = (recoveredValue58 & 4294967295L);
                        long recoveredValue60 = (recoveredValue59 ^ -1L);
                        ((com.spire.presentation.packages.sprmeda)(this)).spr_u2020_ = recoveredValue60;
                        return;
                     }
                  } else {
                     long recoveredValue61 = this.spr_u2534__u2158_((long[])(recoveredValue1), (long)(recoveredValue19));
                     long recoveredValue62 = recoveredValue61;
                     long recoveredValue63 = (recoveredValue20 & 4294967295L);
                     long recoveredValue64 = (recoveredValue63 >> 1);
                     long recoveredValue65 = recoveredValue64;
                     long recoveredValue66 = (recoveredValue64 & 4294967295L);
                     int recoveredValue67 = (recoveredValue66 > 0L ? 1 : recoveredValue66 == 0L ? 0 : -1);
                     if (recoveredValue67 != 0) {
                        this.spr_u2529__u2159_((long[])(recoveredValue3), (long[])(recoveredValue1));
                        long recoveredValue68 = (recoveredValue65 & 4294967295L);
                        long recoveredValue69 = (recoveredValue68 & 1L);
                        int recoveredValue70 = (recoveredValue69 > 1L ? 1 : recoveredValue69 == 1L ? 0 : -1);
                        if (recoveredValue70 != 0) {
                           long recoveredValue71 = (recoveredValue65 & 4294967295L);
                           long recoveredValue72 = (recoveredValue71 >> 1);
                           long recoveredValue73 = recoveredValue72;
                           long recoveredValue74 = (recoveredValue72 & 4294967295L);
                           int recoveredValue75 = (recoveredValue74 > 0L ? 1 : recoveredValue74 == 0L ? 0 : -1);
                           if (recoveredValue75 != 0) {
                              long recoveredValue76 = (long)(recoveredValue62);
                              long recoveredValue77 = (long)(recoveredValue73);
                              recoveredValue19 = recoveredValue76;
                              recoveredValue20 = recoveredValue77;
                              continue looprecoveredValue21;
                           } else {
                              long recoveredValue78 = (recoveredValue62 ^ recoveredValue9);
                              long recoveredValue79 = recoveredValue78;
                              long recoveredValue80 = (recoveredValue79 & 4294967295L);
                              long recoveredValue81 = (recoveredValue80 ^ -1L);
                              ((com.spire.presentation.packages.sprmeda)(this)).spr_u2020_ = recoveredValue81;
                              return;
                           }
                        } else {
                           long recoveredValue82 = this.spr_u2534__u2158_((long[])(recoveredValue3), (long)(recoveredValue62));
                           long recoveredValue83 = recoveredValue82;
                           long recoveredValue84 = (recoveredValue65 & 4294967295L);
                           long recoveredValue85 = (recoveredValue84 >> 1);
                           long recoveredValue86 = recoveredValue85;
                           long recoveredValue87 = (recoveredValue85 & 4294967295L);
                           int recoveredValue88 = (recoveredValue87 > 0L ? 1 : recoveredValue87 == 0L ? 0 : -1);
                           if (recoveredValue88 != 0) {
                              long recoveredValue89 = (long)(recoveredValue83);
                              long recoveredValue90 = (long)(recoveredValue86);
                              recoveredValue19 = recoveredValue89;
                              recoveredValue20 = recoveredValue90;
                              continue looprecoveredValue21;
                           } else {
                              long recoveredValue91 = (recoveredValue83 ^ recoveredValue9);
                              long recoveredValue92 = recoveredValue91;
                              long recoveredValue93 = (recoveredValue92 & 4294967295L);
                              long recoveredValue94 = (recoveredValue93 ^ -1L);
                              ((com.spire.presentation.packages.sprmeda)(this)).spr_u2020_ = recoveredValue94;
                              return;
                           }
                        }
                     } else {
                        long recoveredValue95 = (recoveredValue62 ^ recoveredValue9);
                        long recoveredValue96 = recoveredValue95;
                        long recoveredValue97 = (recoveredValue96 & 4294967295L);
                        long recoveredValue98 = (recoveredValue97 ^ -1L);
                        ((com.spire.presentation.packages.sprmeda)(this)).spr_u2020_ = recoveredValue98;
                        return;
                     }
                  }
               }
            } else {
               recoveredValue3[recoveredValue14] = recoveredValue13;
               int recoveredValue99 = recoveredValue14 + (1);
               long recoveredValue100 = (recoveredValue13 << 1);
               long recoveredValue101 = recoveredValue100;
               long recoveredValue102 = (long)(recoveredValue101);
               int recoveredValue103 = (int)(recoveredValue99);
               int recoveredValue104 = (int)(recoveredValue99);
               recoveredValue13 = recoveredValue102;
               recoveredValue14 = recoveredValue103;
               recoveredValue15 = recoveredValue104;
               continue looprecoveredValue16;
            }
         }
      } else {
         return;
      }
   }

   public sprmeda(boolean i) {
      this(-306674912, (boolean)i);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_ = 4294967295L;
   }

   public int spr_u2531__u2505_/* $VF was: spr┱┅ */() {
      return (int)(~(this.spr_u2020_ & 4294967295L));
   }

   public void spr_u2242__u2505_/* $VF was: spr≂┅ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new RuntimeException(sprmqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u0014c\\b\u001dr\u001d&\u001es\u001a`\u0019t\\k\tu\b&\u0012i\b&\u001ec\\h\tj\u0010("));
      }

      int k;
      for (int k1 = k = 0; k1 < j; k1 = ++k) {
         int l = i + k;
         byte b0 = abyte[l];
         if (this.spr_u2018_) {
            long i1 = (this.spr_u2020_ & 4294967295L) >> 24 ^ b0 & 0xFF;
            this.spr_u2020_ = this.spr_u2020_ << 8 & 4294967295L ^ this.spr_u203C_[(int)i1] & 4294967295L;
         } else {
            long j1 = this.spr_u2020_ & 4294967295L & 255L ^ b0 & 0xFF;
            this.spr_u2020_ = (this.spr_u2020_ & 4294967295L) >> 8 ^ this.spr_u203C_[(int)j1] & 4294967295L;
         }
      }

      this.spr_u2026_ += j;
   }

   public int spr_u2539__u2505_/* $VF was: spr┹┅ */(long i, byte j) {
      return (int)(this.spr_u203C_[(int)((i & 4294967295L ^ j & 0xFF) & 255L)] & 4294967295L ^ (i & 4294967295L) >> 8);
   }

   public sprmeda() {
      this(false);
   }

   public void spr_u215B__u2158_/* $VF was: spr⅛⅘ */(byte i, int j) {
      int i1 = j;

      while (true) {
         j--;
         if (i1 <= 0) {
            return;
         }

         if (this.spr_u2018_) {
            long k = (this.spr_u2020_ & 4294967295L) >> 24 ^ i & 0xFF;
            this.spr_u2020_ = this.spr_u2020_ << 8 & 4294967295L ^ this.spr_u203C_[(int)((k & 4294967295L) >= 0L ? k & 4294967295L : (k & 4294967295L) + 256L)] & 4294967295L;
            i1 = j;
         } else {
            long l = this.spr_u2020_ & 4294967295L & 255L ^ i & 0xFF;
            this.spr_u2020_ = (this.spr_u2020_ & 4294967295L) >> 8 ^ this.spr_u203C_[(int)((l & 4294967295L) >= 0L ? l & 4294967295L : (l & 4294967295L) + 256L)] & 4294967295L;
            i1 = j;
         }
      }
   }

      public int spr_u2122__u2505_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      if (!(arg0 != null)) {
         java.lang.RuntimeException recoveredValue3 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprinh.spr_u2156__u201C_((java.lang.String)(("\u00152$z(41/5z2.3? 7a74)5z/55z#?a446-t"))))));
         throw recoveredValue3;
      }
      byte[] recoveredValue4 = new byte[8192];
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 8192;
      ((com.spire.presentation.packages.sprmeda)(this)).spr_u2026_ = 0L;
      int recoveredValue7 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue6));
      int recoveredValue8 = recoveredValue7;
      joinrecoveredValue9: {
if (arg1 == null) {
         
         break joinrecoveredValue9;
      } else {
         ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue8));
         
         break joinrecoveredValue9;
      }
      }
      long recoveredValue12 = ((com.spire.presentation.packages.sprmeda)(this)).spr_u2026_;
      long recoveredValue13 = (long)(recoveredValue8);
      long recoveredValue14 = (recoveredValue12 + recoveredValue13);
      ((com.spire.presentation.packages.sprmeda)(this)).spr_u2026_ = recoveredValue14;
      int recoveredValue15 = (int)(recoveredValue8);
      int recoveredValue16 = (int)(recoveredValue8);
      looprecoveredValue17: while (true) {
         if (recoveredValue16 <= 0) {
            long recoveredValue18 = ((com.spire.presentation.packages.sprmeda)(this)).spr_u2020_;
            long recoveredValue19 = (recoveredValue18 & 4294967295L);
            long recoveredValue20 = (recoveredValue19 ^ -1L);
            int recoveredValue21 = (int)(recoveredValue20);
            return (int)(recoveredValue21);
         } else {
            ((com.spire.presentation.packages.sprmeda)(this)).spr_u2242__u2505_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue15));
            int recoveredValue22 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue6));
            int recoveredValue23 = recoveredValue22;
            joinrecoveredValue24: {
      if (arg1 == null) {
               
               break joinrecoveredValue24;
            } else {
               ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue23));
               
               break joinrecoveredValue24;
            }
            }
            long recoveredValue27 = ((com.spire.presentation.packages.sprmeda)(this)).spr_u2026_;
            long recoveredValue28 = (long)(recoveredValue23);
            long recoveredValue29 = (recoveredValue27 + recoveredValue28);
            ((com.spire.presentation.packages.sprmeda)(this)).spr_u2026_ = recoveredValue29;
            int recoveredValue30 = (int)(recoveredValue23);
            int recoveredValue31 = (int)(recoveredValue23);
            recoveredValue15 = recoveredValue30;
            recoveredValue16 = recoveredValue31;
            continue looprecoveredValue17;
         }
      }
   }


   public sprmeda(int i, boolean j) {
      this.spr_u2018_ = (boolean)j;
      this.spr_u201D_ = i;
      this.spr_u2121__u2158_/* $VF was: spr℡⅘ */();
   }

   public long spr_u2594__u2504_/* $VF was: spr▔┄ */() {
      return this.spr_u2026_;
   }

   public void spr_u2019__u2159_/* $VF was: spr’⅙ */(byte i) {
      if (this.spr_u2018_) {
         long k = (this.spr_u2020_ & 4294967295L) >> 24 ^ i & 0xFF;
         this.spr_u2020_ = this.spr_u2020_ << 8 & 4294967295L ^ this.spr_u203C_[(int)k] & 4294967295L;
      } else {
         long j = this.spr_u2020_ & 4294967295L & 255L ^ i & 0xFF;
         this.spr_u2020_ = (this.spr_u2020_ & 4294967295L) >> 8 ^ this.spr_u203C_[(int)j] & 4294967295L;
      }
   }

   private void spr_u2529__u2159_(long[] arg0, long[] arg1) {
      int var3;
      for(int var10000 = var3 = 0; var10000 < 32; var10000 = var3) {
         int var10001 = var3;
         long var10002 = this.spr_u2534__u2158_(arg1, arg1[var3]);
         ++var3;
         arg0[var10001] = var10002;
      }

   }

   private long spr_u2534__u2158_(long[] arg0, long arg1) {
      long var4 = 0L;
      int var6 = 0;

      for(long var10000 = arg1; (var10000 & 4294967295L) != 0L; var10000 = arg1) {
         if ((arg1 & 4294967295L & 1L) == 1L) {
            var4 ^= arg0[var6];
         }

         var10000 = arg1 & 4294967295L;
         ++var6;
         arg1 = var10000 >> 1;
      }

      return var4;
   }

   private void spr_u2121__u2158_() {
      long[] recoveredValue0 = new long[256];
      ((com.spire.presentation.packages.sprmeda)(this)).spr_u203C_ = recoveredValue0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue1);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = (recoveredValue2 & 255);
         long recoveredValue5 = (long)(recoveredValue4);
         long recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 8;
         long recoveredValue8 = (long)(recoveredValue6);
         int recoveredValue9 = (int)(recoveredValue7);
         int recoveredValue10 = (int)(8);
         looprecoveredValue11: while (true) {
            int recoveredValue12 = (recoveredValue10 & 255);
            if (recoveredValue12 <= 0) {
               boolean recoveredValue13 = ((com.spire.presentation.packages.sprmeda)(this)).spr_u2018_;
               if ((recoveredValue13 ? 1 : 0) == 0) {
                  long[] recoveredValue14 = ((com.spire.presentation.packages.sprmeda)(this)).spr_u203C_;
                  int recoveredValue15 = (recoveredValue2 & 255);
                  recoveredValue14[recoveredValue15] = recoveredValue8;
                  int recoveredValue16 = (recoveredValue2 + 1);
                  byte recoveredValue17 = (byte)(recoveredValue16);
                  byte recoveredValue18 = recoveredValue17;
                  if (recoveredValue17 != 0) {
                     int recoveredValue19 = (int)(recoveredValue18);
                     recoveredValue2 = recoveredValue19;
                     continue looprecoveredValue3;
                  } else {
                     return;
                  }
               } else {
                  long[] recoveredValue20 = ((com.spire.presentation.packages.sprmeda)(this)).spr_u203C_;
                  byte recoveredValue21 = com.spire.presentation.packages.sprmeda.spr_u2526__u2523_((byte)((byte)(recoveredValue2)));
                  int recoveredValue22 = (recoveredValue21 & 255);
                  long recoveredValue23 = com.spire.presentation.packages.sprmeda.spr_u2536__u2158_((long)(recoveredValue8));
                  recoveredValue20[recoveredValue22] = recoveredValue23;
                  int recoveredValue24 = (recoveredValue2 + 1);
                  byte recoveredValue25 = (byte)(recoveredValue24);
                  byte recoveredValue26 = recoveredValue25;
                  if (recoveredValue25 != 0) {
                     int recoveredValue27 = (int)(recoveredValue26);
                     recoveredValue2 = recoveredValue27;
                     continue looprecoveredValue3;
                  } else {
                     return;
                  }
               }
            } else {
               long recoveredValue28 = (recoveredValue8 & 4294967295L);
               long recoveredValue29 = (recoveredValue28 & 1L);
               int recoveredValue30 = (recoveredValue29 > 1L ? 1 : recoveredValue29 == 1L ? 0 : -1);
               if (recoveredValue30 != 0) {
                  long recoveredValue31 = (recoveredValue8 & 4294967295L);
                  long recoveredValue32 = (recoveredValue31 >> 1);
                  long recoveredValue33 = recoveredValue32;
                  int recoveredValue34 = (recoveredValue9 - 1);
                  byte recoveredValue35 = (byte)(recoveredValue34);
                  byte recoveredValue36 = recoveredValue35;
                  long recoveredValue37 = (long)(recoveredValue33);
                  int recoveredValue38 = (int)(recoveredValue36);
                  int recoveredValue39 = (int)(recoveredValue35);
                  recoveredValue8 = recoveredValue37;
                  recoveredValue9 = recoveredValue38;
                  recoveredValue10 = recoveredValue39;
                  continue looprecoveredValue11;
               } else {
                  long recoveredValue40 = (recoveredValue8 & 4294967295L);
                  long recoveredValue41 = (recoveredValue40 >> 1);
                  long recoveredValue42 = ((com.spire.presentation.packages.sprmeda)(this)).spr_u201D_;
                  long recoveredValue43 = (recoveredValue42 & 4294967295L);
                  long recoveredValue44 = (recoveredValue41 ^ recoveredValue43);
                  long recoveredValue45 = recoveredValue44;
                  int recoveredValue46 = (recoveredValue9 - 1);
                  byte recoveredValue47 = (byte)(recoveredValue46);
                  byte recoveredValue48 = recoveredValue47;
                  long recoveredValue49 = (long)(recoveredValue45);
                  int recoveredValue50 = (int)(recoveredValue48);
                  int recoveredValue51 = (int)(recoveredValue47);
                  recoveredValue8 = recoveredValue49;
                  recoveredValue9 = recoveredValue50;
                  recoveredValue10 = recoveredValue51;
                  continue looprecoveredValue11;
               }
            }
         }
      }
   }

   private static byte spr_u2526__u2523_(byte arg0) {
      int recoveredValue0 = (arg0 & 255);
      long recoveredValue1 = (long)(recoveredValue0);
      long recoveredValue2 = (recoveredValue1 & 4294967295L);
      long recoveredValue3 = (recoveredValue2 * 131586L);
      long recoveredValue4 = recoveredValue3;
      long recoveredValue5 = 17055760L;
      long recoveredValue6 = (recoveredValue4 & 4294967295L);
      long recoveredValue7 = (recoveredValue5 & 4294967295L);
      long recoveredValue8 = (recoveredValue6 & recoveredValue7);
      long recoveredValue9 = recoveredValue8;
      long recoveredValue10 = (recoveredValue4 << 2);
      long recoveredValue11 = (recoveredValue10 & 4294967295L);
      long recoveredValue12 = (recoveredValue5 << 1);
      long recoveredValue13 = (recoveredValue12 & 4294967295L);
      long recoveredValue14 = (recoveredValue11 & recoveredValue13);
      long recoveredValue15 = recoveredValue14;
      long recoveredValue16 = (recoveredValue9 & 4294967295L);
      long recoveredValue17 = (recoveredValue15 & 4294967295L);
      long recoveredValue18 = (recoveredValue16 + recoveredValue17);
      long recoveredValue19 = (16781313L * recoveredValue18);
      long recoveredValue20 = (recoveredValue19 >> 24);
      int recoveredValue21 = (int)(recoveredValue20);
      byte recoveredValue22 = (byte)(recoveredValue21);
      return (byte)(recoveredValue22);
   }

   private static long spr_u2536__u2158_(long arg0) {
      long recoveredValue0 = arg0;
      long recoveredValue1 = (arg0 & 4294967295L);
      long recoveredValue2 = (recoveredValue1 & 1431655765L);
      long recoveredValue3 = (recoveredValue2 << 1);
      long recoveredValue4 = (recoveredValue3 & 4294967295L);
      long recoveredValue5 = (recoveredValue0 & 4294967295L);
      long recoveredValue6 = (recoveredValue5 >> 1);
      long recoveredValue7 = (recoveredValue6 & 1431655765L);
      long recoveredValue8 = (recoveredValue4 | recoveredValue7);
      long recoveredValue9 = recoveredValue8;
      long recoveredValue10 = (recoveredValue8 & 4294967295L);
      long recoveredValue11 = (recoveredValue10 & 858993459L);
      long recoveredValue12 = (recoveredValue11 << 2);
      long recoveredValue13 = (recoveredValue12 & 4294967295L);
      long recoveredValue14 = (recoveredValue9 & 4294967295L);
      long recoveredValue15 = (recoveredValue14 >> 2);
      long recoveredValue16 = (recoveredValue15 & 858993459L);
      long recoveredValue17 = (recoveredValue13 | recoveredValue16);
      long recoveredValue18 = recoveredValue17;
      long recoveredValue19 = (recoveredValue17 & 4294967295L);
      long recoveredValue20 = (recoveredValue19 & 252645135L);
      long recoveredValue21 = (recoveredValue20 << 4);
      long recoveredValue22 = (recoveredValue21 & 4294967295L);
      long recoveredValue23 = (recoveredValue18 & 4294967295L);
      long recoveredValue24 = (recoveredValue23 >> 4);
      long recoveredValue25 = (recoveredValue24 & 252645135L);
      long recoveredValue26 = (recoveredValue22 | recoveredValue25);
      long recoveredValue27 = recoveredValue26;
      long recoveredValue28 = (recoveredValue26 << 24);
      long recoveredValue29 = (recoveredValue28 & 4294967295L);
      long recoveredValue30 = (recoveredValue27 & 4294967295L);
      long recoveredValue31 = (recoveredValue30 & 65280L);
      long recoveredValue32 = (recoveredValue31 << 8);
      long recoveredValue33 = (recoveredValue32 & 4294967295L);
      long recoveredValue34 = (recoveredValue29 | recoveredValue33);
      long recoveredValue35 = (recoveredValue27 & 4294967295L);
      long recoveredValue36 = (recoveredValue35 >> 8);
      long recoveredValue37 = (recoveredValue36 & 65280L);
      long recoveredValue38 = (recoveredValue34 | recoveredValue37);
      long recoveredValue39 = (recoveredValue27 & 4294967295L);
      long recoveredValue40 = (recoveredValue39 >> 24);
      long recoveredValue41 = (recoveredValue38 | recoveredValue40);
      long recoveredValue42 = recoveredValue41;
      return (long)(recoveredValue41);
   }
}
