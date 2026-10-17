package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfl;
import com.spire.presentation.packages.sprnyq;
import com.spire.presentation.packages.sprtte;
import com.spire.presentation.packages.spruue;
import java.io.IOException;
import java.io.OutputStream;

public class sprive extends OutputStream implements sprfl {
   private int spr_u21AE_;
   public int spr_u2247_;
   public int spr_u222D_;
   private int spr_u21A1_;
   public static final int spr_u2328_ = 15;
   public static final int spr_u232E_ = 0;
   private char[] spr_u222B_;
   public static final int spr_u21C6_ = 10;
   private int[] spr_u06E9_;
   private boolean[] spr_u233A_;
   private int spr_u222C_;
   private boolean spr_u2326_;
   private int spr_u2243_;
   private short[] spr_u2327_;
   public int spr_u232B_;
   private char[] spr_u2339_;
   private char[] spr_u21A0_;
   public boolean spr_u233B_;
   public int spr_u224C_;
   private char[] spr_u232D_;
   public static final int spr_u222E_ = -2097153;
   private int[] spr_u232C_;
   private int spr_u224B_;
   public static final int spr_uFE34_ = 2097152;
   public sprtte spr_u2042_ = new sprtte();
   public static final int spr_u2030_ = 20;
   private int spr_uFE3C_;
   private int[] spr_u2023_;
   public boolean spr_u2013_;
   private int spr_uFEFF__u2014_;
   public static final int spr_u00AC_ = 1000;
   private char[] spr_uFE3B_;
   public int spr_u203B_;
   private int spr_u00A7_;
   public int spr_u2046_;
   private boolean spr_u2122_;
   private int spr_u2021_;
   private int spr_u2022_;
   private int[] spr_u2018_;
   private int[] spr_u2020_;
   private OutputStream spr_u2026_;
   private int spr_u203C_;

   @Override
   public void flush() throws IOException {
      super.flush();
      this.spr_u2026_.flush();
   }

   @Override
   public void finalize() throws Throwable {
      this.close();
      super.finalize();
   }

   public static void spr_u2327__u222B_/* $VF was: spr⌧∫ */(char[] achar, int[] aint, int i, int j) {
      int[] aint5 = new int[260];
      int k7 = 1;
      int[] aint1 = aint5;
      aint5 = new int[516];
      k7 = 1;
      int[] aint2 = aint5;
      aint5 = new int[516];
      k7 = 1;
      int[] aint3 = aint5;

      int k1;
      for (int j5 = k1 = 0; j5 < i; j5 = k1) {
         int j7 = k1 + 1;
         k7 = (aint[k1] == 0 ? 1 : aint[k1]) << 8;
         k1++;
         aint2[j7] = k7;
      }

      while (true) {
         int k = i;
         int l = 0;
         int k5 = 1;
         aint3[aint2[aint1[0] = 0] = 0] = -2;

         for (int i3 = 1; k5 <= i; k5 = i3) {
            aint5 = aint2;
            l++;
            aint3[i3] = -1;
            aint1[l] = i3;
            int j2 = l;

            int k2;
            for (k2 = aint1[l]; aint5[k2] < aint2[aint1[j2 >> 1]]; j2 >>= 1) {
               aint5 = aint2;
               aint1[j2] = aint1[j2 >> 1];
            }

            i3++;
            aint1[j2] = k2;
         }

         if (l >= 260) {
            spr_u222E__u222B_/* $VF was: spr∮∫ */();
         }

         for (int l5 = l; l5 > 1; l5 = l) {
            int i1 = aint1[1];
            int l7 = aint1[l];
            l--;
            aint1[1] = l7;
            int k3 = 0;
            int j4 = 0;
            int l2 = 0;
            k3 = 1;
            l2 = aint1[1];
            int i6 = k3;

            label103: {
               while ((j4 = i6 << 1) <= l) {
                  if (j4 < l && aint2[aint1[j4 + 1]] < aint2[aint1[j4]]) {
                     j4++;
                  }

                  if (aint2[l2] < aint2[aint1[j4]]) {
                     aint5 = aint1;
                     break label103;
                  }

                  aint1[k3] = aint1[j4];
                  i6 = k3 = j4;
               }

               aint5 = aint1;
            }

            aint5[k3] = l2;
            int j1 = aint1[1];
            l7 = aint1[l];
            l--;
            aint1[1] = l7;
            int l3 = 0;
            int k4 = 0;
            int i5 = 0;
            l3 = 1;
            i5 = aint1[1];
            int j6 = l3;

            label114: {
               while ((k4 = j6 << 1) <= l) {
                  if (k4 < l && aint2[aint1[k4 + 1]] < aint2[aint1[k4]]) {
                     k4++;
                  }

                  if (aint2[i5] < aint2[aint1[k4]]) {
                     aint5 = aint1;
                     break label114;
                  }

                  aint1[l3] = aint1[k4];
                  j6 = l3 = k4;
               }

               aint5 = aint1;
            }

            k++;
            aint5[l3] = i5;
            aint3[i1] = aint3[j1] = k;
            aint2[k] = (aint2[i1] & -256) + (aint2[j1] & -256) | 1 + ((aint2[i1] & 0xFF) > (aint2[j1] & 0xFF) ? aint2[i1] & 0xFF : aint2[j1] & 0xFF);
            aint5 = aint2;
            l++;
            aint3[k] = -1;
            aint1[l] = k;
            int i4 = 0;
            int l4 = 0;
            i4 = l;

            for (l4 = aint1[l]; aint5[l4] < aint2[aint1[i4 >> 1]]; i4 >>= 1) {
               aint5 = aint2;
               aint1[i4] = aint1[i4 >> 1];
            }

            aint1[i4] = l4;
         }

         if (k >= 516) {
            spr_u222E__u222B_/* $VF was: spr∮∫ */();
         }

         boolean flag = false;

         for (int k6 = k1 = 1; k6 <= i; k6 = ++k1) {
            int l1 = 0;
            int i2 = k1;

            for (int[] aint4 = aint3; aint4[i2] >= 0; i2 = aint3[i2]) {
               aint4 = aint3;
               l1++;
            }

            achar[k1 - 1] = (char)l1;
            if (l1 > j) {
               flag = true;
            }
         }

         if (!flag) {
            return;
         }

         for (int l6 = k1 = 1; l6 < i; l6 = k1) {
            int j3 = aint2[k1] >> 8;
            j3 = 1 + j3 / 2;
            int i7 = k1;
            k7 = j3 << 8;
            k1++;
            aint2[i7] = k7;
         }
      }
   }

   @Override
   public void write(int i) throws IOException {
      int j = (256 + i) % 256;
      if (this.spr_u21A1_ != -1) {
         if (this.spr_u21A1_ != j) {
            this.spr_u252E__u222B_/* $VF was: spr┮∫ */();
            this.spr_u00A7_ = 1;
            this.spr_u21A1_ = j;
            return;
         }

         this.spr_u00A7_++;
         if (this.spr_u00A7_ > 254) {
            this.spr_u252E__u222B_/* $VF was: spr┮∫ */();
            this.spr_u21A1_ = -1;
            this.spr_u00A7_ = 0;
            return;
         }
      } else {
         this.spr_u21A1_ = j;
         this.spr_u00A7_++;
      }
   }

   public sprive(OutputStream outputstream) throws IOException {
      this(outputstream, 9);
   }

   public void spr_u2547__uFE34_/* $VF was: spr╇︴ */() throws IOException {
      if (!this.spr_u2122_) {
         if (this.spr_u00A7_ > 0) {
            this.spr_u252E__u222B_/* $VF was: spr┮∫ */();
         }

         this.spr_u21A1_ = -1;
         this.spr_u2120__u222B_/* $VF was: spr℠∫ */();
         this.spr_u2556__u222B_/* $VF was: spr╖∫ */();
         this.spr_u2122_ = true;
         this.flush();
      }
   }

