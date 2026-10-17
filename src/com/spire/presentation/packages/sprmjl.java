package com.spire.presentation.packages;

public class sprmjl {
   public final sprbml spr_u203C_;

   private final sprvfl spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u201D_;
   private long[] spr_u2031_;

   public void spr_u2523__u06E9_/* $VF was: spr┣۩ */(long[] along) {
      int i;
      for (int j = i = this.spr_u201D_; j < this.spr_u2026_.length; j = i) {
         this.spr_u2026_[i++] = 0;
      }

      this.spr_u2020_.spr_u2593__u06E9_/* $VF was: spr▓۩ */(true);
      this.spr_u251B__u06E9_/* $VF was: spr┛۩ */(along);
   }

   public void spr_u2510__u06E9_/* $VF was: spr┐۩ */(byte[] abyte, int i, int j, long[] along) {
      int k = 0;

      for (int i1 = j; i1 > k; i1 = j) {
         if (this.spr_u201D_ == this.spr_u2026_.length) {
            this.spr_u251B__u06E9_/* $VF was: spr┛۩ */(along);
            this.spr_u2020_.spr_u2527__u06E9_/* $VF was: spr┧۩ */(false);
            this.spr_u201D_ = 0;
         }

         int l = Math.min(j - k, this.spr_u2026_.length - this.spr_u201D_);
         System.arraycopy(abyte, i + k, this.spr_u2026_, this.spr_u201D_, l);
         k += l;
         this.spr_u201D_ += l;
         this.spr_u2020_.spr_u257A__u06E9_/* $VF was: spr╺۩ */(l);
      }
   }

   public void spr_u2518__u2449_/* $VF was: spr┘⑉ */(sprmjl sprmjl) {
      this.spr_u2026_ = sproze.spr_u2042__u201D_/* $VF was: spr⁂” */(sprmjl.spr_u2026_, this.spr_u2026_);
      this.spr_u201D_ = sprmjl.spr_u201D_;
      this.spr_u2031_ = sproze.spr_u2535__u201D_/* $VF was: spr┵” */(sprmjl.spr_u2031_, this.spr_u2031_);
      this.spr_u2020_.spr_u2556__u2449_/* $VF was: spr╖⑉ */(sprmjl.spr_u2020_);
   }

   public sprmjl(sprbml sprbml, int i) {
      this.spr_u203C_ = sprbml;
      this.spr_u2020_ = new sprvfl();
      byte[] abyte = new byte[i];
      boolean flag1 = true;
      this.spr_u2026_ = abyte;
      long[] along = new long[this.spr_u2026_.length / 8];
      boolean flag = true;
      this.spr_u2031_ = along;
   }

   public void spr_u2594__u06E9_/* $VF was: spr▔۩ */(int i) {
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2020_.spr_u2585__u06E9_/* $VF was: spr▅۩ */(i);
      this.spr_u201D_ = 0;
   }

   private void spr_u251B__u06E9_(long[] arg0) {
      com.spire.presentation.packages.sprbml recoveredValue0 = ((com.spire.presentation.packages.sprmjl)(this)).spr_u203C_;
      com.spire.presentation.packages.sprial recoveredValue1 = ((com.spire.presentation.packages.sprbml)(recoveredValue0)).spr_u2019_;
      com.spire.presentation.packages.sprbml recoveredValue2 = ((com.spire.presentation.packages.sprmjl)(this)).spr_u203C_;
      long[] recoveredValue3 = ((com.spire.presentation.packages.sprbml)(recoveredValue2)).spr_u2020_;
      com.spire.presentation.packages.sprvfl recoveredValue4 = ((com.spire.presentation.packages.sprmjl)(this)).spr_u2020_;
      long[] recoveredValue5 = ((com.spire.presentation.packages.sprvfl)(recoveredValue4)).spr_u251C__u06E9_();
      ((com.spire.presentation.packages.sprial)(recoveredValue1)).spr_u233E__uFE3C_((boolean)(((1 & 1) != 0)), (long[])(recoveredValue3), (long[])(recoveredValue5));
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprmjl)(this)).spr_u2026_;
      long[] recoveredValue7 = ((com.spire.presentation.packages.sprmjl)(this)).spr_u2031_;
      com.spire.presentation.packages.sprpxe.spr_u2243__u2021_((byte[])(recoveredValue6), (int)(0), (long[])(recoveredValue7));
      com.spire.presentation.packages.sprbml recoveredValue8 = ((com.spire.presentation.packages.sprmjl)(this)).spr_u203C_;
      com.spire.presentation.packages.sprial recoveredValue9 = ((com.spire.presentation.packages.sprbml)(recoveredValue8)).spr_u2019_;
      long[] recoveredValue10 = ((com.spire.presentation.packages.sprmjl)(this)).spr_u2031_;
      int recoveredValue11 = ((com.spire.presentation.packages.sprial)(recoveredValue9)).spr_u2156__uFE3C_((long[])(recoveredValue10), (long[])(arg0));
      int recoveredValue12 = 0;
      int recoveredValue13 = (int)(recoveredValue12);
      int recoveredValue14 = (int)(recoveredValue12);
      looprecoveredValue15: while (true) {
         int recoveredValue16 = arg0.length;
         if (recoveredValue14 >= recoveredValue16) {
            return;
         } else {
            long recoveredValue17 = arg0[recoveredValue13];
            long[] recoveredValue18 = ((com.spire.presentation.packages.sprmjl)(this)).spr_u2031_;
            long recoveredValue19 = recoveredValue18[recoveredValue13];
            long recoveredValue20 = (recoveredValue17 ^ recoveredValue19);
            int recoveredValue21 = recoveredValue13 + (1);
            arg0[recoveredValue13] = recoveredValue20;
            int recoveredValue22 = (int)(recoveredValue21);
            int recoveredValue23 = (int)(recoveredValue21);
            recoveredValue13 = recoveredValue22;
            recoveredValue14 = recoveredValue23;
            continue looprecoveredValue15;
         }
      }
   }
}
