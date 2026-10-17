package com.spire.presentation.packages;

public final class sprjuz {
   private final int[] spr_u2018_;
   private final int[] spr_u2020_;
   public final long[] spr_u2026_;
   public final long[] spr_u203C_;
   private static final double spr_u201D_ = 94548.46219969496;
   public final long[] spr_u2031_;

   public final int spr_u2013__u25A1_/* $VF was: spr–□ */(int i) {
      int[] a = this.spr_u2018_;
      int j = this.spr_u2018_.length;

      int ax;
      for (int k1 = ax = 0; k1 < j; k1 = ++ax) {
         if (((i = 2147483647 & 1103515245 * i + 12345) >>> 4) % 3 == 0) {
            int l = (i = 2147483647 & 1103515245 * i + 12345) % j;
            if (a[ax] < a[l]) {
               a[ax] = a[l];
            }
         }
      }

      a[256] = 1;
      a = this.spr_u2020_;
      j = this.spr_u2020_.length;

      for (int j1 = ax = 0; j1 < j; j1 = ++ax) {
         if (((i = 2147483647 & 1103515245 * i + 12345) >>> 4) % 3 == 0) {
            int i1 = (i = 2147483647 & 1103515245 * i + 12345) % j;
            if (a[ax] < a[i1]) {
               a[ax] = a[i1];
            }
         }
      }

      return i;
   }

   public final long spr_u232E__u25A1_/* $VF was: spr⌮□ */() {
      long[] a = this.spr_u203C_;
      long i = this.spr_u203C_[3];

      int ax;
      for (int l1 = ax = 4; l1 < 259; l1 = ++ax) {
         long axx;
         if ((axx = a[ax]) < i) {
            i = axx;
         }
      }

      long[] along1 = this.spr_u2026_;
      long j1 = this.spr_u2026_[0];

      int axx;
      for (int k1 = axx = 1; k1 < 30; k1 = ++axx) {
         long axxx;
         if ((axxx = along1[axx]) < j1) {
            j1 = axxx;
         }
      }

      return j1 + i;
   }

   public final void spr_u2155__u25A0_/* $VF was: spr⅕■ */(sprjuz sprjuz) {
      System.arraycopy(sprjuz.spr_u2018_, 0, this.spr_u2018_, 0, 288);
      System.arraycopy(sprjuz.spr_u2020_, 0, this.spr_u2020_, 0, 32);
      System.arraycopy(sprjuz.spr_u2031_, 0, this.spr_u2031_, 0, 288);
      System.arraycopy(sprjuz.spr_u203C_, 0, this.spr_u203C_, 0, 259);
      System.arraycopy(sprjuz.spr_u2026_, 0, this.spr_u2026_, 0, 32);
   }

   public sprjuz() {
      int[] aint1 = new int[288];
      boolean flag4 = true;
      this.spr_u2018_ = aint1;
      int[] aint = new int[32];
      boolean flag3 = true;
      this.spr_u2020_ = aint;
      long[] along2 = new long[288];
      boolean flag2 = true;
      this.spr_u2031_ = along2;
      long[] along1 = new long[259];
      boolean flag1 = true;
      this.spr_u203C_ = along1;
      long[] along = new long[32];
      boolean flag = true;
      this.spr_u2026_ = along;
   }

   public final void spr_u25A6__u25A0_/* $VF was: spr▦■ */(sprjuz sprjuz) {
      int a;
      for (int i1 = a = 0; i1 < 288; i1 = a) {
         int j1 = a;
         int k1 = this.spr_u2018_[a] + sprjuz.spr_u2018_[a] / 2;
         a++;
         this.spr_u2018_[j1] = k1;
      }

      this.spr_u2018_[256] = 1;

      for (int j = a = 0; j < 32; j = a) {
         int k = a;
         int l = this.spr_u2020_[a] + sprjuz.spr_u2020_[a] / 2;
         a++;
         this.spr_u2020_[k] = l;
      }
   }

