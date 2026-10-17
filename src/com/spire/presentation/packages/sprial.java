package com.spire.presentation.packages;


import com.spire.presentation.packages.spragk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprebl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.sprfvk;
import com.spire.presentation.packages.sprjal;
import com.spire.presentation.packages.sprliy;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprpvk;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtar;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprial implements sprmr {
   private int spr_u2013_;
   private static int[] spr_uFEFF__u2014_;
   private static final int spr_u00AC_ = 80;
   private static int[] spr_uFE3B_;
   public static final int spr_u203B_ = 256;
   private long[] spr_u00A7_;
   private static final long spr_u2046_ = 2004413935125273122L;
   private static final int spr_u2122_ = 80;
   public static final int spr_u2021_ = 1024;
   private long[] spr_u2022_;
   private static final int spr_u00AE_ = 16;
   private boolean spr_u00A9_;
   private static final int spr_u2019_ = 72;
   private static int[] spr_u00B6_;
   private int spr_u201C_;
   public static final int spr_u2018_ = 512;
   private static final int spr_u2020_ = 2;
   private static final int spr_u2026_ = 72;
   private static int[] spr_u203C_;
   private sprebl spr_u201D_;
   private long[] spr_u2031_;

   static {
      int[] aint = new int[80];
      int l = 1;
      spr_u00B6_ = aint;
      aint = new int[spr_u00B6_.length];
      l = 1;
      spr_uFEFF__u2014_ = aint;
      aint = new int[spr_u00B6_.length];
      l = 1;
      spr_uFE3B_ = aint;
      aint = new int[spr_u00B6_.length];
      l = 1;
      spr_u203C_ = aint;

      int i;
      for (int j = i = 0; j < spr_u00B6_.length; j = i) {
         spr_uFEFF__u2014_[i] = i % 17;
         spr_u00B6_[i] = i % 9;
         spr_uFE3B_[i] = i % 5;
         int k = i;
         l = i % 3;
         i++;
         spr_u203C_[k] = l;
      }
   }

   public static long spr_u322C__u20DD__uFE3B_/* $VF was: spr㈬⃝︻ */(long i, int j, long k) {
      return (i << j | i >>> -j) ^ k;
   }

   /** @deprecated */
   public static void spr_u2525__uFE3C_/* $VF was: spr┥︼ */(long i, byte[] abyte, int j) {
      sprpxe.spr_u233E__u2021_/* $VF was: spr⌾‡ */(i, abyte, j);
   }

   public void spr_u233E__uFE3C_(boolean arg0, long[] arg1, long[] arg2) {
      this.spr_u00A9_ = arg0;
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

   public static long spr_u2553__uFE3C_/* $VF was: spr╓︼ */(long i, int j, long k) {
      long l;
      return (l = i ^ k) >>> j | l << -j;
   }

   /** @deprecated */
   public static long spr_u2153__uFE3B_/* $VF was: spr⅓︻ */(byte[] abyte, int i) {
      return sprpxe.spr_u253E__u201D_/* $VF was: spr┾” */(abyte, i);
   }

   public int spr_u2156__uFE3C_/* $VF was: spr⅖︼ */(long[] along, long[] along1) throws sprddl, IllegalStateException {
      if (this.spr_u2031_[this.spr_u201C_] == 0L) {
         throw new IllegalStateException(sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("9K\u001fF\bE\u0004P\u0005\u0003\bM\nJ\u0003FMM\u0002WMJ\u0003J\u0019J\fO\u0004P\bG"));
      }

      if (along.length != this.spr_u201C_) {
         throw new sprddl(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("iaPzT/BzFiE}\u0000{O`\u0000|H`R{"));
      }

      if (along1.length != this.spr_u201C_) {
         throw new sprwjl(sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0018W\u001dV\u0019\u0003\u000fV\u000bE\bQMW\u0002LMP\u0005L\u001fW"));
      }

      sprial sprial;
      if (this.spr_u00A9_) {
         sprial = this;
         this.spr_u201D_.spr_u258D__uFE3B_/* $VF was: spr▍︻ */(along, along1);
      } else {
         sprial = this;
         this.spr_u201D_.spr_u215F__uFE3B_/* $VF was: spr⅟︻ */(along, along1);
      }

      return sprial.spr_u201C_;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2013_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("tgRjEiI|H\"")).append(this.spr_u2013_ * 8).toString();
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      if (i + this.spr_u2013_ > abyte.length) {
         throw new sprddl(sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$M\u001dV\u0019\u0003\u000fV\u000bE\bQMW\u0002LMP\u0005L\u001fW"));
      }

      if (j + this.spr_u2013_ > abyte1.length) {
         throw new sprwjl(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("@U{PzT/BzFiE}\u0000{O`\u0000|H`R{"));
      }

      sprpxe.spr_u2243__u2021_/* $VF was: spr≃‡ */(abyte, i, this.spr_u2022_);
      this.spr_u2156__uFE3C_/* $VF was: spr⅖︼ */(this.spr_u2022_, this.spr_u2022_);
      sprpxe.spr_u222F__u2021_/* $VF was: spr∯‡ */(this.spr_u2022_, abyte1, j);
      return this.spr_u2013_;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      byte[] abyte;
      byte[] abyte1;
      if (sprbj instanceof spragk) {
         spragk spragkx;
         spragk spragkx__local143_17 = spragkx = (spragk)sprbj;
         abyte = spragkx__local143_17.spr_u2447_/* $VF was: spr⑇ */().spr_u2447_/* $VF was: spr⑇ */();
         abyte1 = spragkx__local143_17.spr_u252C__uFE34_/* $VF was: spr┬︴ */();
      } else {
         if (!(sprbj instanceof sprtpk)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "j\u0003U\fO\u0004GMS\fQ\fN\bW\bQMS\fP\u001eF\t\u0003\u0019LMw\u0005Q\bF\u000bJ\u001eKMJ\u0003J\u0019\u0003@\u0003"
                     )
                  )
                  .append(sprbj.getClass().getName())
                  .toString()
            );
         }

         abyte = ((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */();
         abyte1 = null;
      }

      long[] along1 = null;
      long[] along = null;
      if (abyte != null) {
         if (abyte.length != this.spr_u2013_) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("tgRjEiI|H/KjY/MzS{\u0000mE/SnMj\u0000|IuE/A|\u0000mL`Cd\u0000'"))
                  .append(this.spr_u2013_)
                  .append(sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u000fZ\u0019F\u001e\n"))
                  .toString()
            );
         }

         long[] along2 = new long[this.spr_u201C_];
         boolean flag1 = true;
         along1 = along2;
         sprpxe.spr_u2243__u2021_/* $VF was: spr≃‡ */(abyte, 0, along1);
      }

      if (abyte1 != null) {
         if (abyte1.length != 16) {
            throw new IllegalArgumentException(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("tgRjEiI|H/TxEnK/MzS{\u0000mE/\u00119\u0000mY{E|"));
         }

         long[] along3 = new long[2];
         boolean flag = true;
         along = along3;
         sprpxe.spr_u2243__u2021_/* $VF was: spr≃‡ */(abyte1, 0, along);
      }

      this.spr_u233E__uFE3C_/* $VF was: spr⌾︼ */((boolean)i, along1, along);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 256, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
   }

   public sprial(int i) {
      long[] along2 = new long[5];
      boolean flag2 = true;
      this.spr_u00A7_ = along2;
      this.spr_u2013_ = i / 8;
      this.spr_u201C_ = this.spr_u2013_ / 8;
      long[] along1 = new long[this.spr_u201C_];
      boolean flag1 = true;
      this.spr_u2022_ = along1;
      long[] along = new long[2 * this.spr_u201C_ + 1];
      boolean flag = true;
      this.spr_u2031_ = along;
      switch (i) {
         case 256:

            this.spr_u201D_ = new sprpvk(this.spr_u2031_, this.spr_u00A7_);
            return;
         case 512:
            this.spr_u201D_ = new sprfvk(this.spr_u2031_, this.spr_u00A7_);
            return;
         case 1024:
            this.spr_u201D_ = new sprjal(this.spr_u2031_, this.spr_u00A7_);
            return;
         default:
            throw new IllegalArgumentException(
               sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "$M\u001bB\u0001J\t\u0003\u000fO\u0002@\u0006P\u0004Y\b\u0003@\u00039K\u001fF\bE\u0004P\u0005\u0003\u0004PMG\bE\u0004M\bGMT\u0004W\u0005\u0003\u000fO\u0002@\u0006\u0003\u001eJ\u0017FML\u000b\u0003_\u0016[\u000fM\u0016\\\u0011A\u0003\u0002QM\u0012]\u0011Y\u0003\u000fJ\u0019P"
               )
            );
      }
   }

   
       public static /* synthetic */ int[] spr_u2584__u2022_() {
           return spr_uFE3B_;
       }

   public static int[] spr_u2587__uFE3B_() {
      return spr_u203C_;
   }

   public static /* synthetic */ int[] spr_u258A__u2031_() {
        return spr_u00B6_;
    }

   public static /* synthetic */ int[] spr_u2519__uFE3C_() {
        return spr_uFEFF__u2014_;
    }

   private void spr_u2540__uFE3C_(long[] arg0) {
      int recoveredValue0 = arg0.length;
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtar.spr_u2156__u201C_((java.lang.String)(("txEnK/MzS{\u0000mE/\u0012/W`RkS!"))))));
         throw recoveredValue4;
      }
      long[] recoveredValue5 = ((com.spire.presentation.packages.sprial)(this)).spr_u00A7_;
      long recoveredValue6 = arg0[0];
      recoveredValue5[0] = recoveredValue6;
      long[] recoveredValue7 = ((com.spire.presentation.packages.sprial)(this)).spr_u00A7_;
      long recoveredValue8 = arg0[1];
      recoveredValue7[1] = recoveredValue8;
      long[] recoveredValue9 = ((com.spire.presentation.packages.sprial)(this)).spr_u00A7_;
      long[] recoveredValue10 = ((com.spire.presentation.packages.sprial)(this)).spr_u00A7_;
      long recoveredValue11 = recoveredValue10[0];
      long[] recoveredValue12 = ((com.spire.presentation.packages.sprial)(this)).spr_u00A7_;
      long recoveredValue13 = recoveredValue12[1];
      long recoveredValue14 = (recoveredValue11 ^ recoveredValue13);
      recoveredValue9[2] = recoveredValue14;
      long[] recoveredValue15 = ((com.spire.presentation.packages.sprial)(this)).spr_u00A7_;
      long[] recoveredValue16 = ((com.spire.presentation.packages.sprial)(this)).spr_u00A7_;
      long recoveredValue17 = recoveredValue16[0];
      recoveredValue15[3] = recoveredValue17;
      long[] recoveredValue18 = ((com.spire.presentation.packages.sprial)(this)).spr_u00A7_;
      long[] recoveredValue19 = ((com.spire.presentation.packages.sprial)(this)).spr_u00A7_;
      long recoveredValue20 = recoveredValue19[1];
      recoveredValue18[4] = recoveredValue20;
      return;
   }

   private void spr_u2551__uFE3B_(long[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = ((com.spire.presentation.packages.sprial)(this)).spr_u201C_;
      if (!(recoveredValue0 == recoveredValue1)) {
         java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprliy.spr_u2156__u201C_((java.lang.String)(("9K\u001fF\bE\u0004P\u0005\u0003\u0006F\u0014\u0003\u0000V\u001eWMA\b\u0003\u001eB\u0000FMP\u0004Y\b\u0003\fPMA\u0001L\u000eHM\u000b"))))))))).append((int)((((com.spire.presentation.packages.sprial)(this)).spr_u201C_)))))).append((java.lang.String)((com.spire.presentation.packages.sprtar.spr_u2156__u201C_((java.lang.String)(("/W`RkS&"))))))))).toString())));
         throw recoveredValue14;
      }
      long recoveredValue15 = 2004413935125273122L;
      int recoveredValue16 = 0;
      long recoveredValue17 = (long)(recoveredValue15);
      int recoveredValue18 = (int)(recoveredValue16);
      int recoveredValue19 = (int)(0);
      looprecoveredValue20: while (true) {
         int recoveredValue21 = ((com.spire.presentation.packages.sprial)(this)).spr_u201C_;
         if (recoveredValue19 >= recoveredValue21) {
            long[] recoveredValue22 = ((com.spire.presentation.packages.sprial)(this)).spr_u2031_;
            int recoveredValue23 = ((com.spire.presentation.packages.sprial)(this)).spr_u201C_;
            recoveredValue22[recoveredValue23] = recoveredValue17;
            long[] recoveredValue24 = ((com.spire.presentation.packages.sprial)(this)).spr_u2031_;
            long[] recoveredValue25 = ((com.spire.presentation.packages.sprial)(this)).spr_u2031_;
            int recoveredValue26 = ((com.spire.presentation.packages.sprial)(this)).spr_u201C_;
            int recoveredValue27 = (recoveredValue26 + 1);
            int recoveredValue28 = ((com.spire.presentation.packages.sprial)(this)).spr_u201C_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue24), (int)(0), (java.lang.Object)(recoveredValue25), (int)(recoveredValue27), (int)(recoveredValue28));
            return;
         } else {
            long[] recoveredValue29 = ((com.spire.presentation.packages.sprial)(this)).spr_u2031_;
            long recoveredValue30 = arg0[recoveredValue18];
            recoveredValue29[recoveredValue18] = recoveredValue30;
            long[] recoveredValue31 = ((com.spire.presentation.packages.sprial)(this)).spr_u2031_;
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
