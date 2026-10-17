package com.spire.presentation.packages;

public class sprtid implements sprff {
   private static final long spr_u201C_ = -7046029254386353131L;
   private boolean spr_u2018_;
   private long[] spr_u2020_;
   private static final int spr_u2026_ = 64;
   private static final long spr_u203C_ = -5196783011329398165L;
   private int spr_u201D_ = 12;
   private static final int spr_u2031_ = 8;

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 16;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (!(sprt instanceof sprild)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "F\u0004Y\u000bC\u0003KJ_\u000b]\u000bB\u000f[\u000f]J_\u000b\\\u0019J\u000e\u000f\u001e@J})\u001a\\\u001bJF\u0004F\u001e\u000fG\u000f"
                  )
               )
               .append(sprt.getClass().getName())
               .toString()
         );
      }

      sprild sprildx;
      sprild sprildx__local34_14 = sprildx = (sprild)sprt;
      this.spr_u2018_ = (boolean)i;
      this.spr_u201D_ = sprildx__local34_14.spr_u2021__uFE3B_/* $VF was: spr‡︻ */();
      this.spr_u2501__u2022_/* $VF was: spr━• */(sprildx__local34_14.spr_u2447_/* $VF was: spr⑇ */());
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("Bw%\u0019&\u0000");
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      return this.spr_u2018_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
   }

   public sprtid() {
      this.spr_u2020_ = null;
   }

       private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
           int n;
           int n2;
           long[] lArray = new long[(arg0.length + 7) / 8];
           int n3 = n2 = 0;
           while (n3 != arg0.length) {
               int n4 = n2 / 8;
               long l = lArray[n4] + ((long)(arg0[n2] & 0xFF) << 8 * (n2 % 8));
               lArray[n4] = l;
               n3 = ++n2;
           }
           this.spr_u2020_ = new long[2 * (this.spr_u201D_ + 1)];
           this.spr_u2020_[0] = -5196783011329398165L;
           int n5 = n2 = 1;
           while (n5 < this.spr_u2020_.length) {
               sprtid sprtid2 = this;
               int n6 = n2++;
               sprtid2.spr_u2020_[n6] = sprtid2.spr_u2020_[n6 - 1] + -7046029254386353131L;
               n5 = n2;
           }
           n2 = lArray.length > this.spr_u2020_.length ? 3 * lArray.length : 3 * this.spr_u2020_.length;
           long l = 0L;
           long l2 = 0L;
           int n7 = 0;
           int n8 = 0;
           int n9 = n = 0;
           while (n9 < n2) {
               sprtid sprtid3 = this;
               int n10 = n7;
               long l3 = sprtid3.spr_u2555__uFE3C_(sprtid3.spr_u2020_[n10] + l + l2, 3L);
               this.spr_u2020_[n10] = l3;
               l = l3;
               l2 = lArray[n8] = this.spr_u2555__uFE3C_(lArray[n8] + l + l2, l + l2);
               n7 = (n7 + 1) % this.spr_u2020_.length;
               n8 = (n8 + 1) % lArray.length;
               n9 = ++n;
           }
       }

       private /* synthetic */ int spr_u2103__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprtid sprtid2 = this;
           long l = sprtid2.spr_u2153__uFE3B_((byte[])byArray, (int)n);
           long l2 = sprtid2.spr_u2153__uFE3B_(byArray, (int)(n + 8));
           int n4 = n3 = sprtid2.spr_u201D_;
           while (n4 >= 1) {
               sprtid sprtid3 = this;
               l2 = sprtid3.spr_u2531__uFE3C_(l2 - sprtid3.spr_u2020_[2 * n3 + 1], l) ^ l;
               sprtid sprtid4 = this;
               long l3 = sprtid4.spr_u2531__uFE3C_(l - sprtid4.spr_u2020_[2 * n3], l2);
               l = l3 ^ l2;
               n4 = --n3;
           }
           sprtid sprtid5 = this;
           sprtid5.spr_u2525__uFE3C_(l - sprtid5.spr_u2020_[0], (byte[])byArray2, (int)n2);
           this.spr_u2525__uFE3C_(l2 - this.spr_u2020_[1], (byte[])byArray2, (int)(n2 + 8));
           return 16;
       }

       private /* synthetic */ int spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprtid sprtid2 = this;
           long l = sprtid2.spr_u2153__uFE3B_((byte[])byArray, (int)n) + this.spr_u2020_[0];
           long l2 = sprtid2.spr_u2153__uFE3B_(byArray, (int)(n + 8)) + this.spr_u2020_[1];
           int n4 = n3 = 1;
           while (n4 <= this.spr_u201D_) {
               sprtid sprtid3 = this;
               l = this.spr_u2555__uFE3C_(l ^ l2, l2) + sprtid3.spr_u2020_[2 * n3];
               int n5 = 2 * n3 + 1;
               l2 = sprtid3.spr_u2555__uFE3C_(l2 ^ l, l) + this.spr_u2020_[n5];
               n4 = ++n3;
           }
           this.spr_u2525__uFE3C_(l, (byte[])byArray2, (int)n2);
           this.spr_u2525__uFE3C_(l2, (byte[])byArray2, (int)(n2 + 8));
           return 16;
       }

   
       private /* synthetic */ long spr_u2555__uFE3C_(long arg0, long arg1) {
           return arg0 << (int)(arg1 & 0x3FL) | arg0 >>> (int)(64L - (arg1 & 0x3FL));
       }

   
       private /* synthetic */ long spr_u2153__uFE3B_(byte[] arg0, int arg1) {
           int n;
           long l = 0L;
           int n2 = n = 7;
           while (n2 >= 0) {
               int n3 = arg0[n + arg1] & 0xFF;
               l = (l << 8) + (long)n3;
               n2 = --n;
           }
           return l;
       }

   
       private /* synthetic */ void spr_u2525__uFE3C_(long arg0, byte[] arg1, int arg2) {
           int n;
           int n2 = n = 0;
           while (n2 < 8) {
               long l = arg0;
               arg1[n + arg2] = (byte)l;
               arg0 = l >>> 8;
               n2 = ++n;
           }
       }

   
       private /* synthetic */ long spr_u2531__uFE3C_(long arg0, long arg1) {
           return arg0 >>> (int)(arg1 & 0x3FL) | arg0 << (int)(64L - (arg1 & 0x3FL));
       }
}
