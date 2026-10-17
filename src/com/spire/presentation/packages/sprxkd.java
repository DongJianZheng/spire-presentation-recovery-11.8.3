package com.spire.presentation.packages;


import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprltc;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprocd;
import com.spire.presentation.packages.sprrnd;
import com.spire.presentation.packages.sprsun;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruym;
import com.spire.presentation.packages.sprzed;
import com.spire.presentation.packages.sprzgd;
public class sprxkd implements sprff {
   private boolean spr_u2013_;
   private static final int spr_uFEFF__u2014_ = 72;
   private static final int spr_u00AC_ = 72;
   private static int[] spr_uFE3B_;
   private static int[] spr_u203B_;
   private long[] spr_u00A7_;
   public static final int spr_u2046_ = 1024;
   private static final int spr_u2122_ = 2;
   private static final long spr_u2021_ = 2004413935125273122L;
   private sprrnd spr_u2022_;
   public static final int spr_u00AE_ = 256;
   private int spr_u00A9_;
   private int spr_u2019_;
   private static int[] spr_u00B6_;
   private static final int spr_u201C_ = 80;
   private long[] spr_u2018_;
   private long[] spr_u2020_;
   public static final int spr_u2026_ = 512;
   private static int[] spr_u203C_;
   private static final int spr_u201D_ = 16;
   private static final int spr_u2031_ = 80;

