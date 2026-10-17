package com.spire.presentation.packages;


import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprild;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprnnp;
import com.spire.presentation.packages.sprrtea;
import com.spire.presentation.packages.sprt;
public class sprujd implements sprff {
   private boolean spr_u2020_;
   private int spr_u2026_ = 12;
   private int[] spr_u203C_ = null;
   private static final int spr_u201D_ = -1640531527;
   private static final int spr_u2031_ = -1209970333;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      sprujd sprujd;
      if (sprt instanceof sprild) {
         sprild sprildx;
         sprild sprildx__local19_17 = sprildx = (sprild)sprt;
         sprujd = this;
         this.spr_u2026_ = sprildx__local19_17.spr_u2021__uFE3B_/* $VF was: spr‡︻ */();
         this.spr_u2501__u2022_/* $VF was: spr━• */(sprildx__local19_17.spr_u2447_/* $VF was: spr⑇ */());
      } else {
         if (!(sprt instanceof sprnld)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("!0>?$7,~8?:?%;<;:~8?;--:h*'~\u001a\u001d}mz~!0!*hsh"))
                  .append(sprt.getClass().getName())
                  .toString()
            );
         }

         sprnld sprnld = (sprnld)sprt;
         sprujd = this;
         this.spr_u2501__u2022_/* $VF was: spr━• */(sprnld.spr_u2447_/* $VF was: spr⑇ */());
      }

      sprujd.spr_u2020_ = (boolean)i;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bn|\u0000z\u001f");
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      return this.spr_u2020_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
   }

   private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
        int n;
        int n2;
        int[] nArray = new int[(arg0.length + 3) / 4];
        int n3 = n2 = 0;
        while (n3 != arg0.length) {
            int n4 = n2 / 4;
            int n5 = nArray[n4] + ((arg0[n2] & 0xFF) << 8 * (n2 % 4));
            nArray[n4] = n5;
            n3 = ++n2;
        }
        this.spr_u203C_ = new int[2 * (this.spr_u2026_ + 1)];
        this.spr_u203C_[0] = -1209970333;
        int n6 = n2 = 1;
        while (n6 < this.spr_u203C_.length) {
            sprujd sprujd2 = this;
            int n7 = n2++;
            sprujd2.spr_u203C_[n7] = sprujd2.spr_u203C_[n7 - 1] + -1640531527;
            n6 = n2;
        }
        n2 = nArray.length > this.spr_u203C_.length ? 3 * nArray.length : 3 * this.spr_u203C_.length;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = 0;
        int n12 = n = 0;
        while (n12 < n2) {
            sprujd sprujd3 = this;
            int n13 = n10;
            int n14 = sprujd3.spr_u00AE__u2021_(sprujd3.spr_u203C_[n13] + n8 + n9, 3);
            this.spr_u203C_[n13] = n14;
            n8 = n14;
            n9 = nArray[n11] = this.spr_u00AE__u2021_(nArray[n11] + n8 + n9, n8 + n9);
            n10 = (n10 + 1) % this.spr_u203C_.length;
            n11 = (n11 + 1) % nArray.length;
            n12 = ++n;
        }
    }


private /* synthetic */ int spr_u2103__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
        int n3;
        sprujd sprujd2 = this;
        int n4 = sprujd2.spr_u2153__uFE3B_((byte[])byArray, (int)n);
        int n5 = sprujd2.spr_u2153__uFE3B_(byArray, (int)(n + 4));
        int n6 = n3 = sprujd2.spr_u2026_;
        while (n6 >= 1) {
            sprujd sprujd3 = this;
            n5 = sprujd3.spr_u2550__u201D_(n5 - sprujd3.spr_u203C_[2 * n3 + 1], n4) ^ n4;
            int n7 = sprujd3.spr_u2550__u201D_(n4 - this.spr_u203C_[2 * n3], n5);
            n4 = n7 ^ n5;
            n6 = --n3;
        }
        sprujd sprujd4 = this;
        sprujd4.spr_uFE34__uFE3C_(n4 - sprujd4.spr_u203C_[0], (byte[])byArray2, (int)n2);
        this.spr_uFE34__uFE3C_(n5 - this.spr_u203C_[1], (byte[])byArray2, (int)(n2 + 4));
        return 8;
    }

private /* synthetic */ int spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
        int n3;
        sprujd sprujd2 = this;
        int n4 = this.spr_u2153__uFE3B_(byArray, n) + sprujd2.spr_u203C_[0];
        int n5 = sprujd2.spr_u2153__uFE3B_(byArray, (int)(n + 4)) + this.spr_u203C_[1];
        int n6 = n3 = 1;
        while (n6 <= this.spr_u2026_) {
            sprujd sprujd3 = this;
            n4 = this.spr_u00AE__u2021_(n4 ^ n5, n5) + sprujd3.spr_u203C_[2 * n3];
            int n7 = 2 * n3 + 1;
            n5 = sprujd3.spr_u00AE__u2021_(n5 ^ n4, n4) + this.spr_u203C_[n7];
            n6 = ++n3;
        }
        this.spr_uFE34__uFE3C_(n4, (byte[])byArray2, (int)n2);
        this.spr_uFE34__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
        return 8;
    }



    private /* synthetic */ int spr_u2153__uFE3B_(byte[] arg0, int arg1) {
        return arg0[arg1] & 0xFF | (arg0[arg1 + 1] & 0xFF) << 8 | (arg0[arg1 + 2] & 0xFF) << 16 | (arg0[arg1 + 3] & 0xFF) << 24;
    }


    private /* synthetic */ int spr_u00AE__u2021_(int arg0, int arg1) {
        return arg0 << (arg1 & 0x1F) | arg0 >>> 32 - (arg1 & 0x1F);
    }

    private /* synthetic */ void spr_uFE34__uFE3C_(int n, byte[] byArray, int n2) {
        byArray[n2] = (byte)n;
        byArray[n2 + 1] = (byte)(n >> 8);
        byArray[n2 + 2] = (byte)(n >> 16);
        byArray[n2 + 3] = (byte)(n >> 24);
    }


    private /* synthetic */ int spr_u2550__u201D_(int arg0, int arg1) {
        return arg0 >>> (arg1 & 0x1F) | arg0 << 32 - (arg1 & 0x1F);
    }
}
