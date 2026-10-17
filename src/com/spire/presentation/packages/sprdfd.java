package com.spire.presentation.packages;

public class sprdfd implements sprff {
   private boolean spr_u00B6_;
   private int[] spr_u201C_;
   private static final int spr_u2018_ = 32;
   private boolean spr_u2020_;
   private int[] spr_u2026_;
   private int[] spr_u203C_;
   private static final int spr_u201D_ = 8;
   private static final int spr_u2031_ = -1640531527;

   public sprdfd() {
      int[] aint2 = new int[4];
      boolean flag2 = true;
      this.spr_u203C_ = aint2;
      int[] aint1 = new int[32];
      boolean flag1 = true;
      this.spr_u201C_ = aint1;
      int[] aint = new int[32];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u00B6_ = false;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (!this.spr_u00B6_) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
               .append(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0015!\u000fn\u0012 \u0012:\u0012/\u0017'\b+\u001f"))
               .toString()
         );
      } else if (i + 8 > abyte.length) {
         throw new sprjkd(sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J1S*W\u007fA*E9F-\u0003+L0\u0003,K0Q+"));
      } else if (j + 8 > abyte1.length) {
         throw new spreid(sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014;\u000f>\u000e:[,\u000e(\u001d+\tn\u000f!\u0014n\b&\u0014<\u000f"));
      } else {
         return this.spr_u2020_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (!(sprt instanceof sprnld)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6M)B3J;\u0003/B-B2F+F-\u0003/B,P:G\u007fW0\u0003\u000bf\u001e\u00036M6W\u007f\u000e\u007f"))
               .append(sprt.getClass().getName())
               .toString()
         );
      }

      this.spr_u2020_ = (boolean)i;
      this.spr_u00B6_ = true;
      sprnld sprnld = (sprnld)sprt;
      this.spr_u2501__u2022_/* $VF was: spr━• */(sprnld.spr_u2447_/* $VF was: spr⑇ */());
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016/\u000b:");
   }

       private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
           int n;
           if (arg0.length != 16) {
               throw new IllegalArgumentException(sprgpa.spr_u2156__u201C_("h:Z\u007fP6Y:\u00032V,W\u007fA:\u0003n\u0011g\u0003=J+Pq"));
           }
           int n2 = 0;
           int n3 = n = 0;
           while (n3 < 4) {
               this.spr_u203C_[n++] = this.spr_u257E__uFE3B_(arg0, n2);
               n2 += 4;
               n3 = n;
           }
           n2 = 0;
           int n4 = n = 0;
           while (n4 < 32) {
               sprdfd sprdfd2 = this;
               int n5 = n2;
               sprdfd2.spr_u201C_[n] = n5 + this.spr_u203C_[n5 & 3];
               int n6 = n2 -= 1640531527;
               sprdfd2.spr_u2026_[n++] = n6 + this.spr_u203C_[n6 >>> 11 & 3];
               n4 = n;
           }
       }

       private /* synthetic */ int spr_u2103__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprdfd sprdfd2 = this;
           int n4 = sprdfd2.spr_u257E__uFE3B_((byte[])byArray, (int)n);
           int n5 = sprdfd2.spr_u257E__uFE3B_(byArray, (int)(n + 4));
           int n6 = n3 = 31;
           while (n6 >= 0) {
               int n7 = this.spr_u201C_[n3];
               n4 -= ((n5 -= (n4 << 4 ^ n4 >>> 5) + n4 ^ this.spr_u2026_[n3]) << 4 ^ n5 >>> 5) + n5 ^ n7;
               n6 = --n3;
           }
           this.spr_u258E__uFE3C_(n4, (byte[])byArray2, (int)n2);
           this.spr_u258E__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
           return 8;
       }

       private /* synthetic */ int spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprdfd sprdfd2 = this;
           int n4 = sprdfd2.spr_u257E__uFE3B_((byte[])byArray, (int)n);
           int n5 = sprdfd2.spr_u257E__uFE3B_(byArray, (int)(n + 4));
           int n6 = n3 = 0;
           while (n6 < 32) {
               int n7 = this.spr_u2026_[n3];
               n5 += ((n4 += (n5 << 4 ^ n5 >>> 5) + n5 ^ this.spr_u201C_[n3]) << 4 ^ n4 >>> 5) + n4 ^ n7;
               n6 = ++n3;
           }
           this.spr_u258E__uFE3C_(n4, (byte[])byArray2, (int)n2);
           this.spr_u258E__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
           return 8;
       }

   
       private /* synthetic */ int spr_u257E__uFE3B_(byte[] arg0, int arg1) {
           return arg0[arg1] << 24 | (arg0[++arg1] & 0xFF) << 16 | (arg0[++arg1] & 0xFF) << 8 | arg0[++arg1] & 0xFF;
       }

   
       private /* synthetic */ void spr_u258E__uFE3C_(int arg0, byte[] arg1, int arg2) {
           byte[] byArray = arg1;
           byte[] byArray2 = arg1;
           byArray[arg2++] = (byte)(arg0 >>> 24);
           byArray2[arg2++] = (byte)(arg0 >>> 16);
           byArray[arg2++] = (byte)(arg0 >>> 8);
           byArray2[arg2] = (byte)arg0;
       }
}
