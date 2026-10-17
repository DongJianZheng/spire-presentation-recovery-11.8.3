package com.spire.presentation.packages;

public class sprucd {
   private boolean spr_u2020_;
   private static final long spr_u2026_ = 4611686018427387904L;
   private static final long spr_u203C_ = 9223372034707292160L;
   private long[] spr_u201D_;
   private static final long spr_u2031_ = Long.MIN_VALUE;

   public long[] spr_u251C__u06E9_/* $VF was: spr├۩ */() {
      return this.spr_u201D_;
   }

   public void spr_u257A__u06E9_/* $VF was: spr╺۩ */(int i) {
      if (!this.spr_u2020_) {
         long l;
         l = (l = this.spr_u201D_[0]) + i;
         this.spr_u201D_[0] = l;
         if (l > 9223372034707292160L) {
            this.spr_u2020_ = true;
         }
      } else {
         long[] along1 = new long[3];
         boolean flag = true;
         long[] along = along1;
         along[0] = this.spr_u201D_[0] & 4294967295L;
         along[1] = this.spr_u201D_[0] >>> 32 & 4294967295L;
         along[2] = this.spr_u201D_[1] & 4294967295L;
         long j = i;

         int k;
         for (int i1 = k = 0; i1 < along.length; i1 = k) {
            j += along[k];
            long j1 = along[k] = j;
            k++;
            j = j1 >>> 32;
         }

         this.spr_u201D_[0] = (along[1] & 4294967295L) << 32 | along[0] & 4294967295L;
         this.spr_u201D_[1] = this.spr_u201D_[1] & -4294967296L | along[2] & 4294967295L;
      }
   }

   public void spr_u2593__u06E9_/* $VF was: spr▓۩ */(boolean i) {
      if (i) {
         this.spr_u201D_[1] = this.spr_u201D_[1] | Long.MIN_VALUE;
      } else {
         this.spr_u201D_[1] = this.spr_u201D_[1] & Long.MAX_VALUE;
      }
   }

   public boolean spr_u2531__u06E9_/* $VF was: spr┱۩ */() {
      return (this.spr_u201D_[1] & Long.MIN_VALUE) != 0L;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_[0] = 0L;
      this.spr_u201D_[1] = 0L;
      this.spr_u2020_ = false;
      this.spr_u2527__u06E9_/* $VF was: spr┧۩ */(true);
   }

   public void spr_u2527__u06E9_/* $VF was: spr┧۩ */(boolean i) {
      if (i) {
         this.spr_u201D_[1] = this.spr_u201D_[1] | 4611686018427387904L;
      } else {
         this.spr_u201D_[1] = this.spr_u201D_[1] & -4611686018427387905L;
      }
   }

   public boolean spr_u215B__u06E9_/* $VF was: spr⅛۩ */() {
      return (this.spr_u201D_[1] & 4611686018427387904L) != 0L;
   }

   public void spr_u2582__u06E9_/* $VF was: spr▂۩ */(sprucd sprucd) {
      this.spr_u201D_ = sprzra.spr_u2535__u201D_/* $VF was: spr┵” */(sprucd.spr_u201D_, this.spr_u201D_);
      this.spr_u2020_ = sprucd.spr_u2020_;
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return (int)(this.spr_u201D_[1] >>> 56 & 63L);
   }

   public sprucd() {
      long[] along = new long[2];
      boolean flag = true;
      this.spr_u201D_ = along;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public String toString() {
      return this.spr_u2583_/* $VF was: spr▃ */()
         + sprinh.spr_u2156__u201C_/* $VF was: spr⅖“ */("a<((2.{z")
         + this.spr_u215B__u06E9_/* $VF was: spr⅛۩ */()
         + sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u001b0R8Z:\u0001v")
         + this.spr_u2531__u06E9_/* $VF was: spr┱۩ */();
   }

   public void spr_u2585__u06E9_/* $VF was: spr▅۩ */(int i) {
      this.spr_u201D_[1] = this.spr_u201D_[1] & -274877906944L | (i & 63L) << 56;
   }
}
