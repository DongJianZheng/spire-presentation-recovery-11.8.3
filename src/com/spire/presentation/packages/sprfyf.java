package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbvf;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprscg;
import com.spire.presentation.packages.sprxzf;
import com.spire.presentation.packages.spryag;
import com.spire.presentation.packages.sprzbg;
import java.security.SecureRandom;

public class sprfyf {
   private final spryag spr_u222E_;
   private static final int spr_u232C_ = 32;
   private final int spr_u224B_;
   private final int spr_uFE34_;
   public final sprxzf spr_u2042_;
   private static final int spr_u2030_ = 32;
   private final int spr_uFE3C_;
   public static final int spr_u2023_ = 10;
   private final int spr_u2013_;
   private final int spr_uFEFF__u2014_;
   private final int spr_u00AC_;
   public final boolean spr_uFE3B_;
   private final int spr_u203B_;
   private final int spr_u00A7_;
   private final int spr_u2046_;
   private final int spr_u2122_;
   private final sprzbg spr_u2021_;
   private final int spr_u2022_;
   private final int spr_u00AE_;
   public static final int spr_u00A9_ = 256;
   private static final int spr_u2019_ = 32;
   private final boolean spr_u00B6_;
   private final int spr_u201C_;
   private final int spr_u2018_;
   private static final int spr_u2020_ = 32;
   private final int spr_u2026_;
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final int spr_u2031_;

   public int spr_u2520__u2242_/* $VF was: spr┠≂ */(byte[] abyte, byte[] abyte1, SecureRandom securerandom) {
      int j = 0;
      this.spr_u251C__u2242_/* $VF was: spr├≂ */(abyte, abyte1, securerandom);

      for (int i = 0; j < this.spr_u203B_; j = i) {
         int k = i + this.spr_u00AC_;
         byte b0 = abyte[i];
         i++;
         abyte1[k] = b0;
      }

      this.spr_u2042_.spr_u2122__u2243_/* $VF was: spr™≃ */(abyte1, abyte, this.spr_u203C_ - 64);
      byte[] abyte3 = new byte[32];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      securerandom.nextBytes(abyte2);
      System.arraycopy(abyte2, 0, abyte1, this.spr_u203C_ - 32, abyte2.length);
      return 0;
   }

