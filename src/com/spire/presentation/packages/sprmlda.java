package com.spire.presentation.packages;

public class sprmlda implements sprmja {
   private boolean spr_u2022_;
   private int spr_u00AE_;
   private sprljda spr_u00A9_;
   private sprcqq spr_u2019_;
   private int spr_u00B6_;
   private Object spr_u201C_;
   private boolean spr_u2018_;
   private sprcnha spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private Object spr_u201D_ = new Object();
   private byte[] spr_u2031_;

   public boolean spr_u203B__u215C_/* $VF was: spr※⅜ */() {
      return this.spr_u2022_;
   }

   public sprcqq spr_u251A__u215C_/* $VF was: spr┚⅜ */() {
      return this.spr_u2019_;
   }

   public void spr_u2022__u215C_/* $VF was: spr•⅜ */() {
      this.spr_u2589__u215B_/* $VF was: spr▉⅛ */(null, 0);
   }

   public int spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean spr_u2327__u2019_/* $VF was: spr⌧’ */() {
      return false;
   }

   public boolean spr_u2508__u215B_/* $VF was: spr┈⅛ */() {
      return !this.spr_u253D__u2018_/* $VF was: spr┽‘ */() ? false : null != this.spr_u2019_;
   }

   @Override
   public sprojha spr_u254B__u2019_/* $VF was: spr╋’ */() {
      synchronized (this.spr_u201D_) {
         if (this.spr_u2020_ == null) {
            this.spr_u2020_ = new sprcnha(this.spr_u2018_);
         }
      }

      return this.spr_u2020_;
   }

   public void spr_u250F__u215C_/* $VF was: spr┏⅜ */(sprcqq sprcqq) {
      this.spr_u2589__u215B_/* $VF was: spr▉⅛ */(sprcqq, 0);
   }

   public boolean spr_u2579__u215C_/* $VF was: spr╹⅜ */() {
      return this.spr_u2026_;
   }

   public sprmlda(sprljda sprljda, Object object, byte[] abyte, int i, int j, boolean k, boolean l) {
      this.spr_u00A9_ = sprljda;
      this.spr_u201C_ = object;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u00AE_ = j;
      this.spr_u2026_ = (boolean)k;
      this.spr_u2022_ = (boolean)l;
   }

   @Override
   public boolean spr_u253D__u2018_/* $VF was: spr┽‘ */() {
      synchronized (this.spr_u201D_) {
         return this.spr_u2018_;
      }
   }

   @Override
   public Object spr_u233C__u2019_/* $VF was: spr⌼’ */() {
      return this.spr_u201C_;
   }

   public void spr_u215F__u215B_/* $VF was: spr⅟⅛ */(int i) {
      this.spr_u2589__u215B_/* $VF was: spr▉⅛ */(null, i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u00AE_;
   }

   public byte[] spr_u2157__uFE3B_/* $VF was: spr⅗︻ */() {
      return this.spr_u2031_;
   }

   public int spr_u250C__u2536_/* $VF was: spr┌┶ */() {
      return this.spr_u00B6_;
   }

   private void spr_u2589__u215B_(sprcqq arg0, int arg1) {
      synchronized(this.spr_u201D_) {
         if (this.spr_u2018_) {
            return;
         }

         this.spr_u2018_ = true;
         this.spr_u2019_ = arg0;
         this.spr_u00B6_ = arg1;
         if (this.spr_u2020_ != null) {
            this.spr_u2020_.spr_u2247__u21C7__uFEFF__u2014_();
         }
      }

      if (this.spr_u00A9_ != null) {
         this.spr_u00A9_.spr_u2476__u215C_(this, (sprljda)null, (Object)null);
      }

   }
}
