package com.spire.presentation.packages;


import com.spire.presentation.packages.spripe;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprrica;
import com.spire.presentation.packages.sprwj;
public class sprrgk {
   private static final int spr_u00AE_ = 4096;
   private static final long spr_u00A9_ = 32768L;
   private final byte[] spr_u2019_;
   private final sprmr spr_u00B6_;
   private static final long spr_u201C_ = 8388608L;
   private static final int spr_u2018_ = 262144;
   private final byte[] spr_u2020_;
   private long spr_u2026_ = 1L;
   private byte[] spr_u203C_;
   private final sprwj spr_u201D_;
   private final byte[] spr_u2031_;

   public sprrgk(sprmr sprmr, byte[] abyte, sprwj sprwj) {
      this.spr_u00B6_ = sprmr;
      this.spr_u201D_ = sprwj;
      byte[] abyte2 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2019_ = abyte2;
      System.arraycopy(abyte, 0, this.spr_u2019_, 0, this.spr_u2019_.length);
      abyte2 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      flag1 = true;
      this.spr_u2031_ = abyte2;
      byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2020_ = abyte1;
   }

   public sprwj spr_u2541__u2446_/* $VF was: spr╁⑆ */() {
      return this.spr_u201D_;
   }

   public void spr_u2508__u2446_/* $VF was: spr┈⑆ */() {
      this.spr_u203C_ = this.spr_u201D_.spr_u2557_/* $VF was: spr╗ */();
      if (this.spr_u203C_.length != this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */()) {
         throw new IllegalStateException(sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("k3Q(D;K>K8L)\u00028L)P2R$\u0002/G)W/L8F"));
      }

      this.spr_u2026_ = 1L;
   }

   public int spr_u2159__u2444_/* $VF was: spr⅙⑄ */(byte[] abyte, boolean i) {
      if (this.spr_u2020_.length == 8) {
         if (this.spr_u2026_ > 32768L) {
            return -1;
         }

         if (spr_u2533__uFE3B_/* $VF was: spr┳︻ */(abyte, 512)) {
            throw new IllegalArgumentException(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("v>U)]9\u0018$^kZ\"L8\u0018;]9\u00189]:M.K?\u0018'Q&Q?]/\u0018?Wk\f{\u0001}"));
         }
      } else {
         if (this.spr_u2026_ > 8388608L) {
            return -1;
         }

         if (spr_u2533__uFE3B_/* $VF was: spr┳︻ */(abyte, 32768)) {
            throw new IllegalArgumentException(sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013W0@8P}M;\u0002?K)Q}R8P}P8S(G.V}N4O4V8F}V2\u0002o\u0014o\u0013i\u0016"));
         }
      }

      if (i || this.spr_u203C_ == null) {
         this.spr_u203C_ = this.spr_u201D_.spr_u2557_/* $VF was: spr╗ */();
         if (this.spr_u203C_.length != this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */()) {
            throw new IllegalStateException(spripe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002V8M-^\"[\"]%Lk]%L9W;AkJ.L>J%]/"));
         }
      }

      int j = abyte.length / this.spr_u2020_.length;

      int k;
      for (int l = k = 0; l < j; l = k) {
         this.spr_u00B6_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2019_, 0, this.spr_u2031_, 0);
         this.spr_u2447__u2446_/* $VF was: spr⑇⑆ */(this.spr_u2020_, this.spr_u2031_, this.spr_u203C_);
         this.spr_u2447__u2446_/* $VF was: spr⑇⑆ */(this.spr_u203C_, this.spr_u2020_, this.spr_u2031_);
         System.arraycopy(this.spr_u2020_, 0, abyte, k * this.spr_u2020_.length, this.spr_u2020_.length);
         k++;
         this.spr_u2510__u2446_/* $VF was: spr┐⑆ */(this.spr_u2019_);
      }

      if ((k = abyte.length - j * this.spr_u2020_.length) > 0) {
         this.spr_u00B6_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2019_, 0, this.spr_u2031_, 0);
         this.spr_u2447__u2446_/* $VF was: spr⑇⑆ */(this.spr_u2020_, this.spr_u2031_, this.spr_u203C_);
         this.spr_u2447__u2446_/* $VF was: spr⑇⑆ */(this.spr_u203C_, this.spr_u2020_, this.spr_u2031_);
         System.arraycopy(this.spr_u2020_, 0, abyte, j * this.spr_u2020_.length, k);
         this.spr_u2510__u2446_/* $VF was: spr┐⑆ */(this.spr_u2019_);
      }

      this.spr_u2026_++;
      return abyte.length * 8;
   }

   private void spr_u2447__u2446_(byte[] arg0, byte[] arg1, byte[] arg2) {
      int var4;
      for(int var10000 = var4 = 0; var10000 != arg0.length; var10000 = var4) {
         byte var10002 = arg1[var4];
         int var10001 = var4;
         var10002 = (byte)(var10002 ^ arg2[var4]);
         ++var4;
         arg0[var10001] = var10002;
      }

      this.spr_u00B6_.spr_u2543_(arg0, 0, arg0, 0);
   }

   private /* synthetic */ void spr_u2510__u2446_(byte[] arg0) {
        int n;
        int n2 = n = arg0.length - 1;
        while (n2 >= 0) {
            int n3 = n--;
            arg0[n3] = (byte)(arg0[n3] + 1);
            if (arg0[n3] != 0) {
                return;
            }
            n2 = n;
        }
    }

   private static /* synthetic */ boolean spr_u2533__uFE3B_(byte[] arg0, int arg1) {
        return arg0 != null && arg0.length > arg1;
    }
}
