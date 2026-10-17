package com.spire.presentation.packages;

public class sprchda implements sprmja {
   private sprcnha spr_u2019_;
   private boolean spr_u00B6_;
   private byte[] spr_u201C_;
   private Object spr_u2018_ = new Object();
   private sprcqq spr_u2020_;
   private spreen spr_u2026_;
   private Object spr_u203C_;
   private sprljda spr_u201D_;
   private byte[] spr_u2031_;

   public void spr_u21C7__u215D_/* $VF was: spr⇇⅝ */(byte[] abyte) {
      this.spr_u2242__u215D_/* $VF was: spr≂⅝ */(null, abyte);
   }

   public sprcqq spr_u251A__u215C_/* $VF was: spr┚⅜ */() {
      return this.spr_u2020_;
   }

   public byte[] spr_u322B__u20E1__u215C_/* $VF was: spr㈫⃡⅜ */() {
      return this.spr_u2031_;
   }

   @Override
   public Object spr_u233C__u2019_/* $VF was: spr⌼’ */() {
      return this.spr_u203C_;
   }

   public void spr_u2022__u215C_/* $VF was: spr•⅜ */() {
      this.spr_u2242__u215D_/* $VF was: spr≂⅝ */(null, null);
   }

   @Override
   public boolean spr_u2327__u2019_/* $VF was: spr⌧’ */() {
      return false;
   }

   public sprchda(sprljda sprljda, Object object, byte[] abyte, spreen spreen) {
      this.spr_u201D_ = sprljda;
      this.spr_u203C_ = object;
      this.spr_u2031_ = abyte;
      this.spr_u2026_ = spreen;
   }

   @Override
   public sprojha spr_u254B__u2019_/* $VF was: spr╋’ */() {
      synchronized (this.spr_u2018_) {
         if (this.spr_u2019_ == null) {
            this.spr_u2019_ = new sprcnha(this.spr_u00B6_);
         }
      }

      return this.spr_u2019_;
   }

   public spreen spr_u25A8__u2514_/* $VF was: spr▨└ */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u3027__u215C_/* $VF was: spr〧⅜ */() {
      return this.spr_u201C_;
   }

   public boolean spr_u2508__u215B_/* $VF was: spr┈⅛ */() {
      return !this.spr_u253D__u2018_/* $VF was: spr┽‘ */() ? false : null != this.spr_u2020_;
   }

   @Override
   public boolean spr_u253D__u2018_/* $VF was: spr┽‘ */() {
      synchronized (this.spr_u2018_) {
         return this.spr_u00B6_;
      }
   }

   public void spr_u250F__u215C_/* $VF was: spr┏⅜ */(sprcqq sprcqq) {
      this.spr_u2242__u215D_/* $VF was: spr≂⅝ */(sprcqq, null);
   }

   private void spr_u2242__u215D_(sprcqq arg0, byte[] arg1) {
      synchronized(this.spr_u2018_) {
         if (!this.spr_u00B6_) {
            this.spr_u00B6_ = true;
            this.spr_u2020_ = arg0;
            this.spr_u201C_ = arg1;
            if (this.spr_u2019_ != null) {
               this.spr_u2019_.spr_u2247__u21C7__uFEFF__u2014_();
            }

            if (this.spr_u201D_ != null) {
               this.spr_u201D_.spr_u2476__u215C_(this, (sprljda)null, (Object)null);
            }

         }
      }
   }
}
