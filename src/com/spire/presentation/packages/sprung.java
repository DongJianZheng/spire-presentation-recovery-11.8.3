package com.spire.presentation.packages;


import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqlh;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprvih;
import com.spire.presentation.packages.sprxlh;
import java.util.HashMap;
import java.util.Map;

public class sprung {
   private final int spr_u2020_;
   private static final int spr_u2026_ = 64;
   private final Map<Integer, Integer> spr_u203C_ = new HashMap<>();
   private final int spr_u201D_;
   private final int spr_u2031_;

   public void spr_u2327__u2247_/* $VF was: spr⌧≇ */(long[] along, long[] along1) {
      int i = this.spr_u201D_ & 63;
      int j = 64 - i;
      long k = -1L >>> j;
      sprvih.spr_u252F__u233A_/* $VF was: spr┯⌺ */(this.spr_u2020_, along, this.spr_u2020_, j, along[this.spr_u2020_ - 1], along1, 0);
      this.spr_u06E9__u2327_/* $VF was: spr۩⌧ */(along, along1);
      along1[this.spr_u2020_ - 1] = along1[this.spr_u2020_ - 1] & k;
   }

   public long[] spr_u00B6__u203B_/* $VF was: spr¶※ */() {
      long[] along = new long[this.spr_u2031_];
      boolean flag = true;
      return along;
   }

   public void spr_u25A5__u2327_/* $VF was: spr▥⌧ */(long[] along, long[] along1, long[] along2) {
      long[] along3 = this.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      this.spr_u2582__u2327_/* $VF was: spr▂⌧ */(along, along1, along3);
      this.spr_u2327__u2247_/* $VF was: spr⌧≇ */(along3, along2);
   }

   public sprung(int i) {
      if ((i & -65535) != 1) {
         throw new IllegalArgumentException();
      }

      this.spr_u201D_ = i;
      this.spr_u2020_ = i + 63 >>> 6;
      this.spr_u2031_ = this.spr_u2020_ * 2;
      spr_u2512__u2327_/* $VF was: spr┒⌧ */(this.spr_u203C_, i);
   }

