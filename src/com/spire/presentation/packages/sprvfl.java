package com.spire.presentation.packages;

public class sprvfl {
   private static final long spr_u2020_ = 4611686018427387904L;
   private long[] spr_u2026_;
   private static final long spr_u203C_ = 9223372034707292160L;
   private boolean spr_u201D_;
   private static final long spr_u2031_ = Long.MIN_VALUE;

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2026_[0] = 0L;
      this.spr_u2026_[1] = 0L;
      this.spr_u201D_ = false;
      this.spr_u2527__u06E9_/* $VF was: spr┧۩ */(true);
   }

   public void spr_u2556__u2449_/* $VF was: spr╖⑉ */(sprvfl sprvfl) {
      this.spr_u2026_ = sproze.spr_u2535__u201D_/* $VF was: spr┵” */(sprvfl.spr_u2026_, this.spr_u2026_);
      this.spr_u201D_ = sprvfl.spr_u201D_;
   }

   @Override
   public String toString() {
      return this.spr_u2583_/* $VF was: spr▃ */()
         + sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("YF\u0010R\nTC\u0000")
         + this.spr_u215B__u06E9_/* $VF was: spr⅛۩ */()
         + sprkgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("YR\u0013\u001b\u001b\u0013\u0019HU")
         + this.spr_u2531__u06E9_/* $VF was: spr┱۩ */();
   }

   public void spr_u2585__u06E9_/* $VF was: spr▅۩ */(int i) {
      this.spr_u2026_[1] = this.spr_u2026_[1] & -274877906944L | (i & 63L) << 56;
   }

   public void spr_u2527__u06E9_/* $VF was: spr┧۩ */(boolean i) {
      if (i) {
         this.spr_u2026_[1] = this.spr_u2026_[1] | 4611686018427387904L;
      } else {
         this.spr_u2026_[1] = this.spr_u2026_[1] & -4611686018427387905L;
      }
   }

   public sprvfl() {
      long[] along = new long[2];
      boolean flag = true;
      this.spr_u2026_ = along;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public boolean spr_u2531__u06E9_/* $VF was: spr┱۩ */() {
      return (this.spr_u2026_[1] & Long.MIN_VALUE) != 0L;
   }

   public void spr_u2593__u06E9_/* $VF was: spr▓۩ */(boolean i) {
      if (i) {
         this.spr_u2026_[1] = this.spr_u2026_[1] | Long.MIN_VALUE;
      } else {
         this.spr_u2026_[1] = this.spr_u2026_[1] & Long.MAX_VALUE;
      }
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return (int)(this.spr_u2026_[1] >>> 56 & 63L);
   }

   public long[] spr_u251C__u06E9_/* $VF was: spr├۩ */() {
      return this.spr_u2026_;
   }

   public void spr_u257A__u06E9_/* $VF was: spr╺۩ */(int i) {
      if (!this.spr_u201D_) {
         long l;
         l = (l = this.spr_u2026_[0]) + i;
         this.spr_u2026_[0] = l;
         if (l > 9223372034707292160L) {
            this.spr_u201D_ = true;
         }
      } else {
         long[] along1 = new long[3];
         boolean flag = true;
         long[] along = along1;
         along[0] = this.spr_u2026_[0] & 4294967295L;
         along[1] = this.spr_u2026_[0] >>> 32 & 4294967295L;
         along[2] = this.spr_u2026_[1] & 4294967295L;
         long j = i;

         int k;
         for (int i1 = k = 0; i1 < along.length; i1 = k) {
            j += along[k];
            long j1 = along[k] = j;
            k++;
            j = j1 >>> 32;
         }

         this.spr_u2026_[0] = (along[1] & 4294967295L) << 32 | along[0] & 4294967295L;
         this.spr_u2026_[1] = this.spr_u2026_[1] & -4294967296L | along[2] & 4294967295L;
      }
   }

   public boolean spr_u215B__u06E9_/* $VF was: spr⅛۩ */() {
      return (this.spr_u2026_[1] & 4611686018427387904L) != 0L;
   }
}