   public static void spr_u21AE__u2243_/* $VF was: spr↮≃ */(byte[] abyte, byte[] abyte1, int i, int j, byte k) {
      k = (byte)(-k);

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         int j1 = l;
         byte b0 = (byte)(abyte[l] ^ k & (abyte1[l + i] ^ abyte[l]));
         l++;
         abyte[j1] = b0;
      }
   }

   public int spr_u232D__u2242_/* $VF was: spr⌭≂ */() {
      return 10;
   }

   public int spr_u2507__u2243_/* $VF was: spr┇≃ */() {
      return 32;
   }

   public int spr_u3020__u2242_/* $VF was: spr〠≂ */() {
      return 256;
   }

   public int spr_u224C__u2243_/* $VF was: spr≌≃ */() {
      return 32;
   }

   public int spr_u2510__u2243_/* $VF was: spr┐≃ */() {
      return this.spr_u2026_;
   }

   public int spr_u2533__u2243_/* $VF was: spr┳≃ */() {
      return this.spr_u2046_;
   }

   public spryag spr_u215D__u2242_/* $VF was: spr⅝≂ */() {
      return this.spr_u222E_;
   }

   public int spr_u252C__u2242_/* $VF was: spr┬≂ */() {
      return 32;
   }

   public int spr_u244A__u2243_/* $VF was: spr⑊≃ */() {
      return this.spr_u201D_ / 8;
   }

   public int spr_u2339__u2242_/* $VF was: spr⌹≂ */() {
      return this.spr_u203C_;
   }

   public int spr_u251F__u2242_/* $VF was: spr┟≂ */() {
      return this.spr_u00A7_;
   }

   public int spr_u2527__u2243_/* $VF was: spr┧≃ */() {
      return this.spr_u224B_;
   }

   public int spr_u2518__u2243_/* $VF was: spr┘≃ */() {
      return this.spr_u2031_;
   }

   public int spr_u2522__u2243_/* $VF was: spr┢≃ */() {
      return this.spr_u201C_;
   }

   public static int spr_u2540__u2242_/* $VF was: spr╀≂ */(byte[] abyte, byte[] abyte1, int i) {
      long j = 0L;

      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = abyte[k] ^ abyte1[k];
         k++;
         j |= i1;
      }

      return (int)(-j >>> 63);
   }

   public int spr_u252A__u2242_/* $VF was: spr┪≂ */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      byte[] abyte9 = new byte[this.spr_u224B_];
      byte b0 = 1;
      byte[] abyte3 = abyte9;
      abyte9 = new byte[64];
      byte[] abyte4 = abyte9;
      abyte9 = new byte[64];
      byte[] abyte5 = abyte9;
      byte[] abyte6 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte2, this.spr_u00AC_, abyte2.length);
      int k = 0;
      this.spr_u2510__u2242_/* $VF was: spr┐≂ */(abyte2, abyte1, abyte4);

      for (int i = 0; k < 32; k = i) {
         int l = 32 + i;
         b0 = abyte2[this.spr_u203C_ - 64 + i];
         i++;
         abyte4[l] = b0;
      }

      this.spr_u2042_.spr_u2476__u2243_/* $VF was: spr⑶≃ */(abyte5, abyte4);
      this.spr_u2507__u2242_/* $VF was: spr┇≂ */(abyte4, sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte5, 32, abyte5.length), abyte6, abyte3);
      int j = spr_u2540__u2242_/* $VF was: spr╀≂ */(abyte1, abyte3, this.spr_u224B_);
      this.spr_u2042_.spr_u2122__u2243_/* $VF was: spr™≃ */(abyte5, abyte1, 32);
      spr_u21AE__u2243_/* $VF was: spr↮≃ */(abyte5, abyte2, this.spr_u203C_ - 32, 32, (byte)j);
      byte[] abyte8 = new byte[32];
      boolean flag = true;
      byte[] abyte7 = abyte8;
      this.spr_u2042_.spr_u2122__u2243_/* $VF was: spr™≃ */(abyte7, abyte5, 0);
      System.arraycopy(abyte7, 0, abyte, 0, this.spr_u201D_ / 8);
      return 0;
   }

   public int spr_u2501__u2243_/* $VF was: spr━≃ */(byte[] abyte, byte[] abyte1, byte[] abyte2, SecureRandom securerandom) {
      byte[] abyte7 = new byte[64];
      boolean flag = true;
      byte[] abyte3 = abyte7;
      abyte7 = new byte[64];
      flag = true;
      byte[] abyte4 = abyte7;
      abyte7 = new byte[32];
      flag = true;
      byte[] abyte5 = abyte7;
      securerandom.nextBytes(abyte5);
      this.spr_u2042_.spr_u2122__u2243_/* $VF was: spr™≃ */(abyte5, abyte5, 0);
      System.arraycopy(abyte5, 0, abyte4, 0, 32);
      this.spr_u2042_.spr_u2122__u2243_/* $VF was: spr™≃ */(abyte4, abyte2, 32);
      this.spr_u2042_.spr_u2476__u2243_/* $VF was: spr⑶≃ */(abyte3, abyte4);
      this.spr_u2507__u2242_/* $VF was: spr┇≂ */(abyte4, sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte3, 32, abyte3.length), abyte2, abyte);
      this.spr_u2042_.spr_u2122__u2243_/* $VF was: spr™≃ */(abyte3, abyte, 32);
      byte[] abyte8 = new byte[32];
      boolean flag1 = true;
      byte[] abyte6 = abyte8;
      this.spr_u2042_.spr_u2122__u2243_/* $VF was: spr™≃ */(abyte6, abyte3, 0);
      System.arraycopy(abyte6, 0, abyte1, 0, this.spr_u201D_ / 8);
      return 0;
   }

   public sprfyf(int i, int j, boolean k, boolean l) {
      this.spr_u201D_ = j;
      this.spr_u00B6_ = (boolean)k;
      this.spr_uFE3B_ = (boolean)l;
      this.spr_u201C_ = i;
      boolean flag;
      if (i == 2) {
         flag = (boolean)k;
         this.spr_u00A7_ = 10;
         this.spr_u2046_ = 3;
      } else if (i == 3) {
         flag = (boolean)k;
         this.spr_u00A7_ = 8;
         this.spr_u2046_ = 4;
      } else {
         this.spr_u2046_ = this.spr_u00A7_ = 6;
         flag = (boolean)k;
      }

      if (flag) {
         flag = (boolean)l;
         this.spr_u2042_ = new sprbvf();
      } else {
         this.spr_u2042_ = new sprscg();
         flag = (boolean)l;
      }

      sprfyf sprfyf;
      if (flag) {
         sprfyf = this;
         this.spr_u2022_ = 12;
         this.spr_u2026_ = 64;
      } else {
         sprfyf = this;
         this.spr_u2022_ = 13;
         this.spr_u2026_ = this.spr_u00A7_ * 256 / 8;
      }

      this.spr_u2031_ = this.spr_u2022_ * 256 / 8;
      this.spr_u2122_ = this.spr_u201C_ * this.spr_u2031_;
      this.spr_uFE34_ = 320;
      this.spr_u00AE_ = this.spr_u201C_ * this.spr_uFE34_;
      this.spr_uFEFF__u2014_ = this.spr_u2046_ * 256 / 8;
      this.spr_u203B_ = this.spr_u00AE_ + 32;
      this.spr_u00AC_ = this.spr_u2122_;
      this.spr_u2018_ = this.spr_u203B_;
      this.spr_u203C_ = this.spr_u00AC_ + this.spr_u203B_ + 32 + 32;
      this.spr_u224B_ = this.spr_u00AE_ + this.spr_uFEFF__u2014_;
      this.spr_uFE3C_ = 1 << this.spr_u2022_ - 10 - 1;
      this.spr_u2013_ = 256 - (1 << 10 - this.spr_u2046_ - 1) + (1 << this.spr_u2022_ - 10 - 1);
      this.spr_u222E_ = new spryag(this);
      this.spr_u2021_ = new sprzbg(this);
   }

   public int spr_u2508__u2242_/* $VF was: spr┈≂ */() {
      return this.spr_u2018_;
   }

   public int spr_u258C__u2242_/* $VF was: spr▌≂ */() {
      return this.spr_u2122_;
   }

   private /* synthetic */ void spr_u2507__u2242_(byte[] arg0, byte[] arg1, byte[] arg2, byte[] arg3) {
        int n;
        int n2;
        sprfyf sprfyf2 = this;
        short[][][] sArray = new short[sprfyf2.spr_u201C_][sprfyf2.spr_u201C_][256];
        short[][] sArray2 = new short[this.spr_u201C_][256];
        short[][] sArray3 = new short[this.spr_u201C_][256];
        short[][] sArray4 = new short[this.spr_u201C_][256];
        short[] sArray5 = new short[256];
        short[] sArray6 = new short[256];
        byte[] byArray = sproze.spr_u25A7__u201D_((byte[])arg2, (int)this.spr_u00AE_, (int)arg2.length);
        sprfyf sprfyf3 = this;
        sprfyf3.spr_u2021_.spr_u2023__u2243_(sArray, byArray);
        sprfyf3.spr_u2021_.spr_u250C__u2242_(sArray2, arg1);
        sprfyf3.spr_u2021_.spr_u25D1__u2242_(sArray, sArray2, sArray3, 0);
        int n3 = n2 = 0;
        while (n3 < this.spr_u201C_) {
            int n4 = n = 0;
            while (n4 < 256) {
                int n5 = n++;
                sArray3[n2][n5] = (short)((sArray3[n2][n5] + this.spr_uFE3C_ & 0xFFFF) >>> this.spr_u2022_ - 10);
                n4 = n;
            }
            n3 = ++n2;
        }
        sprfyf sprfyf4 = this;
        sprfyf4.spr_u222E_.spr_u251B__u2243_(arg3, sArray3);
        sprfyf4.spr_u222E_.spr_u257C__u2242_(arg2, sArray4);
        sprfyf4.spr_u2021_.spr_u2440__u2242_(sArray4, sArray2, sArray6);
        sprfyf4.spr_u222E_.spr_u2447__u2242_(arg0, sArray5);
        int n6 = n = 0;
        while (n6 < 256) {
            sArray6[++n] = (short)((sArray6[n] - (sArray5[n] << 9) + this.spr_uFE3C_ & 0xFFFF) >>> 10 - this.spr_u2046_);
            n6 = n;
        }
        this.spr_u222E_.spr_u2533__u2242_(arg3, this.spr_u00AE_, sArray6);
    }

   private void spr_u2510__u2242_(byte[] arg0, byte[] arg1, byte[] arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u201C_;
      short[][] recoveredValue1 = new short[recoveredValue0][256];
      short[][] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u201C_;
      short[][] recoveredValue4 = new short[recoveredValue3][256];
      short[][] recoveredValue5 = recoveredValue4;
      short[] recoveredValue6 = new short[256];
      short[] recoveredValue7 = recoveredValue6;
      short[] recoveredValue8 = new short[256];
      short[] recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.spryag recoveredValue10 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u222E_;
      ((com.spire.presentation.packages.spryag)(recoveredValue10)).spr_u251A__u2243_((byte[])(arg0), (int)(0), (short[][])(recoveredValue2));
      com.spire.presentation.packages.spryag recoveredValue11 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u222E_;
      ((com.spire.presentation.packages.spryag)(recoveredValue11)).spr_u257C__u2242_((byte[])(arg1), (short[][])(recoveredValue5));
      com.spire.presentation.packages.sprzbg recoveredValue12 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u2021_;
      ((com.spire.presentation.packages.sprzbg)(recoveredValue12)).spr_u2440__u2242_((short[][])(recoveredValue5), (short[][])(recoveredValue2), (short[])(recoveredValue7));
      com.spire.presentation.packages.spryag recoveredValue13 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u222E_;
      int recoveredValue14 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u00AE_;
      ((com.spire.presentation.packages.spryag)(recoveredValue13)).spr_u258F__u2242_((byte[])(arg1), (int)(recoveredValue14), (short[])(recoveredValue9));
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (int)(0);
      looprecoveredValue18: while (true) {
         if (recoveredValue17 >= 256) {
            com.spire.presentation.packages.spryag recoveredValue19 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u222E_;
            ((com.spire.presentation.packages.spryag)(recoveredValue19)).spr_u2156__u2242_((byte[])(arg2), (short[])(recoveredValue7));
            return;
         } else {
            short recoveredValue20 = recoveredValue7[recoveredValue16];
            int recoveredValue21 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u2013_;
            int recoveredValue22 = (recoveredValue20 + recoveredValue21);
            short recoveredValue23 = recoveredValue9[recoveredValue16];
            int recoveredValue24 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u2046_;
            int recoveredValue25 = (10 - recoveredValue24);
            int recoveredValue26 = (recoveredValue23 << recoveredValue25);
            int recoveredValue27 = (recoveredValue22 - recoveredValue26);
            int recoveredValue28 = (recoveredValue27 & 65535);
            int recoveredValue29 = (recoveredValue28 >> 9);
            short recoveredValue30 = (short)(recoveredValue29);
            int recoveredValue31 = recoveredValue16 + (1);
            recoveredValue7[recoveredValue16] = recoveredValue30;
            int recoveredValue32 = (int)(recoveredValue31);
            int recoveredValue33 = (int)(recoveredValue31);
            recoveredValue16 = recoveredValue32;
            recoveredValue17 = recoveredValue33;
            continue looprecoveredValue18;
         }
      }
   }

   private void spr_u251C__u2242_(byte[] arg0, byte[] arg1, java.security.SecureRandom arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u201C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u201C_;
      short[][][] recoveredValue2 = new short[recoveredValue0][recoveredValue1][256];
      short[][][] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u201C_;
      short[][] recoveredValue5 = new short[recoveredValue4][256];
      short[][] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u201C_;
      short[][] recoveredValue8 = new short[recoveredValue7][256];
      short[][] recoveredValue9 = recoveredValue8;
      byte[] recoveredValue10 = new byte[32];
      byte[] recoveredValue11 = recoveredValue10;
      byte[] recoveredValue12 = new byte[32];
      byte[] recoveredValue13 = recoveredValue12;
      ((java.security.SecureRandom)(arg2)).nextBytes((byte[])(recoveredValue11));
      com.spire.presentation.packages.sprxzf recoveredValue14 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u2042_;
      ((com.spire.presentation.packages.sprxzf)(recoveredValue14)).spr_u2532__u2243_((byte[])(recoveredValue11), (byte[])(recoveredValue11), (int)(32), (int)(32));
      ((java.security.SecureRandom)(arg2)).nextBytes((byte[])(recoveredValue13));
      com.spire.presentation.packages.sprzbg recoveredValue15 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u2021_;
      ((com.spire.presentation.packages.sprzbg)(recoveredValue15)).spr_u2023__u2243_((short[][][])(recoveredValue3), (byte[])(recoveredValue11));
      com.spire.presentation.packages.sprzbg recoveredValue16 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u2021_;
      ((com.spire.presentation.packages.sprzbg)(recoveredValue16)).spr_u250C__u2242_((short[][])(recoveredValue6), (byte[])(recoveredValue13));
      com.spire.presentation.packages.sprzbg recoveredValue17 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u2021_;
      ((com.spire.presentation.packages.sprzbg)(recoveredValue17)).spr_u25D1__u2242_((short[][][])(recoveredValue3), (short[][])(recoveredValue6), (short[][])(recoveredValue9), (int)(1));
      int recoveredValue18 = 0;
      int recoveredValue19 = (int)(recoveredValue18);
      int recoveredValue20 = (int)(0);
      looprecoveredValue21: while (true) {
         int recoveredValue22 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u201C_;
         if (recoveredValue20 >= recoveredValue22) {
            com.spire.presentation.packages.spryag recoveredValue23 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u222E_;
            ((com.spire.presentation.packages.spryag)(recoveredValue23)).spr_u2517__u2242_((byte[])(arg1), (short[][])(recoveredValue6));
            com.spire.presentation.packages.spryag recoveredValue24 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u222E_;
            ((com.spire.presentation.packages.spryag)(recoveredValue24)).spr_u251B__u2243_((byte[])(arg0), (short[][])(recoveredValue9));
            int recoveredValue25 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u00AE_;
            int recoveredValue26 = recoveredValue11.length;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue11), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue25), (int)(recoveredValue26));
            return;
         } else {
            int recoveredValue27 = 0;
            int recoveredValue28 = (int)(recoveredValue27);
            int recoveredValue29 = (int)(0);
            looprecoveredValue30: while (true) {
               if (recoveredValue29 >= 256) {
                  int recoveredValue31 = recoveredValue19 + (1);
                  int recoveredValue32 = (int)(recoveredValue31);
                  int recoveredValue33 = (int)(recoveredValue31);
                  recoveredValue19 = recoveredValue32;
                  recoveredValue20 = recoveredValue33;
                  continue looprecoveredValue21;
               } else {
                  short[] recoveredValue34 = recoveredValue9[recoveredValue19];
                  short[] recoveredValue35 = recoveredValue9[recoveredValue19];
                  short recoveredValue36 = recoveredValue35[recoveredValue28];
                  int recoveredValue37 = ((com.spire.presentation.packages.sprfyf)(this)).spr_uFE3C_;
                  int recoveredValue38 = (recoveredValue36 + recoveredValue37);
                  int recoveredValue39 = (recoveredValue38 & 65535);
                  int recoveredValue40 = ((com.spire.presentation.packages.sprfyf)(this)).spr_u2022_;
                  int recoveredValue41 = (recoveredValue40 - 10);
                  int recoveredValue42 = (recoveredValue39 >>> recoveredValue41);
                  short recoveredValue43 = (short)(recoveredValue42);
                  int recoveredValue44 = recoveredValue28 + (1);
                  recoveredValue34[recoveredValue28] = recoveredValue43;
                  int recoveredValue45 = (int)(recoveredValue44);
                  int recoveredValue46 = (int)(recoveredValue44);
                  recoveredValue28 = recoveredValue45;
                  recoveredValue29 = recoveredValue46;
                  continue looprecoveredValue30;
               }
            }
         }
      }
   }
}