   public void spr_u21C7__u25A1_/* $VF was: spr⇇□ */(sprjcaa sprjcaa) {
      int[] a = this.spr_u2018_;
      int[] aint1 = this.spr_u2020_;
      System.arraycopy(sprlsz.spr_u00A7_, 0, a, 0, 288);
      System.arraycopy(sprlsz.spr_u00A7_, 0, aint1, 0, 32);
      int ax = sprjcaa.spr_u2031_;
      char[] axx = sprjcaa.spr_u201D_;
      char[] achar1 = sprjcaa.spr_u203C_;
      int[] aint2 = sprsuz.spr_u2020_;
      int[] aint3 = sprsuz.spr_u2031_;

      int axxx;
      for (int l = axxx = 0; l < ax; l = ++axxx) {
         int axxxx = achar1[axxx];
         int k = axx[axxx];
         if (axxxx == 0) {
            a[k]++;
         } else {
            a[aint2[k]]++;
            aint1[aint3[axxxx]]++;
         }
      }

      a[256] = 1;
      this.spr_u215A__u2026_/* $VF was: spr⅚… */();
   }

   public final void spr_u215A__u2026_() {
      this.spr_u251A__u25A1_();
      this.spr_u2551__u25A0_();
      return;
   }

   private void spr_u251A__u25A1_() {
      int recoveredValue0 = 0;
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprjuz)(this)).spr_u2018_;
      int[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= 288) {
            if (recoveredValue4 != 0) {
               double recoveredValue8 = (double)(recoveredValue4);
               double recoveredValue9 = java.lang.Math.log((double)(recoveredValue8));
               double recoveredValue10 = (recoveredValue9 * 94548.46219969496D);
               double recoveredValue11 = recoveredValue10;
               long[] recoveredValue12 = ((com.spire.presentation.packages.sprjuz)(this)).spr_u2031_;
               long[] recoveredValue13 = recoveredValue12;
               int recoveredValue14 = 0;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(0);
               looprecoveredValue17: while (true) {
                  if (recoveredValue16 >= 288) {
                     long[] recoveredValue18 = ((com.spire.presentation.packages.sprjuz)(this)).spr_u203C_;
                     long[] recoveredValue19 = recoveredValue18;
                     int[] recoveredValue20 = com.spire.presentation.packages.sprsuz.spr_u2020_;
                     int[] recoveredValue21 = recoveredValue20;
                     int[] recoveredValue22 = com.spire.presentation.packages.sprsuz.spr_u201D_;
                     int[] recoveredValue23 = recoveredValue22;
                     int recoveredValue24 = 0;
                     int recoveredValue25 = (int)(recoveredValue24);
                     int recoveredValue26 = (int)(0);
                     looprecoveredValue27: while (true) {
                        if (recoveredValue26 >= 259) {
                           return;
                        } else {
                           int recoveredValue28 = recoveredValue21[recoveredValue25];
                           long recoveredValue29 = recoveredValue13[recoveredValue28];
                           int recoveredValue30 = recoveredValue23[recoveredValue25];
                           long recoveredValue31 = (long)(recoveredValue30);
                           long recoveredValue32 = (recoveredValue31 * 65536L);
                           long recoveredValue33 = (recoveredValue29 + recoveredValue32);
                           int recoveredValue34 = recoveredValue25 + (1);
                           recoveredValue19[recoveredValue25] = recoveredValue33;
                           int recoveredValue35 = (int)(recoveredValue34);
                           int recoveredValue36 = (int)(recoveredValue34);
                           recoveredValue25 = recoveredValue35;
                           recoveredValue26 = recoveredValue36;
                           continue looprecoveredValue27;
                        }
                     }
                  } else {
                     int recoveredValue37 = recoveredValue2[recoveredValue15];
                     if (recoveredValue37 != 0) {
                        int recoveredValue38 = recoveredValue2[recoveredValue15];
                        double recoveredValue39 = (double)(recoveredValue38);
                        double recoveredValue40 = java.lang.Math.log((double)(recoveredValue39));
                        double recoveredValue41 = (recoveredValue40 * 94548.46219969496D);
                        double recoveredValue42 = (recoveredValue11 - recoveredValue41);
                        long recoveredValue43 = (long)(recoveredValue42);
                        long recoveredValue44 = java.lang.Math.max((long)(recoveredValue43), (long)(0L));
                        recoveredValue13[recoveredValue15] = recoveredValue44;
                        int recoveredValue45 = recoveredValue15 + (1);
                        int recoveredValue46 = (int)(recoveredValue45);
                        int recoveredValue47 = (int)(recoveredValue45);
                        recoveredValue15 = recoveredValue46;
                        recoveredValue16 = recoveredValue47;
                        continue looprecoveredValue17;
                     } else {
                        long recoveredValue48 = (long)(recoveredValue11);
                        recoveredValue13[recoveredValue15] = recoveredValue48;
                        int recoveredValue49 = recoveredValue15 + (1);
                        int recoveredValue50 = (int)(recoveredValue49);
                        int recoveredValue51 = (int)(recoveredValue49);
                        recoveredValue15 = recoveredValue50;
                        recoveredValue16 = recoveredValue51;
                        continue looprecoveredValue17;
                     }
                  }
               }
            } else {
               double recoveredValue52 = java.lang.Math.log((double)(288.0D));
               double recoveredValue53 = (recoveredValue52 * 94548.46219969496D);
               double recoveredValue54 = recoveredValue53;
               long[] recoveredValue55 = ((com.spire.presentation.packages.sprjuz)(this)).spr_u2031_;
               long[] recoveredValue56 = recoveredValue55;
               int recoveredValue57 = 0;
               int recoveredValue58 = (int)(recoveredValue57);
               int recoveredValue59 = (int)(0);
               looprecoveredValue60: while (true) {
                  if (recoveredValue59 >= 288) {
                     long[] recoveredValue61 = ((com.spire.presentation.packages.sprjuz)(this)).spr_u203C_;
                     long[] recoveredValue62 = recoveredValue61;
                     int[] recoveredValue63 = com.spire.presentation.packages.sprsuz.spr_u2020_;
                     int[] recoveredValue64 = recoveredValue63;
                     int[] recoveredValue65 = com.spire.presentation.packages.sprsuz.spr_u201D_;
                     int[] recoveredValue66 = recoveredValue65;
                     int recoveredValue67 = 0;
                     int recoveredValue68 = (int)(recoveredValue67);
                     int recoveredValue69 = (int)(0);
                     looprecoveredValue70: while (true) {
                        if (recoveredValue69 >= 259) {
                           return;
                        } else {
                           int recoveredValue71 = recoveredValue64[recoveredValue68];
                           long recoveredValue72 = recoveredValue56[recoveredValue71];
                           int recoveredValue73 = recoveredValue66[recoveredValue68];
                           long recoveredValue74 = (long)(recoveredValue73);
                           long recoveredValue75 = (recoveredValue74 * 65536L);
                           long recoveredValue76 = (recoveredValue72 + recoveredValue75);
                           int recoveredValue77 = recoveredValue68 + (1);
                           recoveredValue62[recoveredValue68] = recoveredValue76;
                           int recoveredValue78 = (int)(recoveredValue77);
                           int recoveredValue79 = (int)(recoveredValue77);
                           recoveredValue68 = recoveredValue78;
                           recoveredValue69 = recoveredValue79;
                           continue looprecoveredValue70;
                        }
                     }
                  } else {
                     int recoveredValue80 = recoveredValue2[recoveredValue58];
                     if (recoveredValue80 != 0) {
                        int recoveredValue81 = recoveredValue2[recoveredValue58];
                        double recoveredValue82 = (double)(recoveredValue81);
                        double recoveredValue83 = java.lang.Math.log((double)(recoveredValue82));
                        double recoveredValue84 = (recoveredValue83 * 94548.46219969496D);
                        double recoveredValue85 = (recoveredValue54 - recoveredValue84);
                        long recoveredValue86 = (long)(recoveredValue85);
                        long recoveredValue87 = java.lang.Math.max((long)(recoveredValue86), (long)(0L));
                        recoveredValue56[recoveredValue58] = recoveredValue87;
                        int recoveredValue88 = recoveredValue58 + (1);
                        int recoveredValue89 = (int)(recoveredValue88);
                        int recoveredValue90 = (int)(recoveredValue88);
                        recoveredValue58 = recoveredValue89;
                        recoveredValue59 = recoveredValue90;
                        continue looprecoveredValue60;
                     } else {
                        long recoveredValue91 = (long)(recoveredValue54);
                        recoveredValue56[recoveredValue58] = recoveredValue91;
                        int recoveredValue92 = recoveredValue58 + (1);
                        int recoveredValue93 = (int)(recoveredValue92);
                        int recoveredValue94 = (int)(recoveredValue92);
                        recoveredValue58 = recoveredValue93;
                        recoveredValue59 = recoveredValue94;
                        continue looprecoveredValue60;
                     }
                  }
               }
            }
         } else {
            int recoveredValue95 = recoveredValue5 + (1);
            int recoveredValue96 = recoveredValue2[recoveredValue5];
            int recoveredValue97 = (recoveredValue4 + recoveredValue96);
            int recoveredValue98 = recoveredValue97;
            int recoveredValue99 = (int)(recoveredValue98);
            int recoveredValue100 = (int)(recoveredValue95);
            int recoveredValue101 = (int)(recoveredValue95);
            recoveredValue4 = recoveredValue99;
            recoveredValue5 = recoveredValue100;
            recoveredValue6 = recoveredValue101;
            continue looprecoveredValue7;
         }
      }
   }

   private void spr_u2551__u25A0_() {
      int recoveredValue0 = 0;
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprjuz)(this)).spr_u2020_;
      int[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= 32) {
            if (recoveredValue4 != 0) {
               double recoveredValue8 = (double)(recoveredValue4);
               double recoveredValue9 = java.lang.Math.log((double)(recoveredValue8));
               double recoveredValue10 = (recoveredValue9 * 94548.46219969496D);
               double recoveredValue11 = recoveredValue10;
               long[] recoveredValue12 = ((com.spire.presentation.packages.sprjuz)(this)).spr_u2026_;
               long[] recoveredValue13 = recoveredValue12;
               int recoveredValue14 = 0;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(0);
               looprecoveredValue17: while (true) {
                  if (recoveredValue16 >= 32) {
                     int recoveredValue18 = 4;
                     int recoveredValue19 = (int)(recoveredValue18);
                     int recoveredValue20 = (int)(4);
                     looprecoveredValue21: while (true) {
                        if (recoveredValue20 >= 30) {
                           return;
                        } else {
                           long recoveredValue22 = recoveredValue13[recoveredValue19];
                           int recoveredValue23 = (recoveredValue19 / 2);
                           int recoveredValue24 = (recoveredValue23 - 1);
                           long recoveredValue25 = (long)(recoveredValue24);
                           long recoveredValue26 = (65536L * recoveredValue25);
                           long recoveredValue27 = (recoveredValue22 + recoveredValue26);
                           int recoveredValue28 = recoveredValue19 + (1);
                           recoveredValue13[recoveredValue19] = recoveredValue27;
                           int recoveredValue29 = (int)(recoveredValue28);
                           int recoveredValue30 = (int)(recoveredValue28);
                           recoveredValue19 = recoveredValue29;
                           recoveredValue20 = recoveredValue30;
                           continue looprecoveredValue21;
                        }
                     }
                  } else {
                     int recoveredValue31 = recoveredValue2[recoveredValue15];
                     if (recoveredValue31 != 0) {
                        int recoveredValue32 = recoveredValue2[recoveredValue15];
                        double recoveredValue33 = (double)(recoveredValue32);
                        double recoveredValue34 = java.lang.Math.log((double)(recoveredValue33));
                        double recoveredValue35 = (recoveredValue34 * 94548.46219969496D);
                        double recoveredValue36 = (recoveredValue11 - recoveredValue35);
                        long recoveredValue37 = (long)(recoveredValue36);
                        long recoveredValue38 = java.lang.Math.max((long)(recoveredValue37), (long)(0L));
                        recoveredValue13[recoveredValue15] = recoveredValue38;
                        int recoveredValue39 = recoveredValue15 + (1);
                        int recoveredValue40 = (int)(recoveredValue39);
                        int recoveredValue41 = (int)(recoveredValue39);
                        recoveredValue15 = recoveredValue40;
                        recoveredValue16 = recoveredValue41;
                        continue looprecoveredValue17;
                     } else {
                        long recoveredValue42 = (long)(recoveredValue11);
                        recoveredValue13[recoveredValue15] = recoveredValue42;
                        int recoveredValue43 = recoveredValue15 + (1);
                        int recoveredValue44 = (int)(recoveredValue43);
                        int recoveredValue45 = (int)(recoveredValue43);
                        recoveredValue15 = recoveredValue44;
                        recoveredValue16 = recoveredValue45;
                        continue looprecoveredValue17;
                     }
                  }
               }
            } else {
               double recoveredValue46 = java.lang.Math.log((double)(32.0D));
               double recoveredValue47 = (recoveredValue46 * 94548.46219969496D);
               double recoveredValue48 = recoveredValue47;
               long[] recoveredValue49 = ((com.spire.presentation.packages.sprjuz)(this)).spr_u2026_;
               long[] recoveredValue50 = recoveredValue49;
               int recoveredValue51 = 0;
               int recoveredValue52 = (int)(recoveredValue51);
               int recoveredValue53 = (int)(0);
               looprecoveredValue54: while (true) {
                  if (recoveredValue53 >= 32) {
                     int recoveredValue55 = 4;
                     int recoveredValue56 = (int)(recoveredValue55);
                     int recoveredValue57 = (int)(4);
                     looprecoveredValue58: while (true) {
                        if (recoveredValue57 >= 30) {
                           return;
                        } else {
                           long recoveredValue59 = recoveredValue50[recoveredValue56];
                           int recoveredValue60 = (recoveredValue56 / 2);
                           int recoveredValue61 = (recoveredValue60 - 1);
                           long recoveredValue62 = (long)(recoveredValue61);
                           long recoveredValue63 = (65536L * recoveredValue62);
                           long recoveredValue64 = (recoveredValue59 + recoveredValue63);
                           int recoveredValue65 = recoveredValue56 + (1);
                           recoveredValue50[recoveredValue56] = recoveredValue64;
                           int recoveredValue66 = (int)(recoveredValue65);
                           int recoveredValue67 = (int)(recoveredValue65);
                           recoveredValue56 = recoveredValue66;
                           recoveredValue57 = recoveredValue67;
                           continue looprecoveredValue58;
                        }
                     }
                  } else {
                     int recoveredValue68 = recoveredValue2[recoveredValue52];
                     if (recoveredValue68 != 0) {
                        int recoveredValue69 = recoveredValue2[recoveredValue52];
                        double recoveredValue70 = (double)(recoveredValue69);
                        double recoveredValue71 = java.lang.Math.log((double)(recoveredValue70));
                        double recoveredValue72 = (recoveredValue71 * 94548.46219969496D);
                        double recoveredValue73 = (recoveredValue48 - recoveredValue72);
                        long recoveredValue74 = (long)(recoveredValue73);
                        long recoveredValue75 = java.lang.Math.max((long)(recoveredValue74), (long)(0L));
                        recoveredValue50[recoveredValue52] = recoveredValue75;
                        int recoveredValue76 = recoveredValue52 + (1);
                        int recoveredValue77 = (int)(recoveredValue76);
                        int recoveredValue78 = (int)(recoveredValue76);
                        recoveredValue52 = recoveredValue77;
                        recoveredValue53 = recoveredValue78;
                        continue looprecoveredValue54;
                     } else {
                        long recoveredValue79 = (long)(recoveredValue48);
                        recoveredValue50[recoveredValue52] = recoveredValue79;
                        int recoveredValue80 = recoveredValue52 + (1);
                        int recoveredValue81 = (int)(recoveredValue80);
                        int recoveredValue82 = (int)(recoveredValue80);
                        recoveredValue52 = recoveredValue81;
                        recoveredValue53 = recoveredValue82;
                        continue looprecoveredValue54;
                     }
                  }
               }
            }
         } else {
            int recoveredValue83 = recoveredValue5 + (1);
            int recoveredValue84 = recoveredValue2[recoveredValue5];
            int recoveredValue85 = (recoveredValue4 + recoveredValue84);
            int recoveredValue86 = recoveredValue85;
            int recoveredValue87 = (int)(recoveredValue86);
            int recoveredValue88 = (int)(recoveredValue83);
            int recoveredValue89 = (int)(recoveredValue83);
            recoveredValue4 = recoveredValue87;
            recoveredValue5 = recoveredValue88;
            recoveredValue6 = recoveredValue89;
            continue looprecoveredValue7;
         }
      }
   }
}
