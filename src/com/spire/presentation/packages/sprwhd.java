package com.spire.presentation.packages;

public class sprwhd {
   public final sprend spr_u2031_;

   private int spr_u2020_;
   private final sprucd spr_u2026_;
   private long[] spr_u203C_;
   private byte[] spr_u201D_;

   public sprwhd(sprend sprend, int i) {
      this.spr_u2031_ = sprend;
      this.spr_u2026_ = new sprucd();
      byte[] abyte = new byte[i];
      boolean flag1 = true;
      this.spr_u201D_ = abyte;
      long[] along = new long[this.spr_u201D_.length / 8];
      boolean flag = true;
      this.spr_u203C_ = along;
   }

   public void spr_u2594__u06E9_/* $VF was: spr▔۩ */(int i) {
      this.spr_u2026_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2026_.spr_u2585__u06E9_/* $VF was: spr▅۩ */(i);
      this.spr_u2020_ = 0;
   }

   public void spr_u2510__u06E9_/* $VF was: spr┐۩ */(byte[] abyte, int i, int j, long[] along) {
      int k = 0;

      for (int i1 = j; i1 > k; i1 = j) {
         if (this.spr_u2020_ == this.spr_u201D_.length) {
            this.spr_u251B__u06E9_/* $VF was: spr┛۩ */(along);
            this.spr_u2026_.spr_u2527__u06E9_/* $VF was: spr┧۩ */(false);
            this.spr_u2020_ = 0;
         }

         int l = Math.min(j - k, this.spr_u201D_.length - this.spr_u2020_);
         System.arraycopy(abyte, i + k, this.spr_u201D_, this.spr_u2020_, l);
         k += l;
         this.spr_u2020_ += l;
         this.spr_u2026_.spr_u257A__u06E9_/* $VF was: spr╺۩ */(l);
      }
   }

   public void spr_u253F__u06E9_/* $VF was: spr┿۩ */(sprwhd sprwhd) {
      this.spr_u201D_ = sprzra.spr_u2042__u201D_/* $VF was: spr⁂” */(sprwhd.spr_u201D_, this.spr_u201D_);
      this.spr_u2020_ = sprwhd.spr_u2020_;
      this.spr_u203C_ = sprzra.spr_u2535__u201D_/* $VF was: spr┵” */(sprwhd.spr_u203C_, this.spr_u203C_);
      this.spr_u2026_.spr_u2582__u06E9_/* $VF was: spr▂۩ */(sprwhd.spr_u2026_);
   }

   public void spr_u2523__u06E9_/* $VF was: spr┣۩ */(long[] along) {
      int i;
      for (int j = i = this.spr_u2020_; j < this.spr_u201D_.length; j = i) {
         this.spr_u201D_[i++] = 0;
      }

      this.spr_u2026_.spr_u2593__u06E9_/* $VF was: spr▓۩ */(true);
      this.spr_u251B__u06E9_/* $VF was: spr┛۩ */(along);
   }

   private void spr_u251B__u06E9_(long[] arg0) {
      com.spire.presentation.packages.sprend recoveredValue0 = ((com.spire.presentation.packages.sprwhd)(this)).spr_u2031_;
      com.spire.presentation.packages.sprxkd recoveredValue1 = ((com.spire.presentation.packages.sprend)(recoveredValue0)).spr_u00AE_;
      com.spire.presentation.packages.sprend recoveredValue2 = ((com.spire.presentation.packages.sprwhd)(this)).spr_u2031_;
      long[] recoveredValue3 = ((com.spire.presentation.packages.sprend)(recoveredValue2)).spr_u2021_;
      com.spire.presentation.packages.sprucd recoveredValue4 = ((com.spire.presentation.packages.sprwhd)(this)).spr_u2026_;
      long[] recoveredValue5 = ((com.spire.presentation.packages.sprucd)(recoveredValue4)).spr_u251C__u06E9_();
      ((com.spire.presentation.packages.sprxkd)(recoveredValue1)).spr_u233E__uFE3C_((boolean)(((1 & 1) != 0)), (long[])(recoveredValue3), (long[])(recoveredValue5));
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         long[] recoveredValue10 = ((com.spire.presentation.packages.sprwhd)(this)).spr_u203C_;
         int recoveredValue11 = recoveredValue10.length;
         if (recoveredValue8 >= recoveredValue11) {
            com.spire.presentation.packages.sprend recoveredValue12 = ((com.spire.presentation.packages.sprwhd)(this)).spr_u2031_;
            com.spire.presentation.packages.sprxkd recoveredValue13 = ((com.spire.presentation.packages.sprend)(recoveredValue12)).spr_u00AE_;
            long[] recoveredValue14 = ((com.spire.presentation.packages.sprwhd)(this)).spr_u203C_;
            int recoveredValue15 = ((com.spire.presentation.packages.sprxkd)(recoveredValue13)).spr_u2156__uFE3C_((long[])(recoveredValue14), (long[])(arg0));
            int recoveredValue16 = 0;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            looprecoveredValue19: while (true) {
               int recoveredValue20 = arg0.length;
               if (recoveredValue18 >= recoveredValue20) {
                  return;
               } else {
                  long recoveredValue21 = arg0[recoveredValue17];
                  long[] recoveredValue22 = ((com.spire.presentation.packages.sprwhd)(this)).spr_u203C_;
                  long recoveredValue23 = recoveredValue22[recoveredValue17];
                  long recoveredValue24 = (recoveredValue21 ^ recoveredValue23);
                  int recoveredValue25 = recoveredValue17 + (1);
                  arg0[recoveredValue17] = recoveredValue24;
                  int recoveredValue26 = (int)(recoveredValue25);
                  int recoveredValue27 = (int)(recoveredValue25);
                  recoveredValue17 = recoveredValue26;
                  recoveredValue18 = recoveredValue27;
                  continue looprecoveredValue19;
               }
            }
         } else {
            long[] recoveredValue28 = ((com.spire.presentation.packages.sprwhd)(this)).spr_u203C_;
            byte[] recoveredValue29 = ((com.spire.presentation.packages.sprwhd)(this)).spr_u201D_;
            int recoveredValue30 = (recoveredValue7 * 8);
            long recoveredValue31 = com.spire.presentation.packages.sprxkd.spr_u2153__uFE3B_((byte[])(recoveredValue29), (int)(recoveredValue30));
            int recoveredValue32 = recoveredValue7 + (1);
            recoveredValue28[recoveredValue7] = recoveredValue31;
            int recoveredValue33 = (int)(recoveredValue32);
            int recoveredValue34 = (int)(recoveredValue32);
            recoveredValue7 = recoveredValue33;
            recoveredValue8 = recoveredValue34;
            continue looprecoveredValue9;
         }
      }
   }
}