   public void spr_u2046__u2326_/* $VF was: spr⁆⌦ */(long[] along, long[] along1) {
      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = i) {
         int k = i;
         long l = along[i];
         i++;
         along1[k] = l;
      }
   }

   public byte[] spr_u2556__u2327_/* $VF was: spr╖⌧ */(long[] along) {
      byte[] abyte1 = new byte[this.spr_u201D_];
      byte b0 = 1;
      byte[] abyte = abyte1;
      int j = 1;
      abyte[0] = (byte)(along[0] & 1L);

      for (int i = 1; j < this.spr_u201D_; j = i) {
         int k = this.spr_u201D_ - i;
         b0 = (byte)(along[i >>> 6] >>> (i & 63) & 1L);
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public void spr_u258B__u2327_/* $VF was: spr▋⌧ */(long[] along, long[] along1, long[] along2) {
      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = i) {
         int k = i;
         long l = along[i] ^ along1[i];
         i++;
         along2[k] = l;
      }
   }

   public void spr_u25A8__u2328_/* $VF was: spr▨⌨ */(long[] along, long[] along1) {
      long[] along2 = this.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      long[] along3 = this.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      long[] along4 = this.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      this.spr_u2046__u2326_/* $VF was: spr⁆⌦ */(along, along2);
      this.spr_u2046__u2326_/* $VF was: spr⁆⌦ */(along, along4);
      int i = this.spr_u201D_ - 2;
      int j = 32 - spruaf.spr_u2444__u222C_/* $VF was: spr⑄∬ */(i);

      int k;
      for (int i1 = k = 1; i1 < j; i1 = ++k) {
         this.spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, 1 << k - 1, along3);
         this.spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along2, along3, along2);
         if ((i & 1 << k) != 0) {
            int l = i & (1 << k) - 1;
            this.spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(along2, l, along3);
            this.spr_u25A5__u2327_/* $VF was: spr▥⌧ */(along4, along3, along4);
         }
      }

      this.spr_u25A7__u2327_/* $VF was: spr▧⌧ */(along4, along1);
   }

   public int spr_u2526__u2327_/* $VF was: spr┦⌧ */() {
      return this.spr_u2031_;
   }

   public void spr_u06E9__u2327_/* $VF was: spr۩⌧ */(long[] along, long[] along1) {
      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = i) {
         int k = i;
         long l = along1[i] ^ along[i];
         i++;
         along1[k] = l;
      }
   }

   public long[] spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      long[] along = new long[this.spr_u2020_];
      boolean flag = true;
      return along;
   }

   public void spr_u2588__u2327_/* $VF was: spr█⌧ */(byte[] abyte, long[] along) {
      int i = this.spr_u201D_ & 63;
      sprpxe.spr_u2543__u222C_/* $VF was: spr╃∬ */(abyte, 0, along, 0, this.spr_u2020_ - 1);
      byte[] abyte2 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, this.spr_u2020_ - 1 << 3, abyte1, 0, i + 7 >>> 3);
      along[this.spr_u2020_ - 1] = sprpxe.spr_u253E__u201D_/* $VF was: spr┾” */(abyte1, 0);
   }

   public void spr_u2517__u2327_/* $VF was: spr┗⌧ */(long[] along, byte[] abyte) {
      int i = this.spr_u201D_ & 63;
      sprpxe.spr_u224B__u222D_/* $VF was: spr≋∭ */(along, 0, this.spr_u2020_ - 1, abyte, 0);
      byte[] abyte2 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */(along[this.spr_u2020_ - 1], abyte1, 0);
      System.arraycopy(abyte1, 0, abyte, this.spr_u2020_ - 1 << 3, i + 7 >>> 3);
   }

   public void spr_u25A7__u2327_/* $VF was: spr▧⌧ */(long[] along, long[] along1) {
      long[] along2 = this.spr_u00B6__u203B_/* $VF was: spr¶※ */();
      this.spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
      this.spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2020_;
   }

   public void spr_uFE3C__u2326_/* $VF was: spr︼⌦ */(long[] along, int i, long[] along1) {
      if (i >= 64) {
         this.spr_u2547__u2327_/* $VF was: spr╇⌧ */(along, i, along1);
      } else {
         long[] along2 = this.spr_u00B6__u203B_/* $VF was: spr¶※ */();
         this.spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along, along2);
         this.spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);

         while (--i > 0) {
            this.spr_u25A4__u2327_/* $VF was: spr▤⌧ */(along1, along2);
            this.spr_u2327__u2247_/* $VF was: spr⌧≇ */(along2, along1);
         }
      }
   }

   public void spr_u2582__u2327_/* $VF was: spr▂⌧ */(long[] along, long[] along1, long[] along2) {
      long[] along4 = new long[16];
      int k4 = 1;
      long[] along3 = along4;

      int i;
      for (int j2 = i = 0; j2 < this.spr_u2020_; j2 = i) {
         spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, along[i], along1[i], along2, i++ << 1);
      }

      long l1 = along2[0];
      long j = along2[1];

      int k;
      for (int k2 = k = 1; k2 < this.spr_u2020_; k2 = k) {
         l1 ^= along2[k << 1];
         along2[k] = l1 ^ j;
         k4 = (k << 1) + 1;
         k++;
         j ^= along2[k4];
      }

      long i2 = l1 ^ j;

      int l;
      for (int l2 = l = 0; l2 < this.spr_u2020_; l2 = l) {
         int k3 = this.spr_u2020_ + l;
         long i4 = along2[l] ^ i2;
         l++;
         along2[k3] = i4;
      }

      l = this.spr_u2020_ - 1;

      int i1;
      for (int i3 = i1 = 1; i3 < l * 2; i3 = ++i1) {
         int j1 = Math.min(l, i1);

         int k1;
         for (int j3 = k1 = i1 - j1; j3 < j1; j3 = k1) {
            long l3 = along[k1] ^ along[j1];
            long j4 = along1[k1] ^ along1[j1];
            k1++;
            spr_u222D__u2326_/* $VF was: spr∭⌦ */(along3, l3, j4, along2, i1);
            j1--;
         }
      }
   }

   private void spr_u25A4__u2327_(long[] arg0, long[] arg1) {
      sprxlh.spr_u233C__u233A_(arg0, 0, this.spr_u2020_, arg1, 0);
   }


   private static void spr_u2512__u2327_(java.util.Map<java.lang.Integer, java.lang.Integer> arg0, int arg1) {
      int recoveredValue0 = (arg1 - 2);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = com.spire.presentation.packages.spruaf.spr_u2444__u222C_((int)(recoveredValue1));
      int recoveredValue3 = (32 - recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = -(arg1);
      int recoveredValue6 = com.spire.presentation.packages.sprqlh.spr_u2595__u203C_((int)(recoveredValue5));
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 1;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(1);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= recoveredValue4) {
            return;
         } else {
            int recoveredValue12 = (recoveredValue9 - 1);
            int recoveredValue13 = (1 << recoveredValue12);
            int recoveredValue14 = recoveredValue13;
            if (recoveredValue13 < 64) {
               int recoveredValue15 = (1 << recoveredValue9);
               int recoveredValue16 = (recoveredValue1 & recoveredValue15);
               if (recoveredValue16 == 0) {
                  int recoveredValue17 = recoveredValue9 + (1);
                  int recoveredValue18 = (int)(recoveredValue17);
                  int recoveredValue19 = (int)(recoveredValue17);
                  recoveredValue9 = recoveredValue18;
                  recoveredValue10 = recoveredValue19;
                  continue looprecoveredValue11;
               } else {
                  int recoveredValue20 = (1 << recoveredValue9);
                  int recoveredValue21 = (recoveredValue20 - 1);
                  int recoveredValue22 = (recoveredValue1 & recoveredValue21);
                  int recoveredValue23 = recoveredValue22;
                  if (recoveredValue22 < 64) {
                     int recoveredValue24 = recoveredValue9 + (1);
                     int recoveredValue25 = (int)(recoveredValue24);
                     int recoveredValue26 = (int)(recoveredValue24);
                     recoveredValue9 = recoveredValue25;
                     recoveredValue10 = recoveredValue26;
                     continue looprecoveredValue11;
                  } else {
                     java.lang.Integer recoveredValue27 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue23));
                     boolean recoveredValue28 = ((java.util.Map)(arg0)).containsKey((java.lang.Object)(recoveredValue27));
                     if ((recoveredValue28 ? 1 : 0) != 0) {
                        int recoveredValue29 = recoveredValue9 + (1);
                        int recoveredValue30 = (int)(recoveredValue29);
                        int recoveredValue31 = (int)(recoveredValue29);
                        recoveredValue9 = recoveredValue30;
                        recoveredValue10 = recoveredValue31;
                        continue looprecoveredValue11;
                     } else {
                        java.lang.Integer recoveredValue32 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue23));
                        int recoveredValue33 = com.spire.presentation.packages.sprung.spr_u2522__u2327_((int)(arg1), (int)(recoveredValue7), (int)(recoveredValue23));
                        java.lang.Integer recoveredValue34 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue33));
                        java.lang.Object recoveredValue35 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue32), (java.lang.Object)(recoveredValue34));
                        int recoveredValue36 = recoveredValue9 + (1);
                        int recoveredValue37 = (int)(recoveredValue36);
                        int recoveredValue38 = (int)(recoveredValue36);
                        recoveredValue9 = recoveredValue37;
                        recoveredValue10 = recoveredValue38;
                        continue looprecoveredValue11;
                     }
                  }
               }
            } else {
               java.lang.Integer recoveredValue39 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue14));
               boolean recoveredValue40 = ((java.util.Map)(arg0)).containsKey((java.lang.Object)(recoveredValue39));
               if ((recoveredValue40 ? 1 : 0) != 0) {
                  int recoveredValue41 = (1 << recoveredValue9);
                  int recoveredValue42 = (recoveredValue1 & recoveredValue41);
                  if (recoveredValue42 == 0) {
                     int recoveredValue43 = recoveredValue9 + (1);
                     int recoveredValue44 = (int)(recoveredValue43);
                     int recoveredValue45 = (int)(recoveredValue43);
                     recoveredValue9 = recoveredValue44;
                     recoveredValue10 = recoveredValue45;
                     continue looprecoveredValue11;
                  } else {
                     int recoveredValue46 = (1 << recoveredValue9);
                     int recoveredValue47 = (recoveredValue46 - 1);
                     int recoveredValue48 = (recoveredValue1 & recoveredValue47);
                     int recoveredValue49 = recoveredValue48;
                     if (recoveredValue48 < 64) {
                        int recoveredValue50 = recoveredValue9 + (1);
                        int recoveredValue51 = (int)(recoveredValue50);
                        int recoveredValue52 = (int)(recoveredValue50);
                        recoveredValue9 = recoveredValue51;
                        recoveredValue10 = recoveredValue52;
                        continue looprecoveredValue11;
                     } else {
                        java.lang.Integer recoveredValue53 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue49));
                        boolean recoveredValue54 = ((java.util.Map)(arg0)).containsKey((java.lang.Object)(recoveredValue53));
                        if ((recoveredValue54 ? 1 : 0) != 0) {
                           int recoveredValue55 = recoveredValue9 + (1);
                           int recoveredValue56 = (int)(recoveredValue55);
                           int recoveredValue57 = (int)(recoveredValue55);
                           recoveredValue9 = recoveredValue56;
                           recoveredValue10 = recoveredValue57;
                           continue looprecoveredValue11;
                        } else {
                           java.lang.Integer recoveredValue58 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue49));
                           int recoveredValue59 = com.spire.presentation.packages.sprung.spr_u2522__u2327_((int)(arg1), (int)(recoveredValue7), (int)(recoveredValue49));
                           java.lang.Integer recoveredValue60 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue59));
                           java.lang.Object recoveredValue61 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue58), (java.lang.Object)(recoveredValue60));
                           int recoveredValue62 = recoveredValue9 + (1);
                           int recoveredValue63 = (int)(recoveredValue62);
                           int recoveredValue64 = (int)(recoveredValue62);
                           recoveredValue9 = recoveredValue63;
                           recoveredValue10 = recoveredValue64;
                           continue looprecoveredValue11;
                        }
                     }
                  }
               } else {
                  java.lang.Integer recoveredValue65 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue14));
                  int recoveredValue66 = com.spire.presentation.packages.sprung.spr_u2522__u2327_((int)(arg1), (int)(recoveredValue7), (int)(recoveredValue14));
                  java.lang.Integer recoveredValue67 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue66));
                  java.lang.Object recoveredValue68 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue65), (java.lang.Object)(recoveredValue67));
                  int recoveredValue69 = (1 << recoveredValue9);
                  int recoveredValue70 = (recoveredValue1 & recoveredValue69);
                  if (recoveredValue70 == 0) {
                     int recoveredValue71 = recoveredValue9 + (1);
                     int recoveredValue72 = (int)(recoveredValue71);
                     int recoveredValue73 = (int)(recoveredValue71);
                     recoveredValue9 = recoveredValue72;
                     recoveredValue10 = recoveredValue73;
                     continue looprecoveredValue11;
                  } else {
                     int recoveredValue74 = (1 << recoveredValue9);
                     int recoveredValue75 = (recoveredValue74 - 1);
                     int recoveredValue76 = (recoveredValue1 & recoveredValue75);
                     int recoveredValue77 = recoveredValue76;
                     if (recoveredValue76 < 64) {
                        int recoveredValue78 = recoveredValue9 + (1);
                        int recoveredValue79 = (int)(recoveredValue78);
                        int recoveredValue80 = (int)(recoveredValue78);
                        recoveredValue9 = recoveredValue79;
                        recoveredValue10 = recoveredValue80;
                        continue looprecoveredValue11;
                     } else {
                        java.lang.Integer recoveredValue81 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue77));
                        boolean recoveredValue82 = ((java.util.Map)(arg0)).containsKey((java.lang.Object)(recoveredValue81));
                        if ((recoveredValue82 ? 1 : 0) != 0) {
                           int recoveredValue83 = recoveredValue9 + (1);
                           int recoveredValue84 = (int)(recoveredValue83);
                           int recoveredValue85 = (int)(recoveredValue83);
                           recoveredValue9 = recoveredValue84;
                           recoveredValue10 = recoveredValue85;
                           continue looprecoveredValue11;
                        } else {
                           java.lang.Integer recoveredValue86 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue77));
                           int recoveredValue87 = com.spire.presentation.packages.sprung.spr_u2522__u2327_((int)(arg1), (int)(recoveredValue7), (int)(recoveredValue77));
                           java.lang.Integer recoveredValue88 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue87));
                           java.lang.Object recoveredValue89 = ((java.util.Map)(arg0)).put((java.lang.Object)(recoveredValue86), (java.lang.Object)(recoveredValue88));
                           int recoveredValue90 = recoveredValue9 + (1);
                           int recoveredValue91 = (int)(recoveredValue90);
                           int recoveredValue92 = (int)(recoveredValue90);
                           recoveredValue9 = recoveredValue91;
                           recoveredValue10 = recoveredValue92;
                           continue looprecoveredValue11;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u222D__u2326_(long[] arg0, long arg1, long arg2, long[] arg3, int arg4) {
      arg0[1] = arg2;
      int recoveredValue0 = 2;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(2);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 16) {
            int recoveredValue4 = (int)(arg1);
            int recoveredValue5 = recoveredValue4;
            long recoveredValue6 = 0L;
            int recoveredValue7 = (recoveredValue5 & 15);
            long recoveredValue8 = arg0[recoveredValue7];
            int recoveredValue9 = (recoveredValue5 >>> 4);
            int recoveredValue10 = (recoveredValue9 & 15);
            long recoveredValue11 = arg0[recoveredValue10];
            long recoveredValue12 = (recoveredValue11 << 4);
            long recoveredValue13 = (recoveredValue8 ^ recoveredValue12);
            long recoveredValue14 = recoveredValue13;
            int recoveredValue15 = 56;
            int recoveredValue16 = (int)(recoveredValue5);
            long recoveredValue17 = (long)(recoveredValue6);
            long recoveredValue18 = (long)(recoveredValue14);
            int recoveredValue19 = (int)(recoveredValue15);
            looprecoveredValue20: while (true) {
               long recoveredValue21 = (arg1 >>> recoveredValue19);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = recoveredValue22;
               int recoveredValue24 = (recoveredValue23 & 15);
               long recoveredValue25 = arg0[recoveredValue24];
               int recoveredValue26 = (recoveredValue23 >>> 4);
               int recoveredValue27 = (recoveredValue26 & 15);
               long recoveredValue28 = arg0[recoveredValue27];
               long recoveredValue29 = (recoveredValue28 << 4);
               long recoveredValue30 = (recoveredValue25 ^ recoveredValue29);
               long recoveredValue31 = recoveredValue30;
               long recoveredValue32 = (recoveredValue31 << recoveredValue19);
               long recoveredValue33 = (recoveredValue18 ^ recoveredValue32);
               long recoveredValue34 = recoveredValue33;
               int recoveredValue35 = -(recoveredValue19);
               int recoveredValue36 = recoveredValue19 + (-8);
               long recoveredValue37 = (recoveredValue31 >>> recoveredValue35);
               long recoveredValue38 = (recoveredValue17 ^ recoveredValue37);
               long recoveredValue39 = recoveredValue38;
               if (recoveredValue36 > 0) {
                  int recoveredValue40 = (int)(recoveredValue23);
                  long recoveredValue41 = (long)(recoveredValue39);
                  long recoveredValue42 = (long)(recoveredValue34);
                  int recoveredValue43 = (int)(recoveredValue36);
                  recoveredValue16 = recoveredValue40;
                  recoveredValue17 = recoveredValue41;
                  recoveredValue18 = recoveredValue42;
                  recoveredValue19 = recoveredValue43;
                  continue looprecoveredValue20;
               } else {
                  int recoveredValue44 = 0;
                  long recoveredValue45 = (long)(arg1);
                  long recoveredValue46 = (long)(recoveredValue39);
                  int recoveredValue47 = (int)(recoveredValue44);
                  int recoveredValue48 = (int)(0);
                  looprecoveredValue49: while (true) {
                     if (recoveredValue48 >= 7) {
                        long recoveredValue50 = arg3[arg4];
                        long recoveredValue51 = (recoveredValue50 ^ recoveredValue34);
                        arg3[arg4] = recoveredValue51;
                        int recoveredValue52 = (arg4 + 1);
                        long recoveredValue53 = arg3[recoveredValue52];
                        long recoveredValue54 = (recoveredValue53 ^ recoveredValue46);
                        arg3[recoveredValue52] = recoveredValue54;
                        return;
                     } else {
                        long recoveredValue55 = (recoveredValue45 & -72340172838076674L);
                        long recoveredValue56 = (recoveredValue55 >>> 1);
                        long recoveredValue57 = recoveredValue56;
                        long recoveredValue58 = (arg2 << recoveredValue47);
                        long recoveredValue59 = (recoveredValue58 >> 63);
                        int recoveredValue60 = recoveredValue47 + (1);
                        long recoveredValue61 = (recoveredValue57 & recoveredValue59);
                        long recoveredValue62 = (recoveredValue46 ^ recoveredValue61);
                        long recoveredValue63 = recoveredValue62;
                        long recoveredValue64 = (long)(recoveredValue57);
                        long recoveredValue65 = (long)(recoveredValue63);
                        int recoveredValue66 = (int)(recoveredValue60);
                        int recoveredValue67 = (int)(recoveredValue60);
                        recoveredValue45 = recoveredValue64;
                        recoveredValue46 = recoveredValue65;
                        recoveredValue47 = recoveredValue66;
                        recoveredValue48 = recoveredValue67;
                        continue looprecoveredValue49;
                     }
                  }
               }
            }
         } else {
            int recoveredValue68 = (recoveredValue1 >>> 1);
            long recoveredValue69 = arg0[recoveredValue68];
            long recoveredValue70 = (recoveredValue69 << 1);
            arg0[recoveredValue1] = recoveredValue70;
            int recoveredValue71 = (recoveredValue1 + 1);
            long recoveredValue72 = arg0[recoveredValue1];
            long recoveredValue73 = (recoveredValue72 ^ arg2);
            int recoveredValue74 = recoveredValue1 + (2);
            arg0[recoveredValue71] = recoveredValue73;
            int recoveredValue75 = (int)(recoveredValue74);
            int recoveredValue76 = (int)(recoveredValue74);
            recoveredValue1 = recoveredValue75;
            recoveredValue2 = recoveredValue76;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2547__u2327_(long[] arg0, int arg1, long[] arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprung)(this)).spr_u201D_;
      int recoveredValue1 = recoveredValue0;
      java.util.Map recoveredValue2 = ((com.spire.presentation.packages.sprung)(this)).spr_u203C_;
      java.lang.Integer recoveredValue3 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(arg1));
      java.lang.Object recoveredValue4 = ((java.util.Map)(recoveredValue2)).get((java.lang.Object)(recoveredValue3));
      java.lang.Integer recoveredValue5 = (java.lang.Integer)(recoveredValue4);
      int recoveredValue6 = ((java.lang.Integer)(recoveredValue5)).intValue();
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue7), (int)(recoveredValue7));
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue9), (int)(recoveredValue9));
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue11), (int)(recoveredValue11));
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = (recoveredValue1 - recoveredValue13);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue15), (int)(recoveredValue7));
      int recoveredValue17 = recoveredValue16;
      int recoveredValue18 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue15), (int)(recoveredValue9));
      int recoveredValue19 = recoveredValue18;
      int recoveredValue20 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue17), (int)(recoveredValue9));
      int recoveredValue21 = recoveredValue20;
      int recoveredValue22 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue15), (int)(recoveredValue11));
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue17), (int)(recoveredValue11));
      int recoveredValue25 = recoveredValue24;
      int recoveredValue26 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue19), (int)(recoveredValue11));
      int recoveredValue27 = recoveredValue26;
      int recoveredValue28 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue21), (int)(recoveredValue11));
      int recoveredValue29 = recoveredValue28;
      int recoveredValue30 = 0;
      int recoveredValue31 = (int)(recoveredValue15);
      int recoveredValue32 = (int)(recoveredValue17);
      int recoveredValue33 = (int)(recoveredValue19);
      int recoveredValue34 = (int)(recoveredValue21);
      int recoveredValue35 = (int)(recoveredValue23);
      int recoveredValue36 = (int)(recoveredValue25);
      int recoveredValue37 = (int)(recoveredValue27);
      int recoveredValue38 = (int)(recoveredValue29);
      int recoveredValue39 = (int)(recoveredValue30);
      int recoveredValue40 = (int)(0);
      looprecoveredValue41: while (true) {
         int recoveredValue42 = ((com.spire.presentation.packages.sprung)(this)).spr_u2020_;
         if (recoveredValue40 >= recoveredValue42) {
            int recoveredValue43 = ((com.spire.presentation.packages.sprung)(this)).spr_u2020_;
            int recoveredValue44 = (recoveredValue43 - 1);
            long recoveredValue45 = arg2[recoveredValue44];
            int recoveredValue46 = -(recoveredValue1);
            long recoveredValue47 = (-1L >>> recoveredValue46);
            long recoveredValue48 = (recoveredValue45 & recoveredValue47);
            arg2[recoveredValue44] = recoveredValue48;
            return;
         } else {
            long recoveredValue49 = 0L;
            int recoveredValue50 = 0;
            int recoveredValue51 = (int)(recoveredValue31);
            int recoveredValue52 = (int)(recoveredValue32);
            int recoveredValue53 = (int)(recoveredValue33);
            int recoveredValue54 = (int)(recoveredValue34);
            int recoveredValue55 = (int)(recoveredValue35);
            int recoveredValue56 = (int)(recoveredValue36);
            int recoveredValue57 = (int)(recoveredValue37);
            int recoveredValue58 = (int)(recoveredValue38);
            long recoveredValue59 = (long)(recoveredValue49);
            int recoveredValue60 = (int)(recoveredValue50);
            int recoveredValue61 = (int)(0);
            looprecoveredValue62: while (true) {
               if (recoveredValue61 >= 64) {
                  int recoveredValue63 = recoveredValue39 + (1);
                  arg2[recoveredValue39] = recoveredValue59;
                  int recoveredValue64 = (int)(recoveredValue51);
                  int recoveredValue65 = (int)(recoveredValue52);
                  int recoveredValue66 = (int)(recoveredValue53);
                  int recoveredValue67 = (int)(recoveredValue54);
                  int recoveredValue68 = (int)(recoveredValue55);
                  int recoveredValue69 = (int)(recoveredValue56);
                  int recoveredValue70 = (int)(recoveredValue57);
                  int recoveredValue71 = (int)(recoveredValue58);
                  int recoveredValue72 = (int)(recoveredValue63);
                  int recoveredValue73 = (int)(recoveredValue63);
                  recoveredValue31 = recoveredValue64;
                  recoveredValue32 = recoveredValue65;
                  recoveredValue33 = recoveredValue66;
                  recoveredValue34 = recoveredValue67;
                  recoveredValue35 = recoveredValue68;
                  recoveredValue36 = recoveredValue69;
                  recoveredValue37 = recoveredValue70;
                  recoveredValue38 = recoveredValue71;
                  recoveredValue39 = recoveredValue72;
                  recoveredValue40 = recoveredValue73;
                  continue looprecoveredValue41;
               } else {
                  int recoveredValue74 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue51), (int)(recoveredValue13));
                  int recoveredValue75 = recoveredValue74;
                  int recoveredValue76 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue52), (int)(recoveredValue13));
                  int recoveredValue77 = recoveredValue76;
                  int recoveredValue78 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue53), (int)(recoveredValue13));
                  int recoveredValue79 = recoveredValue78;
                  int recoveredValue80 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue54), (int)(recoveredValue13));
                  int recoveredValue81 = recoveredValue80;
                  int recoveredValue82 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue55), (int)(recoveredValue13));
                  int recoveredValue83 = recoveredValue82;
                  int recoveredValue84 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue56), (int)(recoveredValue13));
                  int recoveredValue85 = recoveredValue84;
                  int recoveredValue86 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue57), (int)(recoveredValue13));
                  int recoveredValue87 = recoveredValue86;
                  int recoveredValue88 = com.spire.presentation.packages.sprung.spr_u215C__u2327_((int)(recoveredValue1), (int)(recoveredValue58), (int)(recoveredValue13));
                  int recoveredValue89 = recoveredValue88;
                  int recoveredValue90 = (recoveredValue75 >>> 6);
                  long recoveredValue91 = arg0[recoveredValue90];
                  long recoveredValue92 = (recoveredValue91 >>> recoveredValue75);
                  long recoveredValue93 = (recoveredValue92 & 1L);
                  int recoveredValue94 = (recoveredValue60 + 0);
                  long recoveredValue95 = (recoveredValue93 << recoveredValue94);
                  long recoveredValue96 = (recoveredValue59 | recoveredValue95);
                  long recoveredValue97 = recoveredValue96;
                  int recoveredValue98 = (recoveredValue77 >>> 6);
                  long recoveredValue99 = arg0[recoveredValue98];
                  long recoveredValue100 = (recoveredValue99 >>> recoveredValue77);
                  long recoveredValue101 = (recoveredValue100 & 1L);
                  int recoveredValue102 = (recoveredValue60 + 1);
                  long recoveredValue103 = (recoveredValue101 << recoveredValue102);
                  long recoveredValue104 = (recoveredValue96 | recoveredValue103);
                  long recoveredValue105 = recoveredValue104;
                  int recoveredValue106 = (recoveredValue79 >>> 6);
                  long recoveredValue107 = arg0[recoveredValue106];
                  long recoveredValue108 = (recoveredValue107 >>> recoveredValue79);
                  long recoveredValue109 = (recoveredValue108 & 1L);
                  int recoveredValue110 = (recoveredValue60 + 2);
                  long recoveredValue111 = (recoveredValue109 << recoveredValue110);
                  long recoveredValue112 = (recoveredValue104 | recoveredValue111);
                  long recoveredValue113 = recoveredValue112;
                  int recoveredValue114 = (recoveredValue81 >>> 6);
                  long recoveredValue115 = arg0[recoveredValue114];
                  long recoveredValue116 = (recoveredValue115 >>> recoveredValue81);
                  long recoveredValue117 = (recoveredValue116 & 1L);
                  int recoveredValue118 = (recoveredValue60 + 3);
                  long recoveredValue119 = (recoveredValue117 << recoveredValue118);
                  long recoveredValue120 = (recoveredValue112 | recoveredValue119);
                  long recoveredValue121 = recoveredValue120;
                  int recoveredValue122 = (recoveredValue83 >>> 6);
                  long recoveredValue123 = arg0[recoveredValue122];
                  long recoveredValue124 = (recoveredValue123 >>> recoveredValue83);
                  long recoveredValue125 = (recoveredValue124 & 1L);
                  int recoveredValue126 = (recoveredValue60 + 4);
                  long recoveredValue127 = (recoveredValue125 << recoveredValue126);
                  long recoveredValue128 = (recoveredValue120 | recoveredValue127);
                  long recoveredValue129 = recoveredValue128;
                  int recoveredValue130 = (recoveredValue85 >>> 6);
                  long recoveredValue131 = arg0[recoveredValue130];
                  long recoveredValue132 = (recoveredValue131 >>> recoveredValue85);
                  long recoveredValue133 = (recoveredValue132 & 1L);
                  int recoveredValue134 = (recoveredValue60 + 5);
                  long recoveredValue135 = (recoveredValue133 << recoveredValue134);
                  long recoveredValue136 = (recoveredValue128 | recoveredValue135);
                  long recoveredValue137 = recoveredValue136;
                  int recoveredValue138 = (recoveredValue87 >>> 6);
                  long recoveredValue139 = arg0[recoveredValue138];
                  long recoveredValue140 = (recoveredValue139 >>> recoveredValue87);
                  long recoveredValue141 = (recoveredValue140 & 1L);
                  int recoveredValue142 = (recoveredValue60 + 6);
                  long recoveredValue143 = (recoveredValue141 << recoveredValue142);
                  long recoveredValue144 = (recoveredValue136 | recoveredValue143);
                  long recoveredValue145 = recoveredValue144;
                  int recoveredValue146 = (recoveredValue89 >>> 6);
                  long recoveredValue147 = arg0[recoveredValue146];
                  long recoveredValue148 = (recoveredValue147 >>> recoveredValue89);
                  long recoveredValue149 = (recoveredValue148 & 1L);
                  int recoveredValue150 = (recoveredValue60 + 7);
                  int recoveredValue151 = recoveredValue60 + (8);
                  long recoveredValue152 = (recoveredValue149 << recoveredValue150);
                  long recoveredValue153 = (recoveredValue144 | recoveredValue152);
                  long recoveredValue154 = recoveredValue153;
                  int recoveredValue155 = (int)(recoveredValue75);
                  int recoveredValue156 = (int)(recoveredValue77);
                  int recoveredValue157 = (int)(recoveredValue79);
                  int recoveredValue158 = (int)(recoveredValue81);
                  int recoveredValue159 = (int)(recoveredValue83);
                  int recoveredValue160 = (int)(recoveredValue85);
                  int recoveredValue161 = (int)(recoveredValue87);
                  int recoveredValue162 = (int)(recoveredValue89);
                  long recoveredValue163 = (long)(recoveredValue154);
                  int recoveredValue164 = (int)(recoveredValue151);
                  int recoveredValue165 = (int)(recoveredValue151);
                  recoveredValue51 = recoveredValue155;
                  recoveredValue52 = recoveredValue156;
                  recoveredValue53 = recoveredValue157;
                  recoveredValue54 = recoveredValue158;
                  recoveredValue55 = recoveredValue159;
                  recoveredValue56 = recoveredValue160;
                  recoveredValue57 = recoveredValue161;
                  recoveredValue58 = recoveredValue162;
                  recoveredValue59 = recoveredValue163;
                  recoveredValue60 = recoveredValue164;
                  recoveredValue61 = recoveredValue165;
                  continue looprecoveredValue62;
               }
            }
         }
      }
   }

   private static int spr_u215C__u2327_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg1 + arg2);
      int recoveredValue1 = (recoveredValue0 - arg0);
      int recoveredValue2 = (recoveredValue1 >> 31);
      int recoveredValue3 = (recoveredValue2 & arg0);
      int recoveredValue4 = (recoveredValue1 + recoveredValue3);
      return (int)(recoveredValue4);
   }

   private static int spr_u2522__u2327_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = 1;
      int recoveredValue1 = arg2;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(arg2);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 < 32) {
            if (recoveredValue3 <= 0) {
               return (int)(recoveredValue2);
            } else {
               int recoveredValue6 = -(recoveredValue3);
               int recoveredValue7 = (-1 >>> recoveredValue6);
               int recoveredValue8 = recoveredValue7;
               int recoveredValue9 = (arg1 * recoveredValue2);
               int recoveredValue10 = (recoveredValue9 & recoveredValue8);
               int recoveredValue11 = recoveredValue10;
               long recoveredValue12 = (long)(recoveredValue10);
               long recoveredValue13 = (recoveredValue12 & 4294967295L);
               long recoveredValue14 = (long)(arg0);
               long recoveredValue15 = (recoveredValue13 * recoveredValue14);
               long recoveredValue16 = (long)(recoveredValue2);
               long recoveredValue17 = (recoveredValue15 + recoveredValue16);
               long recoveredValue18 = (recoveredValue17 >>> recoveredValue3);
               int recoveredValue19 = (int)(recoveredValue18);
               int recoveredValue20 = recoveredValue19;
               return (int)(recoveredValue20);
            }
         } else {
            int recoveredValue21 = (arg1 * recoveredValue2);
            int recoveredValue22 = recoveredValue21;
            long recoveredValue23 = (long)(recoveredValue21);
            long recoveredValue24 = (recoveredValue23 & 4294967295L);
            long recoveredValue25 = (long)(arg0);
            long recoveredValue26 = (recoveredValue24 * recoveredValue25);
            long recoveredValue27 = recoveredValue26;
            long recoveredValue28 = (long)(recoveredValue2);
            long recoveredValue29 = (recoveredValue26 + recoveredValue28);
            int recoveredValue30 = recoveredValue3 + (-32);
            long recoveredValue31 = (recoveredValue29 >>> 32);
            int recoveredValue32 = (int)(recoveredValue31);
            int recoveredValue33 = recoveredValue32;
            int recoveredValue34 = (int)(recoveredValue33);
            int recoveredValue35 = (int)(recoveredValue30);
            int recoveredValue36 = (int)(recoveredValue30);
            recoveredValue2 = recoveredValue34;
            recoveredValue3 = recoveredValue35;
            recoveredValue4 = recoveredValue36;
            continue looprecoveredValue5;
         }
      }
   }
}