   public int spr_u2156__uFE3C_/* $VF was: spr⅖︼ */(long[] along, long[] along1) throws sprjkd, IllegalStateException {
      if (this.spr_u2020_[this.spr_u00A9_] == 0L) {
         throw new IllegalStateException(
            sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */(".0\b=\u001f>\u0013+\u0012x\u001f6\u001d1\u0014=Z6\u0015,Z1\u00141\u000e1\u001b4\u0013+\u001f<")
         );
      }

      if (along.length != this.spr_u00A9_) {
         throw new sprjkd(spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0018_\u0003[VM\u0003I\u0010J\u0004\u000f\u0002@\u0019\u000f\u0005G\u0019]\u0002"));
      }

      if (along1.length != this.spr_u00A9_) {
         throw new sprjkd(sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u000f,\n-\u000ex\u0018-\u001c>\u001f*Z,\u00157Z+\u00127\b,"));
      }

      sprxkd sprxkd;
      if (this.spr_u2013_) {
         sprxkd = this;
         this.spr_u2022_.spr_u258D__uFE3B_/* $VF was: spr▍︻ */(along, along1);
      } else {
         sprxkd = this;
         this.spr_u2022_.spr_u215F__uFE3B_/* $VF was: spr⅟︻ */(along, along1);
      }

      return sprxkd.spr_u00A9_;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2019_;
   }

   public static void spr_u2525__uFE3C_/* $VF was: spr┥︼ */(long i, byte[] abyte, int j) {
      if (j + 8 > abyte.length) {
         throw new IllegalArgumentException();
      }

      int k = j;
      int j4 = k;
      byte b0 = (byte)i;
      k++;
      abyte[j4] = b0;
      int i4 = k;
      long j2 = i >> 8;
      k++;
      abyte[i4] = (byte)j2;
      int l3 = k;
      long i2 = i >> 16;
      k++;
      abyte[l3] = (byte)i2;
      int k3 = k;
      long l1 = i >> 24;
      k++;
      abyte[k3] = (byte)l1;
      int j3 = k;
      long k1 = i >> 32;
      k++;
      abyte[j3] = (byte)k1;
      int i3 = k;
      long j1 = i >> 40;
      k++;
      abyte[i3] = (byte)j1;
      int l2 = k;
      long i1 = i >> 48;
      k++;
      abyte[l2] = (byte)i1;
      int k2 = k;
      long l = i >> 56;
      k++;
      abyte[k2] = (byte)l;
   }

   public static long spr_u2153__uFE3B_/* $VF was: spr⅓︻ */(byte[] abyte, int i) {
      if (i + 8 > abyte.length) {
         throw new IllegalArgumentException();
      }

      long j = 0L;
      int k = i;
      long l = abyte[k];
      k++;
      l &= 255L;
      long i1 = abyte[k];
      k++;
      l |= (i1 & 255L) << 8;
      i1 = abyte[k];
      k++;
      l |= (i1 & 255L) << 16;
      i1 = abyte[k];
      k++;
      l |= (i1 & 255L) << 24;
      i1 = abyte[k];
      k++;
      l |= (i1 & 255L) << 32;
      i1 = abyte[k];
      k++;
      l |= (i1 & 255L) << 40;
      i1 = abyte[k];
      k++;
      l |= (i1 & 255L) << 48;
      i1 = abyte[k];
      k++;
      return l | (i1 & 255L) << 56;
   }

   static {
      int[] aint = new int[80];
      int l = 1;
      spr_uFE3B_ = aint;
      aint = new int[spr_uFE3B_.length];
      l = 1;
      spr_u203B_ = aint;
      aint = new int[spr_uFE3B_.length];
      l = 1;
      spr_u00B6_ = aint;
      aint = new int[spr_uFE3B_.length];
      l = 1;
      spr_u203C_ = aint;

      int i;
      for (int j = i = 0; j < spr_uFE3B_.length; j = i) {
         spr_u203B_[i] = i % 17;
         spr_uFE3B_[i] = i % 9;
         spr_u00B6_[i] = i % 5;
         int k = i;
         l = i % 3;
         i++;
         spr_u203C_[k] = l;
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      byte[] abyte;
      byte[] abyte1;
      if (sprt instanceof sprltc) {
         sprltc sprltcx;
         sprltc sprltcx__local163_17 = sprltcx = (sprltc)sprt;
         abyte = sprltcx__local163_17.spr_u2447_/* $VF was: spr⑇ */().spr_u2447_/* $VF was: spr⑇ */();
         abyte1 = sprltcx__local163_17.spr_u252C__uFE34_/* $VF was: spr┬︴ */();
      } else {
         if (!(sprt instanceof sprnld)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0011\u0014.\u001b4\u0013<Z(\u001b*\u001b5\u001f,\u001f*Z(\u001b+\t=\u001ex\u000e7Z\f\u0012*\u001f=\u001c1\t0Z1\u00141\u000exWx"
                     )
                  )
                  .append(sprt.getClass().getName())
                  .toString()
            );
         }

         abyte = ((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */();
         abyte1 = null;
      }

      long[] along1 = null;
      long[] along = null;
      if (abyte != null) {
         if (abyte.length != this.spr_u2019_) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "{\u001e]\u0013J\u0010F\u0005GVD\u0013VVB\u0003\\\u0002\u000f\u0014JV\\\u0017B\u0013\u000f\u0005F\fJVN\u0005\u000f\u0014C\u0019L\u001d\u000f^"
                     )
                  )
                  .append(this.spr_u2019_)
                  .append(sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0018!\u000e=\tq"))
                  .toString()
            );
         }

         long[] along2 = new long[this.spr_u00A9_];
         boolean flag1 = true;
         along1 = along2;

         int j;
         for (int k = j = 0; k < along1.length; k = j) {
            int i1 = j;
            long l = spr_u2153__uFE3B_/* $VF was: spr⅓︻ */(abyte, j * 8);
            j++;
            along1[i1] = l;
         }
      }

      if (abyte1 != null) {
         if (abyte1.length != 16) {
            throw new IllegalArgumentException(
               spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u001e]\u0013J\u0010F\u0005GV[\u0001J\u0017DVB\u0003\\\u0002\u000f\u0014JV\u001e@\u000f\u0014V\u0002J\u0005")
            );
         }

         long[] along3 = new long[2];
         boolean flag = true;
         along3[0] = spr_u2153__uFE3B_/* $VF was: spr⅓︻ */(abyte1, 0);
         along3[1] = spr_u2153__uFE3B_/* $VF was: spr⅓︻ */(abyte1, 8);
         along = along3;
      }

      this.spr_u233E__uFE3C_/* $VF was: spr⌾︼ */((boolean)i, along1, along);
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      if (j + this.spr_u2019_ > abyte1.length) {
         throw new sprjkd(sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u000f,\n-\u000ex\u0018-\u001c>\u001f*Z,\u00157Z+\u00127\b,"));
      }

      if (i + this.spr_u2019_ > abyte.length) {
         throw new sprjkd(spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0018_\u0003[VM\u0003I\u0010J\u0004\u000f\u0002@\u0019\u000f\u0005G\u0019]\u0002"));
      }

      byte b0;
      for (byte b2 = b0 = 0; b2 < this.spr_u2019_; b2 = b0) {
         long[] along = this.spr_u00A7_;
         int l = b0 >> 3;
         long i1 = spr_u2153__uFE3B_/* $VF was: spr⅓︻ */(abyte, i + b0);
         b0 += 8;
         along[l] = i1;
      }

      this.spr_u2156__uFE3C_/* $VF was: spr⅖︼ */(this.spr_u00A7_, this.spr_u00A7_);
      b0 = 0;

      for (byte b1 = b0; b1 < this.spr_u2019_; b1 = b0) {
         long k = this.spr_u00A7_[b0 >> 3];
         byte b3 = b0;
         b0 += 8;
         spr_u2525__uFE3C_/* $VF was: spr┥︼ */(k, abyte1, j + b3);
      }

      return this.spr_u2019_;
   }

   public static long spr_u2553__uFE3C_/* $VF was: spr╓︼ */(long i, int j, long k) {
      long l;
      return (l = i ^ k) >>> j | l << -j;
   }

   public sprxkd(int i) {
      long[] along2 = new long[5];
      boolean flag2 = true;
      this.spr_u2018_ = along2;
      this.spr_u2019_ = i / 8;
      this.spr_u00A9_ = this.spr_u2019_ / 8;
      long[] along1 = new long[this.spr_u00A9_];
      boolean flag1 = true;
      this.spr_u00A7_ = along1;
      long[] along = new long[2 * this.spr_u00A9_ + 1];
      boolean flag = true;
      this.spr_u2020_ = along;
      switch (i) {
         case 256:

            this.spr_u2022_ = new sprzed(this.spr_u2020_, this.spr_u2018_);
            return;
         case 512:
            this.spr_u2022_ = new sprocd(this.spr_u2020_, this.spr_u2018_);
            return;
         case 1024:
            this.spr_u2022_ = new sprzgd(this.spr_u2020_, this.spr_u2018_);
            return;
         default:
            throw new IllegalArgumentException(
               sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "36\f9\u00161\u001ex\u00184\u0015;\u0011+\u0013\"\u001fxWx.0\b=\u001f>\u0013+\u0012x\u0013+Z<\u001f>\u00136\u001f<Z/\u0013,\u0012x\u00184\u0015;\u0011x\t1\u0000=Z7\u001cxHmLtZmKjVx\u0015*ZiJjNx\u00181\u000e+"
               )
            );
      }
   }

   public void spr_u233E__uFE3C_(boolean arg0, long[] arg1, long[] arg2) {
      this.spr_u2013_ = arg0;
      if (arg1 == null) {
         if (arg2 == null) {
            return;
         } else {
            this.spr_u2540__uFE3C_((long[])(arg2));
            return;
         }
      } else {
         this.spr_u2551__uFE3B_((long[])(arg1));
         if (arg2 == null) {
            return;
         } else {
            this.spr_u2540__uFE3C_((long[])(arg2));
            return;
         }
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, spruym.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u001e]\u0013J\u0010F\u0005G[")).append(this.spr_u2019_ * 8).toString();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   public static long spr_u322C__u20DD__uFE3B_/* $VF was: spr㈬⃝︻ */(long i, int j, long k) {
      return (i << j | i >>> -j) ^ k;
   }

   
       public static /* synthetic */ int[] spr_u2584__u2022_() {
           return spr_u00B6_;
       }

   public static int[] spr_u2587__uFE3B_() {
      return spr_u203C_;
   }

   public static /* synthetic */ int[] spr_u258A__u2031_() {
        return spr_uFE3B_;
    }

   public static /* synthetic */ int[] spr_u2519__uFE3C_() {
        return spr_u203B_;
    }

   private void spr_u2540__uFE3C_(long[] arg0) {
      int recoveredValue0 = arg0.length;
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruym.spr_u2156__u201C_((java.lang.String)(("{\u0001J\u0017DVB\u0003\\\u0002\u000f\u0014JV\u001dVX\u0019]\u0012\\X"))))));
         throw recoveredValue4;
      }
      long[] recoveredValue5 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2018_;
      long recoveredValue6 = arg0[0];
      recoveredValue5[0] = recoveredValue6;
      long[] recoveredValue7 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2018_;
      long recoveredValue8 = arg0[1];
      recoveredValue7[1] = recoveredValue8;
      long[] recoveredValue9 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2018_;
      long[] recoveredValue10 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2018_;
      long recoveredValue11 = recoveredValue10[0];
      long[] recoveredValue12 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2018_;
      long recoveredValue13 = recoveredValue12[1];
      long recoveredValue14 = (recoveredValue11 ^ recoveredValue13);
      recoveredValue9[2] = recoveredValue14;
      long[] recoveredValue15 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2018_;
      long[] recoveredValue16 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2018_;
      long recoveredValue17 = recoveredValue16[0];
      recoveredValue15[3] = recoveredValue17;
      long[] recoveredValue18 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2018_;
      long[] recoveredValue19 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2018_;
      long recoveredValue20 = recoveredValue19[1];
      recoveredValue18[4] = recoveredValue20;
      return;
   }

   private void spr_u2551__uFE3B_(long[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u00A9_;
      if (!(recoveredValue0 == recoveredValue1)) {
         java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruym.spr_u2156__u201C_((java.lang.String)(("{\u001e]\u0013J\u0010F\u0005GVD\u0013VVB\u0003\\\u0002\u000f\u0014JV\\\u0017B\u0013\u000f\u0005F\fJVN\u0005\u000f\u0014C\u0019L\u001d\u000f^"))))))))).append((int)((((com.spire.presentation.packages.sprxkd)(this)).spr_u00A9_)))))).append((java.lang.String)((com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)(("x\r7\b<\tq"))))))))).toString())));
         throw recoveredValue14;
      }
      long recoveredValue15 = 2004413935125273122L;
      int recoveredValue16 = 0;
      long recoveredValue17 = (long)(recoveredValue15);
      int recoveredValue18 = (int)(recoveredValue16);
      int recoveredValue19 = (int)(0);
      looprecoveredValue20: while (true) {
         int recoveredValue21 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u00A9_;
         if (recoveredValue19 >= recoveredValue21) {
            long[] recoveredValue22 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2020_;
            int recoveredValue23 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u00A9_;
            recoveredValue22[recoveredValue23] = recoveredValue17;
            long[] recoveredValue24 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2020_;
            long[] recoveredValue25 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2020_;
            int recoveredValue26 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u00A9_;
            int recoveredValue27 = (recoveredValue26 + 1);
            int recoveredValue28 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u00A9_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue24), (int)(0), (java.lang.Object)(recoveredValue25), (int)(recoveredValue27), (int)(recoveredValue28));
            return;
         } else {
            long[] recoveredValue29 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2020_;
            long recoveredValue30 = arg0[recoveredValue18];
            recoveredValue29[recoveredValue18] = recoveredValue30;
            long[] recoveredValue31 = ((com.spire.presentation.packages.sprxkd)(this)).spr_u2020_;
            int recoveredValue32 = recoveredValue18 + (1);
            long recoveredValue33 = recoveredValue31[recoveredValue18];
            long recoveredValue34 = (recoveredValue17 ^ recoveredValue33);
            long recoveredValue35 = recoveredValue34;
            long recoveredValue36 = (long)(recoveredValue35);
            int recoveredValue37 = (int)(recoveredValue32);
            int recoveredValue38 = (int)(recoveredValue32);
            recoveredValue17 = recoveredValue36;
            recoveredValue18 = recoveredValue37;
            recoveredValue19 = recoveredValue38;
            continue looprecoveredValue20;
         }
      }
   }
}
