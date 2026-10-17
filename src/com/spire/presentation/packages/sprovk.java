package com.spire.presentation.packages;

public class sprovk {
   private sprgn spr_u2019_ = sprhhl.spr_u203C_;
   private int spr_u00B6_;
   private final int spr_u201C_;
   private int spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprovk spr_u2592__u2446_/* $VF was: spr▒⑆ */(int i) {
      this.spr_u2018_ = i;
      return this;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2026_);
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u203C_);
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2020_);
   }

   public sprovk spr_u2020__u2449_/* $VF was: spr†⑉ */(int i) {
      this.spr_u201D_ = i;
      return this;
   }

   public sprovk spr_u222B__u2449_/* $VF was: spr∫⑉ */(sprgn sprgn) {
      this.spr_u2019_ = sprgn;
      return this;
   }

   public sprovk spr_u253D__u2447_/* $VF was: spr┽⑇ */(byte[] abyte) {
      this.spr_u2026_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      return this;
   }

   public sprqvk spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprqvk(this.spr_u201C_, this.spr_u2026_, this.spr_u203C_, this.spr_u2020_, this.spr_u00B6_, this.spr_u201D_, this.spr_u2018_, this.spr_u2031_, this.spr_u2019_, null);
   }

   public sprovk spr_uFE3B__u2447_/* $VF was: spr︻⑇ */(int i) {
      this.spr_u201D_ = 1 << i;
      return this;
   }

   public sprovk() {
      this(1);
   }

   public sprovk(int i) {
      this.spr_u201C_ = i;
      this.spr_u2018_ = 1;
      this.spr_u201D_ = 4096;
      this.spr_u00B6_ = 3;
      this.spr_u2031_ = 19;
   }

   public sprovk spr_u2591__u2446_/* $VF was: spr░⑆ */(byte[] abyte) {
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      return this;
   }

   public sprovk spr_u2521__u2447_/* $VF was: spr┡⑇ */(byte[] abyte) {
      this.spr_u2020_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      return this;
   }

   public sprovk spr_u2513__u2447_/* $VF was: spr┓⑇ */(int i) {
      this.spr_u2031_ = i;
      return this;
   }

   public sprovk spr_u233B__u2447_/* $VF was: spr⌻⑇ */(int i) {
      this.spr_u00B6_ = i;
      return this;
   }
}
