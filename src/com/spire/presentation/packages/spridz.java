package com.spire.presentation.packages;

public class spridz extends sprtwr {
   public sprwvn spr_u203C_;
   public static final int spr_u201D_ = 4012;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4012;
   }

   public spridz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprwvn();
      }
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      int j = 0;

      int a;
      for (int i1 = a = 0; i1 < this.spr_u203C_.size(); i1 = ++a) {
         sprnwy sprnwy = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u203C_.get(a), sprnwy.class);
         int j1 = i + j;
         j += 4;
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j1, sprnwy.spr_u2586__u2590_/* $VF was: spr▆▐ */());
         if ((sprnwy.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 8388608) != 0) {
            j1 = i + j;
            j += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, j1, sprnwy.spr_u246B__u2586_/* $VF was: spr⑫▆ */());
         }

         if ((sprnwy.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 33554432) != 0) {
            j1 = i + j;
            j += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, j1, sprnwy.spr_u2243__u2590_/* $VF was: spr≃▐ */());
         }

         if ((sprnwy.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 16777216) != 0) {
            int k1 = i + j;
            j += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, k1, sprnwy.spr_u250F__u2590_/* $VF was: spr┏▐ */());
            j1 = i + j;
            j += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, j1, sprnwy.spr_u2157__u258F_/* $VF was: spr⅗▏ */());
         }

         int l = j + 4;
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + j, 0);
         j1 = i + l;
         j = l + 4;
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j1, sprnwy.spr_u253B__u258F_/* $VF was: spr┻▏ */());
         if ((sprnwy.spr_u253B__u258F_/* $VF was: spr┻▏ */() & 64) != 0) {
            j1 = i + j;
            j += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, j1, sprnwy.spr_u258D__u2586_/* $VF was: spr▍▆ */());
         }
      }

      return j;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 0;

      int a;
      for (int l = a = 0; l < this.spr_u203C_.size(); l = ++a) {
         int k = (int)this.spr_u203C_.get(a);
         i += 4;
         sprnwy ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(k, sprnwy.class);
         if ((ax.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 8388608) != 0) {
            i += 2;
         }

         if ((ax.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 33554432) != 0) {
            i += 2;
         }

         if ((ax.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 16777216) != 0) {
            i += 4;
         }

         i += 4;
         k = ax.spr_u253B__u258F_/* $VF was: spr┻▏ */();
         i += 4;
         if ((k & 64) != 0) {
            i += 2;
         }
      }

      return i;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      int k = 0;

      try {
         while (k < j) {
            sprnwy a;
            sprnwy sprnwyx = a = new sprnwy();
            int l = k + 4;
            sprnwyx.spr_u2545__u2590_/* $VF was: spr╅▐ */(sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + k));
            if ((sprnwyx.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 8388608) != 0) {
               int i2 = l;
               l += 2;
               a.spr_u251D__u2586_/* $VF was: spr┝▆ */(sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + i2));
            }

            if ((a.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 33554432) != 0) {
               int i1 = l;
               l += 2;
               a.spr_u253D__u2590_/* $VF was: spr┽▐ */(sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + i1));
            }

            if ((a.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 16777216) != 0) {
               k = l + 2;
               a.spr_u3028__u258F_/* $VF was: spr〨▏ */(sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l));
               l = k + 2;
               a.spr_u25A0__u258F_/* $VF was: spr■▏ */(sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k));
            }

            k = l + 4;
            a.spr_u2517__u2590_/* $VF was: spr┗▐ */(sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + l));
            if ((a.spr_u2023__u2590_/* $VF was: spr‣▐ */() & 1048576) != 0) {
               int j1 = k;
               k += 4;
               a.spr_u2542__u258F_/* $VF was: spr╂▏ */(sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + j1));
            }

            k += 4;
            a.spr_u2026__u2590_/* $VF was: spr…▐ */(sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + k));
            if ((a.spr_u253B__u258F_/* $VF was: spr┻▏ */() & 32) != 0) {
               int k1 = k;
               k += 4;
               a.spr_u21C7__u2590_/* $VF was: spr⇇▐ */(sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + k1));
            }

            if ((a.spr_u253B__u258F_/* $VF was: spr┻▏ */() & 64) != 0) {
               int l1 = k;
               k += 2;
               a.spr_u2159__u258F_/* $VF was: spr⅙▏ */(sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + l1));
            }

            if (this.spr_u203C_ == null) {
               this.spr_u203C_ = new sprwvn();
            }

            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, a);
         }
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(indexoutofboundsexception);
      }
   }

   public spridz() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = new sprwvn();
      }

      this.spr_u2026_ = 4012;
   }
}
