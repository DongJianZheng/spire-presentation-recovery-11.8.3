package com.spire.presentation.packages;

public class sprkmd extends sprehd {
   private int spr_u00AE_;
   private int[] spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private static final int spr_u2018_ = 32;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      this.spr_u00A9_[this.spr_u00B6_++] = abyte[i] & 255 | (abyte[i + 1] & 255) << 8 | (abyte[i + 2] & 255) << 16 | (abyte[i + 3] & 255) << 24;
      if (this.spr_u00B6_ == 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u00B6_ > 14) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_u00A9_[14] = (int)(i & -1L);
      this.spr_u00A9_[15] = (int)(i >>> 32);
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprkmd sprkmd = (sprkmd)sprrj;
      this.spr_u222E__u06E9_/* $VF was: spr∮۩ */(sprkmd);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2019_, abyte, i);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2020_, abyte, i + 4);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u203C_, abyte, i + 8);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u00AE_, abyte, i + 12);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2026_, abyte, i + 16);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u2031_, abyte, i + 20);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u201D_, abyte, i + 24);
      this.spr_u2444__u21A1_/* $VF was: spr⑄↡ */(this.spr_u201C_, abyte, i + 28);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 32;
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i = this.spr_u2019_;
      int k = this.spr_u2020_;
      int i1 = this.spr_u203C_;
      int k1 = this.spr_u00AE_;
      int j = this.spr_u2026_;
      int l = this.spr_u2031_;
      int j1 = this.spr_u201D_;
      int l1 = this.spr_u201C_;
      i = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(i, k, i1, k1, this.spr_u00A9_[0], 11);
      k1 = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(k1, i, k, i1, this.spr_u00A9_[1], 14);
      i1 = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(i1, k1, i, k, this.spr_u00A9_[2], 15);
      k = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(k, i1, k1, i, this.spr_u00A9_[3], 12);
      i = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(i, k, i1, k1, this.spr_u00A9_[4], 5);
      k1 = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(k1, i, k, i1, this.spr_u00A9_[5], 8);
      i1 = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(i1, k1, i, k, this.spr_u00A9_[6], 7);
      k = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(k, i1, k1, i, this.spr_u00A9_[7], 9);
      i = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(i, k, i1, k1, this.spr_u00A9_[8], 11);
      k1 = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(k1, i, k, i1, this.spr_u00A9_[9], 13);
      i1 = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(i1, k1, i, k, this.spr_u00A9_[10], 14);
      k = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(k, i1, k1, i, this.spr_u00A9_[11], 15);
      i = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(i, k, i1, k1, this.spr_u00A9_[12], 6);
      k1 = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(k1, i, k, i1, this.spr_u00A9_[13], 7);
      i1 = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(i1, k1, i, k, this.spr_u00A9_[14], 9);
      k = this.spr_u2521__u06E9_/* $VF was: spr┡۩ */(k, i1, k1, i, this.spr_u00A9_[15], 8);
      j = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(j, l, j1, l1, this.spr_u00A9_[5], 8);
      l1 = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(l1, j, l, j1, this.spr_u00A9_[14], 9);
      j1 = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(j1, l1, j, l, this.spr_u00A9_[7], 9);
      l = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(l, j1, l1, j, this.spr_u00A9_[0], 11);
      j = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(j, l, j1, l1, this.spr_u00A9_[9], 13);
      l1 = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(l1, j, l, j1, this.spr_u00A9_[2], 15);
      j1 = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(j1, l1, j, l, this.spr_u00A9_[11], 15);
      l = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(l, j1, l1, j, this.spr_u00A9_[4], 5);
      j = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(j, l, j1, l1, this.spr_u00A9_[13], 7);
      l1 = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(l1, j, l, j1, this.spr_u00A9_[6], 7);
      j1 = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(j1, l1, j, l, this.spr_u00A9_[15], 8);
      l = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(l, j1, l1, j, this.spr_u00A9_[8], 11);
      j = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(j, l, j1, l1, this.spr_u00A9_[1], 14);
      l1 = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(l1, j, l, j1, this.spr_u00A9_[10], 14);
      j1 = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(j1, l1, j, l, this.spr_u00A9_[3], 12);
      l = this.spr_u2556__u06E9_/* $VF was: spr╖۩ */(l, j1, l1, j, this.spr_u00A9_[12], 6);
      int j2 = j;
      j = i;
      i = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(j2, k, i1, k1, this.spr_u00A9_[7], 7);
      k1 = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(k1, i, k, i1, this.spr_u00A9_[4], 6);
      i1 = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(i1, k1, i, k, this.spr_u00A9_[13], 8);
      k = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(k, i1, k1, i, this.spr_u00A9_[1], 13);
      i = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(i, k, i1, k1, this.spr_u00A9_[10], 11);
      k1 = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(k1, i, k, i1, this.spr_u00A9_[6], 9);
      i1 = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(i1, k1, i, k, this.spr_u00A9_[15], 7);
      k = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(k, i1, k1, i, this.spr_u00A9_[3], 15);
      i = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(i, k, i1, k1, this.spr_u00A9_[12], 7);
      k1 = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(k1, i, k, i1, this.spr_u00A9_[0], 12);
      i1 = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(i1, k1, i, k, this.spr_u00A9_[9], 15);
      k = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(k, i1, k1, i, this.spr_u00A9_[5], 9);
      i = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(i, k, i1, k1, this.spr_u00A9_[2], 11);
      k1 = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(k1, i, k, i1, this.spr_u00A9_[14], 7);
      i1 = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(i1, k1, i, k, this.spr_u00A9_[11], 13);
      k = this.spr_u253A__u06E9_/* $VF was: spr┺۩ */(k, i1, k1, i, this.spr_u00A9_[8], 12);
      j = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(j, l, j1, l1, this.spr_u00A9_[6], 9);
      l1 = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(l1, j, l, j1, this.spr_u00A9_[11], 13);
      j1 = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(j1, l1, j, l, this.spr_u00A9_[3], 15);
      l = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(l, j1, l1, j, this.spr_u00A9_[7], 7);
      j = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(j, l, j1, l1, this.spr_u00A9_[0], 12);
      l1 = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(l1, j, l, j1, this.spr_u00A9_[13], 8);
      j1 = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(j1, l1, j, l, this.spr_u00A9_[5], 9);
      l = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(l, j1, l1, j, this.spr_u00A9_[10], 11);
      j = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(j, l, j1, l1, this.spr_u00A9_[14], 7);
      l1 = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(l1, j, l, j1, this.spr_u00A9_[15], 7);
      j1 = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(j1, l1, j, l, this.spr_u00A9_[8], 12);
      l = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(l, j1, l1, j, this.spr_u00A9_[12], 7);
      j = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(j, l, j1, l1, this.spr_u00A9_[4], 6);
      l1 = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(l1, j, l, j1, this.spr_u00A9_[9], 15);
      j1 = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(j1, l1, j, l, this.spr_u00A9_[1], 13);
      l = this.spr_u2512__u21A1_/* $VF was: spr┒↡ */(l, j1, l1, j, this.spr_u00A9_[2], 11);
      int k2 = l;
      l = k;
      i = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(i, k2, i1, k1, this.spr_u00A9_[3], 11);
      k1 = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(k1, i, k2, i1, this.spr_u00A9_[10], 13);
      i1 = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(i1, k1, i, k2, this.spr_u00A9_[14], 6);
      k = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(k2, i1, k1, i, this.spr_u00A9_[4], 7);
      i = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(i, k, i1, k1, this.spr_u00A9_[9], 14);
      k1 = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(k1, i, k, i1, this.spr_u00A9_[15], 9);
      i1 = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(i1, k1, i, k, this.spr_u00A9_[8], 13);
      k = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(k, i1, k1, i, this.spr_u00A9_[1], 15);
      i = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(i, k, i1, k1, this.spr_u00A9_[2], 14);
      k1 = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(k1, i, k, i1, this.spr_u00A9_[7], 8);
      i1 = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(i1, k1, i, k, this.spr_u00A9_[0], 13);
      k = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(k, i1, k1, i, this.spr_u00A9_[6], 6);
      i = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(i, k, i1, k1, this.spr_u00A9_[13], 5);
      k1 = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(k1, i, k, i1, this.spr_u00A9_[11], 12);
      i1 = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(i1, k1, i, k, this.spr_u00A9_[5], 7);
      k = this.spr_u2526__u06E9_/* $VF was: spr┦۩ */(k, i1, k1, i, this.spr_u00A9_[12], 5);
      j = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(j, l, j1, l1, this.spr_u00A9_[15], 9);
      l1 = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(l1, j, l, j1, this.spr_u00A9_[5], 7);
      j1 = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(j1, l1, j, l, this.spr_u00A9_[1], 15);
      l = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(l, j1, l1, j, this.spr_u00A9_[3], 11);
      j = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(j, l, j1, l1, this.spr_u00A9_[7], 8);
      l1 = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(l1, j, l, j1, this.spr_u00A9_[14], 6);
      j1 = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(j1, l1, j, l, this.spr_u00A9_[6], 6);
      l = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(l, j1, l1, j, this.spr_u00A9_[9], 14);
      j = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(j, l, j1, l1, this.spr_u00A9_[11], 12);
      l1 = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(l1, j, l, j1, this.spr_u00A9_[8], 13);
      j1 = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(j1, l1, j, l, this.spr_u00A9_[12], 5);
      l = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(l, j1, l1, j, this.spr_u00A9_[2], 14);
      j = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(j, l, j1, l1, this.spr_u00A9_[10], 13);
      l1 = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(l1, j, l, j1, this.spr_u00A9_[0], 13);
      j1 = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(j1, l1, j, l, this.spr_u00A9_[4], 7);
      l = this.spr_u21C6__u06E9_/* $VF was: spr⇆۩ */(l, j1, l1, j, this.spr_u00A9_[13], 5);
      int l2 = j1;
      j1 = i1;
      i = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(i, k, l2, k1, this.spr_u00A9_[1], 11);
      k1 = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(k1, i, k, l2, this.spr_u00A9_[9], 12);
      i1 = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(l2, k1, i, k, this.spr_u00A9_[11], 14);
      k = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(k, i1, k1, i, this.spr_u00A9_[10], 15);
      i = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(i, k, i1, k1, this.spr_u00A9_[0], 14);
      k1 = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(k1, i, k, i1, this.spr_u00A9_[8], 15);
      i1 = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(i1, k1, i, k, this.spr_u00A9_[12], 9);
      k = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(k, i1, k1, i, this.spr_u00A9_[4], 8);
      i = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(i, k, i1, k1, this.spr_u00A9_[13], 9);
      k1 = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(k1, i, k, i1, this.spr_u00A9_[3], 14);
      i1 = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(i1, k1, i, k, this.spr_u00A9_[7], 5);
      k = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(k, i1, k1, i, this.spr_u00A9_[15], 6);
      i = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(i, k, i1, k1, this.spr_u00A9_[14], 8);
      k1 = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(k1, i, k, i1, this.spr_u00A9_[5], 6);
      i1 = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(i1, k1, i, k, this.spr_u00A9_[6], 5);
      k = this.spr_u254B__u06E9_/* $VF was: spr╋۩ */(k, i1, k1, i, this.spr_u00A9_[2], 12);
      j = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(j, l, j1, l1, this.spr_u00A9_[8], 15);
      l1 = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(l1, j, l, j1, this.spr_u00A9_[6], 5);
      j1 = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(j1, l1, j, l, this.spr_u00A9_[4], 8);
      l = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(l, j1, l1, j, this.spr_u00A9_[1], 11);
      j = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(j, l, j1, l1, this.spr_u00A9_[3], 14);
      l1 = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(l1, j, l, j1, this.spr_u00A9_[11], 14);
      j1 = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(j1, l1, j, l, this.spr_u00A9_[15], 6);
      l = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(l, j1, l1, j, this.spr_u00A9_[0], 14);
      j = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(j, l, j1, l1, this.spr_u00A9_[5], 6);
      l1 = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(l1, j, l, j1, this.spr_u00A9_[12], 9);
      j1 = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(j1, l1, j, l, this.spr_u00A9_[2], 12);
      l = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(l, j1, l1, j, this.spr_u00A9_[13], 9);
      j = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(j, l, j1, l1, this.spr_u00A9_[9], 12);
      l1 = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(l1, j, l, j1, this.spr_u00A9_[7], 5);
      j1 = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(j1, l1, j, l, this.spr_u00A9_[10], 15);
      l = this.spr_u2501__u06E9_/* $VF was: spr━۩ */(l, j1, l1, j, this.spr_u00A9_[14], 8);
      int i3 = l1;
      l1 = k1;
      int j3 = 0;
      this.spr_u2019_ += i;
      this.spr_u2020_ += k;
      this.spr_u203C_ += i1;
      this.spr_u00AE_ += i3;
      this.spr_u2026_ += j;
      this.spr_u2031_ += l;
      this.spr_u201D_ += j1;
      this.spr_u201C_ += l1;
      this.spr_u00B6_ = 0;

      for (int i2 = 0; j3 != this.spr_u00A9_.length; j3 = i2) {
         this.spr_u00A9_[i2++] = 0;
      }
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprrgf.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u001aQ\u0016L\u00173f7");
   }

   public sprkmd(sprkmd sprkmd) {
      super(sprkmd);
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u00A9_ = aint;
      this.spr_u222E__u06E9_/* $VF was: spr∮۩ */(sprkmd);
   }

   public sprkmd() {
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u00A9_ = aint;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprkmd(this);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2019_ = 1732584193;
      this.spr_u2020_ = -271733879;
      this.spr_u203C_ = -1732584194;
      this.spr_u00AE_ = 271733878;
      this.spr_u2026_ = 1985229328;
      this.spr_u2031_ = -19088744;
      this.spr_u201D_ = -1985229329;
      this.spr_u201C_ = 19088743;
      this.spr_u00B6_ = 0;

      for (int i = 0; j != this.spr_u00A9_.length; j = i) {
         this.spr_u00A9_[i++] = 0;
      }
   }
   private int spr_u222B__u21A1_(int a,int b,int c) { return (a & b) | (~a & c); }
   private int spr_u2513__u21A1_(int a,int b,int c) { return (a | ~b) ^ c; }
   private int spr_u250D__u06E9_(int a,int b,int c) { return (a & c) | (b & ~c); }
   private int spr_u2042__u06E9_(int a,int b,int c) { return a ^ b ^ c; }
   private int spr_u3027__u06E9_(int value,int shift) { return (value << shift) | (value >>> (32-shift)); }
   private int spr_u2501__u06E9_(int a,int b,int c,int d,int word,int shift) { return spr_u3027__u06E9_(a + spr_u2042__u06E9_(b,c,d) + word,shift); }
   private int spr_u2521__u06E9_(int a,int b,int c,int d,int word,int shift) { return spr_u3027__u06E9_(a + spr_u2042__u06E9_(b,c,d) + word,shift); }
   private int spr_u253A__u06E9_(int a,int b,int c,int d,int word,int shift) { return spr_u3027__u06E9_(a + spr_u222B__u21A1_(b,c,d) + word + (1518500249),shift); }
   private int spr_u21C6__u06E9_(int a,int b,int c,int d,int word,int shift) { return spr_u3027__u06E9_(a + spr_u222B__u21A1_(b,c,d) + word + (1836072691),shift); }
   private int spr_u2512__u21A1_(int a,int b,int c,int d,int word,int shift) { return spr_u3027__u06E9_(a + spr_u2513__u21A1_(b,c,d) + word + (1548603684),shift); }
   private int spr_u2556__u06E9_(int a,int b,int c,int d,int word,int shift) { return spr_u3027__u06E9_(a + spr_u250D__u06E9_(b,c,d) + word + (1352829926),shift); }
   private int spr_u254B__u06E9_(int a,int b,int c,int d,int word,int shift) { return spr_u3027__u06E9_(a + spr_u250D__u06E9_(b,c,d) + word + (-1894007588),shift); }
   private int spr_u2526__u06E9_(int a,int b,int c,int d,int word,int shift) { return spr_u3027__u06E9_(a + spr_u2513__u21A1_(b,c,d) + word + (1859775393),shift); }
   private void spr_u2444__u21A1_(int value,byte[] data,int offset) { data[offset]=(byte)value; data[offset+1]=(byte)(value>>>8); data[offset+2]=(byte)(value>>>16); data[offset+3]=(byte)(value>>>24); }
   private void spr_u222E__u06E9_(sprkmd other) {
      super.spr_u2519__u21A1_(other);
      this.spr_u2019_ = other.spr_u2019_;
      this.spr_u2020_ = other.spr_u2020_;
      this.spr_u203C_ = other.spr_u203C_;
      this.spr_u00AE_ = other.spr_u00AE_;
      this.spr_u2026_ = other.spr_u2026_;
      this.spr_u2031_ = other.spr_u2031_;
      this.spr_u201D_ = other.spr_u201D_;
      this.spr_u201C_ = other.spr_u201C_;
      System.arraycopy(other.spr_u00A9_,0,this.spr_u00A9_,0,other.spr_u00A9_.length);
      this.spr_u00B6_ = other.spr_u00B6_;
   }
}