   public sprive(OutputStream outputstream, int i) throws IOException {
      boolean[] aboolean = new boolean[256];
      boolean flag5 = true;
      this.spr_u233A_ = aboolean;
      char[] achar3 = new char[256];
      boolean flag4 = true;
      this.spr_u2339_ = achar3;
      char[] achar2 = new char[256];
      boolean flag3 = true;
      this.spr_u21A0_ = achar2;
      char[] achar1 = new char[18002];
      boolean flag2 = true;
      this.spr_u232D_ = achar1;
      char[] achar = new char[18002];
      boolean flag1 = true;
      this.spr_uFE3B_ = achar;
      int[] aint = new int[258];
      boolean flag = true;
      this.spr_u2018_ = aint;
      this.spr_u21A1_ = -1;
      this.spr_u00A7_ = 0;
      this.spr_u2013_ = false;
      this.spr_u06E9_ = new int[]{1, 4, 13, 40, 121, 364, 1093, 3280, 9841, 29524, 88573, 265720, 797161, 2391484};
      this.spr_u222B_ = null;
      this.spr_u2020_ = null;
      this.spr_u2023_ = null;
      this.spr_u232C_ = null;
      outputstream.write(66);
      outputstream.write(90);
      this.spr_u2550__u21C6_/* $VF was: spr═⇆ */(outputstream);
      this.spr_u2022_ = 50;
      if (i > 9) {
         i = 9;
      }

      if (i < 1) {
         i = 1;
      }

      this.spr_u232B_ = i;
      this.spr_u2013__u222C_/* $VF was: spr–∬ */();
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
      this.spr_u2326__u222B_/* $VF was: spr⌦∫ */();
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_u2013_) {
         this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
         this.spr_u2013_ = true;
         super.close();
         this.spr_u2026_.close();
      }
   }

   private void spr_u252E__u222B_() throws IOException {
      if (this.spr_u224C_ >= this.spr_u222C_) {
         this.spr_u2120__u222B_();
         this.spr_u2326__u222B_();
         this.spr_u252E__u222B_();
      } else {
         int var10000 = 0;
         this.spr_u233A_[this.spr_u21A1_] = true;

         for(int var1 = 0; var10000 < this.spr_u00A7_; var10000 = var1) {
            ++var1;
            this.spr_u2042_.spr_uFEFF__u2014__u222B_((char)this.spr_u21A1_);
         }

         switch (this.spr_u00A7_) {
            case 1:

               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)this.spr_u21A1_;
               return;
            case 2:
               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)this.spr_u21A1_;
               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)this.spr_u21A1_;
               return;
            case 3:
               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)this.spr_u21A1_;
               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)this.spr_u21A1_;
               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)this.spr_u21A1_;
               return;
            default:
               this.spr_u233A_[this.spr_u00A7_ - 4] = true;
               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)this.spr_u21A1_;
               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)this.spr_u21A1_;
               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)this.spr_u21A1_;
               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)this.spr_u21A1_;
               ++this.spr_u224C_;
               this.spr_u222B_[this.spr_u224C_ + 1] = (char)(this.spr_u00A7_ - 4);
         }
      }
   }

   private void spr_u2120__u222B_() throws java.io.IOException {
      com.spire.presentation.packages.sprtte recoveredValue0 = this.spr_u2042_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprtte)(recoveredValue0)).spr_u250E__u222B_();
      this.spr_u203C_ = recoveredValue1;
      int recoveredValue2 = this.spr_uFEFF__u2014_;
      int recoveredValue3 = (recoveredValue2 << 1);
      int recoveredValue4 = this.spr_uFEFF__u2014_;
      int recoveredValue5 = (recoveredValue4 >>> 31);
      int recoveredValue6 = (recoveredValue3 | recoveredValue5);
      this.spr_uFEFF__u2014_ = recoveredValue6;
      int recoveredValue7 = this.spr_uFEFF__u2014_;
      int recoveredValue8 = this.spr_u203C_;
      int recoveredValue9 = (recoveredValue7 ^ recoveredValue8);
      this.spr_uFEFF__u2014_ = recoveredValue9;
      this.spr_u2447__u222B_();
      this.spr_u2243__u222B_((int)(49));
      this.spr_u2243__u222B_((int)(65));
      this.spr_u2243__u222B_((int)(89));
      this.spr_u2243__u222B_((int)(38));
      this.spr_u2243__u222B_((int)(83));
      this.spr_u2243__u222B_((int)(89));
      int recoveredValue10 = this.spr_u203C_;
      this.spr_u00A7__u222B_((int)(recoveredValue10));
      boolean recoveredValue11 = this.spr_u233B_;
      if ((recoveredValue11 ? 1 : 0) == 0) {
         this.spr_u2109__u21C6_((int)(1), (int)(0));
         this.spr_u232E__u222B_();
         return;
      } else {
         this.spr_u2109__u21C6_((int)(1), (int)(1));
         int recoveredValue12 = this.spr_uFE3C_;
         int recoveredValue13 = (recoveredValue12 + 1);
         this.spr_uFE3C_ = recoveredValue13;
         this.spr_u232E__u222B_();
         return;
      }
   }

   private /* synthetic */ void spr_u2326__u222B_() {
        int n;
        this.spr_u2042_.spr_u2328__u222B_();
        this.spr_u224C_ = -1;
        int n2 = n = 0;
        while (n2 < 256) {
            this.spr_u233A_[n++] = false;
            n2 = n;
        }
        this.spr_u222C_ = 100000 * this.spr_u232B_ - 20;
    }

   private /* synthetic */ void spr_u2243__u222B_(int arg0) throws IOException {
        this.spr_u2109__u21C6_(8, arg0);
    }

   private /* synthetic */ void spr_u2109__u21C6_(int arg0, int arg1) throws IOException {
        sprive sprive2 = this;
        while (true) {
            if (sprive2.spr_u203B_ < 8) {
                sprive sprive3 = this;
                sprive3.spr_u2046_ |= arg1 << 32 - this.spr_u203B_ - arg0;
                sprive3.spr_u203B_ += arg0;
                return;
            }
            int n = this.spr_u2046_ >> 24;
            this.spr_u2026_.write(n);
            this.spr_u2046_ <<= 8;
            sprive sprive4 = this;
            sprive2 = sprive4;
            sprive4.spr_u203B_ -= 8;
            ++sprive4.spr_u2247_;
        }
    }

   private void spr_u2550__u21C6_(java.io.OutputStream arg0) {
      this.spr_u2026_ = arg0;
      this.spr_u203B_ = 0;
      this.spr_u2046_ = 0;
      this.spr_u2247_ = 0;
      return;
   }

   private void spr_u232E__u222B_() throws java.io.IOException {
      int recoveredValue0 = this.spr_u222D_;
      this.spr_u250B__u222B_((int)(24), (int)(recoveredValue0));
      this.spr_u2551__u222B_();
      this.spr_u25A9__u222B_();
      return;
   }

   private void spr_u2556__u222B_() throws java.io.IOException {
      this.spr_u2243__u222B_((int)(23));
      this.spr_u2243__u222B_((int)(114));
      this.spr_u2243__u222B_((int)(69));
      this.spr_u2243__u222B_((int)(56));
      this.spr_u2243__u222B_((int)(80));
      this.spr_u2243__u222B_((int)(144));
      int recoveredValue6 = this.spr_uFEFF__u2014_;
      this.spr_u00A7__u222B_((int)(recoveredValue6));
      this.spr_u232B__u222B_();
      return;
   }

   private void spr_u250B__u222B_(int arg0, int arg1) throws java.io.IOException {
      this.spr_u2109__u21C6_((int)(arg0), (int)(arg1));
      return;
   }

   private void spr_u250A__u2018_() throws java.io.IOException {
      this.spr_u2247_ = 0;
      this.spr_uFE3C_ = 0;
      this.spr_u2243__u222B_((int)(104));
      int recoveredValue3 = this.spr_u232B_;
      int recoveredValue4 = (48 + recoveredValue3);
      this.spr_u2243__u222B_((int)(recoveredValue4));
      this.spr_uFEFF__u2014_ = 0;
      return;
   }

   private void spr_u00A7__u222B_(int arg0) throws java.io.IOException {
      int recoveredValue0 = (arg0 >> 24);
      int recoveredValue1 = (recoveredValue0 & 255);
      this.spr_u2109__u21C6_((int)(8), (int)(recoveredValue1));
      int recoveredValue3 = (arg0 >> 16);
      int recoveredValue4 = (recoveredValue3 & 255);
      this.spr_u2109__u21C6_((int)(8), (int)(recoveredValue4));
      int recoveredValue6 = (arg0 >> 8);
      int recoveredValue7 = (recoveredValue6 & 255);
      this.spr_u2109__u21C6_((int)(8), (int)(recoveredValue7));
      int recoveredValue9 = (arg0 & 255);
      this.spr_u2109__u21C6_((int)(8), (int)(recoveredValue9));
      return;
   }

   private void spr_u2013__u222C_() {
      int recoveredValue0 = this.spr_u232B_;
      int recoveredValue1 = (100000 * recoveredValue0);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (recoveredValue2 + 1);
      int recoveredValue4 = (recoveredValue3 + 20);
      char[] recoveredValue5 = new char[recoveredValue4];
      this.spr_u222B_ = recoveredValue5;
      int recoveredValue6 = (recoveredValue2 + 20);
      int[] recoveredValue7 = new int[recoveredValue6];
      this.spr_u2020_ = recoveredValue7;
      int[] recoveredValue8 = new int[recoveredValue2];
      this.spr_u2023_ = recoveredValue8;
      int[] recoveredValue9 = new int[65537];
      this.spr_u232C_ = recoveredValue9;
      char[] recoveredValue10 = this.spr_u222B_;
      if (recoveredValue10 == null) {
         int recoveredValue11 = (2 * recoveredValue2);
         short[] recoveredValue12 = new short[recoveredValue11];
         this.spr_u2327_ = recoveredValue12;
         return;
      } else {
         int[] recoveredValue13 = this.spr_u2020_;
         if (recoveredValue13 == null) {
            int recoveredValue14 = (2 * recoveredValue2);
            short[] recoveredValue15 = new short[recoveredValue14];
            this.spr_u2327_ = recoveredValue15;
            return;
         } else {
            int[] recoveredValue16 = this.spr_u2023_;
            if (recoveredValue16 == null) {
               int recoveredValue17 = (2 * recoveredValue2);
               short[] recoveredValue18 = new short[recoveredValue17];
               this.spr_u2327_ = recoveredValue18;
               return;
            } else {
               int[] recoveredValue19 = this.spr_u232C_;
               if (recoveredValue19 != null) {
                  int recoveredValue20 = (2 * recoveredValue2);
                  short[] recoveredValue21 = new short[recoveredValue20];
                  this.spr_u2327_ = recoveredValue21;
                  return;
               } else {
                  int recoveredValue22 = (2 * recoveredValue2);
                  short[] recoveredValue23 = new short[recoveredValue22];
                  this.spr_u2327_ = recoveredValue23;
                  return;
               }
            }
         }
      }
   }

   private static void spr_u222E__u222B_() {
      java.io.PrintStream recoveredValue0 = java.lang.System.out;
      java.lang.String recoveredValue1 = "\t^\u0017V\u001a";
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprnyq.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
      ((java.io.PrintStream)(recoveredValue0)).println((java.lang.String)(recoveredValue2));
      return;
   }

   private void spr_u2447__u222B_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprive)(this)).spr_u2022_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
      int recoveredValue2 = (recoveredValue0 * recoveredValue1);
      ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_ = recoveredValue2;
      ((com.spire.presentation.packages.sprive)(this)).spr_u224B_ = 0;
      ((com.spire.presentation.packages.sprive)(this)).spr_u233B_ = ((0 & 1) != 0);
      ((com.spire.presentation.packages.sprive)(this)).spr_u2326_ = ((1 & 1) != 0);
      this.spr_u2247__u222B_();
      int recoveredValue3 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
      if (recoveredValue3 <= recoveredValue4) {
         ((com.spire.presentation.packages.sprive)(this)).spr_u222D_ = -1;
         int recoveredValue5 = 0;
         int recoveredValue6 = (int)(recoveredValue5);
         int recoveredValue7 = (int)(0);
         looprecoveredValue8: while (true) {
            int recoveredValue9 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
            if (recoveredValue7 > recoveredValue9) {
               int recoveredValue10 = ((com.spire.presentation.packages.sprive)(this)).spr_u222D_;
               if (recoveredValue10 != -1) {
                  return;
               } else {
                  com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                  return;
               }
            } else {
               int[] recoveredValue11 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
               int recoveredValue12 = recoveredValue11[recoveredValue6];
               if (recoveredValue12 != 0) {
                  int recoveredValue13 = recoveredValue6 + (1);
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(recoveredValue13);
                  recoveredValue6 = recoveredValue14;
                  recoveredValue7 = recoveredValue15;
                  continue looprecoveredValue8;
               } else {
                  ((com.spire.presentation.packages.sprive)(this)).spr_u222D_ = recoveredValue6;
                  int recoveredValue16 = ((com.spire.presentation.packages.sprive)(this)).spr_u222D_;
                  if (recoveredValue16 != -1) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                     return;
                  }
               }
            }
         }
      } else {
         boolean recoveredValue17 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
         if ((recoveredValue17 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprive)(this)).spr_u222D_ = -1;
            int recoveredValue18 = 0;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(0);
            looprecoveredValue21: while (true) {
               int recoveredValue22 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
               if (recoveredValue20 > recoveredValue22) {
                  int recoveredValue23 = ((com.spire.presentation.packages.sprive)(this)).spr_u222D_;
                  if (recoveredValue23 != -1) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                     return;
                  }
               } else {
                  int[] recoveredValue24 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                  int recoveredValue25 = recoveredValue24[recoveredValue19];
                  if (recoveredValue25 != 0) {
                     int recoveredValue26 = recoveredValue19 + (1);
                     int recoveredValue27 = (int)(recoveredValue26);
                     int recoveredValue28 = (int)(recoveredValue26);
                     recoveredValue19 = recoveredValue27;
                     recoveredValue20 = recoveredValue28;
                     continue looprecoveredValue21;
                  } else {
                     ((com.spire.presentation.packages.sprive)(this)).spr_u222D_ = recoveredValue19;
                     int recoveredValue29 = ((com.spire.presentation.packages.sprive)(this)).spr_u222D_;
                     if (recoveredValue29 != -1) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                        return;
                     }
                  }
               }
            }
         } else {
            this.spr_u2155__u21C6_();
            ((com.spire.presentation.packages.sprive)(this)).spr_u224B_ = 0;
            ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_ = 0;
            ((com.spire.presentation.packages.sprive)(this)).spr_u233B_ = ((1 & 1) != 0);
            ((com.spire.presentation.packages.sprive)(this)).spr_u2326_ = ((0 & 1) != 0);
            this.spr_u2247__u222B_();
            ((com.spire.presentation.packages.sprive)(this)).spr_u222D_ = -1;
            int recoveredValue30 = 0;
            int recoveredValue31 = (int)(recoveredValue30);
            int recoveredValue32 = (int)(0);
            looprecoveredValue33: while (true) {
               int recoveredValue34 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
               if (recoveredValue32 > recoveredValue34) {
                  int recoveredValue35 = ((com.spire.presentation.packages.sprive)(this)).spr_u222D_;
                  if (recoveredValue35 != -1) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                     return;
                  }
               } else {
                  int[] recoveredValue36 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                  int recoveredValue37 = recoveredValue36[recoveredValue31];
                  if (recoveredValue37 != 0) {
                     int recoveredValue38 = recoveredValue31 + (1);
                     int recoveredValue39 = (int)(recoveredValue38);
                     int recoveredValue40 = (int)(recoveredValue38);
                     recoveredValue31 = recoveredValue39;
                     recoveredValue32 = recoveredValue40;
                     continue looprecoveredValue33;
                  } else {
                     ((com.spire.presentation.packages.sprive)(this)).spr_u222D_ = recoveredValue31;
                     int recoveredValue41 = ((com.spire.presentation.packages.sprive)(this)).spr_u222D_;
                     if (recoveredValue41 != -1) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2155__u21C6_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 256) {
            int recoveredValue6 = 0;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(recoveredValue0);
            int recoveredValue9 = (int)(recoveredValue1);
            int recoveredValue10 = (int)(0);
            looprecoveredValue11: while (true) {
               int recoveredValue12 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
               if (recoveredValue10 > recoveredValue12) {
                  return;
               } else {
                  if (recoveredValue8 != 0) {
                     int recoveredValue13 = recoveredValue8 + (-1);
                     char[] recoveredValue14 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                     int recoveredValue15 = (recoveredValue7 + 1);
                     char recoveredValue16 = recoveredValue14[recoveredValue15];
                     if (recoveredValue13 != 1) {
                        int recoveredValue17 = (recoveredValue16 ^ 0);
                        char recoveredValue18 = (char)(recoveredValue17);
                        recoveredValue14[recoveredValue15] = recoveredValue18;
                        char[] recoveredValue19 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                        int recoveredValue20 = (recoveredValue7 + 1);
                        char recoveredValue21 = recoveredValue19[recoveredValue20];
                        int recoveredValue22 = (recoveredValue21 & 255);
                        char recoveredValue23 = (char)(recoveredValue22);
                        recoveredValue19[recoveredValue20] = recoveredValue23;
                        boolean[] recoveredValue24 = ((com.spire.presentation.packages.sprive)(this)).spr_u233A_;
                        char[] recoveredValue25 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                        int recoveredValue26 = (recoveredValue7 + 1);
                        char recoveredValue27 = recoveredValue25[recoveredValue26];
                        int recoveredValue28 = recoveredValue7 + (1);
                        recoveredValue24[recoveredValue27] = ((1 & 1) != 0);
                        int recoveredValue29 = (int)(recoveredValue28);
                        int recoveredValue30 = (int)(recoveredValue13);
                        int recoveredValue31 = (int)(recoveredValue9);
                        int recoveredValue32 = (int)(recoveredValue28);
                        recoveredValue7 = recoveredValue29;
                        recoveredValue8 = recoveredValue30;
                        recoveredValue9 = recoveredValue31;
                        recoveredValue10 = recoveredValue32;
                        continue looprecoveredValue11;
                     } else {
                        int recoveredValue33 = (recoveredValue16 ^ 1);
                        char recoveredValue34 = (char)(recoveredValue33);
                        recoveredValue14[recoveredValue15] = recoveredValue34;
                        char[] recoveredValue35 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                        int recoveredValue36 = (recoveredValue7 + 1);
                        char recoveredValue37 = recoveredValue35[recoveredValue36];
                        int recoveredValue38 = (recoveredValue37 & 255);
                        char recoveredValue39 = (char)(recoveredValue38);
                        recoveredValue35[recoveredValue36] = recoveredValue39;
                        boolean[] recoveredValue40 = ((com.spire.presentation.packages.sprive)(this)).spr_u233A_;
                        char[] recoveredValue41 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                        int recoveredValue42 = (recoveredValue7 + 1);
                        char recoveredValue43 = recoveredValue41[recoveredValue42];
                        int recoveredValue44 = recoveredValue7 + (1);
                        recoveredValue40[recoveredValue43] = ((1 & 1) != 0);
                        int recoveredValue45 = (int)(recoveredValue44);
                        int recoveredValue46 = (int)(recoveredValue13);
                        int recoveredValue47 = (int)(recoveredValue9);
                        int recoveredValue48 = (int)(recoveredValue44);
                        recoveredValue7 = recoveredValue45;
                        recoveredValue8 = recoveredValue46;
                        recoveredValue9 = recoveredValue47;
                        recoveredValue10 = recoveredValue48;
                        continue looprecoveredValue11;
                     }
                  } else {
                     int[] recoveredValue49 = com.spire.presentation.packages.sprfl.spr_u203C_;
                     int recoveredValue50 = recoveredValue9 + (1);
                     int recoveredValue51 = recoveredValue49[recoveredValue9];
                     char recoveredValue52 = (char)(recoveredValue51);
                     char recoveredValue53 = recoveredValue52;
                     if (recoveredValue50 != 512) {
                        int recoveredValue54 = recoveredValue53 + (-1);
                        char[] recoveredValue55 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                        int recoveredValue56 = (recoveredValue7 + 1);
                        char recoveredValue57 = recoveredValue55[recoveredValue56];
                        if (recoveredValue54 != 1) {
                           int recoveredValue58 = (recoveredValue57 ^ 0);
                           char recoveredValue59 = (char)(recoveredValue58);
                           recoveredValue55[recoveredValue56] = recoveredValue59;
                           char[] recoveredValue60 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int recoveredValue61 = (recoveredValue7 + 1);
                           char recoveredValue62 = recoveredValue60[recoveredValue61];
                           int recoveredValue63 = (recoveredValue62 & 255);
                           char recoveredValue64 = (char)(recoveredValue63);
                           recoveredValue60[recoveredValue61] = recoveredValue64;
                           boolean[] recoveredValue65 = ((com.spire.presentation.packages.sprive)(this)).spr_u233A_;
                           char[] recoveredValue66 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int recoveredValue67 = (recoveredValue7 + 1);
                           char recoveredValue68 = recoveredValue66[recoveredValue67];
                           int recoveredValue69 = recoveredValue7 + (1);
                           recoveredValue65[recoveredValue68] = ((1 & 1) != 0);
                           int recoveredValue70 = (int)(recoveredValue69);
                           int recoveredValue71 = (int)(recoveredValue54);
                           int recoveredValue72 = (int)(recoveredValue50);
                           int recoveredValue73 = (int)(recoveredValue69);
                           recoveredValue7 = recoveredValue70;
                           recoveredValue8 = recoveredValue71;
                           recoveredValue9 = recoveredValue72;
                           recoveredValue10 = recoveredValue73;
                           continue looprecoveredValue11;
                        } else {
                           int recoveredValue74 = (recoveredValue57 ^ 1);
                           char recoveredValue75 = (char)(recoveredValue74);
                           recoveredValue55[recoveredValue56] = recoveredValue75;
                           char[] recoveredValue76 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int recoveredValue77 = (recoveredValue7 + 1);
                           char recoveredValue78 = recoveredValue76[recoveredValue77];
                           int recoveredValue79 = (recoveredValue78 & 255);
                           char recoveredValue80 = (char)(recoveredValue79);
                           recoveredValue76[recoveredValue77] = recoveredValue80;
                           boolean[] recoveredValue81 = ((com.spire.presentation.packages.sprive)(this)).spr_u233A_;
                           char[] recoveredValue82 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int recoveredValue83 = (recoveredValue7 + 1);
                           char recoveredValue84 = recoveredValue82[recoveredValue83];
                           int recoveredValue85 = recoveredValue7 + (1);
                           recoveredValue81[recoveredValue84] = ((1 & 1) != 0);
                           int recoveredValue86 = (int)(recoveredValue85);
                           int recoveredValue87 = (int)(recoveredValue54);
                           int recoveredValue88 = (int)(recoveredValue50);
                           int recoveredValue89 = (int)(recoveredValue85);
                           recoveredValue7 = recoveredValue86;
                           recoveredValue8 = recoveredValue87;
                           recoveredValue9 = recoveredValue88;
                           recoveredValue10 = recoveredValue89;
                           continue looprecoveredValue11;
                        }
                     } else {
                        int recoveredValue90 = 0;
                        int recoveredValue91 = recoveredValue53 + (-1);
                        char[] recoveredValue92 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                        int recoveredValue93 = (recoveredValue7 + 1);
                        char recoveredValue94 = recoveredValue92[recoveredValue93];
                        if (recoveredValue91 != 1) {
                           int recoveredValue95 = (recoveredValue94 ^ 0);
                           char recoveredValue96 = (char)(recoveredValue95);
                           recoveredValue92[recoveredValue93] = recoveredValue96;
                           char[] recoveredValue97 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int recoveredValue98 = (recoveredValue7 + 1);
                           char recoveredValue99 = recoveredValue97[recoveredValue98];
                           int recoveredValue100 = (recoveredValue99 & 255);
                           char recoveredValue101 = (char)(recoveredValue100);
                           recoveredValue97[recoveredValue98] = recoveredValue101;
                           boolean[] recoveredValue102 = ((com.spire.presentation.packages.sprive)(this)).spr_u233A_;
                           char[] recoveredValue103 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int recoveredValue104 = (recoveredValue7 + 1);
                           char recoveredValue105 = recoveredValue103[recoveredValue104];
                           int recoveredValue106 = recoveredValue7 + (1);
                           recoveredValue102[recoveredValue105] = ((1 & 1) != 0);
                           int recoveredValue107 = (int)(recoveredValue106);
                           int recoveredValue108 = (int)(recoveredValue91);
                           int recoveredValue109 = (int)(recoveredValue90);
                           int recoveredValue110 = (int)(recoveredValue106);
                           recoveredValue7 = recoveredValue107;
                           recoveredValue8 = recoveredValue108;
                           recoveredValue9 = recoveredValue109;
                           recoveredValue10 = recoveredValue110;
                           continue looprecoveredValue11;
                        } else {
                           int recoveredValue111 = (recoveredValue94 ^ 1);
                           char recoveredValue112 = (char)(recoveredValue111);
                           recoveredValue92[recoveredValue93] = recoveredValue112;
                           char[] recoveredValue113 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int recoveredValue114 = (recoveredValue7 + 1);
                           char recoveredValue115 = recoveredValue113[recoveredValue114];
                           int recoveredValue116 = (recoveredValue115 & 255);
                           char recoveredValue117 = (char)(recoveredValue116);
                           recoveredValue113[recoveredValue114] = recoveredValue117;
                           boolean[] recoveredValue118 = ((com.spire.presentation.packages.sprive)(this)).spr_u233A_;
                           char[] recoveredValue119 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int recoveredValue120 = (recoveredValue7 + 1);
                           char recoveredValue121 = recoveredValue119[recoveredValue120];
                           int recoveredValue122 = recoveredValue7 + (1);
                           recoveredValue118[recoveredValue121] = ((1 & 1) != 0);
                           int recoveredValue123 = (int)(recoveredValue122);
                           int recoveredValue124 = (int)(recoveredValue91);
                           int recoveredValue125 = (int)(recoveredValue90);
                           int recoveredValue126 = (int)(recoveredValue122);
                           recoveredValue7 = recoveredValue123;
                           recoveredValue8 = recoveredValue124;
                           recoveredValue9 = recoveredValue125;
                           recoveredValue10 = recoveredValue126;
                           continue looprecoveredValue11;
                        }
                     }
                  }
               }
            }
         } else {
            boolean[] recoveredValue127 = ((com.spire.presentation.packages.sprive)(this)).spr_u233A_;
            int recoveredValue128 = recoveredValue3 + (1);
            recoveredValue127[recoveredValue3] = ((0 & 1) != 0);
            int recoveredValue129 = (int)(recoveredValue128);
            int recoveredValue130 = (int)(recoveredValue128);
            recoveredValue3 = recoveredValue129;
            recoveredValue4 = recoveredValue130;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u232B__u222B_() throws java.io.IOException {
      com.spire.presentation.packages.sprive recoveredValue0 = (com.spire.presentation.packages.sprive)(this);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprive)(recoveredValue0)).spr_u203B_;
         if (recoveredValue2 <= 0) {
            return;
         } else {
            int recoveredValue3 = ((com.spire.presentation.packages.sprive)(this)).spr_u2046_;
            int recoveredValue4 = (recoveredValue3 >> 24);
            int recoveredValue5 = recoveredValue4;
            tryExitrecoveredValue6: {
      try {
               java.io.OutputStream recoveredValue7 = ((com.spire.presentation.packages.sprive)(this)).spr_u2026_;
               ((java.io.OutputStream)(recoveredValue7)).write((int)(recoveredValue5));
               
               break tryExitrecoveredValue6;
            } catch (java.io.IOException recoveredValue9) {
               throw recoveredValue9;
            }
            }
            int recoveredValue10 = ((com.spire.presentation.packages.sprive)(this)).spr_u2046_;
            int recoveredValue11 = (recoveredValue10 << 8);
            ((com.spire.presentation.packages.sprive)(this)).spr_u2046_ = recoveredValue11;
            int recoveredValue12 = ((com.spire.presentation.packages.sprive)(this)).spr_u203B_;
            int recoveredValue13 = (recoveredValue12 - 8);
            ((com.spire.presentation.packages.sprive)(this)).spr_u203B_ = recoveredValue13;
            int recoveredValue14 = ((com.spire.presentation.packages.sprive)(this)).spr_u2247_;
            int recoveredValue15 = (recoveredValue14 + 1);
            ((com.spire.presentation.packages.sprive)(this)).spr_u2247_ = recoveredValue15;
            com.spire.presentation.packages.sprive recoveredValue16 = (com.spire.presentation.packages.sprive)(this);
            recoveredValue0 = recoveredValue16;
            continue looprecoveredValue1;
         }
      }
   }

   private void spr_u2551__u222B_() {
      char[] recoveredValue0 = new char[256];
      char[] recoveredValue1 = recoveredValue0;
      this.spr_u25A2__u21C6_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprive)(this)).spr_u2243_;
      int recoveredValue3 = (recoveredValue2 + 1);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 > recoveredValue4) {
            int recoveredValue9 = 0;
            int recoveredValue10 = 0;
            int recoveredValue11 = 0;
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (int)(0);
            looprecoveredValue14: while (true) {
               int recoveredValue15 = ((com.spire.presentation.packages.sprive)(this)).spr_u2243_;
               if (recoveredValue13 >= recoveredValue15) {
                  int recoveredValue16 = 0;
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue10);
                  int recoveredValue19 = (int)(recoveredValue9);
                  int recoveredValue20 = (int)(0);
                  looprecoveredValue21: while (true) {
                     int recoveredValue22 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
                     if (recoveredValue20 > recoveredValue22) {
                        if (recoveredValue18 <= 0) {
                           short[] recoveredValue23 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                           short recoveredValue24 = (short)(recoveredValue4);
                           int recoveredValue25 = recoveredValue19 + (1);
                           recoveredValue23[recoveredValue19] = recoveredValue24;
                           int[] recoveredValue26 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                           int recoveredValue27 = recoveredValue26[recoveredValue4];
                           int recoveredValue28 = (recoveredValue27 + 1);
                           recoveredValue26[recoveredValue4] = recoveredValue28;
                           ((com.spire.presentation.packages.sprive)(this)).spr_u2021_ = recoveredValue25;
                           return;
                        } else {
                           int recoveredValue29 = recoveredValue18 + (-1);
                           int recoveredValue30 = (int)(recoveredValue29);
                           int recoveredValue31 = (int)(recoveredValue19);
                           int recoveredValue32 = (int)(recoveredValue29);
                           looprecoveredValue33: while (true) {
                              int recoveredValue34 = (recoveredValue32 % 2);
                              switch (recoveredValue34) {
                                 case 0: {
                                 int recoveredValue35 = (int)(recoveredValue31);
                                 com.spire.presentation.packages.sprive recoveredValue36 = (com.spire.presentation.packages.sprive)(this);
                                 looprecoveredValue37: while (true) {
                                    if (0 != 0) {
                                       int recoveredValue38 = (int)(recoveredValue35);
                                       com.spire.presentation.packages.sprive recoveredValue39 = (com.spire.presentation.packages.sprive)(recoveredValue36);
                                       recoveredValue35 = recoveredValue38;
                                       recoveredValue36 = recoveredValue39;
                                       continue looprecoveredValue37;
                                    } else {
                                       short[] recoveredValue40 = ((com.spire.presentation.packages.sprive)(recoveredValue36)).spr_u2327_;
                                       int recoveredValue41 = recoveredValue35 + (1);
                                       recoveredValue40[recoveredValue35] = (short)(0);
                                       int[] recoveredValue42 = ((com.spire.presentation.packages.sprive)(recoveredValue36)).spr_u2018_;
                                       int recoveredValue43 = recoveredValue42[0];
                                       int recoveredValue44 = (recoveredValue43 + 1);
                                       recoveredValue42[0] = recoveredValue44;
                                       if (recoveredValue30 >= 2) {
                                          int recoveredValue45 = (recoveredValue30 - 2);
                                          int recoveredValue46 = (recoveredValue45 / 2);
                                          int recoveredValue47 = recoveredValue46;
                                          int recoveredValue48 = (int)(recoveredValue47);
                                          int recoveredValue49 = (int)(recoveredValue41);
                                          int recoveredValue50 = (int)(recoveredValue46);
                                          recoveredValue30 = recoveredValue48;
                                          recoveredValue31 = recoveredValue49;
                                          recoveredValue32 = recoveredValue50;
                                          continue looprecoveredValue33;
                                       } else {
                                          short[] recoveredValue51 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                          short recoveredValue52 = (short)(recoveredValue4);
                                          int recoveredValue53 = recoveredValue41 + (1);
                                          recoveredValue51[recoveredValue41] = recoveredValue52;
                                          int[] recoveredValue54 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                                          int recoveredValue55 = recoveredValue54[recoveredValue4];
                                          int recoveredValue56 = (recoveredValue55 + 1);
                                          recoveredValue54[recoveredValue4] = recoveredValue56;
                                          ((com.spire.presentation.packages.sprive)(this)).spr_u2021_ = recoveredValue53;
                                          return;
                                       }
                                    }
                                 }
                                 }
                                 case 1: {
                                 short[] recoveredValue57 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                 int recoveredValue58 = recoveredValue31 + (1);
                                 recoveredValue57[recoveredValue31] = (short)(1);
                                 int[] recoveredValue59 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                                 int recoveredValue60 = recoveredValue59[1];
                                 int recoveredValue61 = (recoveredValue60 + 1);
                                 recoveredValue59[1] = recoveredValue61;
                                 if (recoveredValue30 >= 2) {
                                    int recoveredValue62 = (recoveredValue30 - 2);
                                    int recoveredValue63 = (recoveredValue62 / 2);
                                    int recoveredValue64 = recoveredValue63;
                                    int recoveredValue65 = (int)(recoveredValue64);
                                    int recoveredValue66 = (int)(recoveredValue58);
                                    int recoveredValue67 = (int)(recoveredValue63);
                                    recoveredValue30 = recoveredValue65;
                                    recoveredValue31 = recoveredValue66;
                                    recoveredValue32 = recoveredValue67;
                                    continue looprecoveredValue33;
                                 } else {
                                    short[] recoveredValue68 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                    short recoveredValue69 = (short)(recoveredValue4);
                                    int recoveredValue70 = recoveredValue58 + (1);
                                    recoveredValue68[recoveredValue58] = recoveredValue69;
                                    int[] recoveredValue71 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                                    int recoveredValue72 = recoveredValue71[recoveredValue4];
                                    int recoveredValue73 = (recoveredValue72 + 1);
                                    recoveredValue71[recoveredValue4] = recoveredValue73;
                                    ((com.spire.presentation.packages.sprive)(this)).spr_u2021_ = recoveredValue70;
                                    return;
                                 }
                                 }
                                 default: {
                                 if (recoveredValue30 >= 2) {
                                    int recoveredValue74 = (recoveredValue30 - 2);
                                    int recoveredValue75 = (recoveredValue74 / 2);
                                    int recoveredValue76 = recoveredValue75;
                                    int recoveredValue77 = (int)(recoveredValue76);
                                    int recoveredValue78 = (int)(recoveredValue31);
                                    int recoveredValue79 = (int)(recoveredValue75);
                                    recoveredValue30 = recoveredValue77;
                                    recoveredValue31 = recoveredValue78;
                                    recoveredValue32 = recoveredValue79;
                                    continue looprecoveredValue33;
                                 } else {
                                    short[] recoveredValue80 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                    short recoveredValue81 = (short)(recoveredValue4);
                                    int recoveredValue82 = recoveredValue31 + (1);
                                    recoveredValue80[recoveredValue31] = recoveredValue81;
                                    int[] recoveredValue83 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                                    int recoveredValue84 = recoveredValue83[recoveredValue4];
                                    int recoveredValue85 = (recoveredValue84 + 1);
                                    recoveredValue83[recoveredValue4] = recoveredValue85;
                                    ((com.spire.presentation.packages.sprive)(this)).spr_u2021_ = recoveredValue82;
                                    return;
                                 }
                                 }
                              }
                           }
                        }
                     } else {
                        char[] recoveredValue86 = ((com.spire.presentation.packages.sprive)(this)).spr_u21A0_;
                        char[] recoveredValue87 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                        int[] recoveredValue88 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                        int recoveredValue89 = recoveredValue88[recoveredValue17];
                        char recoveredValue90 = recoveredValue87[recoveredValue89];
                        char recoveredValue91 = recoveredValue86[recoveredValue90];
                        char recoveredValue92 = recoveredValue91;
                        int recoveredValue93 = 0;
                        char recoveredValue94 = recoveredValue1[0];
                        char recoveredValue95 = recoveredValue94;
                        int recoveredValue96 = (int)(recoveredValue93);
                        int recoveredValue97 = (int)(recoveredValue95);
                        int recoveredValue98 = (int)(recoveredValue92);
                        looprecoveredValue99: while (true) {
                           if (recoveredValue98 == recoveredValue97) {
                              recoveredValue1[0] = (char)(recoveredValue97);
                              if (recoveredValue96 != 0) {
                                 if (recoveredValue18 <= 0) {
                                    short[] recoveredValue100 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                    int recoveredValue101 = (recoveredValue96 + 1);
                                    short recoveredValue102 = (short)(recoveredValue101);
                                    int recoveredValue103 = recoveredValue19 + (1);
                                    recoveredValue100[recoveredValue19] = recoveredValue102;
                                    int[] recoveredValue104 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                                    int recoveredValue105 = (recoveredValue96 + 1);
                                    int recoveredValue106 = recoveredValue104[recoveredValue105];
                                    int recoveredValue107 = (recoveredValue106 + 1);
                                    recoveredValue104[recoveredValue105] = recoveredValue107;
                                    int recoveredValue108 = recoveredValue17 + (1);
                                    int recoveredValue109 = (int)(recoveredValue108);
                                    int recoveredValue110 = (int)(recoveredValue18);
                                    int recoveredValue111 = (int)(recoveredValue103);
                                    int recoveredValue112 = (int)(recoveredValue108);
                                    recoveredValue17 = recoveredValue109;
                                    recoveredValue18 = recoveredValue110;
                                    recoveredValue19 = recoveredValue111;
                                    recoveredValue20 = recoveredValue112;
                                    continue looprecoveredValue21;
                                 } else {
                                    int recoveredValue113 = recoveredValue18 + (-1);
                                    int recoveredValue114 = (int)(recoveredValue113);
                                    int recoveredValue115 = (int)(recoveredValue19);
                                    int recoveredValue116 = (int)(recoveredValue113);
                                    looprecoveredValue117: while (true) {
                                       int recoveredValue118 = (recoveredValue116 % 2);
                                       switch (recoveredValue118) {
                                          case 0: {
                                          int recoveredValue119 = (int)(recoveredValue115);
                                          com.spire.presentation.packages.sprive recoveredValue120 = (com.spire.presentation.packages.sprive)(this);
                                          looprecoveredValue121: while (true) {
                                             if (0 != 0) {
                                                int recoveredValue122 = (int)(recoveredValue119);
                                                com.spire.presentation.packages.sprive recoveredValue123 = (com.spire.presentation.packages.sprive)(recoveredValue120);
                                                recoveredValue119 = recoveredValue122;
                                                recoveredValue120 = recoveredValue123;
                                                continue looprecoveredValue121;
                                             } else {
                                                short[] recoveredValue124 = ((com.spire.presentation.packages.sprive)(recoveredValue120)).spr_u2327_;
                                                int recoveredValue125 = recoveredValue119 + (1);
                                                recoveredValue124[recoveredValue119] = (short)(0);
                                                int[] recoveredValue126 = ((com.spire.presentation.packages.sprive)(recoveredValue120)).spr_u2018_;
                                                int recoveredValue127 = recoveredValue126[0];
                                                int recoveredValue128 = (recoveredValue127 + 1);
                                                recoveredValue126[0] = recoveredValue128;
                                                if (recoveredValue114 >= 2) {
                                                   int recoveredValue129 = (recoveredValue114 - 2);
                                                   int recoveredValue130 = (recoveredValue129 / 2);
                                                   int recoveredValue131 = recoveredValue130;
                                                   int recoveredValue132 = (int)(recoveredValue131);
                                                   int recoveredValue133 = (int)(recoveredValue125);
                                                   int recoveredValue134 = (int)(recoveredValue130);
                                                   recoveredValue114 = recoveredValue132;
                                                   recoveredValue115 = recoveredValue133;
                                                   recoveredValue116 = recoveredValue134;
                                                   continue looprecoveredValue117;
                                                } else {
                                                   int recoveredValue135 = 0;
                                                   short[] recoveredValue136 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                                   int recoveredValue137 = (recoveredValue96 + 1);
                                                   short recoveredValue138 = (short)(recoveredValue137);
                                                   int recoveredValue139 = recoveredValue125 + (1);
                                                   recoveredValue136[recoveredValue125] = recoveredValue138;
                                                   int[] recoveredValue140 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                                                   int recoveredValue141 = (recoveredValue96 + 1);
                                                   int recoveredValue142 = recoveredValue140[recoveredValue141];
                                                   int recoveredValue143 = (recoveredValue142 + 1);
                                                   recoveredValue140[recoveredValue141] = recoveredValue143;
                                                   int recoveredValue144 = recoveredValue17 + (1);
                                                   int recoveredValue145 = (int)(recoveredValue144);
                                                   int recoveredValue146 = (int)(recoveredValue135);
                                                   int recoveredValue147 = (int)(recoveredValue139);
                                                   int recoveredValue148 = (int)(recoveredValue144);
                                                   recoveredValue17 = recoveredValue145;
                                                   recoveredValue18 = recoveredValue146;
                                                   recoveredValue19 = recoveredValue147;
                                                   recoveredValue20 = recoveredValue148;
                                                   continue looprecoveredValue21;
                                                }
                                             }
                                          }
                                          }
                                          case 1: {
                                          short[] recoveredValue149 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                          int recoveredValue150 = recoveredValue115 + (1);
                                          recoveredValue149[recoveredValue115] = (short)(1);
                                          int[] recoveredValue151 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                                          int recoveredValue152 = recoveredValue151[1];
                                          int recoveredValue153 = (recoveredValue152 + 1);
                                          recoveredValue151[1] = recoveredValue153;
                                          if (recoveredValue114 >= 2) {
                                             int recoveredValue154 = (recoveredValue114 - 2);
                                             int recoveredValue155 = (recoveredValue154 / 2);
                                             int recoveredValue156 = recoveredValue155;
                                             int recoveredValue157 = (int)(recoveredValue156);
                                             int recoveredValue158 = (int)(recoveredValue150);
                                             int recoveredValue159 = (int)(recoveredValue155);
                                             recoveredValue114 = recoveredValue157;
                                             recoveredValue115 = recoveredValue158;
                                             recoveredValue116 = recoveredValue159;
                                             continue looprecoveredValue117;
                                          } else {
                                             int recoveredValue160 = 0;
                                             short[] recoveredValue161 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                             int recoveredValue162 = (recoveredValue96 + 1);
                                             short recoveredValue163 = (short)(recoveredValue162);
                                             int recoveredValue164 = recoveredValue150 + (1);
                                             recoveredValue161[recoveredValue150] = recoveredValue163;
                                             int[] recoveredValue165 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                                             int recoveredValue166 = (recoveredValue96 + 1);
                                             int recoveredValue167 = recoveredValue165[recoveredValue166];
                                             int recoveredValue168 = (recoveredValue167 + 1);
                                             recoveredValue165[recoveredValue166] = recoveredValue168;
                                             int recoveredValue169 = recoveredValue17 + (1);
                                             int recoveredValue170 = (int)(recoveredValue169);
                                             int recoveredValue171 = (int)(recoveredValue160);
                                             int recoveredValue172 = (int)(recoveredValue164);
                                             int recoveredValue173 = (int)(recoveredValue169);
                                             recoveredValue17 = recoveredValue170;
                                             recoveredValue18 = recoveredValue171;
                                             recoveredValue19 = recoveredValue172;
                                             recoveredValue20 = recoveredValue173;
                                             continue looprecoveredValue21;
                                          }
                                          }
                                          default: {
                                          if (recoveredValue114 >= 2) {
                                             int recoveredValue174 = (recoveredValue114 - 2);
                                             int recoveredValue175 = (recoveredValue174 / 2);
                                             int recoveredValue176 = recoveredValue175;
                                             int recoveredValue177 = (int)(recoveredValue176);
                                             int recoveredValue178 = (int)(recoveredValue115);
                                             int recoveredValue179 = (int)(recoveredValue175);
                                             recoveredValue114 = recoveredValue177;
                                             recoveredValue115 = recoveredValue178;
                                             recoveredValue116 = recoveredValue179;
                                             continue looprecoveredValue117;
                                          } else {
                                             int recoveredValue180 = 0;
                                             short[] recoveredValue181 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                             int recoveredValue182 = (recoveredValue96 + 1);
                                             short recoveredValue183 = (short)(recoveredValue182);
                                             int recoveredValue184 = recoveredValue115 + (1);
                                             recoveredValue181[recoveredValue115] = recoveredValue183;
                                             int[] recoveredValue185 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                                             int recoveredValue186 = (recoveredValue96 + 1);
                                             int recoveredValue187 = recoveredValue185[recoveredValue186];
                                             int recoveredValue188 = (recoveredValue187 + 1);
                                             recoveredValue185[recoveredValue186] = recoveredValue188;
                                             int recoveredValue189 = recoveredValue17 + (1);
                                             int recoveredValue190 = (int)(recoveredValue189);
                                             int recoveredValue191 = (int)(recoveredValue180);
                                             int recoveredValue192 = (int)(recoveredValue184);
                                             int recoveredValue193 = (int)(recoveredValue189);
                                             recoveredValue17 = recoveredValue190;
                                             recoveredValue18 = recoveredValue191;
                                             recoveredValue19 = recoveredValue192;
                                             recoveredValue20 = recoveredValue193;
                                             continue looprecoveredValue21;
                                          }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue194 = recoveredValue18 + (1);
                                 int recoveredValue195 = recoveredValue17 + (1);
                                 int recoveredValue196 = (int)(recoveredValue195);
                                 int recoveredValue197 = (int)(recoveredValue194);
                                 int recoveredValue198 = (int)(recoveredValue19);
                                 int recoveredValue199 = (int)(recoveredValue195);
                                 recoveredValue17 = recoveredValue196;
                                 recoveredValue18 = recoveredValue197;
                                 recoveredValue19 = recoveredValue198;
                                 recoveredValue20 = recoveredValue199;
                                 continue looprecoveredValue21;
                              }
                           } else {
                              int recoveredValue200 = recoveredValue97;
                              int recoveredValue201 = recoveredValue96 + (1);
                              char recoveredValue202 = recoveredValue1[recoveredValue201];
                              char recoveredValue203 = recoveredValue202;
                              recoveredValue1[recoveredValue201] = (char)(recoveredValue200);
                              int recoveredValue204 = (int)(recoveredValue201);
                              int recoveredValue205 = (int)(recoveredValue203);
                              int recoveredValue206 = (int)(recoveredValue92);
                              recoveredValue96 = recoveredValue204;
                              recoveredValue97 = recoveredValue205;
                              recoveredValue98 = recoveredValue206;
                              continue looprecoveredValue99;
                           }
                        }
                     }
                  }
               } else {
                  char recoveredValue207 = (char)(recoveredValue12);
                  int recoveredValue208 = recoveredValue12 + (1);
                  recoveredValue1[recoveredValue12] = recoveredValue207;
                  int recoveredValue209 = (int)(recoveredValue208);
                  int recoveredValue210 = (int)(recoveredValue208);
                  recoveredValue12 = recoveredValue209;
                  recoveredValue13 = recoveredValue210;
                  continue looprecoveredValue14;
               }
            }
         } else {
            int[] recoveredValue211 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
            int recoveredValue212 = recoveredValue6 + (1);
            recoveredValue211[recoveredValue6] = 0;
            int recoveredValue213 = (int)(recoveredValue212);
            int recoveredValue214 = (int)(recoveredValue212);
            recoveredValue6 = recoveredValue213;
            recoveredValue7 = recoveredValue214;
            continue looprecoveredValue8;
         }
      }
   }

   private void spr_u25A2__u21C6_() {
      ((com.spire.presentation.packages.sprive)(this)).spr_u2243_ = 0;
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 256) {
            return;
         } else {
            boolean[] recoveredValue4 = ((com.spire.presentation.packages.sprive)(this)).spr_u233A_;
            boolean recoveredValue5 = recoveredValue4[recoveredValue1];
            joinrecoveredValue6: {
      if ((recoveredValue5 ? 1 : 0) == 0) {
               
               break joinrecoveredValue6;
            } else {
               char[] recoveredValue8 = ((com.spire.presentation.packages.sprive)(this)).spr_u2339_;
               int recoveredValue9 = ((com.spire.presentation.packages.sprive)(this)).spr_u2243_;
               char recoveredValue10 = (char)(recoveredValue1);
               recoveredValue8[recoveredValue9] = recoveredValue10;
               char[] recoveredValue11 = ((com.spire.presentation.packages.sprive)(this)).spr_u21A0_;
               int recoveredValue12 = ((com.spire.presentation.packages.sprive)(this)).spr_u2243_;
               char recoveredValue13 = (char)(recoveredValue12);
               recoveredValue11[recoveredValue1] = recoveredValue13;
               int recoveredValue14 = ((com.spire.presentation.packages.sprive)(this)).spr_u2243_;
               int recoveredValue15 = (recoveredValue14 + 1);
               ((com.spire.presentation.packages.sprive)(this)).spr_u2243_ = recoveredValue15;
               
               break joinrecoveredValue6;
            }
            }
            int recoveredValue17 = recoveredValue1 + (1);
            int recoveredValue18 = (int)(recoveredValue17);
            int recoveredValue19 = (int)(recoveredValue17);
            recoveredValue1 = recoveredValue18;
            recoveredValue2 = recoveredValue19;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u25A9__u222B_() throws java.io.IOException {
      char[][] recoveredValue0 = new char[6][258];
      char[][] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = ((com.spire.presentation.packages.sprive)(this)).spr_u2243_;
      int recoveredValue4 = (recoveredValue3 + 2);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(0);
      int recoveredValue23;
      loopExitrecoveredValue7: {
looprecoveredValue10: while (true) {
         if (recoveredValue9 >= 6) {
            recoveredValue23 = (int)(recoveredValue8);
            break loopExitrecoveredValue7;
         } else {
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(0);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 >= recoveredValue5) {
                  int recoveredValue16 = recoveredValue8 + (1);
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue16);
                  recoveredValue8 = recoveredValue17;
                  recoveredValue9 = recoveredValue18;
                  continue looprecoveredValue10;
               } else {
                  char[] recoveredValue19 = recoveredValue1[recoveredValue8];
                  int recoveredValue20 = recoveredValue13 + (1);
                  recoveredValue19[recoveredValue13] = (char)(15);
                  int recoveredValue21 = (int)(recoveredValue20);
                  int recoveredValue22 = (int)(recoveredValue20);
                  recoveredValue13 = recoveredValue21;
                  recoveredValue14 = recoveredValue22;
                  continue looprecoveredValue15;
               }
            }
         }
      }
      }
      int recoveredValue24 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
      joinrecoveredValue25: {
if (recoveredValue24 > 0) {
         
         break joinrecoveredValue25;
      } else {
         com.spire.presentation.packages.sprive.spr_u222E__u222B_();
         
         break joinrecoveredValue25;
      }
      }
      int recoveredValue28 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
      int recoveredValue43;
      int recoveredValue44;
      joinrecoveredValue29: {
if (recoveredValue28 >= 200) {
         int recoveredValue30 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
         if (recoveredValue30 >= 600) {
            int recoveredValue31 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
            if (recoveredValue31 >= 1200) {
               int recoveredValue32 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
               if (recoveredValue32 >= 2400) {
                  int recoveredValue33 = 6;
                  recoveredValue43 = (int)(recoveredValue33);
recoveredValue44 = (int)(6);
                  break joinrecoveredValue29;
               } else {
                  int recoveredValue35 = 5;
                  recoveredValue43 = (int)(recoveredValue35);
recoveredValue44 = (int)(5);
                  break joinrecoveredValue29;
               }
            } else {
               int recoveredValue37 = 4;
               recoveredValue43 = (int)(recoveredValue37);
recoveredValue44 = (int)(4);
               break joinrecoveredValue29;
            }
         } else {
            int recoveredValue39 = 3;
            recoveredValue43 = (int)(recoveredValue39);
recoveredValue44 = (int)(3);
            break joinrecoveredValue29;
         }
      } else {
         int recoveredValue41 = 2;
         recoveredValue43 = (int)(recoveredValue41);
recoveredValue44 = (int)(2);
         break joinrecoveredValue29;
      }
      }
      int recoveredValue45 = recoveredValue44;
      int recoveredValue46 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
      int recoveredValue47 = recoveredValue46;
      int recoveredValue48 = 0;
      int recoveredValue50 = (int)(recoveredValue48);
      int recoveredValue51 = (int)(recoveredValue45);
      int recoveredValue52 = (int)(recoveredValue47);
      int recoveredValue53 = (int)(recoveredValue45);
      int recoveredValue156;
      int recoveredValue157;
      int recoveredValue158;
      loopExitrecoveredValue49: {
looprecoveredValue54: while (true) {
         if (recoveredValue53 <= 0) {
            recoveredValue156 = (int)(recoveredValue50);
recoveredValue157 = (int)(recoveredValue51);
recoveredValue158 = (int)(recoveredValue52);
            break loopExitrecoveredValue49;
         } else {
            int recoveredValue56 = (recoveredValue52 / recoveredValue51);
            int recoveredValue57 = recoveredValue56;
            int recoveredValue58 = (recoveredValue50 - 1);
            int recoveredValue59 = recoveredValue58;
            int recoveredValue60 = 0;
            int recoveredValue61 = (int)(recoveredValue59);
            int recoveredValue62 = (int)(recoveredValue60);
            int recoveredValue63 = (int)(0);
            looprecoveredValue64: while (true) {
               if (recoveredValue63 >= recoveredValue57) {
                  int recoveredValue78;
                  int recoveredValue79;
                  joinrecoveredValue65: {
            if (recoveredValue61 <= recoveredValue50) {
                     recoveredValue78 = (int)(recoveredValue61);
            recoveredValue79 = (int)(recoveredValue62);
                     break joinrecoveredValue65;
                  } else {
                     if (recoveredValue51 == recoveredValue43) {
                        recoveredValue78 = (int)(recoveredValue61);
            recoveredValue79 = (int)(recoveredValue62);
                        break joinrecoveredValue65;
                     } else {
                        if (recoveredValue51 == 1) {
                           recoveredValue78 = (int)(recoveredValue61);
            recoveredValue79 = (int)(recoveredValue62);
                           break joinrecoveredValue65;
                        } else {
                           int recoveredValue69 = (recoveredValue43 - recoveredValue51);
                           int recoveredValue70 = (recoveredValue69 % 2);
                           if (recoveredValue70 != 1) {
                              recoveredValue78 = (int)(recoveredValue61);
            recoveredValue79 = (int)(recoveredValue62);
                              break joinrecoveredValue65;
                           } else {
                              int[] recoveredValue72 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                              int recoveredValue73 = recoveredValue61 + (-1);
                              int recoveredValue74 = recoveredValue72[recoveredValue61];
                              int recoveredValue75 = (recoveredValue62 - recoveredValue74);
                              int recoveredValue76 = recoveredValue75;
                              recoveredValue78 = (int)(recoveredValue73);
            recoveredValue79 = (int)(recoveredValue76);
                              break joinrecoveredValue65;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue80 = 0;
                  int recoveredValue81 = (int)(recoveredValue80);
                  int recoveredValue82 = (int)(0);
                  looprecoveredValue83: while (true) {
                     if (recoveredValue82 >= recoveredValue5) {
                        int recoveredValue84 = recoveredValue51 + (-1);
                        int recoveredValue85 = (recoveredValue78 + 1);
                        int recoveredValue86 = recoveredValue85;
                        int recoveredValue87 = (recoveredValue52 - recoveredValue79);
                        int recoveredValue88 = recoveredValue87;
                        int recoveredValue89 = (int)(recoveredValue86);
                        int recoveredValue90 = (int)(recoveredValue84);
                        int recoveredValue91 = (int)(recoveredValue88);
                        int recoveredValue92 = (int)(recoveredValue84);
                        recoveredValue50 = recoveredValue89;
                        recoveredValue51 = recoveredValue90;
                        recoveredValue52 = recoveredValue91;
                        recoveredValue53 = recoveredValue92;
                        continue looprecoveredValue54;
                     } else {
                        joinrecoveredValue93: {
                  if (recoveredValue81 < recoveredValue50) {
                           int recoveredValue94 = (recoveredValue51 - 1);
                           char[] recoveredValue95 = recoveredValue1[recoveredValue94];
                           recoveredValue95[recoveredValue81] = (char)(15);
                           
                           break joinrecoveredValue93;
                        } else {
                           if (recoveredValue81 > recoveredValue78) {
                              int recoveredValue97 = (recoveredValue51 - 1);
                              char[] recoveredValue98 = recoveredValue1[recoveredValue97];
                              recoveredValue98[recoveredValue81] = (char)(15);
                              
                              break joinrecoveredValue93;
                           } else {
                              int recoveredValue100 = (recoveredValue51 - 1);
                              char[] recoveredValue101 = recoveredValue1[recoveredValue100];
                              recoveredValue101[recoveredValue81] = (char)(0);
                              
                              break joinrecoveredValue93;
                           }
                        }
                        }
                        int recoveredValue103 = recoveredValue81 + (1);
                        int recoveredValue104 = (int)(recoveredValue103);
                        int recoveredValue105 = (int)(recoveredValue103);
                        recoveredValue81 = recoveredValue104;
                        recoveredValue82 = recoveredValue105;
                        continue looprecoveredValue83;
                     }
                  }
               } else {
                  int recoveredValue106 = (recoveredValue5 - 1);
                  if (recoveredValue61 >= recoveredValue106) {
                     int recoveredValue120;
                     int recoveredValue121;
                     joinrecoveredValue107: {
               if (recoveredValue61 <= recoveredValue50) {
                        recoveredValue120 = (int)(recoveredValue61);
               recoveredValue121 = (int)(recoveredValue62);
                        break joinrecoveredValue107;
                     } else {
                        if (recoveredValue51 == recoveredValue43) {
                           recoveredValue120 = (int)(recoveredValue61);
               recoveredValue121 = (int)(recoveredValue62);
                           break joinrecoveredValue107;
                        } else {
                           if (recoveredValue51 == 1) {
                              recoveredValue120 = (int)(recoveredValue61);
               recoveredValue121 = (int)(recoveredValue62);
                              break joinrecoveredValue107;
                           } else {
                              int recoveredValue111 = (recoveredValue43 - recoveredValue51);
                              int recoveredValue112 = (recoveredValue111 % 2);
                              if (recoveredValue112 != 1) {
                                 recoveredValue120 = (int)(recoveredValue61);
               recoveredValue121 = (int)(recoveredValue62);
                                 break joinrecoveredValue107;
                              } else {
                                 int[] recoveredValue114 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                                 int recoveredValue115 = recoveredValue61 + (-1);
                                 int recoveredValue116 = recoveredValue114[recoveredValue61];
                                 int recoveredValue117 = (recoveredValue62 - recoveredValue116);
                                 int recoveredValue118 = recoveredValue117;
                                 recoveredValue120 = (int)(recoveredValue115);
               recoveredValue121 = (int)(recoveredValue118);
                                 break joinrecoveredValue107;
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue122 = 0;
                     int recoveredValue123 = (int)(recoveredValue122);
                     int recoveredValue124 = (int)(0);
                     looprecoveredValue125: while (true) {
                        if (recoveredValue124 >= recoveredValue5) {
                           int recoveredValue126 = recoveredValue51 + (-1);
                           int recoveredValue127 = (recoveredValue120 + 1);
                           int recoveredValue128 = recoveredValue127;
                           int recoveredValue129 = (recoveredValue52 - recoveredValue121);
                           int recoveredValue130 = recoveredValue129;
                           int recoveredValue131 = (int)(recoveredValue128);
                           int recoveredValue132 = (int)(recoveredValue126);
                           int recoveredValue133 = (int)(recoveredValue130);
                           int recoveredValue134 = (int)(recoveredValue126);
                           recoveredValue50 = recoveredValue131;
                           recoveredValue51 = recoveredValue132;
                           recoveredValue52 = recoveredValue133;
                           recoveredValue53 = recoveredValue134;
                           continue looprecoveredValue54;
                        } else {
                           joinrecoveredValue135: {
                     if (recoveredValue123 < recoveredValue50) {
                              int recoveredValue136 = (recoveredValue51 - 1);
                              char[] recoveredValue137 = recoveredValue1[recoveredValue136];
                              recoveredValue137[recoveredValue123] = (char)(15);
                              
                              break joinrecoveredValue135;
                           } else {
                              if (recoveredValue123 > recoveredValue120) {
                                 int recoveredValue139 = (recoveredValue51 - 1);
                                 char[] recoveredValue140 = recoveredValue1[recoveredValue139];
                                 recoveredValue140[recoveredValue123] = (char)(15);
                                 
                                 break joinrecoveredValue135;
                              } else {
                                 int recoveredValue142 = (recoveredValue51 - 1);
                                 char[] recoveredValue143 = recoveredValue1[recoveredValue142];
                                 recoveredValue143[recoveredValue123] = (char)(0);
                                 
                                 break joinrecoveredValue135;
                              }
                           }
                           }
                           int recoveredValue145 = recoveredValue123 + (1);
                           int recoveredValue146 = (int)(recoveredValue145);
                           int recoveredValue147 = (int)(recoveredValue145);
                           recoveredValue123 = recoveredValue146;
                           recoveredValue124 = recoveredValue147;
                           continue looprecoveredValue125;
                        }
                     }
                  } else {
                     int[] recoveredValue148 = ((com.spire.presentation.packages.sprive)(this)).spr_u2018_;
                     int recoveredValue149 = recoveredValue61 + (1);
                     int recoveredValue150 = recoveredValue148[recoveredValue149];
                     int recoveredValue151 = (recoveredValue62 + recoveredValue150);
                     int recoveredValue152 = recoveredValue151;
                     int recoveredValue153 = (int)(recoveredValue149);
                     int recoveredValue154 = (int)(recoveredValue152);
                     int recoveredValue155 = (int)(recoveredValue151);
                     recoveredValue61 = recoveredValue153;
                     recoveredValue62 = recoveredValue154;
                     recoveredValue63 = recoveredValue155;
                     continue looprecoveredValue64;
                  }
               }
            }
         }
      }
      }
      int[][] recoveredValue159 = new int[6][258];
      int[][] recoveredValue160 = recoveredValue159;
      int[] recoveredValue161 = new int[6];
      int[] recoveredValue162 = recoveredValue161;
      short[] recoveredValue163 = new short[6];
      short[] recoveredValue164 = recoveredValue163;
      int recoveredValue165 = 0;
      int recoveredValue167 = (int)(recoveredValue23);
      int recoveredValue168 = (int)(recoveredValue156);
      int recoveredValue169 = (int)(recoveredValue165);
      int recoveredValue170 = (int)(recoveredValue2);
      int recoveredValue171 = (int)(0);
      int recoveredValue417;
      int recoveredValue418;
      int recoveredValue419;
      int recoveredValue420;
      loopExitrecoveredValue166: {
looprecoveredValue172: while (true) {
         if (recoveredValue171 >= 4) {
            recoveredValue417 = (int)(recoveredValue167);
recoveredValue418 = (int)(recoveredValue168);
recoveredValue419 = (int)(recoveredValue169);
recoveredValue420 = (int)(recoveredValue170);
            break loopExitrecoveredValue166;
         } else {
            int recoveredValue174 = 0;
            int recoveredValue175 = (int)(recoveredValue174);
            int recoveredValue176 = (int)(0);
            looprecoveredValue177: while (true) {
               if (recoveredValue176 >= recoveredValue43) {
                  int recoveredValue178 = 0;
                  int recoveredValue179 = (int)(recoveredValue178);
                  int recoveredValue180 = (int)(0);
                  looprecoveredValue181: while (true) {
                     if (recoveredValue180 >= recoveredValue43) {
                        int recoveredValue182 = 0;
                        int recoveredValue183 = 0;
                        int recoveredValue184 = 0;
                        int recoveredValue185 = (int)(recoveredValue179);
                        int recoveredValue186 = (int)(recoveredValue184);
                        int recoveredValue187 = (int)(recoveredValue183);
                        int recoveredValue188 = (int)(recoveredValue182);
                        int recoveredValue189 = (int)(0);
                        looprecoveredValue190: while (true) {
                           int recoveredValue191 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
                           if (recoveredValue189 < recoveredValue191) {
                              int recoveredValue192 = (recoveredValue186 + 50);
                              int recoveredValue193 = (recoveredValue192 - 1);
                              int recoveredValue194 = recoveredValue193;
                              int recoveredValue195 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
                              int recoveredValue202;
                              joinrecoveredValue196: {
                        if (recoveredValue193 < recoveredValue195) {
                                 recoveredValue202 = (int)(recoveredValue194);
                                 break joinrecoveredValue196;
                              } else {
                                 int recoveredValue198 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
                                 int recoveredValue199 = (recoveredValue198 - 1);
                                 int recoveredValue200 = recoveredValue199;
                                 recoveredValue202 = (int)(recoveredValue200);
                                 break joinrecoveredValue196;
                              }
                              }
                              int recoveredValue203 = 0;
                              int recoveredValue204 = (int)(recoveredValue203);
                              int recoveredValue205 = (int)(0);
                              looprecoveredValue206: while (true) {
                                 if (recoveredValue205 >= recoveredValue43) {
                                    if (recoveredValue43 != 6) {
                                       int recoveredValue207 = recoveredValue186;
                                       int recoveredValue208 = (int)(recoveredValue204);
                                       int recoveredValue209 = (int)(recoveredValue207);
                                       int recoveredValue210 = (int)(recoveredValue186);
                                       looprecoveredValue211: while (true) {
                                          if (recoveredValue210 > recoveredValue202) {
                                             int recoveredValue212 = 999999999;
                                             int recoveredValue213 = -1;
                                             int recoveredValue214 = 0;
                                             int recoveredValue215 = (int)(recoveredValue214);
                                             int recoveredValue216 = (int)(recoveredValue213);
                                             int recoveredValue217 = (int)(recoveredValue212);
                                             int recoveredValue218 = (int)(0);
                                             looprecoveredValue219: while (true) {
                                                if (recoveredValue218 >= recoveredValue43) {
                                                   int recoveredValue220 = (recoveredValue187 + recoveredValue217);
                                                   int recoveredValue221 = recoveredValue220;
                                                   int recoveredValue222 = recoveredValue162[recoveredValue216];
                                                   int recoveredValue223 = (recoveredValue222 + 1);
                                                   recoveredValue162[recoveredValue216] = recoveredValue223;
                                                   char[] recoveredValue224 = ((com.spire.presentation.packages.sprive)(this)).spr_u232D_;
                                                   char recoveredValue225 = (char)(recoveredValue216);
                                                   int recoveredValue226 = recoveredValue188 + (1);
                                                   recoveredValue224[recoveredValue188] = recoveredValue225;
                                                   int recoveredValue227 = recoveredValue186;
                                                   int recoveredValue228 = (int)(recoveredValue227);
                                                   int recoveredValue229 = (int)(recoveredValue186);
                                                   looprecoveredValue230: while (true) {
                                                      if (recoveredValue229 > recoveredValue202) {
                                                         int recoveredValue231 = (recoveredValue202 + 1);
                                                         int recoveredValue232 = recoveredValue231;
                                                         int recoveredValue233 = (int)(recoveredValue215);
                                                         int recoveredValue234 = (int)(recoveredValue232);
                                                         int recoveredValue235 = (int)(recoveredValue221);
                                                         int recoveredValue236 = (int)(recoveredValue226);
                                                         int recoveredValue237 = (int)(recoveredValue231);
                                                         recoveredValue185 = recoveredValue233;
                                                         recoveredValue186 = recoveredValue234;
                                                         recoveredValue187 = recoveredValue235;
                                                         recoveredValue188 = recoveredValue236;
                                                         recoveredValue189 = recoveredValue237;
                                                         continue looprecoveredValue190;
                                                      } else {
                                                         int[] recoveredValue238 = recoveredValue160[recoveredValue216];
                                                         short[] recoveredValue239 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                                         short recoveredValue240 = recoveredValue239[recoveredValue228];
                                                         int recoveredValue241 = recoveredValue238[recoveredValue240];
                                                         int recoveredValue242 = (recoveredValue241 + 1);
                                                         int recoveredValue243 = recoveredValue228 + (1);
                                                         recoveredValue238[recoveredValue240] = recoveredValue242;
                                                         int recoveredValue244 = (int)(recoveredValue243);
                                                         int recoveredValue245 = (int)(recoveredValue243);
                                                         recoveredValue228 = recoveredValue244;
                                                         recoveredValue229 = recoveredValue245;
                                                         continue looprecoveredValue230;
                                                      }
                                                   }
                                                } else {
                                                   short recoveredValue246 = recoveredValue164[recoveredValue215];
                                                   int recoveredValue253;
                                                   int recoveredValue254;
                                                   joinrecoveredValue247: {
                                             if (recoveredValue246 >= recoveredValue217) {
                                                      recoveredValue253 = (int)(recoveredValue216);
                                             recoveredValue254 = (int)(recoveredValue217);
                                                      break joinrecoveredValue247;
                                                   } else {
                                                      short recoveredValue249 = recoveredValue164[recoveredValue215];
                                                      short recoveredValue250 = recoveredValue249;
                                                      int recoveredValue251 = recoveredValue215;
                                                      recoveredValue253 = (int)(recoveredValue251);
                                             recoveredValue254 = (int)(recoveredValue250);
                                                      break joinrecoveredValue247;
                                                   }
                                                   }
                                                   int recoveredValue255 = recoveredValue215 + (1);
                                                   int recoveredValue256 = (int)(recoveredValue255);
                                                   int recoveredValue257 = (int)(recoveredValue253);
                                                   int recoveredValue258 = (int)(recoveredValue254);
                                                   int recoveredValue259 = (int)(recoveredValue255);
                                                   recoveredValue215 = recoveredValue256;
                                                   recoveredValue216 = recoveredValue257;
                                                   recoveredValue217 = recoveredValue258;
                                                   recoveredValue218 = recoveredValue259;
                                                   continue looprecoveredValue219;
                                                }
                                             }
                                          } else {
                                             short[] recoveredValue260 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                             short recoveredValue261 = recoveredValue260[recoveredValue209];
                                             short recoveredValue262 = recoveredValue261;
                                             int recoveredValue263 = 0;
                                             int recoveredValue264 = (int)(recoveredValue263);
                                             int recoveredValue265 = (int)(0);
                                             looprecoveredValue266: while (true) {
                                                if (recoveredValue265 >= recoveredValue43) {
                                                   int recoveredValue267 = recoveredValue209 + (1);
                                                   int recoveredValue268 = (int)(recoveredValue264);
                                                   int recoveredValue269 = (int)(recoveredValue267);
                                                   int recoveredValue270 = (int)(recoveredValue267);
                                                   recoveredValue208 = recoveredValue268;
                                                   recoveredValue209 = recoveredValue269;
                                                   recoveredValue210 = recoveredValue270;
                                                   continue looprecoveredValue211;
                                                } else {
                                                   short recoveredValue271 = recoveredValue164[recoveredValue264];
                                                   char[] recoveredValue272 = recoveredValue1[recoveredValue264];
                                                   char recoveredValue273 = recoveredValue272[recoveredValue262];
                                                   int recoveredValue274 = (recoveredValue271 + recoveredValue273);
                                                   short recoveredValue275 = (short)(recoveredValue274);
                                                   int recoveredValue276 = recoveredValue264 + (1);
                                                   recoveredValue164[recoveredValue264] = recoveredValue275;
                                                   int recoveredValue277 = (int)(recoveredValue276);
                                                   int recoveredValue278 = (int)(recoveredValue276);
                                                   recoveredValue264 = recoveredValue277;
                                                   recoveredValue265 = recoveredValue278;
                                                   continue looprecoveredValue266;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue279 = 0;
                                       int recoveredValue280 = 0;
                                       int recoveredValue281 = 0;
                                       int recoveredValue282 = 0;
                                       int recoveredValue283 = 0;
                                       int recoveredValue284 = 0;
                                       int recoveredValue285 = recoveredValue186;
                                       int recoveredValue286 = (int)(recoveredValue285);
                                       int recoveredValue287 = (int)(recoveredValue284);
                                       int recoveredValue288 = (int)(recoveredValue283);
                                       int recoveredValue289 = (int)(recoveredValue282);
                                       int recoveredValue290 = (int)(recoveredValue281);
                                       int recoveredValue291 = (int)(recoveredValue280);
                                       int recoveredValue292 = (int)(recoveredValue279);
                                       int recoveredValue293 = (int)(recoveredValue186);
                                       looprecoveredValue294: while (true) {
                                          if (recoveredValue293 > recoveredValue202) {
                                             recoveredValue164[0] = (short)(recoveredValue287);
                                             recoveredValue164[1] = (short)(recoveredValue288);
                                             recoveredValue164[2] = (short)(recoveredValue289);
                                             recoveredValue164[3] = (short)(recoveredValue290);
                                             recoveredValue164[4] = (short)(recoveredValue291);
                                             recoveredValue164[5] = (short)(recoveredValue292);
                                             int recoveredValue295 = 999999999;
                                             int recoveredValue296 = -1;
                                             int recoveredValue297 = 0;
                                             int recoveredValue298 = (int)(recoveredValue297);
                                             int recoveredValue299 = (int)(recoveredValue296);
                                             int recoveredValue300 = (int)(recoveredValue295);
                                             int recoveredValue301 = (int)(0);
                                             looprecoveredValue302: while (true) {
                                                if (recoveredValue301 >= recoveredValue43) {
                                                   int recoveredValue303 = (recoveredValue187 + recoveredValue300);
                                                   int recoveredValue304 = recoveredValue303;
                                                   int recoveredValue305 = recoveredValue162[recoveredValue299];
                                                   int recoveredValue306 = (recoveredValue305 + 1);
                                                   recoveredValue162[recoveredValue299] = recoveredValue306;
                                                   char[] recoveredValue307 = ((com.spire.presentation.packages.sprive)(this)).spr_u232D_;
                                                   char recoveredValue308 = (char)(recoveredValue299);
                                                   int recoveredValue309 = recoveredValue188 + (1);
                                                   recoveredValue307[recoveredValue188] = recoveredValue308;
                                                   int recoveredValue310 = recoveredValue186;
                                                   int recoveredValue311 = (int)(recoveredValue310);
                                                   int recoveredValue312 = (int)(recoveredValue186);
                                                   looprecoveredValue313: while (true) {
                                                      if (recoveredValue312 > recoveredValue202) {
                                                         int recoveredValue314 = (recoveredValue202 + 1);
                                                         int recoveredValue315 = recoveredValue314;
                                                         int recoveredValue316 = (int)(recoveredValue298);
                                                         int recoveredValue317 = (int)(recoveredValue315);
                                                         int recoveredValue318 = (int)(recoveredValue304);
                                                         int recoveredValue319 = (int)(recoveredValue309);
                                                         int recoveredValue320 = (int)(recoveredValue314);
                                                         recoveredValue185 = recoveredValue316;
                                                         recoveredValue186 = recoveredValue317;
                                                         recoveredValue187 = recoveredValue318;
                                                         recoveredValue188 = recoveredValue319;
                                                         recoveredValue189 = recoveredValue320;
                                                         continue looprecoveredValue190;
                                                      } else {
                                                         int[] recoveredValue321 = recoveredValue160[recoveredValue299];
                                                         short[] recoveredValue322 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                                         short recoveredValue323 = recoveredValue322[recoveredValue311];
                                                         int recoveredValue324 = recoveredValue321[recoveredValue323];
                                                         int recoveredValue325 = (recoveredValue324 + 1);
                                                         int recoveredValue326 = recoveredValue311 + (1);
                                                         recoveredValue321[recoveredValue323] = recoveredValue325;
                                                         int recoveredValue327 = (int)(recoveredValue326);
                                                         int recoveredValue328 = (int)(recoveredValue326);
                                                         recoveredValue311 = recoveredValue327;
                                                         recoveredValue312 = recoveredValue328;
                                                         continue looprecoveredValue313;
                                                      }
                                                   }
                                                } else {
                                                   short recoveredValue329 = recoveredValue164[recoveredValue298];
                                                   int recoveredValue336;
                                                   int recoveredValue337;
                                                   joinrecoveredValue330: {
                                             if (recoveredValue329 >= recoveredValue300) {
                                                      recoveredValue336 = (int)(recoveredValue299);
                                             recoveredValue337 = (int)(recoveredValue300);
                                                      break joinrecoveredValue330;
                                                   } else {
                                                      short recoveredValue332 = recoveredValue164[recoveredValue298];
                                                      short recoveredValue333 = recoveredValue332;
                                                      int recoveredValue334 = recoveredValue298;
                                                      recoveredValue336 = (int)(recoveredValue334);
                                             recoveredValue337 = (int)(recoveredValue333);
                                                      break joinrecoveredValue330;
                                                   }
                                                   }
                                                   int recoveredValue338 = recoveredValue298 + (1);
                                                   int recoveredValue339 = (int)(recoveredValue338);
                                                   int recoveredValue340 = (int)(recoveredValue336);
                                                   int recoveredValue341 = (int)(recoveredValue337);
                                                   int recoveredValue342 = (int)(recoveredValue338);
                                                   recoveredValue298 = recoveredValue339;
                                                   recoveredValue299 = recoveredValue340;
                                                   recoveredValue300 = recoveredValue341;
                                                   recoveredValue301 = recoveredValue342;
                                                   continue looprecoveredValue302;
                                                }
                                             }
                                          } else {
                                             short[] recoveredValue343 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                                             short recoveredValue344 = recoveredValue343[recoveredValue286];
                                             short recoveredValue345 = recoveredValue344;
                                             char[] recoveredValue346 = recoveredValue1[0];
                                             char recoveredValue347 = recoveredValue346[recoveredValue345];
                                             int recoveredValue348 = (recoveredValue287 + recoveredValue347);
                                             short recoveredValue349 = (short)(recoveredValue348);
                                             short recoveredValue350 = recoveredValue349;
                                             char[] recoveredValue351 = recoveredValue1[1];
                                             char recoveredValue352 = recoveredValue351[recoveredValue345];
                                             int recoveredValue353 = (recoveredValue288 + recoveredValue352);
                                             short recoveredValue354 = (short)(recoveredValue353);
                                             short recoveredValue355 = recoveredValue354;
                                             char[] recoveredValue356 = recoveredValue1[2];
                                             char recoveredValue357 = recoveredValue356[recoveredValue345];
                                             int recoveredValue358 = (recoveredValue289 + recoveredValue357);
                                             short recoveredValue359 = (short)(recoveredValue358);
                                             short recoveredValue360 = recoveredValue359;
                                             char[] recoveredValue361 = recoveredValue1[3];
                                             char recoveredValue362 = recoveredValue361[recoveredValue345];
                                             int recoveredValue363 = (recoveredValue290 + recoveredValue362);
                                             short recoveredValue364 = (short)(recoveredValue363);
                                             short recoveredValue365 = recoveredValue364;
                                             char[] recoveredValue366 = recoveredValue1[4];
                                             char recoveredValue367 = recoveredValue366[recoveredValue345];
                                             int recoveredValue368 = (recoveredValue291 + recoveredValue367);
                                             short recoveredValue369 = (short)(recoveredValue368);
                                             short recoveredValue370 = recoveredValue369;
                                             char[] recoveredValue371 = recoveredValue1[5];
                                             char recoveredValue372 = recoveredValue371[recoveredValue345];
                                             int recoveredValue373 = recoveredValue286 + (1);
                                             int recoveredValue374 = (recoveredValue292 + recoveredValue372);
                                             short recoveredValue375 = (short)(recoveredValue374);
                                             short recoveredValue376 = recoveredValue375;
                                             int recoveredValue377 = (int)(recoveredValue373);
                                             int recoveredValue378 = (int)(recoveredValue350);
                                             int recoveredValue379 = (int)(recoveredValue355);
                                             int recoveredValue380 = (int)(recoveredValue360);
                                             int recoveredValue381 = (int)(recoveredValue365);
                                             int recoveredValue382 = (int)(recoveredValue370);
                                             int recoveredValue383 = (int)(recoveredValue376);
                                             int recoveredValue384 = (int)(recoveredValue373);
                                             recoveredValue286 = recoveredValue377;
                                             recoveredValue287 = recoveredValue378;
                                             recoveredValue288 = recoveredValue379;
                                             recoveredValue289 = recoveredValue380;
                                             recoveredValue290 = recoveredValue381;
                                             recoveredValue291 = recoveredValue382;
                                             recoveredValue292 = recoveredValue383;
                                             recoveredValue293 = recoveredValue384;
                                             continue looprecoveredValue294;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue385 = recoveredValue204 + (1);
                                    recoveredValue164[recoveredValue204] = (short)(0);
                                    int recoveredValue386 = (int)(recoveredValue385);
                                    int recoveredValue387 = (int)(recoveredValue385);
                                    recoveredValue204 = recoveredValue386;
                                    recoveredValue205 = recoveredValue387;
                                    continue looprecoveredValue206;
                                 }
                              }
                           } else {
                              int recoveredValue388 = 0;
                              int recoveredValue389 = (int)(recoveredValue388);
                              int recoveredValue390 = (int)(0);
                              looprecoveredValue391: while (true) {
                                 if (recoveredValue390 >= recoveredValue43) {
                                    int recoveredValue392 = recoveredValue169 + (1);
                                    int recoveredValue393 = (int)(recoveredValue389);
                                    int recoveredValue394 = (int)(recoveredValue186);
                                    int recoveredValue395 = (int)(recoveredValue392);
                                    int recoveredValue396 = (int)(recoveredValue188);
                                    int recoveredValue397 = (int)(recoveredValue392);
                                    recoveredValue167 = recoveredValue393;
                                    recoveredValue168 = recoveredValue394;
                                    recoveredValue169 = recoveredValue395;
                                    recoveredValue170 = recoveredValue396;
                                    recoveredValue171 = recoveredValue397;
                                    continue looprecoveredValue172;
                                 } else {
                                    char[] recoveredValue398 = recoveredValue1[recoveredValue389];
                                    int[] recoveredValue399 = recoveredValue160[recoveredValue389];
                                    int recoveredValue400 = recoveredValue389 + (1);
                                    com.spire.presentation.packages.sprive.spr_u2327__u222B_((char[])(recoveredValue398), (int[])(recoveredValue399), (int)(recoveredValue5), (int)(20));
                                    int recoveredValue401 = (int)(recoveredValue400);
                                    int recoveredValue402 = (int)(recoveredValue400);
                                    recoveredValue389 = recoveredValue401;
                                    recoveredValue390 = recoveredValue402;
                                    continue looprecoveredValue391;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue403 = 0;
                        int recoveredValue404 = (int)(recoveredValue403);
                        int recoveredValue405 = (int)(0);
                        looprecoveredValue406: while (true) {
                           if (recoveredValue405 >= recoveredValue5) {
                              int recoveredValue407 = recoveredValue179 + (1);
                              int recoveredValue408 = (int)(recoveredValue407);
                              int recoveredValue409 = (int)(recoveredValue407);
                              recoveredValue179 = recoveredValue408;
                              recoveredValue180 = recoveredValue409;
                              continue looprecoveredValue181;
                           } else {
                              int[] recoveredValue410 = recoveredValue160[recoveredValue179];
                              int recoveredValue411 = recoveredValue404 + (1);
                              recoveredValue410[recoveredValue404] = 0;
                              int recoveredValue412 = (int)(recoveredValue411);
                              int recoveredValue413 = (int)(recoveredValue411);
                              recoveredValue404 = recoveredValue412;
                              recoveredValue405 = recoveredValue413;
                              continue looprecoveredValue406;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue414 = recoveredValue175 + (1);
                  recoveredValue162[recoveredValue175] = 0;
                  int recoveredValue415 = (int)(recoveredValue414);
                  int recoveredValue416 = (int)(recoveredValue414);
                  recoveredValue175 = recoveredValue415;
                  recoveredValue176 = recoveredValue416;
                  continue looprecoveredValue177;
               }
            }
         }
      }
      }
      int[][] recoveredValue421 = (int[][])((java.lang.Object)(null));
      int[][] recoveredValue422 = recoveredValue421;
      java.lang.Object recoveredValue423 = null;
      java.lang.Object recoveredValue424 = null;
      joinrecoveredValue425: {
if (recoveredValue43 < 8) {
         
         break joinrecoveredValue425;
      } else {
         com.spire.presentation.packages.sprive.spr_u222E__u222B_();
         
         break joinrecoveredValue425;
      }
      }
      joinrecoveredValue428: {
if (recoveredValue420 >= 32768) {
         com.spire.presentation.packages.sprive.spr_u222E__u222B_();
         
         break joinrecoveredValue428;
      } else {
         if (recoveredValue420 <= 18002) {
            
            break joinrecoveredValue428;
         } else {
            com.spire.presentation.packages.sprive.spr_u222E__u222B_();
            
            break joinrecoveredValue428;
         }
      }
      }
      char[] recoveredValue432 = new char[6];
      char[] recoveredValue433 = recoveredValue432;
      int recoveredValue434 = 0;
      int recoveredValue436 = (int)(recoveredValue434);
      int recoveredValue437 = (int)(0);
      int recoveredValue444;
      loopExitrecoveredValue435: {
looprecoveredValue438: while (true) {
         if (recoveredValue437 >= recoveredValue43) {
            recoveredValue444 = (int)(recoveredValue436);
            break loopExitrecoveredValue435;
         } else {
            char recoveredValue440 = (char)(recoveredValue436);
            int recoveredValue441 = recoveredValue436 + (1);
            recoveredValue433[recoveredValue436] = recoveredValue440;
            int recoveredValue442 = (int)(recoveredValue441);
            int recoveredValue443 = (int)(recoveredValue441);
            recoveredValue436 = recoveredValue442;
            recoveredValue437 = recoveredValue443;
            continue looprecoveredValue438;
         }
      }
      }
      int recoveredValue445 = 0;
      int recoveredValue447 = (int)(recoveredValue445);
      int recoveredValue448 = (int)(0);
      int recoveredValue473;
      loopExitrecoveredValue446: {
looprecoveredValue449: while (true) {
         if (recoveredValue448 >= recoveredValue420) {
            recoveredValue473 = (int)(recoveredValue447);
            break loopExitrecoveredValue446;
         } else {
            char[] recoveredValue451 = ((com.spire.presentation.packages.sprive)(this)).spr_u232D_;
            char recoveredValue452 = recoveredValue451[recoveredValue447];
            char recoveredValue453 = recoveredValue452;
            int recoveredValue454 = 0;
            char recoveredValue455 = recoveredValue433[0];
            char recoveredValue456 = recoveredValue455;
            int recoveredValue457 = (int)(recoveredValue454);
            int recoveredValue458 = (int)(recoveredValue456);
            int recoveredValue459 = (int)(recoveredValue453);
            looprecoveredValue460: while (true) {
               if (recoveredValue459 == recoveredValue458) {
                  recoveredValue433[0] = (char)(recoveredValue458);
                  char[] recoveredValue461 = ((com.spire.presentation.packages.sprive)(this)).spr_uFE3B_;
                  char recoveredValue462 = (char)(recoveredValue457);
                  int recoveredValue463 = recoveredValue447 + (1);
                  recoveredValue461[recoveredValue447] = recoveredValue462;
                  int recoveredValue464 = (int)(recoveredValue463);
                  int recoveredValue465 = (int)(recoveredValue463);
                  recoveredValue447 = recoveredValue464;
                  recoveredValue448 = recoveredValue465;
                  continue looprecoveredValue449;
               } else {
                  int recoveredValue466 = recoveredValue458;
                  int recoveredValue467 = recoveredValue457 + (1);
                  char recoveredValue468 = recoveredValue433[recoveredValue467];
                  char recoveredValue469 = recoveredValue468;
                  recoveredValue433[recoveredValue467] = (char)(recoveredValue466);
                  int recoveredValue470 = (int)(recoveredValue467);
                  int recoveredValue471 = (int)(recoveredValue469);
                  int recoveredValue472 = (int)(recoveredValue453);
                  recoveredValue457 = recoveredValue470;
                  recoveredValue458 = recoveredValue471;
                  recoveredValue459 = recoveredValue472;
                  continue looprecoveredValue460;
               }
            }
         }
      }
      }
      int[][] recoveredValue474 = new int[6][258];
      int[][] recoveredValue475 = recoveredValue474;
      int recoveredValue476 = 0;
      int recoveredValue478 = (int)(recoveredValue476);
      int recoveredValue479 = (int)(recoveredValue473);
      int recoveredValue480 = (int)(0);
      int recoveredValue526;
      int recoveredValue527;
      loopExitrecoveredValue477: {
looprecoveredValue481: while (true) {
         if (recoveredValue480 >= recoveredValue43) {
            recoveredValue526 = (int)(recoveredValue478);
recoveredValue527 = (int)(recoveredValue479);
            break loopExitrecoveredValue477;
         } else {
            int recoveredValue483 = 32;
            int recoveredValue484 = 0;
            int recoveredValue485 = 0;
            int recoveredValue486 = (int)(recoveredValue485);
            int recoveredValue487 = (int)(recoveredValue483);
            int recoveredValue488 = (int)(recoveredValue484);
            int recoveredValue489 = (int)(0);
            looprecoveredValue490: while (true) {
               if (recoveredValue489 >= recoveredValue5) {
                  joinrecoveredValue491: {
            if (recoveredValue488 <= 20) {
                     
                     break joinrecoveredValue491;
                  } else {
                     com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                     
                     break joinrecoveredValue491;
                  }
                  }
                  joinrecoveredValue494: {
            if (recoveredValue487 >= 1) {
                     
                     break joinrecoveredValue494;
                  } else {
                     com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                     
                     break joinrecoveredValue494;
                  }
                  }
                  int[] recoveredValue497 = recoveredValue475[recoveredValue478];
                  char[] recoveredValue498 = recoveredValue1[recoveredValue478];
                  int recoveredValue499 = recoveredValue478 + (1);
                  this.spr_u215D__u222B_((int[])(recoveredValue497), (char[])(recoveredValue498), (int)(recoveredValue487), (int)(recoveredValue488), (int)(recoveredValue5));
                  int recoveredValue500 = (int)(recoveredValue499);
                  int recoveredValue501 = (int)(recoveredValue486);
                  int recoveredValue502 = (int)(recoveredValue499);
                  recoveredValue478 = recoveredValue500;
                  recoveredValue479 = recoveredValue501;
                  recoveredValue480 = recoveredValue502;
                  continue looprecoveredValue481;
               } else {
                  char[] recoveredValue503 = recoveredValue1[recoveredValue478];
                  char recoveredValue504 = recoveredValue503[recoveredValue486];
                  int recoveredValue511;
                  joinrecoveredValue505: {
            if (recoveredValue504 <= recoveredValue488) {
                     recoveredValue511 = (int)(recoveredValue488);
                     break joinrecoveredValue505;
                  } else {
                     char[] recoveredValue507 = recoveredValue1[recoveredValue478];
                     char recoveredValue508 = recoveredValue507[recoveredValue486];
                     char recoveredValue509 = recoveredValue508;
                     recoveredValue511 = (int)(recoveredValue509);
                     break joinrecoveredValue505;
                  }
                  }
                  char[] recoveredValue512 = recoveredValue1[recoveredValue478];
                  char recoveredValue513 = recoveredValue512[recoveredValue486];
                  int recoveredValue520;
                  joinrecoveredValue514: {
            if (recoveredValue513 >= recoveredValue487) {
                     recoveredValue520 = (int)(recoveredValue487);
                     break joinrecoveredValue514;
                  } else {
                     char[] recoveredValue516 = recoveredValue1[recoveredValue478];
                     char recoveredValue517 = recoveredValue516[recoveredValue486];
                     char recoveredValue518 = recoveredValue517;
                     recoveredValue520 = (int)(recoveredValue518);
                     break joinrecoveredValue514;
                  }
                  }
                  int recoveredValue521 = recoveredValue486 + (1);
                  int recoveredValue522 = (int)(recoveredValue521);
                  int recoveredValue523 = (int)(recoveredValue520);
                  int recoveredValue524 = (int)(recoveredValue511);
                  int recoveredValue525 = (int)(recoveredValue521);
                  recoveredValue486 = recoveredValue522;
                  recoveredValue487 = recoveredValue523;
                  recoveredValue488 = recoveredValue524;
                  recoveredValue489 = recoveredValue525;
                  continue looprecoveredValue490;
               }
            }
         }
      }
      }
      boolean[] recoveredValue528 = new boolean[16];
      boolean[] recoveredValue529 = recoveredValue528;
      int recoveredValue530 = 0;
      int recoveredValue532 = (int)(recoveredValue530);
      int recoveredValue533 = (int)(0);
      int recoveredValue553;
      loopExitrecoveredValue531: {
looprecoveredValue534: while (true) {
         if (recoveredValue533 >= 16) {
            recoveredValue553 = (int)(recoveredValue532);
            break loopExitrecoveredValue531;
         } else {
            recoveredValue529[recoveredValue532] = ((0 & 1) != 0);
            int recoveredValue536 = 0;
            int recoveredValue537 = (int)(recoveredValue536);
            int recoveredValue538 = (int)(0);
            looprecoveredValue539: while (true) {
               if (recoveredValue538 >= 16) {
                  int recoveredValue540 = recoveredValue532 + (1);
                  int recoveredValue541 = (int)(recoveredValue540);
                  int recoveredValue542 = (int)(recoveredValue540);
                  recoveredValue532 = recoveredValue541;
                  recoveredValue533 = recoveredValue542;
                  continue looprecoveredValue534;
               } else {
                  boolean[] recoveredValue543 = ((com.spire.presentation.packages.sprive)(this)).spr_u233A_;
                  int recoveredValue544 = (recoveredValue532 * 16);
                  int recoveredValue545 = (recoveredValue544 + recoveredValue537);
                  boolean recoveredValue546 = recoveredValue543[recoveredValue545];
                  joinrecoveredValue547: {
            if ((recoveredValue546 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue547;
                  } else {
                     recoveredValue529[recoveredValue532] = ((1 & 1) != 0);
                     
                     break joinrecoveredValue547;
                  }
                  }
                  int recoveredValue550 = recoveredValue537 + (1);
                  int recoveredValue551 = (int)(recoveredValue550);
                  int recoveredValue552 = (int)(recoveredValue550);
                  recoveredValue537 = recoveredValue551;
                  recoveredValue538 = recoveredValue552;
                  continue looprecoveredValue539;
               }
            }
         }
      }
      }
      int recoveredValue554 = 0;
      int recoveredValue556 = (int)(recoveredValue554);
      int recoveredValue557 = (int)(0);
      int recoveredValue567;
      loopExitrecoveredValue555: {
looprecoveredValue558: while (true) {
         if (recoveredValue557 >= 16) {
            recoveredValue567 = (int)(recoveredValue556);
            break loopExitrecoveredValue555;
         } else {
            boolean recoveredValue560 = recoveredValue529[recoveredValue556];
            joinrecoveredValue561: {
      if ((recoveredValue560 ? 1 : 0) == 0) {
               this.spr_u2109__u21C6_((int)(1), (int)(0));
               
               break joinrecoveredValue561;
            } else {
               this.spr_u2109__u21C6_((int)(1), (int)(1));
               
               break joinrecoveredValue561;
            }
            }
            int recoveredValue564 = recoveredValue556 + (1);
            int recoveredValue565 = (int)(recoveredValue564);
            int recoveredValue566 = (int)(recoveredValue564);
            recoveredValue556 = recoveredValue565;
            recoveredValue557 = recoveredValue566;
            continue looprecoveredValue558;
         }
      }
      }
      int recoveredValue568 = 0;
      int recoveredValue570 = (int)(recoveredValue568);
      int recoveredValue571 = (int)(0);
      int recoveredValue595;
      loopExitrecoveredValue569: {
looprecoveredValue572: while (true) {
         if (recoveredValue571 >= 16) {
            recoveredValue595 = (int)(recoveredValue570);
            break loopExitrecoveredValue569;
         } else {
            boolean recoveredValue574 = recoveredValue529[recoveredValue570];
            if ((recoveredValue574 ? 1 : 0) == 0) {
               int recoveredValue575 = recoveredValue570 + (1);
               int recoveredValue576 = (int)(recoveredValue575);
               int recoveredValue577 = (int)(recoveredValue575);
               recoveredValue570 = recoveredValue576;
               recoveredValue571 = recoveredValue577;
               continue looprecoveredValue572;
            } else {
               int recoveredValue578 = 0;
               int recoveredValue579 = (int)(recoveredValue578);
               int recoveredValue580 = (int)(0);
               looprecoveredValue581: while (true) {
                  if (recoveredValue580 >= 16) {
                     int recoveredValue582 = recoveredValue570 + (1);
                     int recoveredValue583 = (int)(recoveredValue582);
                     int recoveredValue584 = (int)(recoveredValue582);
                     recoveredValue570 = recoveredValue583;
                     recoveredValue571 = recoveredValue584;
                     continue looprecoveredValue572;
                  } else {
                     boolean[] recoveredValue585 = ((com.spire.presentation.packages.sprive)(this)).spr_u233A_;
                     int recoveredValue586 = (recoveredValue570 * 16);
                     int recoveredValue587 = (recoveredValue586 + recoveredValue579);
                     boolean recoveredValue588 = recoveredValue585[recoveredValue587];
                     joinrecoveredValue589: {
               if ((recoveredValue588 ? 1 : 0) == 0) {
                        this.spr_u2109__u21C6_((int)(1), (int)(0));
                        
                        break joinrecoveredValue589;
                     } else {
                        this.spr_u2109__u21C6_((int)(1), (int)(1));
                        
                        break joinrecoveredValue589;
                     }
                     }
                     int recoveredValue592 = recoveredValue579 + (1);
                     int recoveredValue593 = (int)(recoveredValue592);
                     int recoveredValue594 = (int)(recoveredValue592);
                     recoveredValue579 = recoveredValue593;
                     recoveredValue580 = recoveredValue594;
                     continue looprecoveredValue581;
                  }
               }
            }
         }
      }
      }
      this.spr_u2109__u21C6_((int)(3), (int)(recoveredValue43));
      this.spr_u2109__u21C6_((int)(15), (int)(recoveredValue420));
      int recoveredValue596 = 0;
      int recoveredValue597 = (int)(recoveredValue596);
      int recoveredValue598 = (int)(0);
      looprecoveredValue599: while (true) {
         if (recoveredValue598 >= recoveredValue420) {
            int recoveredValue600 = 0;
            int recoveredValue601 = (int)(recoveredValue600);
            int recoveredValue602 = (int)(recoveredValue597);
            int recoveredValue603 = (int)(0);
            looprecoveredValue604: while (true) {
               if (recoveredValue603 >= recoveredValue43) {
                  int recoveredValue605 = 0;
                  int recoveredValue606 = 0;
                  int recoveredValue607 = (int)(recoveredValue602);
                  int recoveredValue608 = (int)(recoveredValue606);
                  int recoveredValue609 = (int)(recoveredValue605);
                  int recoveredValue610 = (int)(0);
                  looprecoveredValue611: while (true) {
                     int recoveredValue612 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
                     if (recoveredValue610 < recoveredValue612) {
                        int recoveredValue613 = (recoveredValue608 + 50);
                        int recoveredValue614 = (recoveredValue613 - 1);
                        int recoveredValue615 = recoveredValue614;
                        int recoveredValue616 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
                        int recoveredValue623;
                        joinrecoveredValue617: {
                  if (recoveredValue614 < recoveredValue616) {
                           recoveredValue623 = (int)(recoveredValue615);
                           break joinrecoveredValue617;
                        } else {
                           int recoveredValue619 = ((com.spire.presentation.packages.sprive)(this)).spr_u2021_;
                           int recoveredValue620 = (recoveredValue619 - 1);
                           int recoveredValue621 = recoveredValue620;
                           recoveredValue623 = (int)(recoveredValue621);
                           break joinrecoveredValue617;
                        }
                        }
                        int recoveredValue624 = recoveredValue608;
                        int recoveredValue625 = (int)(recoveredValue624);
                        int recoveredValue626 = (int)(recoveredValue608);
                        looprecoveredValue627: while (true) {
                           if (recoveredValue626 > recoveredValue623) {
                              int recoveredValue628 = recoveredValue609 + (1);
                              int recoveredValue629 = (recoveredValue623 + 1);
                              int recoveredValue630 = recoveredValue629;
                              int recoveredValue631 = (int)(recoveredValue625);
                              int recoveredValue632 = (int)(recoveredValue630);
                              int recoveredValue633 = (int)(recoveredValue628);
                              int recoveredValue634 = (int)(recoveredValue630);
                              recoveredValue607 = recoveredValue631;
                              recoveredValue608 = recoveredValue632;
                              recoveredValue609 = recoveredValue633;
                              recoveredValue610 = recoveredValue634;
                              continue looprecoveredValue611;
                           } else {
                              char[] recoveredValue635 = ((com.spire.presentation.packages.sprive)(this)).spr_u232D_;
                              char recoveredValue636 = recoveredValue635[recoveredValue609];
                              char[] recoveredValue637 = recoveredValue1[recoveredValue636];
                              short[] recoveredValue638 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                              short recoveredValue639 = recoveredValue638[recoveredValue625];
                              char recoveredValue640 = recoveredValue637[recoveredValue639];
                              char[] recoveredValue641 = ((com.spire.presentation.packages.sprive)(this)).spr_u232D_;
                              char recoveredValue642 = recoveredValue641[recoveredValue609];
                              int[] recoveredValue643 = recoveredValue475[recoveredValue642];
                              short[] recoveredValue644 = ((com.spire.presentation.packages.sprive)(this)).spr_u2327_;
                              short recoveredValue645 = recoveredValue644[recoveredValue625];
                              int recoveredValue646 = recoveredValue625 + (1);
                              int recoveredValue647 = recoveredValue643[recoveredValue645];
                              this.spr_u2109__u21C6_((int)(recoveredValue640), (int)(recoveredValue647));
                              int recoveredValue648 = (int)(recoveredValue646);
                              int recoveredValue649 = (int)(recoveredValue646);
                              recoveredValue625 = recoveredValue648;
                              recoveredValue626 = recoveredValue649;
                              continue looprecoveredValue627;
                           }
                        }
                     } else {
                        joinrecoveredValue650: {
                  if (recoveredValue609 == recoveredValue420) {
                           
                           break joinrecoveredValue650;
                        } else {
                           com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                           
                           break joinrecoveredValue650;
                        }
                        }
                        return;
                     }
                  }
               } else {
                  char[] recoveredValue653 = recoveredValue1[recoveredValue601];
                  char recoveredValue654 = recoveredValue653[0];
                  char recoveredValue655 = recoveredValue654;
                  this.spr_u2109__u21C6_((int)(5), (int)(recoveredValue655));
                  int recoveredValue656 = 0;
                  int recoveredValue657 = (int)(recoveredValue656);
                  int recoveredValue658 = (int)(recoveredValue655);
                  int recoveredValue659 = (int)(0);
                  looprecoveredValue660: while (true) {
                     if (recoveredValue659 >= recoveredValue5) {
                        int recoveredValue661 = recoveredValue601 + (1);
                        int recoveredValue662 = (int)(recoveredValue661);
                        int recoveredValue663 = (int)(recoveredValue657);
                        int recoveredValue664 = (int)(recoveredValue661);
                        recoveredValue601 = recoveredValue662;
                        recoveredValue602 = recoveredValue663;
                        recoveredValue603 = recoveredValue664;
                        continue looprecoveredValue604;
                     } else {
                        int recoveredValue665 = (int)(recoveredValue658);
                        int recoveredValue666 = (int)(recoveredValue658);
                        looprecoveredValue667: while (true) {
                           char[] recoveredValue668 = recoveredValue1[recoveredValue601];
                           char recoveredValue669 = recoveredValue668[recoveredValue657];
                           if (recoveredValue666 >= recoveredValue669) {
                              int recoveredValue670 = (int)(recoveredValue665);
                              int recoveredValue671 = (int)(recoveredValue665);
                              looprecoveredValue672: while (true) {
                                 char[] recoveredValue673 = recoveredValue1[recoveredValue601];
                                 char recoveredValue674 = recoveredValue673[recoveredValue657];
                                 if (recoveredValue671 <= recoveredValue674) {
                                    int recoveredValue675 = recoveredValue657 + (1);
                                    this.spr_u2109__u21C6_((int)(1), (int)(0));
                                    int recoveredValue676 = (int)(recoveredValue675);
                                    int recoveredValue677 = (int)(recoveredValue670);
                                    int recoveredValue678 = (int)(recoveredValue675);
                                    recoveredValue657 = recoveredValue676;
                                    recoveredValue658 = recoveredValue677;
                                    recoveredValue659 = recoveredValue678;
                                    continue looprecoveredValue660;
                                 } else {
                                    int recoveredValue679 = recoveredValue670 + (-1);
                                    this.spr_u2109__u21C6_((int)(2), (int)(3));
                                    int recoveredValue680 = (int)(recoveredValue679);
                                    int recoveredValue681 = (int)(recoveredValue679);
                                    recoveredValue670 = recoveredValue680;
                                    recoveredValue671 = recoveredValue681;
                                    continue looprecoveredValue672;
                                 }
                              }
                           } else {
                              int recoveredValue682 = recoveredValue665 + (1);
                              this.spr_u2109__u21C6_((int)(2), (int)(2));
                              int recoveredValue683 = (int)(recoveredValue682);
                              int recoveredValue684 = (int)(recoveredValue682);
                              recoveredValue665 = recoveredValue683;
                              recoveredValue666 = recoveredValue684;
                              continue looprecoveredValue667;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue685 = 0;
            int recoveredValue686 = (int)(recoveredValue685);
            int recoveredValue687 = (int)(0);
            looprecoveredValue688: while (true) {
               char[] recoveredValue689 = ((com.spire.presentation.packages.sprive)(this)).spr_uFE3B_;
               char recoveredValue690 = recoveredValue689[recoveredValue597];
               if (recoveredValue687 >= recoveredValue690) {
                  int recoveredValue691 = recoveredValue597 + (1);
                  this.spr_u2109__u21C6_((int)(1), (int)(0));
                  int recoveredValue692 = (int)(recoveredValue691);
                  int recoveredValue693 = (int)(recoveredValue691);
                  recoveredValue597 = recoveredValue692;
                  recoveredValue598 = recoveredValue693;
                  continue looprecoveredValue599;
               } else {
                  int recoveredValue694 = recoveredValue686 + (1);
                  this.spr_u2109__u21C6_((int)(1), (int)(1));
                  int recoveredValue695 = (int)(recoveredValue694);
                  int recoveredValue696 = (int)(recoveredValue694);
                  recoveredValue686 = recoveredValue695;
                  recoveredValue687 = recoveredValue696;
                  continue looprecoveredValue688;
               }
            }
         }
      }
   }

   private void spr_u2247__u222B_() {
      int[] recoveredValue0 = new int[256];
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = new int[256];
      int[] recoveredValue3 = recoveredValue2;
      boolean[] recoveredValue4 = new boolean[256];
      boolean[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(0);
      int recoveredValue25;
      loopExitrecoveredValue7: {
looprecoveredValue10: while (true) {
         if (recoveredValue9 >= 20) {
            recoveredValue25 = (int)(recoveredValue8);
            break loopExitrecoveredValue7;
         } else {
            char[] recoveredValue12 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
            int recoveredValue13 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
            int recoveredValue14 = (recoveredValue13 + recoveredValue8);
            int recoveredValue15 = (recoveredValue14 + 2);
            char[] recoveredValue16 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
            int recoveredValue17 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
            int recoveredValue18 = (recoveredValue17 + 1);
            int recoveredValue19 = (recoveredValue8 % recoveredValue18);
            int recoveredValue20 = (recoveredValue19 + 1);
            char recoveredValue21 = recoveredValue16[recoveredValue20];
            int recoveredValue22 = recoveredValue8 + (1);
            recoveredValue12[recoveredValue15] = recoveredValue21;
            int recoveredValue23 = (int)(recoveredValue22);
            int recoveredValue24 = (int)(recoveredValue22);
            recoveredValue8 = recoveredValue23;
            recoveredValue9 = recoveredValue24;
            continue looprecoveredValue10;
         }
      }
      }
      int recoveredValue26 = 0;
      int recoveredValue28 = (int)(recoveredValue26);
      int recoveredValue29 = (int)(0);
      int recoveredValue38;
      loopExitrecoveredValue27: {
looprecoveredValue30: while (true) {
         int recoveredValue31 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
         int recoveredValue32 = (recoveredValue31 + 20);
         if (recoveredValue29 > recoveredValue32) {
            recoveredValue38 = (int)(recoveredValue28);
            break loopExitrecoveredValue27;
         } else {
            int[] recoveredValue34 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
            int recoveredValue35 = recoveredValue28 + (1);
            recoveredValue34[recoveredValue28] = 0;
            int recoveredValue36 = (int)(recoveredValue35);
            int recoveredValue37 = (int)(recoveredValue35);
            recoveredValue28 = recoveredValue36;
            recoveredValue29 = recoveredValue37;
            continue looprecoveredValue30;
         }
      }
      }
      char[] recoveredValue39 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      char[] recoveredValue40 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue41 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
      int recoveredValue42 = (recoveredValue41 + 1);
      char recoveredValue43 = recoveredValue40[recoveredValue42];
      recoveredValue39[0] = recoveredValue43;
      int recoveredValue44 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
      if (recoveredValue44 >= 4000) {
         int recoveredValue45 = 0;
         int recoveredValue46 = 0;
         int recoveredValue48 = (int)(recoveredValue46);
         int recoveredValue49 = (int)(0);
         int recoveredValue55;
         loopExitrecoveredValue47: {
   looprecoveredValue50: while (true) {
            if (recoveredValue49 > 255) {
               recoveredValue55 = (int)(recoveredValue48);
               break loopExitrecoveredValue47;
            } else {
               int recoveredValue52 = recoveredValue48 + (1);
               recoveredValue5[recoveredValue48] = ((0 & 1) != 0);
               int recoveredValue53 = (int)(recoveredValue52);
               int recoveredValue54 = (int)(recoveredValue52);
               recoveredValue48 = recoveredValue53;
               recoveredValue49 = recoveredValue54;
               continue looprecoveredValue50;
            }
         }
         }
         int recoveredValue56 = 0;
         int recoveredValue58 = (int)(recoveredValue56);
         int recoveredValue59 = (int)(0);
         int recoveredValue66;
         loopExitrecoveredValue57: {
   looprecoveredValue60: while (true) {
            if (recoveredValue59 > 65536) {
               recoveredValue66 = (int)(recoveredValue58);
               break loopExitrecoveredValue57;
            } else {
               int[] recoveredValue62 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
               int recoveredValue63 = recoveredValue58 + (1);
               recoveredValue62[recoveredValue58] = 0;
               int recoveredValue64 = (int)(recoveredValue63);
               int recoveredValue65 = (int)(recoveredValue63);
               recoveredValue58 = recoveredValue64;
               recoveredValue59 = recoveredValue65;
               continue looprecoveredValue60;
            }
         }
         }
         char[] recoveredValue67 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         char recoveredValue68 = recoveredValue67[0];
         char recoveredValue69 = recoveredValue68;
         int recoveredValue70 = 0;
         int recoveredValue72 = (int)(recoveredValue70);
         int recoveredValue73 = (int)(recoveredValue69);
         int recoveredValue74 = (int)(0);
         int recoveredValue92;
         int recoveredValue93;
         loopExitrecoveredValue71: {
   looprecoveredValue75: while (true) {
            int recoveredValue76 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
            if (recoveredValue74 > recoveredValue76) {
               recoveredValue92 = (int)(recoveredValue72);
   recoveredValue93 = (int)(recoveredValue73);
               break loopExitrecoveredValue71;
            } else {
               char[] recoveredValue78 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
               int recoveredValue79 = (recoveredValue72 + 1);
               char recoveredValue80 = recoveredValue78[recoveredValue79];
               char recoveredValue81 = recoveredValue80;
               int[] recoveredValue82 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
               int recoveredValue83 = (recoveredValue73 << 8);
               int recoveredValue84 = (recoveredValue83 + recoveredValue81);
               int recoveredValue85 = recoveredValue82[recoveredValue84];
               int recoveredValue86 = (recoveredValue85 + 1);
               int recoveredValue87 = recoveredValue72 + (1);
               recoveredValue82[recoveredValue84] = recoveredValue86;
               char recoveredValue88 = recoveredValue81;
               int recoveredValue89 = (int)(recoveredValue87);
               int recoveredValue90 = (int)(recoveredValue88);
               int recoveredValue91 = (int)(recoveredValue87);
               recoveredValue72 = recoveredValue89;
               recoveredValue73 = recoveredValue90;
               recoveredValue74 = recoveredValue91;
               continue looprecoveredValue75;
            }
         }
         }
         int recoveredValue94 = 1;
         int recoveredValue96 = (int)(recoveredValue94);
         int recoveredValue97 = (int)(1);
         int recoveredValue109;
         loopExitrecoveredValue95: {
   looprecoveredValue98: while (true) {
            if (recoveredValue97 > 65536) {
               recoveredValue109 = (int)(recoveredValue96);
               break loopExitrecoveredValue95;
            } else {
               int[] recoveredValue100 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
               int recoveredValue101 = recoveredValue100[recoveredValue96];
               int[] recoveredValue102 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
               int recoveredValue103 = (recoveredValue96 - 1);
               int recoveredValue104 = recoveredValue102[recoveredValue103];
               int recoveredValue105 = (recoveredValue101 + recoveredValue104);
               int recoveredValue106 = recoveredValue96 + (1);
               recoveredValue100[recoveredValue96] = recoveredValue105;
               int recoveredValue107 = (int)(recoveredValue106);
               int recoveredValue108 = (int)(recoveredValue106);
               recoveredValue96 = recoveredValue107;
               recoveredValue97 = recoveredValue108;
               continue looprecoveredValue98;
            }
         }
         }
         char[] recoveredValue110 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         char recoveredValue111 = recoveredValue110[1];
         char recoveredValue112 = recoveredValue111;
         int recoveredValue113 = 0;
         int recoveredValue115 = (int)(recoveredValue113);
         int recoveredValue116 = (int)(recoveredValue112);
         int recoveredValue117 = (int)(0);
         int recoveredValue139;
         int recoveredValue140;
         loopExitrecoveredValue114: {
   looprecoveredValue118: while (true) {
            int recoveredValue119 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
            if (recoveredValue117 >= recoveredValue119) {
               recoveredValue139 = (int)(recoveredValue115);
   recoveredValue140 = (int)(recoveredValue116);
               break loopExitrecoveredValue114;
            } else {
               char[] recoveredValue121 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
               int recoveredValue122 = (recoveredValue115 + 2);
               char recoveredValue123 = recoveredValue121[recoveredValue122];
               char recoveredValue124 = recoveredValue123;
               int recoveredValue125 = (recoveredValue116 << 8);
               int recoveredValue126 = (recoveredValue125 + recoveredValue124);
               int recoveredValue127 = recoveredValue126;
               char recoveredValue128 = recoveredValue124;
               int[] recoveredValue129 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
               int recoveredValue130 = recoveredValue129[recoveredValue127];
               int recoveredValue131 = (recoveredValue130 - 1);
               recoveredValue129[recoveredValue127] = recoveredValue131;
               int[] recoveredValue132 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
               int[] recoveredValue133 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
               int recoveredValue134 = recoveredValue133[recoveredValue127];
               int recoveredValue135 = recoveredValue115 + (1);
               recoveredValue132[recoveredValue134] = recoveredValue115;
               int recoveredValue136 = (int)(recoveredValue135);
               int recoveredValue137 = (int)(recoveredValue128);
               int recoveredValue138 = (int)(recoveredValue135);
               recoveredValue115 = recoveredValue136;
               recoveredValue116 = recoveredValue137;
               recoveredValue117 = recoveredValue138;
               continue looprecoveredValue118;
            }
         }
         }
         char[] recoveredValue141 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         int recoveredValue142 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
         int recoveredValue143 = (recoveredValue142 + 1);
         char recoveredValue144 = recoveredValue141[recoveredValue143];
         int recoveredValue145 = (recoveredValue144 << 8);
         char[] recoveredValue146 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         char recoveredValue147 = recoveredValue146[1];
         int recoveredValue148 = (recoveredValue145 + recoveredValue147);
         int recoveredValue149 = recoveredValue148;
         int[] recoveredValue150 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
         int recoveredValue151 = recoveredValue150[recoveredValue149];
         int recoveredValue152 = (recoveredValue151 - 1);
         recoveredValue150[recoveredValue149] = recoveredValue152;
         int[] recoveredValue153 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
         int[] recoveredValue154 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
         int recoveredValue155 = recoveredValue154[recoveredValue149];
         int recoveredValue156 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
         recoveredValue153[recoveredValue155] = recoveredValue156;
         int recoveredValue157 = 0;
         int recoveredValue159 = (int)(recoveredValue157);
         int recoveredValue160 = (int)(0);
         int recoveredValue166;
         loopExitrecoveredValue158: {
   looprecoveredValue161: while (true) {
            if (recoveredValue160 > 255) {
               recoveredValue166 = (int)(recoveredValue159);
               break loopExitrecoveredValue158;
            } else {
               int recoveredValue163 = recoveredValue159 + (1);
               recoveredValue1[recoveredValue159] = recoveredValue159;
               int recoveredValue164 = (int)(recoveredValue163);
               int recoveredValue165 = (int)(recoveredValue163);
               recoveredValue159 = recoveredValue164;
               recoveredValue160 = recoveredValue165;
               continue looprecoveredValue161;
            }
         }
         }
         int recoveredValue167 = 1;
         int recoveredValue169 = (int)(recoveredValue167);
         int recoveredValue176;
         loopExitrecoveredValue168: {
   looprecoveredValue170: while (true) {
            int recoveredValue171 = (3 * recoveredValue169);
            int recoveredValue172 = (recoveredValue171 + 1);
            int recoveredValue173 = recoveredValue172;
            if (recoveredValue172 <= 256) {
               int recoveredValue174 = (int)(recoveredValue173);
               recoveredValue169 = recoveredValue174;
               continue looprecoveredValue170;
            } else {
               recoveredValue176 = (int)(recoveredValue173);
               break loopExitrecoveredValue168;
            }
         }
         }
         int recoveredValue178 = (int)(recoveredValue166);
         int recoveredValue179 = (int)(recoveredValue149);
         int recoveredValue180 = (int)(recoveredValue176);
         int recoveredValue236;
         int recoveredValue237;
         int recoveredValue238;
         loopExitrecoveredValue177: {
   looprecoveredValue181: while (true) {
            int recoveredValue182 = (recoveredValue180 / 3);
            int recoveredValue183 = recoveredValue182;
            int recoveredValue184 = recoveredValue182;
            int recoveredValue186 = (int)(recoveredValue184);
            int recoveredValue187 = (int)(recoveredValue179);
            int recoveredValue188 = (int)(recoveredValue184);
            int recoveredValue230;
            int recoveredValue231;
            loopExitrecoveredValue185: {
      looprecoveredValue189: while (true) {
               if (recoveredValue188 > 255) {
                  recoveredValue230 = (int)(recoveredValue186);
      recoveredValue231 = (int)(recoveredValue187);
                  break loopExitrecoveredValue185;
               } else {
                  int recoveredValue191 = recoveredValue1[recoveredValue186];
                  int recoveredValue192 = recoveredValue191;
                  int recoveredValue193 = recoveredValue186;
                  int recoveredValue194 = (int)(recoveredValue193);
                  looprecoveredValue195: while (true) {
                     int[] recoveredValue196 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                     int recoveredValue197 = (recoveredValue194 - recoveredValue183);
                     int recoveredValue198 = recoveredValue1[recoveredValue197];
                     int recoveredValue199 = (recoveredValue198 + 1);
                     int recoveredValue200 = (recoveredValue199 << 8);
                     int recoveredValue201 = recoveredValue196[recoveredValue200];
                     int[] recoveredValue202 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                     int recoveredValue203 = (recoveredValue194 - recoveredValue183);
                     int recoveredValue204 = recoveredValue1[recoveredValue203];
                     int recoveredValue205 = (recoveredValue204 << 8);
                     int recoveredValue206 = recoveredValue202[recoveredValue205];
                     int recoveredValue207 = (recoveredValue201 - recoveredValue206);
                     int[] recoveredValue208 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                     int recoveredValue209 = (recoveredValue192 + 1);
                     int recoveredValue210 = (recoveredValue209 << 8);
                     int recoveredValue211 = recoveredValue208[recoveredValue210];
                     int[] recoveredValue212 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                     int recoveredValue213 = (recoveredValue192 << 8);
                     int recoveredValue214 = recoveredValue212[recoveredValue213];
                     int recoveredValue215 = (recoveredValue211 - recoveredValue214);
                     if (recoveredValue207 <= recoveredValue215) {
                        int recoveredValue216 = recoveredValue186 + (1);
                        recoveredValue1[recoveredValue194] = recoveredValue192;
                        int recoveredValue217 = (int)(recoveredValue216);
                        int recoveredValue218 = (int)(recoveredValue194);
                        int recoveredValue219 = (int)(recoveredValue216);
                        recoveredValue186 = recoveredValue217;
                        recoveredValue187 = recoveredValue218;
                        recoveredValue188 = recoveredValue219;
                        continue looprecoveredValue189;
                     } else {
                        int recoveredValue220 = (recoveredValue194 - recoveredValue183);
                        int recoveredValue221 = recoveredValue1[recoveredValue220];
                        recoveredValue1[recoveredValue194] = recoveredValue221;
                        int recoveredValue222 = (recoveredValue194 - recoveredValue183);
                        int recoveredValue223 = recoveredValue222;
                        int recoveredValue224 = (recoveredValue183 - 1);
                        if (recoveredValue222 > recoveredValue224) {
                           int recoveredValue225 = (int)(recoveredValue223);
                           recoveredValue194 = recoveredValue225;
                           continue looprecoveredValue195;
                        } else {
                           int recoveredValue226 = recoveredValue186 + (1);
                           recoveredValue1[recoveredValue223] = recoveredValue192;
                           int recoveredValue227 = (int)(recoveredValue226);
                           int recoveredValue228 = (int)(recoveredValue223);
                           int recoveredValue229 = (int)(recoveredValue226);
                           recoveredValue186 = recoveredValue227;
                           recoveredValue187 = recoveredValue228;
                           recoveredValue188 = recoveredValue229;
                           continue looprecoveredValue189;
                        }
                     }
                  }
               }
            }
            }
            if (recoveredValue183 != 1) {
               int recoveredValue232 = (int)(recoveredValue230);
               int recoveredValue233 = (int)(recoveredValue231);
               int recoveredValue234 = (int)(recoveredValue183);
               recoveredValue178 = recoveredValue232;
               recoveredValue179 = recoveredValue233;
               recoveredValue180 = recoveredValue234;
               continue looprecoveredValue181;
            } else {
               recoveredValue236 = (int)(recoveredValue230);
   recoveredValue237 = (int)(recoveredValue231);
   recoveredValue238 = (int)(recoveredValue183);
               break loopExitrecoveredValue177;
            }
         }
         }
         int recoveredValue239 = 0;
         int recoveredValue241 = (int)(recoveredValue239);
         int recoveredValue242 = (int)(recoveredValue237);
         int recoveredValue243 = (int)(recoveredValue140);
         int recoveredValue244 = (int)(recoveredValue45);
         int recoveredValue245 = (int)(recoveredValue238);
         int recoveredValue246 = (int)(0);
         int recoveredValue530;
         int recoveredValue531;
         int recoveredValue532;
         int recoveredValue533;
         int recoveredValue534;
         loopExitrecoveredValue240: {
   looprecoveredValue247: while (true) {
            if (recoveredValue246 > 255) {
               recoveredValue530 = (int)(recoveredValue241);
   recoveredValue531 = (int)(recoveredValue242);
   recoveredValue532 = (int)(recoveredValue243);
   recoveredValue533 = (int)(recoveredValue244);
   recoveredValue534 = (int)(recoveredValue245);
               break loopExitrecoveredValue240;
            } else {
               int recoveredValue249 = recoveredValue1[recoveredValue241];
               int recoveredValue250 = recoveredValue249;
               int recoveredValue251 = 0;
               int recoveredValue253 = (int)(recoveredValue251);
               int recoveredValue254 = (int)(recoveredValue244);
               int recoveredValue255 = (int)(recoveredValue245);
               int recoveredValue256 = (int)(0);
               int recoveredValue311;
               int recoveredValue312;
               int recoveredValue313;
               loopExitrecoveredValue252: {
         looprecoveredValue257: while (true) {
                  if (recoveredValue256 > 255) {
                     recoveredValue311 = (int)(recoveredValue253);
         recoveredValue312 = (int)(recoveredValue254);
         recoveredValue313 = (int)(recoveredValue255);
                     break loopExitrecoveredValue252;
                  } else {
                     int recoveredValue259 = (recoveredValue250 << 8);
                     int recoveredValue260 = (recoveredValue259 + recoveredValue253);
                     int recoveredValue261 = recoveredValue260;
                     int[] recoveredValue262 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                     int recoveredValue263 = recoveredValue262[recoveredValue261];
                     int recoveredValue264 = (recoveredValue263 & 2097152);
                     if (recoveredValue264 == 2097152) {
                        int recoveredValue265 = recoveredValue253 + (1);
                        int recoveredValue266 = (int)(recoveredValue265);
                        int recoveredValue267 = (int)(recoveredValue254);
                        int recoveredValue268 = (int)(recoveredValue255);
                        int recoveredValue269 = (int)(recoveredValue265);
                        recoveredValue253 = recoveredValue266;
                        recoveredValue254 = recoveredValue267;
                        recoveredValue255 = recoveredValue268;
                        recoveredValue256 = recoveredValue269;
                        continue looprecoveredValue257;
                     } else {
                        int[] recoveredValue270 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                        int recoveredValue271 = recoveredValue270[recoveredValue261];
                        int recoveredValue272 = (recoveredValue271 & -2097153);
                        int recoveredValue273 = recoveredValue272;
                        int[] recoveredValue274 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                        int recoveredValue275 = (recoveredValue261 + 1);
                        int recoveredValue276 = recoveredValue274[recoveredValue275];
                        int recoveredValue277 = (recoveredValue276 & -2097153);
                        int recoveredValue278 = (recoveredValue277 - 1);
                        int recoveredValue279 = recoveredValue278;
                        if (recoveredValue278 <= recoveredValue273) {
                           int[] recoveredValue280 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                           int recoveredValue281 = recoveredValue280[recoveredValue261];
                           int recoveredValue282 = (recoveredValue281 | 2097152);
                           recoveredValue280[recoveredValue261] = recoveredValue282;
                           int recoveredValue283 = recoveredValue253 + (1);
                           int recoveredValue284 = (int)(recoveredValue283);
                           int recoveredValue285 = (int)(recoveredValue254);
                           int recoveredValue286 = (int)(recoveredValue279);
                           int recoveredValue287 = (int)(recoveredValue283);
                           recoveredValue253 = recoveredValue284;
                           recoveredValue254 = recoveredValue285;
                           recoveredValue255 = recoveredValue286;
                           recoveredValue256 = recoveredValue287;
                           continue looprecoveredValue257;
                        } else {
                           this.spr_u21A1__u222B_((int)(recoveredValue273), (int)(recoveredValue279), (int)(2));
                           int recoveredValue288 = (recoveredValue279 - recoveredValue273);
                           int recoveredValue289 = (recoveredValue288 + 1);
                           int recoveredValue290 = (recoveredValue254 + recoveredValue289);
                           int recoveredValue291 = recoveredValue290;
                           int recoveredValue292 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                           int recoveredValue293 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                           if (recoveredValue292 <= recoveredValue293) {
                              int[] recoveredValue294 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                              int recoveredValue295 = recoveredValue294[recoveredValue261];
                              int recoveredValue296 = (recoveredValue295 | 2097152);
                              recoveredValue294[recoveredValue261] = recoveredValue296;
                              int recoveredValue297 = recoveredValue253 + (1);
                              int recoveredValue298 = (int)(recoveredValue297);
                              int recoveredValue299 = (int)(recoveredValue291);
                              int recoveredValue300 = (int)(recoveredValue279);
                              int recoveredValue301 = (int)(recoveredValue297);
                              recoveredValue253 = recoveredValue298;
                              recoveredValue254 = recoveredValue299;
                              recoveredValue255 = recoveredValue300;
                              recoveredValue256 = recoveredValue301;
                              continue looprecoveredValue257;
                           } else {
                              boolean recoveredValue302 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                              if (!((recoveredValue302 ? 1 : 0) == 0)) {
                                 return;
                              }
                              int[] recoveredValue303 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                              int recoveredValue304 = recoveredValue303[recoveredValue261];
                              int recoveredValue305 = (recoveredValue304 | 2097152);
                              recoveredValue303[recoveredValue261] = recoveredValue305;
                              int recoveredValue306 = recoveredValue253 + (1);
                              int recoveredValue307 = (int)(recoveredValue306);
                              int recoveredValue308 = (int)(recoveredValue291);
                              int recoveredValue309 = (int)(recoveredValue279);
                              int recoveredValue310 = (int)(recoveredValue306);
                              recoveredValue253 = recoveredValue307;
                              recoveredValue254 = recoveredValue308;
                              recoveredValue255 = recoveredValue309;
                              recoveredValue256 = recoveredValue310;
                              continue looprecoveredValue257;
                           }
                        }
                     }
                  }
               }
               }
               recoveredValue5[recoveredValue250] = ((1 & 1) != 0);
               if (recoveredValue241 >= 255) {
                  int recoveredValue314 = 0;
                  int recoveredValue316 = (int)(recoveredValue314);
                  int recoveredValue317 = (int)(0);
                  int recoveredValue328;
                  loopExitrecoveredValue315: {
            looprecoveredValue318: while (true) {
                     if (recoveredValue317 > 255) {
                        recoveredValue328 = (int)(recoveredValue316);
                        break loopExitrecoveredValue315;
                     } else {
                        int[] recoveredValue320 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                        int recoveredValue321 = (recoveredValue316 << 8);
                        int recoveredValue322 = (recoveredValue321 + recoveredValue250);
                        int recoveredValue323 = recoveredValue320[recoveredValue322];
                        int recoveredValue324 = (recoveredValue323 & -2097153);
                        int recoveredValue325 = recoveredValue316 + (1);
                        recoveredValue3[recoveredValue316] = recoveredValue324;
                        int recoveredValue326 = (int)(recoveredValue325);
                        int recoveredValue327 = (int)(recoveredValue325);
                        recoveredValue316 = recoveredValue326;
                        recoveredValue317 = recoveredValue327;
                        continue looprecoveredValue318;
                     }
                  }
                  }
                  int[] recoveredValue329 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                  int recoveredValue330 = (recoveredValue250 << 8);
                  int recoveredValue331 = recoveredValue329[recoveredValue330];
                  int recoveredValue332 = (recoveredValue331 & -2097153);
                  int recoveredValue333 = recoveredValue332;
                  int recoveredValue335 = (int)(recoveredValue333);
                  int recoveredValue336 = (int)(recoveredValue243);
                  int recoveredValue337 = (int)(recoveredValue332);
                  int recoveredValue372;
                  int recoveredValue373;
                  loopExitrecoveredValue334: {
            looprecoveredValue338: while (true) {
                     int[] recoveredValue339 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                     int recoveredValue340 = (recoveredValue250 + 1);
                     int recoveredValue341 = (recoveredValue340 << 8);
                     int recoveredValue342 = recoveredValue339[recoveredValue341];
                     int recoveredValue343 = (recoveredValue342 & -2097153);
                     if (recoveredValue337 >= recoveredValue343) {
                        recoveredValue372 = (int)(recoveredValue335);
            recoveredValue373 = (int)(recoveredValue336);
                        break loopExitrecoveredValue334;
                     } else {
                        char[] recoveredValue345 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                        int[] recoveredValue346 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                        int recoveredValue347 = recoveredValue346[recoveredValue335];
                        char recoveredValue348 = recoveredValue345[recoveredValue347];
                        char recoveredValue349 = recoveredValue348;
                        boolean recoveredValue350 = recoveredValue5[recoveredValue348];
                        joinrecoveredValue351: {
                  if ((recoveredValue350 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue351;
                        } else {
                           int[] recoveredValue353 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                           int recoveredValue354 = recoveredValue3[recoveredValue349];
                           int[] recoveredValue355 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                           int recoveredValue356 = recoveredValue355[recoveredValue335];
                           int recoveredValue364;
                           joinrecoveredValue357: {
                     if (recoveredValue356 != 0) {
                              int[] recoveredValue358 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                              int recoveredValue359 = recoveredValue358[recoveredValue335];
                              int recoveredValue360 = (recoveredValue359 - 1);
                              recoveredValue364 = (int)(recoveredValue360);
                              break joinrecoveredValue357;
                           } else {
                              int recoveredValue362 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
                              recoveredValue364 = (int)(recoveredValue362);
                              break joinrecoveredValue357;
                           }
                           }
                           recoveredValue353[recoveredValue354] = recoveredValue364;
                           int recoveredValue365 = recoveredValue3[recoveredValue349];
                           int recoveredValue366 = (recoveredValue365 + 1);
                           recoveredValue3[recoveredValue349] = recoveredValue366;
                           
                           break joinrecoveredValue351;
                        }
                        }
                        int recoveredValue368 = recoveredValue335 + (1);
                        int recoveredValue369 = (int)(recoveredValue368);
                        int recoveredValue370 = (int)(recoveredValue349);
                        int recoveredValue371 = (int)(recoveredValue368);
                        recoveredValue335 = recoveredValue369;
                        recoveredValue336 = recoveredValue370;
                        recoveredValue337 = recoveredValue371;
                        continue looprecoveredValue338;
                     }
                  }
                  }
                  int recoveredValue374 = 0;
                  int recoveredValue376 = (int)(recoveredValue374);
                  int recoveredValue377 = (int)(0);
                  int recoveredValue388;
                  loopExitrecoveredValue375: {
            looprecoveredValue378: while (true) {
                     if (recoveredValue377 > 255) {
                        recoveredValue388 = (int)(recoveredValue376);
                        break loopExitrecoveredValue375;
                     } else {
                        int[] recoveredValue380 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                        int recoveredValue381 = (recoveredValue376 << 8);
                        int recoveredValue382 = (recoveredValue381 + recoveredValue250);
                        int recoveredValue383 = recoveredValue380[recoveredValue382];
                        int recoveredValue384 = (recoveredValue383 | 2097152);
                        int recoveredValue385 = recoveredValue376 + (1);
                        recoveredValue380[recoveredValue382] = recoveredValue384;
                        int recoveredValue386 = (int)(recoveredValue385);
                        int recoveredValue387 = (int)(recoveredValue385);
                        recoveredValue376 = recoveredValue386;
                        recoveredValue377 = recoveredValue387;
                        continue looprecoveredValue378;
                     }
                  }
                  }
                  int recoveredValue389 = recoveredValue241 + (1);
                  int recoveredValue390 = (int)(recoveredValue389);
                  int recoveredValue391 = (int)(recoveredValue388);
                  int recoveredValue392 = (int)(recoveredValue373);
                  int recoveredValue393 = (int)(recoveredValue312);
                  int recoveredValue394 = (int)(recoveredValue313);
                  int recoveredValue395 = (int)(recoveredValue389);
                  recoveredValue241 = recoveredValue390;
                  recoveredValue242 = recoveredValue391;
                  recoveredValue243 = recoveredValue392;
                  recoveredValue244 = recoveredValue393;
                  recoveredValue245 = recoveredValue394;
                  recoveredValue246 = recoveredValue395;
                  continue looprecoveredValue247;
               } else {
                  int[] recoveredValue396 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                  int recoveredValue397 = (recoveredValue250 << 8);
                  int recoveredValue398 = recoveredValue396[recoveredValue397];
                  int recoveredValue399 = (recoveredValue398 & -2097153);
                  int recoveredValue400 = recoveredValue399;
                  int[] recoveredValue401 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                  int recoveredValue402 = (recoveredValue250 + 1);
                  int recoveredValue403 = (recoveredValue402 << 8);
                  int recoveredValue404 = recoveredValue401[recoveredValue403];
                  int recoveredValue405 = (recoveredValue404 & -2097153);
                  int recoveredValue406 = (recoveredValue405 - recoveredValue400);
                  int recoveredValue407 = recoveredValue406;
                  int recoveredValue408 = 0;
                  int recoveredValue410 = (int)(recoveredValue408);
                  int recoveredValue411 = (int)(recoveredValue407);
                  int recoveredValue418;
                  loopExitrecoveredValue409: {
            looprecoveredValue412: while (true) {
                     int recoveredValue413 = (recoveredValue411 >> recoveredValue410);
                     if (recoveredValue413 <= 65534) {
                        recoveredValue418 = (int)(recoveredValue410);
                        break loopExitrecoveredValue409;
                     } else {
                        int recoveredValue415 = recoveredValue410 + (1);
                        int recoveredValue416 = (int)(recoveredValue415);
                        int recoveredValue417 = (int)(recoveredValue407);
                        recoveredValue410 = recoveredValue416;
                        recoveredValue411 = recoveredValue417;
                        continue looprecoveredValue412;
                     }
                  }
                  }
                  int recoveredValue419 = 0;
                  int recoveredValue421 = (int)(recoveredValue419);
                  int recoveredValue422 = (int)(0);
                  int recoveredValue442;
                  loopExitrecoveredValue420: {
            looprecoveredValue423: while (true) {
                     if (recoveredValue422 >= recoveredValue407) {
                        recoveredValue442 = (int)(recoveredValue421);
                        break loopExitrecoveredValue420;
                     } else {
                        int[] recoveredValue425 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                        int recoveredValue426 = (recoveredValue400 + recoveredValue421);
                        int recoveredValue427 = recoveredValue425[recoveredValue426];
                        int recoveredValue428 = recoveredValue427;
                        int recoveredValue429 = (recoveredValue421 >> recoveredValue418);
                        int recoveredValue430 = recoveredValue429;
                        int[] recoveredValue431 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
                        recoveredValue431[recoveredValue428] = recoveredValue430;
                        joinrecoveredValue432: {
                  if (recoveredValue428 >= 20) {
                           
                           break joinrecoveredValue432;
                        } else {
                           int[] recoveredValue434 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
                           int recoveredValue435 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
                           int recoveredValue436 = (recoveredValue428 + recoveredValue435);
                           int recoveredValue437 = (recoveredValue436 + 1);
                           recoveredValue434[recoveredValue437] = recoveredValue430;
                           
                           break joinrecoveredValue432;
                        }
                        }
                        int recoveredValue439 = recoveredValue421 + (1);
                        int recoveredValue440 = (int)(recoveredValue439);
                        int recoveredValue441 = (int)(recoveredValue439);
                        recoveredValue421 = recoveredValue440;
                        recoveredValue422 = recoveredValue441;
                        continue looprecoveredValue423;
                     }
                  }
                  }
                  int recoveredValue443 = (recoveredValue407 - 1);
                  int recoveredValue444 = (recoveredValue443 >> recoveredValue418);
                  joinrecoveredValue445: {
            if (recoveredValue444 <= 65535) {
                     
                     break joinrecoveredValue445;
                  } else {
                     com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                     
                     break joinrecoveredValue445;
                  }
                  }
                  int recoveredValue448 = 0;
                  int recoveredValue450 = (int)(recoveredValue448);
                  int recoveredValue451 = (int)(0);
                  int recoveredValue462;
                  loopExitrecoveredValue449: {
            looprecoveredValue452: while (true) {
                     if (recoveredValue451 > 255) {
                        recoveredValue462 = (int)(recoveredValue450);
                        break loopExitrecoveredValue449;
                     } else {
                        int[] recoveredValue454 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                        int recoveredValue455 = (recoveredValue450 << 8);
                        int recoveredValue456 = (recoveredValue455 + recoveredValue250);
                        int recoveredValue457 = recoveredValue454[recoveredValue456];
                        int recoveredValue458 = (recoveredValue457 & -2097153);
                        int recoveredValue459 = recoveredValue450 + (1);
                        recoveredValue3[recoveredValue450] = recoveredValue458;
                        int recoveredValue460 = (int)(recoveredValue459);
                        int recoveredValue461 = (int)(recoveredValue459);
                        recoveredValue450 = recoveredValue460;
                        recoveredValue451 = recoveredValue461;
                        continue looprecoveredValue452;
                     }
                  }
                  }
                  int[] recoveredValue463 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                  int recoveredValue464 = (recoveredValue250 << 8);
                  int recoveredValue465 = recoveredValue463[recoveredValue464];
                  int recoveredValue466 = (recoveredValue465 & -2097153);
                  int recoveredValue467 = recoveredValue466;
                  int recoveredValue469 = (int)(recoveredValue467);
                  int recoveredValue470 = (int)(recoveredValue243);
                  int recoveredValue471 = (int)(recoveredValue466);
                  int recoveredValue506;
                  int recoveredValue507;
                  loopExitrecoveredValue468: {
            looprecoveredValue472: while (true) {
                     int[] recoveredValue473 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                     int recoveredValue474 = (recoveredValue250 + 1);
                     int recoveredValue475 = (recoveredValue474 << 8);
                     int recoveredValue476 = recoveredValue473[recoveredValue475];
                     int recoveredValue477 = (recoveredValue476 & -2097153);
                     if (recoveredValue471 >= recoveredValue477) {
                        recoveredValue506 = (int)(recoveredValue469);
            recoveredValue507 = (int)(recoveredValue470);
                        break loopExitrecoveredValue468;
                     } else {
                        char[] recoveredValue479 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                        int[] recoveredValue480 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                        int recoveredValue481 = recoveredValue480[recoveredValue469];
                        char recoveredValue482 = recoveredValue479[recoveredValue481];
                        char recoveredValue483 = recoveredValue482;
                        boolean recoveredValue484 = recoveredValue5[recoveredValue482];
                        joinrecoveredValue485: {
                  if ((recoveredValue484 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue485;
                        } else {
                           int[] recoveredValue487 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                           int recoveredValue488 = recoveredValue3[recoveredValue483];
                           int[] recoveredValue489 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                           int recoveredValue490 = recoveredValue489[recoveredValue469];
                           int recoveredValue498;
                           joinrecoveredValue491: {
                     if (recoveredValue490 != 0) {
                              int[] recoveredValue492 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                              int recoveredValue493 = recoveredValue492[recoveredValue469];
                              int recoveredValue494 = (recoveredValue493 - 1);
                              recoveredValue498 = (int)(recoveredValue494);
                              break joinrecoveredValue491;
                           } else {
                              int recoveredValue496 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
                              recoveredValue498 = (int)(recoveredValue496);
                              break joinrecoveredValue491;
                           }
                           }
                           recoveredValue487[recoveredValue488] = recoveredValue498;
                           int recoveredValue499 = recoveredValue3[recoveredValue483];
                           int recoveredValue500 = (recoveredValue499 + 1);
                           recoveredValue3[recoveredValue483] = recoveredValue500;
                           
                           break joinrecoveredValue485;
                        }
                        }
                        int recoveredValue502 = recoveredValue469 + (1);
                        int recoveredValue503 = (int)(recoveredValue502);
                        int recoveredValue504 = (int)(recoveredValue483);
                        int recoveredValue505 = (int)(recoveredValue502);
                        recoveredValue469 = recoveredValue503;
                        recoveredValue470 = recoveredValue504;
                        recoveredValue471 = recoveredValue505;
                        continue looprecoveredValue472;
                     }
                  }
                  }
                  int recoveredValue508 = 0;
                  int recoveredValue510 = (int)(recoveredValue508);
                  int recoveredValue511 = (int)(0);
                  int recoveredValue522;
                  loopExitrecoveredValue509: {
            looprecoveredValue512: while (true) {
                     if (recoveredValue511 > 255) {
                        recoveredValue522 = (int)(recoveredValue510);
                        break loopExitrecoveredValue509;
                     } else {
                        int[] recoveredValue514 = ((com.spire.presentation.packages.sprive)(this)).spr_u232C_;
                        int recoveredValue515 = (recoveredValue510 << 8);
                        int recoveredValue516 = (recoveredValue515 + recoveredValue250);
                        int recoveredValue517 = recoveredValue514[recoveredValue516];
                        int recoveredValue518 = (recoveredValue517 | 2097152);
                        int recoveredValue519 = recoveredValue510 + (1);
                        recoveredValue514[recoveredValue516] = recoveredValue518;
                        int recoveredValue520 = (int)(recoveredValue519);
                        int recoveredValue521 = (int)(recoveredValue519);
                        recoveredValue510 = recoveredValue520;
                        recoveredValue511 = recoveredValue521;
                        continue looprecoveredValue512;
                     }
                  }
                  }
                  int recoveredValue523 = recoveredValue241 + (1);
                  int recoveredValue524 = (int)(recoveredValue523);
                  int recoveredValue525 = (int)(recoveredValue522);
                  int recoveredValue526 = (int)(recoveredValue507);
                  int recoveredValue527 = (int)(recoveredValue312);
                  int recoveredValue528 = (int)(recoveredValue407);
                  int recoveredValue529 = (int)(recoveredValue523);
                  recoveredValue241 = recoveredValue524;
                  recoveredValue242 = recoveredValue525;
                  recoveredValue243 = recoveredValue526;
                  recoveredValue244 = recoveredValue527;
                  recoveredValue245 = recoveredValue528;
                  recoveredValue246 = recoveredValue529;
                  continue looprecoveredValue247;
               }
            }
         }
         }
         return;
      } else {
         int recoveredValue535 = 0;
         int recoveredValue536 = (int)(recoveredValue535);
         int recoveredValue537 = (int)(0);
         looprecoveredValue538: while (true) {
            int recoveredValue539 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
            if (recoveredValue537 > recoveredValue539) {
               ((com.spire.presentation.packages.sprive)(this)).spr_u2326_ = ((0 & 1) != 0);
               ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_ = 0;
               ((com.spire.presentation.packages.sprive)(this)).spr_u224B_ = 0;
               int recoveredValue540 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
               this.spr_u2476__u222B_((int)(0), (int)(recoveredValue540), (int)(0));
               return;
            } else {
               int[] recoveredValue541 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
               int recoveredValue542 = recoveredValue536 + (1);
               recoveredValue541[recoveredValue536] = recoveredValue536;
               int recoveredValue543 = (int)(recoveredValue542);
               int recoveredValue544 = (int)(recoveredValue542);
               recoveredValue536 = recoveredValue543;
               recoveredValue537 = recoveredValue544;
               continue looprecoveredValue538;
            }
         }
      }
   }

   private void spr_u21A1__u222B_(int arg0, int arg1, int arg2) {
      com.spire.presentation.packages.spruue[] recoveredValue0 = new com.spire.presentation.packages.spruue[1000];
      com.spire.presentation.packages.spruue[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 1000) {
            int recoveredValue6 = 0;
            com.spire.presentation.packages.spruue recoveredValue7 = recoveredValue1[recoveredValue6];
            ((com.spire.presentation.packages.spruue)(recoveredValue7)).spr_u201D_ = arg0;
            com.spire.presentation.packages.spruue recoveredValue8 = recoveredValue1[recoveredValue6];
            ((com.spire.presentation.packages.spruue)(recoveredValue8)).spr_u2031_ = arg1;
            int recoveredValue9 = recoveredValue6 + (1);
            com.spire.presentation.packages.spruue recoveredValue10 = recoveredValue1[0];
            ((com.spire.presentation.packages.spruue)(recoveredValue10)).spr_u203C_ = arg2;
            int recoveredValue11 = (int)(recoveredValue9);
            looprecoveredValue12: while (true) {
               int recoveredValue13 = (int)(recoveredValue11);
               int recoveredValue14 = (int)(recoveredValue3);
               int recoveredValue15 = (int)(recoveredValue11);
               looprecoveredValue16: while (true) {
                  if (recoveredValue15 <= 0) {
                     return;
                  } else {
                     joinrecoveredValue17: {
               if (recoveredValue13 < 1000) {
                        
                        break joinrecoveredValue17;
                     } else {
                        com.spire.presentation.packages.sprive.spr_u222E__u222B_();
                        
                        break joinrecoveredValue17;
                     }
                     }
                     int recoveredValue20 = recoveredValue13 + (-1);
                     com.spire.presentation.packages.spruue recoveredValue21 = recoveredValue1[recoveredValue20];
                     int recoveredValue22 = ((com.spire.presentation.packages.spruue)(recoveredValue21)).spr_u201D_;
                     int recoveredValue23 = recoveredValue22;
                     com.spire.presentation.packages.spruue recoveredValue24 = recoveredValue1[recoveredValue20];
                     int recoveredValue25 = ((com.spire.presentation.packages.spruue)(recoveredValue24)).spr_u2031_;
                     int recoveredValue26 = recoveredValue25;
                     com.spire.presentation.packages.spruue recoveredValue27 = recoveredValue1[recoveredValue20];
                     int recoveredValue28 = ((com.spire.presentation.packages.spruue)(recoveredValue27)).spr_u203C_;
                     int recoveredValue29 = recoveredValue28;
                     int recoveredValue30 = (recoveredValue26 - recoveredValue23);
                     if (recoveredValue30 < 20) {
                        this.spr_u2476__u222B_((int)(recoveredValue23), (int)(recoveredValue26), (int)(recoveredValue29));
                        int recoveredValue31 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                        int recoveredValue32 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                        if (recoveredValue31 <= recoveredValue32) {
                           int recoveredValue33 = (int)(recoveredValue20);
                           recoveredValue11 = recoveredValue33;
                           continue looprecoveredValue12;
                        } else {
                           boolean recoveredValue34 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                           if ((recoveredValue34 ? 1 : 0) == 0) {
                              int recoveredValue35 = (int)(recoveredValue20);
                              recoveredValue11 = recoveredValue35;
                              continue looprecoveredValue12;
                           } else {
                              return;
                           }
                        }
                     } else {
                        if (recoveredValue29 <= 10) {
                           char[] recoveredValue36 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int[] recoveredValue37 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                           int recoveredValue38 = recoveredValue37[recoveredValue23];
                           int recoveredValue39 = (recoveredValue38 + recoveredValue29);
                           int recoveredValue40 = (recoveredValue39 + 1);
                           char recoveredValue41 = recoveredValue36[recoveredValue40];
                           char[] recoveredValue42 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int[] recoveredValue43 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                           int recoveredValue44 = recoveredValue43[recoveredValue26];
                           int recoveredValue45 = (recoveredValue44 + recoveredValue29);
                           int recoveredValue46 = (recoveredValue45 + 1);
                           char recoveredValue47 = recoveredValue42[recoveredValue46];
                           char[] recoveredValue48 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                           int[] recoveredValue49 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                           int recoveredValue50 = (recoveredValue23 + recoveredValue26);
                           int recoveredValue51 = (recoveredValue50 >> 1);
                           int recoveredValue52 = recoveredValue49[recoveredValue51];
                           int recoveredValue53 = (recoveredValue52 + recoveredValue29);
                           int recoveredValue54 = (recoveredValue53 + 1);
                           char recoveredValue55 = recoveredValue48[recoveredValue54];
                           char recoveredValue56 = this.spr_u2508__u222B_((char)(recoveredValue41), (char)(recoveredValue47), (char)(recoveredValue55));
                           char recoveredValue57 = recoveredValue56;
                           int recoveredValue58 = recoveredValue23;
                           int recoveredValue59 = recoveredValue23;
                           int recoveredValue60 = recoveredValue26;
                           int recoveredValue61 = recoveredValue26;
                           int recoveredValue62 = (int)(recoveredValue59);
                           int recoveredValue63 = (int)(recoveredValue61);
                           int recoveredValue64 = (int)(recoveredValue58);
                           int recoveredValue65 = (int)(recoveredValue60);
                           int recoveredValue66 = (int)(recoveredValue14);
                           int recoveredValue67 = (int)(recoveredValue59);
                           looprecoveredValue68: while (true) {
                              if (recoveredValue67 <= recoveredValue63) {
                                 char[] recoveredValue69 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                                 int[] recoveredValue70 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                 int recoveredValue71 = recoveredValue70[recoveredValue62];
                                 int recoveredValue72 = (recoveredValue71 + recoveredValue29);
                                 int recoveredValue73 = (recoveredValue72 + 1);
                                 char recoveredValue74 = recoveredValue69[recoveredValue73];
                                 int recoveredValue75 = (recoveredValue74 - recoveredValue57);
                                 int recoveredValue76 = recoveredValue75;
                                 if (recoveredValue75 != 0) {
                                    if (recoveredValue76 <= 0) {
                                       int recoveredValue77 = recoveredValue62 + (1);
                                       int recoveredValue78 = (int)(recoveredValue77);
                                       int recoveredValue79 = (int)(recoveredValue63);
                                       int recoveredValue80 = (int)(recoveredValue64);
                                       int recoveredValue81 = (int)(recoveredValue65);
                                       int recoveredValue82 = (int)(recoveredValue66);
                                       int recoveredValue83 = (int)(recoveredValue77);
                                       recoveredValue62 = recoveredValue78;
                                       recoveredValue63 = recoveredValue79;
                                       recoveredValue64 = recoveredValue80;
                                       recoveredValue65 = recoveredValue81;
                                       recoveredValue66 = recoveredValue82;
                                       recoveredValue67 = recoveredValue83;
                                       continue looprecoveredValue68;
                                    } else {
                                       int recoveredValue84 = (int)(recoveredValue63);
                                       int recoveredValue85 = (int)(recoveredValue65);
                                       int recoveredValue86 = (int)(recoveredValue66);
                                       int recoveredValue87 = (int)(recoveredValue62);
                                       looprecoveredValue88: while (true) {
                                          if (recoveredValue87 <= recoveredValue84) {
                                             char[] recoveredValue89 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                                             int[] recoveredValue90 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                             int recoveredValue91 = recoveredValue90[recoveredValue84];
                                             int recoveredValue92 = (recoveredValue91 + recoveredValue29);
                                             int recoveredValue93 = (recoveredValue92 + 1);
                                             char recoveredValue94 = recoveredValue89[recoveredValue93];
                                             int recoveredValue95 = (recoveredValue94 - recoveredValue57);
                                             int recoveredValue96 = recoveredValue95;
                                             if (recoveredValue95 != 0) {
                                                if (recoveredValue96 >= 0) {
                                                   int recoveredValue97 = recoveredValue84 + (-1);
                                                   int recoveredValue98 = (int)(recoveredValue97);
                                                   int recoveredValue99 = (int)(recoveredValue85);
                                                   int recoveredValue100 = (int)(recoveredValue86);
                                                   int recoveredValue101 = (int)(recoveredValue62);
                                                   recoveredValue84 = recoveredValue98;
                                                   recoveredValue85 = recoveredValue99;
                                                   recoveredValue86 = recoveredValue100;
                                                   recoveredValue87 = recoveredValue101;
                                                   continue looprecoveredValue88;
                                                } else {
                                                   if (recoveredValue62 <= recoveredValue84) {
                                                      int recoveredValue102 = 0;
                                                      int[] recoveredValue103 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                      int recoveredValue104 = recoveredValue103[recoveredValue62];
                                                      int recoveredValue105 = recoveredValue104;
                                                      int[] recoveredValue106 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                      int[] recoveredValue107 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                      int recoveredValue108 = recoveredValue107[recoveredValue84];
                                                      recoveredValue106[recoveredValue62] = recoveredValue108;
                                                      int[] recoveredValue109 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                      int recoveredValue110 = recoveredValue62 + (1);
                                                      recoveredValue109[recoveredValue84] = recoveredValue105;
                                                      int recoveredValue111 = recoveredValue84 + (-1);
                                                      int recoveredValue112 = (int)(recoveredValue110);
                                                      int recoveredValue113 = (int)(recoveredValue111);
                                                      int recoveredValue114 = (int)(recoveredValue64);
                                                      int recoveredValue115 = (int)(recoveredValue85);
                                                      int recoveredValue116 = (int)(recoveredValue105);
                                                      int recoveredValue117 = (int)(recoveredValue110);
                                                      recoveredValue62 = recoveredValue112;
                                                      recoveredValue63 = recoveredValue113;
                                                      recoveredValue64 = recoveredValue114;
                                                      recoveredValue65 = recoveredValue115;
                                                      recoveredValue66 = recoveredValue116;
                                                      recoveredValue67 = recoveredValue117;
                                                      continue looprecoveredValue68;
                                                   } else {
                                                      if (recoveredValue85 >= recoveredValue64) {
                                                         int recoveredValue118 = (recoveredValue64 - recoveredValue23);
                                                         int recoveredValue119 = (recoveredValue62 - recoveredValue64);
                                                         int recoveredValue125;
                                                         joinrecoveredValue120: {
                                                   if (recoveredValue118 >= recoveredValue119) {
                                                            int recoveredValue121 = (recoveredValue62 - recoveredValue64);
                                                            recoveredValue125 = (int)(recoveredValue121);
                                                            break joinrecoveredValue120;
                                                         } else {
                                                            int recoveredValue123 = (recoveredValue64 - recoveredValue23);
                                                            recoveredValue125 = (int)(recoveredValue123);
                                                            break joinrecoveredValue120;
                                                         }
                                                         }
                                                         int recoveredValue126 = recoveredValue125;
                                                         int recoveredValue127 = (recoveredValue62 - recoveredValue126);
                                                         this.spr_u215A__u21C6_((int)(recoveredValue23), (int)(recoveredValue127), (int)(recoveredValue126));
                                                         int recoveredValue128 = (recoveredValue26 - recoveredValue85);
                                                         int recoveredValue129 = (recoveredValue85 - recoveredValue84);
                                                         int recoveredValue135;
                                                         joinrecoveredValue130: {
                                                   if (recoveredValue128 >= recoveredValue129) {
                                                            int recoveredValue131 = (recoveredValue85 - recoveredValue84);
                                                            recoveredValue135 = (int)(recoveredValue131);
                                                            break joinrecoveredValue130;
                                                         } else {
                                                            int recoveredValue133 = (recoveredValue26 - recoveredValue85);
                                                            recoveredValue135 = (int)(recoveredValue133);
                                                            break joinrecoveredValue130;
                                                         }
                                                         }
                                                         int recoveredValue136 = recoveredValue135;
                                                         int recoveredValue137 = (recoveredValue26 - recoveredValue136);
                                                         int recoveredValue138 = (recoveredValue137 + 1);
                                                         this.spr_u215A__u21C6_((int)(recoveredValue62), (int)(recoveredValue138), (int)(recoveredValue136));
                                                         int recoveredValue139 = (recoveredValue23 + recoveredValue62);
                                                         int recoveredValue140 = (recoveredValue139 - recoveredValue64);
                                                         int recoveredValue141 = (recoveredValue140 - 1);
                                                         int recoveredValue142 = recoveredValue141;
                                                         int recoveredValue143 = (recoveredValue85 - recoveredValue84);
                                                         int recoveredValue144 = (recoveredValue26 - recoveredValue143);
                                                         int recoveredValue145 = (recoveredValue144 + 1);
                                                         int recoveredValue146 = recoveredValue145;
                                                         com.spire.presentation.packages.spruue recoveredValue147 = recoveredValue1[recoveredValue20];
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue147)).spr_u201D_ = recoveredValue23;
                                                         com.spire.presentation.packages.spruue recoveredValue148 = recoveredValue1[recoveredValue20];
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue148)).spr_u2031_ = recoveredValue142;
                                                         int recoveredValue149 = recoveredValue20 + (1);
                                                         com.spire.presentation.packages.spruue recoveredValue150 = recoveredValue1[recoveredValue20];
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue150)).spr_u203C_ = recoveredValue29;
                                                         com.spire.presentation.packages.spruue recoveredValue151 = recoveredValue1[recoveredValue149];
                                                         int recoveredValue152 = (recoveredValue142 + 1);
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue151)).spr_u201D_ = recoveredValue152;
                                                         com.spire.presentation.packages.spruue recoveredValue153 = recoveredValue1[recoveredValue149];
                                                         int recoveredValue154 = (recoveredValue146 - 1);
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue153)).spr_u2031_ = recoveredValue154;
                                                         com.spire.presentation.packages.spruue recoveredValue155 = recoveredValue1[recoveredValue149];
                                                         int recoveredValue156 = recoveredValue149 + (1);
                                                         int recoveredValue157 = (recoveredValue29 + 1);
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue155)).spr_u203C_ = recoveredValue157;
                                                         com.spire.presentation.packages.spruue recoveredValue158 = recoveredValue1[recoveredValue156];
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue158)).spr_u201D_ = recoveredValue146;
                                                         com.spire.presentation.packages.spruue recoveredValue159 = recoveredValue1[recoveredValue156];
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue159)).spr_u2031_ = recoveredValue26;
                                                         int recoveredValue160 = recoveredValue156 + (1);
                                                         com.spire.presentation.packages.spruue recoveredValue161 = recoveredValue1[recoveredValue156];
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue161)).spr_u203C_ = recoveredValue29;
                                                         int recoveredValue162 = (int)(recoveredValue160);
                                                         int recoveredValue163 = (int)(recoveredValue86);
                                                         int recoveredValue164 = (int)(recoveredValue160);
                                                         recoveredValue13 = recoveredValue162;
                                                         recoveredValue14 = recoveredValue163;
                                                         recoveredValue15 = recoveredValue164;
                                                         continue looprecoveredValue16;
                                                      } else {
                                                         com.spire.presentation.packages.spruue recoveredValue165 = recoveredValue1[recoveredValue20];
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue165)).spr_u201D_ = recoveredValue23;
                                                         com.spire.presentation.packages.spruue recoveredValue166 = recoveredValue1[recoveredValue20];
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue166)).spr_u2031_ = recoveredValue26;
                                                         com.spire.presentation.packages.spruue recoveredValue167 = recoveredValue1[recoveredValue20];
                                                         int recoveredValue168 = recoveredValue20 + (1);
                                                         int recoveredValue169 = (recoveredValue29 + 1);
                                                         ((com.spire.presentation.packages.spruue)(recoveredValue167)).spr_u203C_ = recoveredValue169;
                                                         int recoveredValue170 = (int)(recoveredValue168);
                                                         int recoveredValue171 = (int)(recoveredValue86);
                                                         int recoveredValue172 = (int)(recoveredValue168);
                                                         recoveredValue13 = recoveredValue170;
                                                         recoveredValue14 = recoveredValue171;
                                                         recoveredValue15 = recoveredValue172;
                                                         continue looprecoveredValue16;
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue173 = 0;
                                                int[] recoveredValue174 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue175 = recoveredValue174[recoveredValue84];
                                                int recoveredValue176 = recoveredValue175;
                                                int[] recoveredValue177 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int[] recoveredValue178 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue179 = recoveredValue178[recoveredValue85];
                                                recoveredValue177[recoveredValue84] = recoveredValue179;
                                                int[] recoveredValue180 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue181 = recoveredValue85 + (-1);
                                                recoveredValue180[recoveredValue85] = recoveredValue176;
                                                int recoveredValue182 = recoveredValue84 + (-1);
                                                int recoveredValue183 = (int)(recoveredValue182);
                                                int recoveredValue184 = (int)(recoveredValue181);
                                                int recoveredValue185 = (int)(recoveredValue176);
                                                int recoveredValue186 = (int)(recoveredValue62);
                                                recoveredValue84 = recoveredValue183;
                                                recoveredValue85 = recoveredValue184;
                                                recoveredValue86 = recoveredValue185;
                                                recoveredValue87 = recoveredValue186;
                                                continue looprecoveredValue88;
                                             }
                                          } else {
                                             if (recoveredValue62 <= recoveredValue84) {
                                                int recoveredValue187 = 0;
                                                int[] recoveredValue188 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue189 = recoveredValue188[recoveredValue62];
                                                int recoveredValue190 = recoveredValue189;
                                                int[] recoveredValue191 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int[] recoveredValue192 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue193 = recoveredValue192[recoveredValue84];
                                                recoveredValue191[recoveredValue62] = recoveredValue193;
                                                int[] recoveredValue194 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue195 = recoveredValue62 + (1);
                                                recoveredValue194[recoveredValue84] = recoveredValue190;
                                                int recoveredValue196 = recoveredValue84 + (-1);
                                                int recoveredValue197 = (int)(recoveredValue195);
                                                int recoveredValue198 = (int)(recoveredValue196);
                                                int recoveredValue199 = (int)(recoveredValue64);
                                                int recoveredValue200 = (int)(recoveredValue85);
                                                int recoveredValue201 = (int)(recoveredValue190);
                                                int recoveredValue202 = (int)(recoveredValue195);
                                                recoveredValue62 = recoveredValue197;
                                                recoveredValue63 = recoveredValue198;
                                                recoveredValue64 = recoveredValue199;
                                                recoveredValue65 = recoveredValue200;
                                                recoveredValue66 = recoveredValue201;
                                                recoveredValue67 = recoveredValue202;
                                                continue looprecoveredValue68;
                                             } else {
                                                if (recoveredValue85 >= recoveredValue64) {
                                                   int recoveredValue203 = (recoveredValue64 - recoveredValue23);
                                                   int recoveredValue204 = (recoveredValue62 - recoveredValue64);
                                                   int recoveredValue210;
                                                   joinrecoveredValue205: {
                                             if (recoveredValue203 >= recoveredValue204) {
                                                      int recoveredValue206 = (recoveredValue62 - recoveredValue64);
                                                      recoveredValue210 = (int)(recoveredValue206);
                                                      break joinrecoveredValue205;
                                                   } else {
                                                      int recoveredValue208 = (recoveredValue64 - recoveredValue23);
                                                      recoveredValue210 = (int)(recoveredValue208);
                                                      break joinrecoveredValue205;
                                                   }
                                                   }
                                                   int recoveredValue211 = recoveredValue210;
                                                   int recoveredValue212 = (recoveredValue62 - recoveredValue211);
                                                   this.spr_u215A__u21C6_((int)(recoveredValue23), (int)(recoveredValue212), (int)(recoveredValue211));
                                                   int recoveredValue213 = (recoveredValue26 - recoveredValue85);
                                                   int recoveredValue214 = (recoveredValue85 - recoveredValue84);
                                                   int recoveredValue220;
                                                   joinrecoveredValue215: {
                                             if (recoveredValue213 >= recoveredValue214) {
                                                      int recoveredValue216 = (recoveredValue85 - recoveredValue84);
                                                      recoveredValue220 = (int)(recoveredValue216);
                                                      break joinrecoveredValue215;
                                                   } else {
                                                      int recoveredValue218 = (recoveredValue26 - recoveredValue85);
                                                      recoveredValue220 = (int)(recoveredValue218);
                                                      break joinrecoveredValue215;
                                                   }
                                                   }
                                                   int recoveredValue221 = recoveredValue220;
                                                   int recoveredValue222 = (recoveredValue26 - recoveredValue221);
                                                   int recoveredValue223 = (recoveredValue222 + 1);
                                                   this.spr_u215A__u21C6_((int)(recoveredValue62), (int)(recoveredValue223), (int)(recoveredValue221));
                                                   int recoveredValue224 = (recoveredValue23 + recoveredValue62);
                                                   int recoveredValue225 = (recoveredValue224 - recoveredValue64);
                                                   int recoveredValue226 = (recoveredValue225 - 1);
                                                   int recoveredValue227 = recoveredValue226;
                                                   int recoveredValue228 = (recoveredValue85 - recoveredValue84);
                                                   int recoveredValue229 = (recoveredValue26 - recoveredValue228);
                                                   int recoveredValue230 = (recoveredValue229 + 1);
                                                   int recoveredValue231 = recoveredValue230;
                                                   com.spire.presentation.packages.spruue recoveredValue232 = recoveredValue1[recoveredValue20];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue232)).spr_u201D_ = recoveredValue23;
                                                   com.spire.presentation.packages.spruue recoveredValue233 = recoveredValue1[recoveredValue20];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue233)).spr_u2031_ = recoveredValue227;
                                                   int recoveredValue234 = recoveredValue20 + (1);
                                                   com.spire.presentation.packages.spruue recoveredValue235 = recoveredValue1[recoveredValue20];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue235)).spr_u203C_ = recoveredValue29;
                                                   com.spire.presentation.packages.spruue recoveredValue236 = recoveredValue1[recoveredValue234];
                                                   int recoveredValue237 = (recoveredValue227 + 1);
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue236)).spr_u201D_ = recoveredValue237;
                                                   com.spire.presentation.packages.spruue recoveredValue238 = recoveredValue1[recoveredValue234];
                                                   int recoveredValue239 = (recoveredValue231 - 1);
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue238)).spr_u2031_ = recoveredValue239;
                                                   com.spire.presentation.packages.spruue recoveredValue240 = recoveredValue1[recoveredValue234];
                                                   int recoveredValue241 = recoveredValue234 + (1);
                                                   int recoveredValue242 = (recoveredValue29 + 1);
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue240)).spr_u203C_ = recoveredValue242;
                                                   com.spire.presentation.packages.spruue recoveredValue243 = recoveredValue1[recoveredValue241];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue243)).spr_u201D_ = recoveredValue231;
                                                   com.spire.presentation.packages.spruue recoveredValue244 = recoveredValue1[recoveredValue241];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue244)).spr_u2031_ = recoveredValue26;
                                                   int recoveredValue245 = recoveredValue241 + (1);
                                                   com.spire.presentation.packages.spruue recoveredValue246 = recoveredValue1[recoveredValue241];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue246)).spr_u203C_ = recoveredValue29;
                                                   int recoveredValue247 = (int)(recoveredValue245);
                                                   int recoveredValue248 = (int)(recoveredValue86);
                                                   int recoveredValue249 = (int)(recoveredValue245);
                                                   recoveredValue13 = recoveredValue247;
                                                   recoveredValue14 = recoveredValue248;
                                                   recoveredValue15 = recoveredValue249;
                                                   continue looprecoveredValue16;
                                                } else {
                                                   com.spire.presentation.packages.spruue recoveredValue250 = recoveredValue1[recoveredValue20];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue250)).spr_u201D_ = recoveredValue23;
                                                   com.spire.presentation.packages.spruue recoveredValue251 = recoveredValue1[recoveredValue20];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue251)).spr_u2031_ = recoveredValue26;
                                                   com.spire.presentation.packages.spruue recoveredValue252 = recoveredValue1[recoveredValue20];
                                                   int recoveredValue253 = recoveredValue20 + (1);
                                                   int recoveredValue254 = (recoveredValue29 + 1);
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue252)).spr_u203C_ = recoveredValue254;
                                                   int recoveredValue255 = (int)(recoveredValue253);
                                                   int recoveredValue256 = (int)(recoveredValue86);
                                                   int recoveredValue257 = (int)(recoveredValue253);
                                                   recoveredValue13 = recoveredValue255;
                                                   recoveredValue14 = recoveredValue256;
                                                   recoveredValue15 = recoveredValue257;
                                                   continue looprecoveredValue16;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue258 = 0;
                                    int[] recoveredValue259 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                    int recoveredValue260 = recoveredValue259[recoveredValue62];
                                    int recoveredValue261 = recoveredValue260;
                                    int[] recoveredValue262 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                    int[] recoveredValue263 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                    int recoveredValue264 = recoveredValue263[recoveredValue64];
                                    recoveredValue262[recoveredValue62] = recoveredValue264;
                                    int[] recoveredValue265 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                    int recoveredValue266 = recoveredValue64 + (1);
                                    recoveredValue265[recoveredValue64] = recoveredValue261;
                                    int recoveredValue267 = recoveredValue62 + (1);
                                    int recoveredValue268 = (int)(recoveredValue267);
                                    int recoveredValue269 = (int)(recoveredValue63);
                                    int recoveredValue270 = (int)(recoveredValue266);
                                    int recoveredValue271 = (int)(recoveredValue65);
                                    int recoveredValue272 = (int)(recoveredValue261);
                                    int recoveredValue273 = (int)(recoveredValue267);
                                    recoveredValue62 = recoveredValue268;
                                    recoveredValue63 = recoveredValue269;
                                    recoveredValue64 = recoveredValue270;
                                    recoveredValue65 = recoveredValue271;
                                    recoveredValue66 = recoveredValue272;
                                    recoveredValue67 = recoveredValue273;
                                    continue looprecoveredValue68;
                                 }
                              } else {
                                 int recoveredValue274 = (int)(recoveredValue63);
                                 int recoveredValue275 = (int)(recoveredValue65);
                                 int recoveredValue276 = (int)(recoveredValue66);
                                 int recoveredValue277 = (int)(recoveredValue62);
                                 looprecoveredValue278: while (true) {
                                    if (recoveredValue277 <= recoveredValue274) {
                                       char[] recoveredValue279 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
                                       int[] recoveredValue280 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                       int recoveredValue281 = recoveredValue280[recoveredValue274];
                                       int recoveredValue282 = (recoveredValue281 + recoveredValue29);
                                       int recoveredValue283 = (recoveredValue282 + 1);
                                       char recoveredValue284 = recoveredValue279[recoveredValue283];
                                       int recoveredValue285 = (recoveredValue284 - recoveredValue57);
                                       int recoveredValue286 = recoveredValue285;
                                       if (recoveredValue285 != 0) {
                                          if (recoveredValue286 >= 0) {
                                             int recoveredValue287 = recoveredValue274 + (-1);
                                             int recoveredValue288 = (int)(recoveredValue287);
                                             int recoveredValue289 = (int)(recoveredValue275);
                                             int recoveredValue290 = (int)(recoveredValue276);
                                             int recoveredValue291 = (int)(recoveredValue62);
                                             recoveredValue274 = recoveredValue288;
                                             recoveredValue275 = recoveredValue289;
                                             recoveredValue276 = recoveredValue290;
                                             recoveredValue277 = recoveredValue291;
                                             continue looprecoveredValue278;
                                          } else {
                                             if (recoveredValue62 <= recoveredValue274) {
                                                int recoveredValue292 = 0;
                                                int[] recoveredValue293 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue294 = recoveredValue293[recoveredValue62];
                                                int recoveredValue295 = recoveredValue294;
                                                int[] recoveredValue296 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int[] recoveredValue297 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue298 = recoveredValue297[recoveredValue274];
                                                recoveredValue296[recoveredValue62] = recoveredValue298;
                                                int[] recoveredValue299 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue300 = recoveredValue62 + (1);
                                                recoveredValue299[recoveredValue274] = recoveredValue295;
                                                int recoveredValue301 = recoveredValue274 + (-1);
                                                int recoveredValue302 = (int)(recoveredValue300);
                                                int recoveredValue303 = (int)(recoveredValue301);
                                                int recoveredValue304 = (int)(recoveredValue64);
                                                int recoveredValue305 = (int)(recoveredValue275);
                                                int recoveredValue306 = (int)(recoveredValue295);
                                                int recoveredValue307 = (int)(recoveredValue300);
                                                recoveredValue62 = recoveredValue302;
                                                recoveredValue63 = recoveredValue303;
                                                recoveredValue64 = recoveredValue304;
                                                recoveredValue65 = recoveredValue305;
                                                recoveredValue66 = recoveredValue306;
                                                recoveredValue67 = recoveredValue307;
                                                continue looprecoveredValue68;
                                             } else {
                                                if (recoveredValue275 >= recoveredValue64) {
                                                   int recoveredValue308 = (recoveredValue64 - recoveredValue23);
                                                   int recoveredValue309 = (recoveredValue62 - recoveredValue64);
                                                   int recoveredValue315;
                                                   joinrecoveredValue310: {
                                             if (recoveredValue308 >= recoveredValue309) {
                                                      int recoveredValue311 = (recoveredValue62 - recoveredValue64);
                                                      recoveredValue315 = (int)(recoveredValue311);
                                                      break joinrecoveredValue310;
                                                   } else {
                                                      int recoveredValue313 = (recoveredValue64 - recoveredValue23);
                                                      recoveredValue315 = (int)(recoveredValue313);
                                                      break joinrecoveredValue310;
                                                   }
                                                   }
                                                   int recoveredValue316 = recoveredValue315;
                                                   int recoveredValue317 = (recoveredValue62 - recoveredValue316);
                                                   this.spr_u215A__u21C6_((int)(recoveredValue23), (int)(recoveredValue317), (int)(recoveredValue316));
                                                   int recoveredValue318 = (recoveredValue26 - recoveredValue275);
                                                   int recoveredValue319 = (recoveredValue275 - recoveredValue274);
                                                   int recoveredValue325;
                                                   joinrecoveredValue320: {
                                             if (recoveredValue318 >= recoveredValue319) {
                                                      int recoveredValue321 = (recoveredValue275 - recoveredValue274);
                                                      recoveredValue325 = (int)(recoveredValue321);
                                                      break joinrecoveredValue320;
                                                   } else {
                                                      int recoveredValue323 = (recoveredValue26 - recoveredValue275);
                                                      recoveredValue325 = (int)(recoveredValue323);
                                                      break joinrecoveredValue320;
                                                   }
                                                   }
                                                   int recoveredValue326 = recoveredValue325;
                                                   int recoveredValue327 = (recoveredValue26 - recoveredValue326);
                                                   int recoveredValue328 = (recoveredValue327 + 1);
                                                   this.spr_u215A__u21C6_((int)(recoveredValue62), (int)(recoveredValue328), (int)(recoveredValue326));
                                                   int recoveredValue329 = (recoveredValue23 + recoveredValue62);
                                                   int recoveredValue330 = (recoveredValue329 - recoveredValue64);
                                                   int recoveredValue331 = (recoveredValue330 - 1);
                                                   int recoveredValue332 = recoveredValue331;
                                                   int recoveredValue333 = (recoveredValue275 - recoveredValue274);
                                                   int recoveredValue334 = (recoveredValue26 - recoveredValue333);
                                                   int recoveredValue335 = (recoveredValue334 + 1);
                                                   int recoveredValue336 = recoveredValue335;
                                                   com.spire.presentation.packages.spruue recoveredValue337 = recoveredValue1[recoveredValue20];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue337)).spr_u201D_ = recoveredValue23;
                                                   com.spire.presentation.packages.spruue recoveredValue338 = recoveredValue1[recoveredValue20];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue338)).spr_u2031_ = recoveredValue332;
                                                   int recoveredValue339 = recoveredValue20 + (1);
                                                   com.spire.presentation.packages.spruue recoveredValue340 = recoveredValue1[recoveredValue20];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue340)).spr_u203C_ = recoveredValue29;
                                                   com.spire.presentation.packages.spruue recoveredValue341 = recoveredValue1[recoveredValue339];
                                                   int recoveredValue342 = (recoveredValue332 + 1);
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue341)).spr_u201D_ = recoveredValue342;
                                                   com.spire.presentation.packages.spruue recoveredValue343 = recoveredValue1[recoveredValue339];
                                                   int recoveredValue344 = (recoveredValue336 - 1);
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue343)).spr_u2031_ = recoveredValue344;
                                                   com.spire.presentation.packages.spruue recoveredValue345 = recoveredValue1[recoveredValue339];
                                                   int recoveredValue346 = recoveredValue339 + (1);
                                                   int recoveredValue347 = (recoveredValue29 + 1);
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue345)).spr_u203C_ = recoveredValue347;
                                                   com.spire.presentation.packages.spruue recoveredValue348 = recoveredValue1[recoveredValue346];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue348)).spr_u201D_ = recoveredValue336;
                                                   com.spire.presentation.packages.spruue recoveredValue349 = recoveredValue1[recoveredValue346];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue349)).spr_u2031_ = recoveredValue26;
                                                   int recoveredValue350 = recoveredValue346 + (1);
                                                   com.spire.presentation.packages.spruue recoveredValue351 = recoveredValue1[recoveredValue346];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue351)).spr_u203C_ = recoveredValue29;
                                                   int recoveredValue352 = (int)(recoveredValue350);
                                                   int recoveredValue353 = (int)(recoveredValue276);
                                                   int recoveredValue354 = (int)(recoveredValue350);
                                                   recoveredValue13 = recoveredValue352;
                                                   recoveredValue14 = recoveredValue353;
                                                   recoveredValue15 = recoveredValue354;
                                                   continue looprecoveredValue16;
                                                } else {
                                                   com.spire.presentation.packages.spruue recoveredValue355 = recoveredValue1[recoveredValue20];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue355)).spr_u201D_ = recoveredValue23;
                                                   com.spire.presentation.packages.spruue recoveredValue356 = recoveredValue1[recoveredValue20];
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue356)).spr_u2031_ = recoveredValue26;
                                                   com.spire.presentation.packages.spruue recoveredValue357 = recoveredValue1[recoveredValue20];
                                                   int recoveredValue358 = recoveredValue20 + (1);
                                                   int recoveredValue359 = (recoveredValue29 + 1);
                                                   ((com.spire.presentation.packages.spruue)(recoveredValue357)).spr_u203C_ = recoveredValue359;
                                                   int recoveredValue360 = (int)(recoveredValue358);
                                                   int recoveredValue361 = (int)(recoveredValue276);
                                                   int recoveredValue362 = (int)(recoveredValue358);
                                                   recoveredValue13 = recoveredValue360;
                                                   recoveredValue14 = recoveredValue361;
                                                   recoveredValue15 = recoveredValue362;
                                                   continue looprecoveredValue16;
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue363 = 0;
                                          int[] recoveredValue364 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int recoveredValue365 = recoveredValue364[recoveredValue274];
                                          int recoveredValue366 = recoveredValue365;
                                          int[] recoveredValue367 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int[] recoveredValue368 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int recoveredValue369 = recoveredValue368[recoveredValue275];
                                          recoveredValue367[recoveredValue274] = recoveredValue369;
                                          int[] recoveredValue370 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int recoveredValue371 = recoveredValue275 + (-1);
                                          recoveredValue370[recoveredValue275] = recoveredValue366;
                                          int recoveredValue372 = recoveredValue274 + (-1);
                                          int recoveredValue373 = (int)(recoveredValue372);
                                          int recoveredValue374 = (int)(recoveredValue371);
                                          int recoveredValue375 = (int)(recoveredValue366);
                                          int recoveredValue376 = (int)(recoveredValue62);
                                          recoveredValue274 = recoveredValue373;
                                          recoveredValue275 = recoveredValue374;
                                          recoveredValue276 = recoveredValue375;
                                          recoveredValue277 = recoveredValue376;
                                          continue looprecoveredValue278;
                                       }
                                    } else {
                                       if (recoveredValue62 <= recoveredValue274) {
                                          int recoveredValue377 = 0;
                                          int[] recoveredValue378 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int recoveredValue379 = recoveredValue378[recoveredValue62];
                                          int recoveredValue380 = recoveredValue379;
                                          int[] recoveredValue381 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int[] recoveredValue382 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int recoveredValue383 = recoveredValue382[recoveredValue274];
                                          recoveredValue381[recoveredValue62] = recoveredValue383;
                                          int[] recoveredValue384 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int recoveredValue385 = recoveredValue62 + (1);
                                          recoveredValue384[recoveredValue274] = recoveredValue380;
                                          int recoveredValue386 = recoveredValue274 + (-1);
                                          int recoveredValue387 = (int)(recoveredValue385);
                                          int recoveredValue388 = (int)(recoveredValue386);
                                          int recoveredValue389 = (int)(recoveredValue64);
                                          int recoveredValue390 = (int)(recoveredValue275);
                                          int recoveredValue391 = (int)(recoveredValue380);
                                          int recoveredValue392 = (int)(recoveredValue385);
                                          recoveredValue62 = recoveredValue387;
                                          recoveredValue63 = recoveredValue388;
                                          recoveredValue64 = recoveredValue389;
                                          recoveredValue65 = recoveredValue390;
                                          recoveredValue66 = recoveredValue391;
                                          recoveredValue67 = recoveredValue392;
                                          continue looprecoveredValue68;
                                       } else {
                                          if (recoveredValue275 >= recoveredValue64) {
                                             int recoveredValue393 = (recoveredValue64 - recoveredValue23);
                                             int recoveredValue394 = (recoveredValue62 - recoveredValue64);
                                             int recoveredValue400;
                                             joinrecoveredValue395: {
                                       if (recoveredValue393 >= recoveredValue394) {
                                                int recoveredValue396 = (recoveredValue62 - recoveredValue64);
                                                recoveredValue400 = (int)(recoveredValue396);
                                                break joinrecoveredValue395;
                                             } else {
                                                int recoveredValue398 = (recoveredValue64 - recoveredValue23);
                                                recoveredValue400 = (int)(recoveredValue398);
                                                break joinrecoveredValue395;
                                             }
                                             }
                                             int recoveredValue401 = recoveredValue400;
                                             int recoveredValue402 = (recoveredValue62 - recoveredValue401);
                                             this.spr_u215A__u21C6_((int)(recoveredValue23), (int)(recoveredValue402), (int)(recoveredValue401));
                                             int recoveredValue403 = (recoveredValue26 - recoveredValue275);
                                             int recoveredValue404 = (recoveredValue275 - recoveredValue274);
                                             int recoveredValue410;
                                             joinrecoveredValue405: {
                                       if (recoveredValue403 >= recoveredValue404) {
                                                int recoveredValue406 = (recoveredValue275 - recoveredValue274);
                                                recoveredValue410 = (int)(recoveredValue406);
                                                break joinrecoveredValue405;
                                             } else {
                                                int recoveredValue408 = (recoveredValue26 - recoveredValue275);
                                                recoveredValue410 = (int)(recoveredValue408);
                                                break joinrecoveredValue405;
                                             }
                                             }
                                             int recoveredValue411 = recoveredValue410;
                                             int recoveredValue412 = (recoveredValue26 - recoveredValue411);
                                             int recoveredValue413 = (recoveredValue412 + 1);
                                             this.spr_u215A__u21C6_((int)(recoveredValue62), (int)(recoveredValue413), (int)(recoveredValue411));
                                             int recoveredValue414 = (recoveredValue23 + recoveredValue62);
                                             int recoveredValue415 = (recoveredValue414 - recoveredValue64);
                                             int recoveredValue416 = (recoveredValue415 - 1);
                                             int recoveredValue417 = recoveredValue416;
                                             int recoveredValue418 = (recoveredValue275 - recoveredValue274);
                                             int recoveredValue419 = (recoveredValue26 - recoveredValue418);
                                             int recoveredValue420 = (recoveredValue419 + 1);
                                             int recoveredValue421 = recoveredValue420;
                                             com.spire.presentation.packages.spruue recoveredValue422 = recoveredValue1[recoveredValue20];
                                             ((com.spire.presentation.packages.spruue)(recoveredValue422)).spr_u201D_ = recoveredValue23;
                                             com.spire.presentation.packages.spruue recoveredValue423 = recoveredValue1[recoveredValue20];
                                             ((com.spire.presentation.packages.spruue)(recoveredValue423)).spr_u2031_ = recoveredValue417;
                                             int recoveredValue424 = recoveredValue20 + (1);
                                             com.spire.presentation.packages.spruue recoveredValue425 = recoveredValue1[recoveredValue20];
                                             ((com.spire.presentation.packages.spruue)(recoveredValue425)).spr_u203C_ = recoveredValue29;
                                             com.spire.presentation.packages.spruue recoveredValue426 = recoveredValue1[recoveredValue424];
                                             int recoveredValue427 = (recoveredValue417 + 1);
                                             ((com.spire.presentation.packages.spruue)(recoveredValue426)).spr_u201D_ = recoveredValue427;
                                             com.spire.presentation.packages.spruue recoveredValue428 = recoveredValue1[recoveredValue424];
                                             int recoveredValue429 = (recoveredValue421 - 1);
                                             ((com.spire.presentation.packages.spruue)(recoveredValue428)).spr_u2031_ = recoveredValue429;
                                             com.spire.presentation.packages.spruue recoveredValue430 = recoveredValue1[recoveredValue424];
                                             int recoveredValue431 = recoveredValue424 + (1);
                                             int recoveredValue432 = (recoveredValue29 + 1);
                                             ((com.spire.presentation.packages.spruue)(recoveredValue430)).spr_u203C_ = recoveredValue432;
                                             com.spire.presentation.packages.spruue recoveredValue433 = recoveredValue1[recoveredValue431];
                                             ((com.spire.presentation.packages.spruue)(recoveredValue433)).spr_u201D_ = recoveredValue421;
                                             com.spire.presentation.packages.spruue recoveredValue434 = recoveredValue1[recoveredValue431];
                                             ((com.spire.presentation.packages.spruue)(recoveredValue434)).spr_u2031_ = recoveredValue26;
                                             int recoveredValue435 = recoveredValue431 + (1);
                                             com.spire.presentation.packages.spruue recoveredValue436 = recoveredValue1[recoveredValue431];
                                             ((com.spire.presentation.packages.spruue)(recoveredValue436)).spr_u203C_ = recoveredValue29;
                                             int recoveredValue437 = (int)(recoveredValue435);
                                             int recoveredValue438 = (int)(recoveredValue276);
                                             int recoveredValue439 = (int)(recoveredValue435);
                                             recoveredValue13 = recoveredValue437;
                                             recoveredValue14 = recoveredValue438;
                                             recoveredValue15 = recoveredValue439;
                                             continue looprecoveredValue16;
                                          } else {
                                             com.spire.presentation.packages.spruue recoveredValue440 = recoveredValue1[recoveredValue20];
                                             ((com.spire.presentation.packages.spruue)(recoveredValue440)).spr_u201D_ = recoveredValue23;
                                             com.spire.presentation.packages.spruue recoveredValue441 = recoveredValue1[recoveredValue20];
                                             ((com.spire.presentation.packages.spruue)(recoveredValue441)).spr_u2031_ = recoveredValue26;
                                             com.spire.presentation.packages.spruue recoveredValue442 = recoveredValue1[recoveredValue20];
                                             int recoveredValue443 = recoveredValue20 + (1);
                                             int recoveredValue444 = (recoveredValue29 + 1);
                                             ((com.spire.presentation.packages.spruue)(recoveredValue442)).spr_u203C_ = recoveredValue444;
                                             int recoveredValue445 = (int)(recoveredValue443);
                                             int recoveredValue446 = (int)(recoveredValue276);
                                             int recoveredValue447 = (int)(recoveredValue443);
                                             recoveredValue13 = recoveredValue445;
                                             recoveredValue14 = recoveredValue446;
                                             recoveredValue15 = recoveredValue447;
                                             continue looprecoveredValue16;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           this.spr_u2476__u222B_((int)(recoveredValue23), (int)(recoveredValue26), (int)(recoveredValue29));
                           int recoveredValue448 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                           int recoveredValue449 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                           if (recoveredValue448 <= recoveredValue449) {
                              int recoveredValue450 = (int)(recoveredValue20);
                              recoveredValue11 = recoveredValue450;
                              continue looprecoveredValue12;
                           } else {
                              boolean recoveredValue451 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                              if ((recoveredValue451 ? 1 : 0) == 0) {
                                 int recoveredValue452 = (int)(recoveredValue20);
                                 recoveredValue11 = recoveredValue452;
                                 continue looprecoveredValue12;
                              } else {
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.spruue recoveredValue454 = new com.spire.presentation.packages.spruue((com.spire.presentation.packages.sprpqe)(null));
            int recoveredValue455 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue1))[recoveredValue3] = recoveredValue454;
            int recoveredValue456 = (int)(recoveredValue455);
            int recoveredValue457 = (int)(recoveredValue455);
            recoveredValue3 = recoveredValue456;
            recoveredValue4 = recoveredValue457;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u215D__u222B_(int[] arg0, char[] arg1, int arg2, int arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = arg2;
      int recoveredValue2 = (int)(recoveredValue1);
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(arg2);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 > arg3) {
            return;
         } else {
            int recoveredValue6 = 0;
            int recoveredValue7 = (int)(recoveredValue3);
            int recoveredValue8 = (int)(recoveredValue6);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 >= arg4) {
                  int recoveredValue11 = recoveredValue2 + (1);
                  int recoveredValue12 = (recoveredValue7 << 1);
                  int recoveredValue13 = recoveredValue12;
                  int recoveredValue14 = (int)(recoveredValue11);
                  int recoveredValue15 = (int)(recoveredValue13);
                  int recoveredValue16 = (int)(recoveredValue11);
                  recoveredValue2 = recoveredValue14;
                  recoveredValue3 = recoveredValue15;
                  recoveredValue4 = recoveredValue16;
                  continue looprecoveredValue5;
               } else {
                  char recoveredValue17 = arg1[recoveredValue8];
                  int recoveredValue22;
                  joinrecoveredValue18: {
            if (recoveredValue17 != recoveredValue2) {
                     recoveredValue22 = (int)(recoveredValue7);
                     break joinrecoveredValue18;
                  } else {
                     int recoveredValue20 = recoveredValue7 + (1);
                     arg0[recoveredValue8] = recoveredValue7;
                     recoveredValue22 = (int)(recoveredValue20);
                     break joinrecoveredValue18;
                  }
                  }
                  int recoveredValue23 = recoveredValue8 + (1);
                  int recoveredValue24 = (int)(recoveredValue22);
                  int recoveredValue25 = (int)(recoveredValue23);
                  int recoveredValue26 = (int)(recoveredValue23);
                  recoveredValue7 = recoveredValue24;
                  recoveredValue8 = recoveredValue25;
                  recoveredValue9 = recoveredValue26;
                  continue looprecoveredValue10;
               }
            }
         }
      }
   }

   private void spr_u2476__u222B_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg1 - arg0);
      int recoveredValue1 = (recoveredValue0 + 1);
      int recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 >= 2)) {
         return;
      }
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      com.spire.presentation.packages.sprive recoveredValue5 = (com.spire.presentation.packages.sprive)(this);
      looprecoveredValue6: while (true) {
         int[] recoveredValue7 = ((com.spire.presentation.packages.sprive)(recoveredValue5)).spr_u06E9_;
         int recoveredValue8 = recoveredValue7[recoveredValue4];
         if (recoveredValue8 >= recoveredValue2) {
            int recoveredValue9 = recoveredValue4 + (-1);
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(recoveredValue9);
            looprecoveredValue12: while (true) {
               if (recoveredValue11 < 0) {
                  return;
               } else {
                  int[] recoveredValue13 = ((com.spire.presentation.packages.sprive)(this)).spr_u06E9_;
                  int recoveredValue14 = recoveredValue13[recoveredValue10];
                  int recoveredValue15 = recoveredValue14;
                  int recoveredValue16 = (arg0 + recoveredValue15);
                  int recoveredValue17 = recoveredValue16;
                  int recoveredValue18 = (int)(recoveredValue17);
                  looprecoveredValue19: while (true) {
                     if (recoveredValue18 <= arg1) {
                        int[] recoveredValue20 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                        int recoveredValue21 = recoveredValue20[recoveredValue18];
                        int recoveredValue22 = recoveredValue21;
                        int recoveredValue23 = recoveredValue18;
                        int recoveredValue24 = (int)(recoveredValue23);
                        looprecoveredValue25: while (true) {
                           int[] recoveredValue26 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                           int recoveredValue27 = (recoveredValue24 - recoveredValue15);
                           int recoveredValue28 = recoveredValue26[recoveredValue27];
                           int recoveredValue29 = (recoveredValue28 + arg2);
                           int recoveredValue30 = (recoveredValue22 + arg2);
                           boolean recoveredValue31 = this.spr_u2536__u222B_((int)(recoveredValue29), (int)(recoveredValue30));
                           if ((recoveredValue31 ? 1 : 0) == 0) {
                              int[] recoveredValue32 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                              int recoveredValue33 = recoveredValue18 + (1);
                              recoveredValue32[recoveredValue24] = recoveredValue22;
                              if (recoveredValue33 <= arg1) {
                                 int[] recoveredValue34 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                 int recoveredValue35 = recoveredValue34[recoveredValue33];
                                 int recoveredValue36 = recoveredValue35;
                                 int recoveredValue37 = recoveredValue33;
                                 int recoveredValue38 = (int)(recoveredValue37);
                                 looprecoveredValue39: while (true) {
                                    int[] recoveredValue40 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                    int recoveredValue41 = (recoveredValue38 - recoveredValue15);
                                    int recoveredValue42 = recoveredValue40[recoveredValue41];
                                    int recoveredValue43 = (recoveredValue42 + arg2);
                                    int recoveredValue44 = (recoveredValue36 + arg2);
                                    boolean recoveredValue45 = this.spr_u2536__u222B_((int)(recoveredValue43), (int)(recoveredValue44));
                                    if ((recoveredValue45 ? 1 : 0) == 0) {
                                       int[] recoveredValue46 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                       int recoveredValue47 = recoveredValue33 + (1);
                                       recoveredValue46[recoveredValue38] = recoveredValue36;
                                       if (recoveredValue47 <= arg1) {
                                          int[] recoveredValue48 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int recoveredValue49 = recoveredValue48[recoveredValue47];
                                          int recoveredValue50 = recoveredValue49;
                                          int recoveredValue51 = recoveredValue47;
                                          int recoveredValue52 = (int)(recoveredValue51);
                                          looprecoveredValue53: while (true) {
                                             int[] recoveredValue54 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                             int recoveredValue55 = (recoveredValue52 - recoveredValue15);
                                             int recoveredValue56 = recoveredValue54[recoveredValue55];
                                             int recoveredValue57 = (recoveredValue56 + arg2);
                                             int recoveredValue58 = (recoveredValue50 + arg2);
                                             boolean recoveredValue59 = this.spr_u2536__u222B_((int)(recoveredValue57), (int)(recoveredValue58));
                                             if ((recoveredValue59 ? 1 : 0) == 0) {
                                                int[] recoveredValue60 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue61 = recoveredValue47 + (1);
                                                recoveredValue60[recoveredValue52] = recoveredValue50;
                                                int recoveredValue62 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                                                int recoveredValue63 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                                                if (recoveredValue62 <= recoveredValue63) {
                                                   int recoveredValue64 = (int)(recoveredValue61);
                                                   recoveredValue18 = recoveredValue64;
                                                   continue looprecoveredValue19;
                                                } else {
                                                   boolean recoveredValue65 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                                                   if ((recoveredValue65 ? 1 : 0) == 0) {
                                                      int recoveredValue66 = (int)(recoveredValue61);
                                                      recoveredValue18 = recoveredValue66;
                                                      continue looprecoveredValue19;
                                                   } else {
                                                      return;
                                                   }
                                                }
                                             } else {
                                                int[] recoveredValue67 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int[] recoveredValue68 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue69 = (recoveredValue52 - recoveredValue15);
                                                int recoveredValue70 = recoveredValue68[recoveredValue69];
                                                recoveredValue67[recoveredValue52] = recoveredValue70;
                                                int recoveredValue71 = (recoveredValue52 - recoveredValue15);
                                                int recoveredValue72 = recoveredValue71;
                                                int recoveredValue73 = (arg0 + recoveredValue15);
                                                int recoveredValue74 = (recoveredValue73 - 1);
                                                if (recoveredValue71 > recoveredValue74) {
                                                   int recoveredValue75 = (int)(recoveredValue72);
                                                   recoveredValue52 = recoveredValue75;
                                                   continue looprecoveredValue53;
                                                } else {
                                                   int[] recoveredValue76 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                   int recoveredValue77 = recoveredValue47 + (1);
                                                   recoveredValue76[recoveredValue72] = recoveredValue50;
                                                   int recoveredValue78 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                                                   int recoveredValue79 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                                                   if (recoveredValue78 <= recoveredValue79) {
                                                      int recoveredValue80 = (int)(recoveredValue77);
                                                      recoveredValue18 = recoveredValue80;
                                                      continue looprecoveredValue19;
                                                   } else {
                                                      boolean recoveredValue81 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                                                      if ((recoveredValue81 ? 1 : 0) == 0) {
                                                         int recoveredValue82 = (int)(recoveredValue77);
                                                         recoveredValue18 = recoveredValue82;
                                                         continue looprecoveredValue19;
                                                      } else {
                                                         return;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue83 = recoveredValue10 + (-1);
                                          int recoveredValue84 = (int)(recoveredValue83);
                                          int recoveredValue85 = (int)(recoveredValue83);
                                          recoveredValue10 = recoveredValue84;
                                          recoveredValue11 = recoveredValue85;
                                          continue looprecoveredValue12;
                                       }
                                    } else {
                                       int[] recoveredValue86 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                       int[] recoveredValue87 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                       int recoveredValue88 = (recoveredValue38 - recoveredValue15);
                                       int recoveredValue89 = recoveredValue87[recoveredValue88];
                                       recoveredValue86[recoveredValue38] = recoveredValue89;
                                       int recoveredValue90 = (recoveredValue38 - recoveredValue15);
                                       int recoveredValue91 = recoveredValue90;
                                       int recoveredValue92 = (arg0 + recoveredValue15);
                                       int recoveredValue93 = (recoveredValue92 - 1);
                                       if (recoveredValue90 > recoveredValue93) {
                                          int recoveredValue94 = (int)(recoveredValue91);
                                          recoveredValue38 = recoveredValue94;
                                          continue looprecoveredValue39;
                                       } else {
                                          int[] recoveredValue95 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int recoveredValue96 = recoveredValue33 + (1);
                                          recoveredValue95[recoveredValue91] = recoveredValue36;
                                          if (recoveredValue96 <= arg1) {
                                             int[] recoveredValue97 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                             int recoveredValue98 = recoveredValue97[recoveredValue96];
                                             int recoveredValue99 = recoveredValue98;
                                             int recoveredValue100 = recoveredValue96;
                                             int recoveredValue101 = (int)(recoveredValue100);
                                             looprecoveredValue102: while (true) {
                                                int[] recoveredValue103 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue104 = (recoveredValue101 - recoveredValue15);
                                                int recoveredValue105 = recoveredValue103[recoveredValue104];
                                                int recoveredValue106 = (recoveredValue105 + arg2);
                                                int recoveredValue107 = (recoveredValue99 + arg2);
                                                boolean recoveredValue108 = this.spr_u2536__u222B_((int)(recoveredValue106), (int)(recoveredValue107));
                                                if ((recoveredValue108 ? 1 : 0) == 0) {
                                                   int[] recoveredValue109 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                   int recoveredValue110 = recoveredValue96 + (1);
                                                   recoveredValue109[recoveredValue101] = recoveredValue99;
                                                   int recoveredValue111 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                                                   int recoveredValue112 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                                                   if (recoveredValue111 <= recoveredValue112) {
                                                      int recoveredValue113 = (int)(recoveredValue110);
                                                      recoveredValue18 = recoveredValue113;
                                                      continue looprecoveredValue19;
                                                   } else {
                                                      boolean recoveredValue114 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                                                      if ((recoveredValue114 ? 1 : 0) == 0) {
                                                         int recoveredValue115 = (int)(recoveredValue110);
                                                         recoveredValue18 = recoveredValue115;
                                                         continue looprecoveredValue19;
                                                      } else {
                                                         return;
                                                      }
                                                   }
                                                } else {
                                                   int[] recoveredValue116 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                   int[] recoveredValue117 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                   int recoveredValue118 = (recoveredValue101 - recoveredValue15);
                                                   int recoveredValue119 = recoveredValue117[recoveredValue118];
                                                   recoveredValue116[recoveredValue101] = recoveredValue119;
                                                   int recoveredValue120 = (recoveredValue101 - recoveredValue15);
                                                   int recoveredValue121 = recoveredValue120;
                                                   int recoveredValue122 = (arg0 + recoveredValue15);
                                                   int recoveredValue123 = (recoveredValue122 - 1);
                                                   if (recoveredValue120 > recoveredValue123) {
                                                      int recoveredValue124 = (int)(recoveredValue121);
                                                      recoveredValue101 = recoveredValue124;
                                                      continue looprecoveredValue102;
                                                   } else {
                                                      int[] recoveredValue125 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                      int recoveredValue126 = recoveredValue96 + (1);
                                                      recoveredValue125[recoveredValue121] = recoveredValue99;
                                                      int recoveredValue127 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                                                      int recoveredValue128 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                                                      if (recoveredValue127 <= recoveredValue128) {
                                                         int recoveredValue129 = (int)(recoveredValue126);
                                                         recoveredValue18 = recoveredValue129;
                                                         continue looprecoveredValue19;
                                                      } else {
                                                         boolean recoveredValue130 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                                                         if ((recoveredValue130 ? 1 : 0) == 0) {
                                                            int recoveredValue131 = (int)(recoveredValue126);
                                                            recoveredValue18 = recoveredValue131;
                                                            continue looprecoveredValue19;
                                                         } else {
                                                            return;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue132 = recoveredValue10 + (-1);
                                             int recoveredValue133 = (int)(recoveredValue132);
                                             int recoveredValue134 = (int)(recoveredValue132);
                                             recoveredValue10 = recoveredValue133;
                                             recoveredValue11 = recoveredValue134;
                                             continue looprecoveredValue12;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue135 = recoveredValue10 + (-1);
                                 int recoveredValue136 = (int)(recoveredValue135);
                                 int recoveredValue137 = (int)(recoveredValue135);
                                 recoveredValue10 = recoveredValue136;
                                 recoveredValue11 = recoveredValue137;
                                 continue looprecoveredValue12;
                              }
                           } else {
                              int[] recoveredValue138 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                              int[] recoveredValue139 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                              int recoveredValue140 = (recoveredValue24 - recoveredValue15);
                              int recoveredValue141 = recoveredValue139[recoveredValue140];
                              recoveredValue138[recoveredValue24] = recoveredValue141;
                              int recoveredValue142 = (recoveredValue24 - recoveredValue15);
                              int recoveredValue143 = recoveredValue142;
                              int recoveredValue144 = (arg0 + recoveredValue15);
                              int recoveredValue145 = (recoveredValue144 - 1);
                              if (recoveredValue142 > recoveredValue145) {
                                 int recoveredValue146 = (int)(recoveredValue143);
                                 recoveredValue24 = recoveredValue146;
                                 continue looprecoveredValue25;
                              } else {
                                 int[] recoveredValue147 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                 int recoveredValue148 = recoveredValue18 + (1);
                                 recoveredValue147[recoveredValue143] = recoveredValue22;
                                 if (recoveredValue148 <= arg1) {
                                    int[] recoveredValue149 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                    int recoveredValue150 = recoveredValue149[recoveredValue148];
                                    int recoveredValue151 = recoveredValue150;
                                    int recoveredValue152 = recoveredValue148;
                                    int recoveredValue153 = (int)(recoveredValue152);
                                    looprecoveredValue154: while (true) {
                                       int[] recoveredValue155 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                       int recoveredValue156 = (recoveredValue153 - recoveredValue15);
                                       int recoveredValue157 = recoveredValue155[recoveredValue156];
                                       int recoveredValue158 = (recoveredValue157 + arg2);
                                       int recoveredValue159 = (recoveredValue151 + arg2);
                                       boolean recoveredValue160 = this.spr_u2536__u222B_((int)(recoveredValue158), (int)(recoveredValue159));
                                       if ((recoveredValue160 ? 1 : 0) == 0) {
                                          int[] recoveredValue161 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int recoveredValue162 = recoveredValue148 + (1);
                                          recoveredValue161[recoveredValue153] = recoveredValue151;
                                          if (recoveredValue162 <= arg1) {
                                             int[] recoveredValue163 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                             int recoveredValue164 = recoveredValue163[recoveredValue162];
                                             int recoveredValue165 = recoveredValue164;
                                             int recoveredValue166 = recoveredValue162;
                                             int recoveredValue167 = (int)(recoveredValue166);
                                             looprecoveredValue168: while (true) {
                                                int[] recoveredValue169 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue170 = (recoveredValue167 - recoveredValue15);
                                                int recoveredValue171 = recoveredValue169[recoveredValue170];
                                                int recoveredValue172 = (recoveredValue171 + arg2);
                                                int recoveredValue173 = (recoveredValue165 + arg2);
                                                boolean recoveredValue174 = this.spr_u2536__u222B_((int)(recoveredValue172), (int)(recoveredValue173));
                                                if ((recoveredValue174 ? 1 : 0) == 0) {
                                                   int[] recoveredValue175 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                   int recoveredValue176 = recoveredValue162 + (1);
                                                   recoveredValue175[recoveredValue167] = recoveredValue165;
                                                   int recoveredValue177 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                                                   int recoveredValue178 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                                                   if (recoveredValue177 <= recoveredValue178) {
                                                      int recoveredValue179 = (int)(recoveredValue176);
                                                      recoveredValue18 = recoveredValue179;
                                                      continue looprecoveredValue19;
                                                   } else {
                                                      boolean recoveredValue180 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                                                      if ((recoveredValue180 ? 1 : 0) == 0) {
                                                         int recoveredValue181 = (int)(recoveredValue176);
                                                         recoveredValue18 = recoveredValue181;
                                                         continue looprecoveredValue19;
                                                      } else {
                                                         return;
                                                      }
                                                   }
                                                } else {
                                                   int[] recoveredValue182 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                   int[] recoveredValue183 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                   int recoveredValue184 = (recoveredValue167 - recoveredValue15);
                                                   int recoveredValue185 = recoveredValue183[recoveredValue184];
                                                   recoveredValue182[recoveredValue167] = recoveredValue185;
                                                   int recoveredValue186 = (recoveredValue167 - recoveredValue15);
                                                   int recoveredValue187 = recoveredValue186;
                                                   int recoveredValue188 = (arg0 + recoveredValue15);
                                                   int recoveredValue189 = (recoveredValue188 - 1);
                                                   if (recoveredValue186 > recoveredValue189) {
                                                      int recoveredValue190 = (int)(recoveredValue187);
                                                      recoveredValue167 = recoveredValue190;
                                                      continue looprecoveredValue168;
                                                   } else {
                                                      int[] recoveredValue191 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                      int recoveredValue192 = recoveredValue162 + (1);
                                                      recoveredValue191[recoveredValue187] = recoveredValue165;
                                                      int recoveredValue193 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                                                      int recoveredValue194 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                                                      if (recoveredValue193 <= recoveredValue194) {
                                                         int recoveredValue195 = (int)(recoveredValue192);
                                                         recoveredValue18 = recoveredValue195;
                                                         continue looprecoveredValue19;
                                                      } else {
                                                         boolean recoveredValue196 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                                                         if ((recoveredValue196 ? 1 : 0) == 0) {
                                                            int recoveredValue197 = (int)(recoveredValue192);
                                                            recoveredValue18 = recoveredValue197;
                                                            continue looprecoveredValue19;
                                                         } else {
                                                            return;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue198 = recoveredValue10 + (-1);
                                             int recoveredValue199 = (int)(recoveredValue198);
                                             int recoveredValue200 = (int)(recoveredValue198);
                                             recoveredValue10 = recoveredValue199;
                                             recoveredValue11 = recoveredValue200;
                                             continue looprecoveredValue12;
                                          }
                                       } else {
                                          int[] recoveredValue201 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int[] recoveredValue202 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                          int recoveredValue203 = (recoveredValue153 - recoveredValue15);
                                          int recoveredValue204 = recoveredValue202[recoveredValue203];
                                          recoveredValue201[recoveredValue153] = recoveredValue204;
                                          int recoveredValue205 = (recoveredValue153 - recoveredValue15);
                                          int recoveredValue206 = recoveredValue205;
                                          int recoveredValue207 = (arg0 + recoveredValue15);
                                          int recoveredValue208 = (recoveredValue207 - 1);
                                          if (recoveredValue205 > recoveredValue208) {
                                             int recoveredValue209 = (int)(recoveredValue206);
                                             recoveredValue153 = recoveredValue209;
                                             continue looprecoveredValue154;
                                          } else {
                                             int[] recoveredValue210 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                             int recoveredValue211 = recoveredValue148 + (1);
                                             recoveredValue210[recoveredValue206] = recoveredValue151;
                                             if (recoveredValue211 <= arg1) {
                                                int[] recoveredValue212 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                int recoveredValue213 = recoveredValue212[recoveredValue211];
                                                int recoveredValue214 = recoveredValue213;
                                                int recoveredValue215 = recoveredValue211;
                                                int recoveredValue216 = (int)(recoveredValue215);
                                                looprecoveredValue217: while (true) {
                                                   int[] recoveredValue218 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                   int recoveredValue219 = (recoveredValue216 - recoveredValue15);
                                                   int recoveredValue220 = recoveredValue218[recoveredValue219];
                                                   int recoveredValue221 = (recoveredValue220 + arg2);
                                                   int recoveredValue222 = (recoveredValue214 + arg2);
                                                   boolean recoveredValue223 = this.spr_u2536__u222B_((int)(recoveredValue221), (int)(recoveredValue222));
                                                   if ((recoveredValue223 ? 1 : 0) == 0) {
                                                      int[] recoveredValue224 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                      int recoveredValue225 = recoveredValue211 + (1);
                                                      recoveredValue224[recoveredValue216] = recoveredValue214;
                                                      int recoveredValue226 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                                                      int recoveredValue227 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                                                      if (recoveredValue226 <= recoveredValue227) {
                                                         int recoveredValue228 = (int)(recoveredValue225);
                                                         recoveredValue18 = recoveredValue228;
                                                         continue looprecoveredValue19;
                                                      } else {
                                                         boolean recoveredValue229 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                                                         if ((recoveredValue229 ? 1 : 0) == 0) {
                                                            int recoveredValue230 = (int)(recoveredValue225);
                                                            recoveredValue18 = recoveredValue230;
                                                            continue looprecoveredValue19;
                                                         } else {
                                                            return;
                                                         }
                                                      }
                                                   } else {
                                                      int[] recoveredValue231 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                      int[] recoveredValue232 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                      int recoveredValue233 = (recoveredValue216 - recoveredValue15);
                                                      int recoveredValue234 = recoveredValue232[recoveredValue233];
                                                      recoveredValue231[recoveredValue216] = recoveredValue234;
                                                      int recoveredValue235 = (recoveredValue216 - recoveredValue15);
                                                      int recoveredValue236 = recoveredValue235;
                                                      int recoveredValue237 = (arg0 + recoveredValue15);
                                                      int recoveredValue238 = (recoveredValue237 - 1);
                                                      if (recoveredValue235 > recoveredValue238) {
                                                         int recoveredValue239 = (int)(recoveredValue236);
                                                         recoveredValue216 = recoveredValue239;
                                                         continue looprecoveredValue217;
                                                      } else {
                                                         int[] recoveredValue240 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
                                                         int recoveredValue241 = recoveredValue211 + (1);
                                                         recoveredValue240[recoveredValue236] = recoveredValue214;
                                                         int recoveredValue242 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
                                                         int recoveredValue243 = ((com.spire.presentation.packages.sprive)(this)).spr_u21AE_;
                                                         if (recoveredValue242 <= recoveredValue243) {
                                                            int recoveredValue244 = (int)(recoveredValue241);
                                                            recoveredValue18 = recoveredValue244;
                                                            continue looprecoveredValue19;
                                                         } else {
                                                            boolean recoveredValue245 = ((com.spire.presentation.packages.sprive)(this)).spr_u2326_;
                                                            if ((recoveredValue245 ? 1 : 0) == 0) {
                                                               int recoveredValue246 = (int)(recoveredValue241);
                                                               recoveredValue18 = recoveredValue246;
                                                               continue looprecoveredValue19;
                                                            } else {
                                                               return;
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue247 = recoveredValue10 + (-1);
                                                int recoveredValue248 = (int)(recoveredValue247);
                                                int recoveredValue249 = (int)(recoveredValue247);
                                                recoveredValue10 = recoveredValue248;
                                                recoveredValue11 = recoveredValue249;
                                                continue looprecoveredValue12;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue250 = recoveredValue10 + (-1);
                                    int recoveredValue251 = (int)(recoveredValue250);
                                    int recoveredValue252 = (int)(recoveredValue250);
                                    recoveredValue10 = recoveredValue251;
                                    recoveredValue11 = recoveredValue252;
                                    continue looprecoveredValue12;
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue253 = recoveredValue10 + (-1);
                        int recoveredValue254 = (int)(recoveredValue253);
                        int recoveredValue255 = (int)(recoveredValue253);
                        recoveredValue10 = recoveredValue254;
                        recoveredValue11 = recoveredValue255;
                        continue looprecoveredValue12;
                     }
                  }
               }
            }
         } else {
            int recoveredValue256 = recoveredValue4 + (1);
            int recoveredValue257 = (int)(recoveredValue256);
            com.spire.presentation.packages.sprive recoveredValue258 = (com.spire.presentation.packages.sprive)(this);
            recoveredValue4 = recoveredValue257;
            recoveredValue5 = recoveredValue258;
            continue looprecoveredValue6;
         }
      }
   }

   private char spr_u2508__u222B_(char arg0, char arg1, char arg2) {
      if (arg0 <= arg1) {
         if (arg1 <= arg2) {
            if (arg0 <= arg1) {
               return (char)(arg1);
            } else {
               char recoveredValue0 = arg0;
               return (char)(recoveredValue0);
            }
         } else {
            char recoveredValue1 = arg2;
            char recoveredValue2 = arg1;
            if (arg0 <= recoveredValue1) {
               return (char)(recoveredValue1);
            } else {
               char recoveredValue3 = arg0;
               return (char)(recoveredValue3);
            }
         }
      } else {
         char recoveredValue4 = arg1;
         char recoveredValue5 = arg0;
         if (recoveredValue5 <= arg2) {
            if (recoveredValue4 <= recoveredValue5) {
               return (char)(recoveredValue5);
            } else {
               char recoveredValue6 = recoveredValue4;
               return (char)(recoveredValue6);
            }
         } else {
            char recoveredValue7 = arg2;
            char recoveredValue8 = recoveredValue5;
            if (recoveredValue4 <= recoveredValue7) {
               return (char)(recoveredValue7);
            } else {
               char recoveredValue9 = recoveredValue4;
               return (char)(recoveredValue9);
            }
         }
      }
   }

   private boolean spr_u2536__u222B_(int arg0, int arg1) {
      char[] recoveredValue0 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue1 = (arg0 + 1);
      char recoveredValue2 = recoveredValue0[recoveredValue1];
      char recoveredValue3 = recoveredValue2;
      char[] recoveredValue4 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue5 = (arg1 + 1);
      char recoveredValue6 = recoveredValue4[recoveredValue5];
      char recoveredValue7 = recoveredValue6;
      if (!(recoveredValue3 == recoveredValue7)) {
         if (!(recoveredValue3 <= recoveredValue7)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue8 = arg0 + (1);
      char[] recoveredValue9 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue10 = arg1 + (1);
      int recoveredValue11 = (recoveredValue8 + 1);
      char recoveredValue12 = recoveredValue9[recoveredValue11];
      char recoveredValue13 = recoveredValue12;
      char[] recoveredValue14 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue15 = (recoveredValue10 + 1);
      char recoveredValue16 = recoveredValue14[recoveredValue15];
      char recoveredValue17 = recoveredValue16;
      if (!(recoveredValue13 == recoveredValue17)) {
         if (!(recoveredValue13 <= recoveredValue17)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue18 = recoveredValue8 + (1);
      char[] recoveredValue19 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue20 = recoveredValue10 + (1);
      int recoveredValue21 = (recoveredValue18 + 1);
      char recoveredValue22 = recoveredValue19[recoveredValue21];
      char recoveredValue23 = recoveredValue22;
      char[] recoveredValue24 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue25 = (recoveredValue20 + 1);
      char recoveredValue26 = recoveredValue24[recoveredValue25];
      char recoveredValue27 = recoveredValue26;
      if (!(recoveredValue23 == recoveredValue27)) {
         if (!(recoveredValue23 <= recoveredValue27)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue28 = recoveredValue18 + (1);
      char[] recoveredValue29 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue30 = recoveredValue20 + (1);
      int recoveredValue31 = (recoveredValue28 + 1);
      char recoveredValue32 = recoveredValue29[recoveredValue31];
      char recoveredValue33 = recoveredValue32;
      char[] recoveredValue34 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue35 = (recoveredValue30 + 1);
      char recoveredValue36 = recoveredValue34[recoveredValue35];
      char recoveredValue37 = recoveredValue36;
      if (!(recoveredValue33 == recoveredValue37)) {
         if (!(recoveredValue33 <= recoveredValue37)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue38 = recoveredValue28 + (1);
      char[] recoveredValue39 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue40 = recoveredValue30 + (1);
      int recoveredValue41 = (recoveredValue38 + 1);
      char recoveredValue42 = recoveredValue39[recoveredValue41];
      char recoveredValue43 = recoveredValue42;
      char[] recoveredValue44 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue45 = (recoveredValue40 + 1);
      char recoveredValue46 = recoveredValue44[recoveredValue45];
      char recoveredValue47 = recoveredValue46;
      if (!(recoveredValue43 == recoveredValue47)) {
         if (!(recoveredValue43 <= recoveredValue47)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue48 = recoveredValue38 + (1);
      char[] recoveredValue49 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue50 = recoveredValue40 + (1);
      int recoveredValue51 = (recoveredValue48 + 1);
      char recoveredValue52 = recoveredValue49[recoveredValue51];
      char recoveredValue53 = recoveredValue52;
      char[] recoveredValue54 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
      int recoveredValue55 = (recoveredValue50 + 1);
      char recoveredValue56 = recoveredValue54[recoveredValue55];
      char recoveredValue57 = recoveredValue56;
      if (!(recoveredValue53 == recoveredValue57)) {
         if (!(recoveredValue53 <= recoveredValue57)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
      int recoveredValue58 = recoveredValue48 + (1);
      int recoveredValue59 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
      int recoveredValue60 = recoveredValue50 + (1);
      int recoveredValue61 = (recoveredValue59 + 1);
      int recoveredValue62 = recoveredValue61;
      int recoveredValue63 = (int)(recoveredValue58);
      int recoveredValue64 = (int)(recoveredValue60);
      int recoveredValue65 = (int)(recoveredValue62);
      int recoveredValue66 = (int)(recoveredValue53);
      int recoveredValue67 = (int)(recoveredValue57);
      looprecoveredValue68: while (true) {
         char[] recoveredValue69 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         int recoveredValue70 = (recoveredValue63 + 1);
         char recoveredValue71 = recoveredValue69[recoveredValue70];
         char recoveredValue72 = recoveredValue71;
         char[] recoveredValue73 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         int recoveredValue74 = (recoveredValue64 + 1);
         char recoveredValue75 = recoveredValue73[recoveredValue74];
         char recoveredValue76 = recoveredValue75;
         if (!(recoveredValue72 == recoveredValue76)) {
            if (!(recoveredValue72 <= recoveredValue76)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int[] recoveredValue77 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
         int recoveredValue78 = recoveredValue77[recoveredValue63];
         int recoveredValue79 = recoveredValue78;
         int[] recoveredValue80 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
         int recoveredValue81 = recoveredValue80[recoveredValue64];
         int recoveredValue82 = recoveredValue81;
         if (!(recoveredValue79 == recoveredValue82)) {
            if (!(recoveredValue79 <= recoveredValue82)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int recoveredValue83 = recoveredValue63 + (1);
         char[] recoveredValue84 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         int recoveredValue85 = recoveredValue64 + (1);
         int recoveredValue86 = (recoveredValue83 + 1);
         char recoveredValue87 = recoveredValue84[recoveredValue86];
         char recoveredValue88 = recoveredValue87;
         char[] recoveredValue89 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         int recoveredValue90 = (recoveredValue85 + 1);
         char recoveredValue91 = recoveredValue89[recoveredValue90];
         char recoveredValue92 = recoveredValue91;
         if (!(recoveredValue88 == recoveredValue92)) {
            if (!(recoveredValue88 <= recoveredValue92)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int[] recoveredValue93 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
         int recoveredValue94 = recoveredValue93[recoveredValue83];
         int recoveredValue95 = recoveredValue94;
         int[] recoveredValue96 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
         int recoveredValue97 = recoveredValue96[recoveredValue85];
         int recoveredValue98 = recoveredValue97;
         if (!(recoveredValue95 == recoveredValue98)) {
            if (!(recoveredValue95 <= recoveredValue98)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int recoveredValue99 = recoveredValue83 + (1);
         char[] recoveredValue100 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         int recoveredValue101 = recoveredValue85 + (1);
         int recoveredValue102 = (recoveredValue99 + 1);
         char recoveredValue103 = recoveredValue100[recoveredValue102];
         char recoveredValue104 = recoveredValue103;
         char[] recoveredValue105 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         int recoveredValue106 = (recoveredValue101 + 1);
         char recoveredValue107 = recoveredValue105[recoveredValue106];
         char recoveredValue108 = recoveredValue107;
         if (!(recoveredValue104 == recoveredValue108)) {
            if (!(recoveredValue104 <= recoveredValue108)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int[] recoveredValue109 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
         int recoveredValue110 = recoveredValue109[recoveredValue99];
         int recoveredValue111 = recoveredValue110;
         int[] recoveredValue112 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
         int recoveredValue113 = recoveredValue112[recoveredValue101];
         int recoveredValue114 = recoveredValue113;
         if (!(recoveredValue111 == recoveredValue114)) {
            if (!(recoveredValue111 <= recoveredValue114)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int recoveredValue115 = recoveredValue99 + (1);
         char[] recoveredValue116 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         int recoveredValue117 = recoveredValue101 + (1);
         int recoveredValue118 = (recoveredValue115 + 1);
         char recoveredValue119 = recoveredValue116[recoveredValue118];
         char recoveredValue120 = recoveredValue119;
         char[] recoveredValue121 = ((com.spire.presentation.packages.sprive)(this)).spr_u222B_;
         int recoveredValue122 = (recoveredValue117 + 1);
         char recoveredValue123 = recoveredValue121[recoveredValue122];
         char recoveredValue124 = recoveredValue123;
         if (!(recoveredValue120 == recoveredValue124)) {
            if (!(recoveredValue120 <= recoveredValue124)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int[] recoveredValue125 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
         int recoveredValue126 = recoveredValue125[recoveredValue115];
         int recoveredValue127 = recoveredValue126;
         int[] recoveredValue128 = ((com.spire.presentation.packages.sprive)(this)).spr_u2020_;
         int recoveredValue129 = recoveredValue128[recoveredValue117];
         int recoveredValue130 = recoveredValue129;
         if (!(recoveredValue127 == recoveredValue130)) {
            if (!(recoveredValue127 <= recoveredValue130)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
         int recoveredValue131 = recoveredValue115 + (1);
         int recoveredValue132 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
         int recoveredValue133 = recoveredValue117 + (1);
         int recoveredValue141;
         joinrecoveredValue134: {
   if (recoveredValue131 <= recoveredValue132) {
            recoveredValue141 = (int)(recoveredValue131);
            break joinrecoveredValue134;
         } else {
            int recoveredValue136 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
            int recoveredValue137 = (recoveredValue131 - recoveredValue136);
            int recoveredValue138 = recoveredValue137;
            int recoveredValue139 = recoveredValue138 + (-1);
            recoveredValue141 = (int)(recoveredValue139);
            break joinrecoveredValue134;
         }
         }
         int recoveredValue142 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
         int recoveredValue150;
         joinrecoveredValue143: {
   if (recoveredValue133 <= recoveredValue142) {
            recoveredValue150 = (int)(recoveredValue133);
            break joinrecoveredValue143;
         } else {
            int recoveredValue145 = ((com.spire.presentation.packages.sprive)(this)).spr_u224C_;
            int recoveredValue146 = (recoveredValue133 - recoveredValue145);
            int recoveredValue147 = recoveredValue146;
            int recoveredValue148 = recoveredValue147 + (-1);
            recoveredValue150 = (int)(recoveredValue148);
            break joinrecoveredValue143;
         }
         }
         int recoveredValue151 = recoveredValue65 + (-4);
         int recoveredValue152 = ((com.spire.presentation.packages.sprive)(this)).spr_u224B_;
         int recoveredValue153 = (recoveredValue152 + 1);
         ((com.spire.presentation.packages.sprive)(this)).spr_u224B_ = recoveredValue153;
         if (recoveredValue151 >= 0) {
            int recoveredValue154 = (int)(recoveredValue141);
            int recoveredValue155 = (int)(recoveredValue150);
            int recoveredValue156 = (int)(recoveredValue151);
            int recoveredValue157 = (int)(recoveredValue120);
            int recoveredValue158 = (int)(recoveredValue124);
            recoveredValue63 = recoveredValue154;
            recoveredValue64 = recoveredValue155;
            recoveredValue65 = recoveredValue156;
            recoveredValue66 = recoveredValue157;
            recoveredValue67 = recoveredValue158;
            continue looprecoveredValue68;
         } else {
            return ((0 & 1) != 0);
         }
      }
   }

   private void spr_u215A__u21C6_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(arg0);
      int recoveredValue2 = (int)(arg1);
      int recoveredValue3 = (int)(arg2);
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(arg2);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 <= 0) {
            return;
         } else {
            int[] recoveredValue7 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
            int recoveredValue8 = recoveredValue7[recoveredValue1];
            int recoveredValue9 = recoveredValue8;
            int[] recoveredValue10 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
            int[] recoveredValue11 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
            int recoveredValue12 = recoveredValue11[recoveredValue2];
            recoveredValue10[recoveredValue1] = recoveredValue12;
            int[] recoveredValue13 = ((com.spire.presentation.packages.sprive)(this)).spr_u2023_;
            int recoveredValue14 = recoveredValue1 + (1);
            int recoveredValue15 = recoveredValue3 + (-1);
            recoveredValue13[recoveredValue2] = recoveredValue9;
            int recoveredValue16 = recoveredValue2 + (1);
            int recoveredValue17 = (int)(recoveredValue14);
            int recoveredValue18 = (int)(recoveredValue16);
            int recoveredValue19 = (int)(recoveredValue15);
            int recoveredValue20 = (int)(recoveredValue9);
            int recoveredValue21 = (int)(recoveredValue15);
            recoveredValue1 = recoveredValue17;
            recoveredValue2 = recoveredValue18;
            recoveredValue3 = recoveredValue19;
            recoveredValue4 = recoveredValue20;
            recoveredValue5 = recoveredValue21;
            continue looprecoveredValue6;
         }
      }
   }
}
