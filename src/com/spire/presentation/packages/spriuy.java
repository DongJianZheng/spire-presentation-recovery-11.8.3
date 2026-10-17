package com.spire.presentation.packages;

public class spriuy extends spridz {
   public static final int spr_u201D_ = 4013;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4013;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 2;

      int a;
      for (int k = a = 0; k < this.spr_u203C_.size(); k = ++a) {
         Object object = this.spr_u203C_.get(a);
         i += 4;
         sprnwy ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprnwy.class);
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
      }

      return i;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      int j = 0;
      int i1 = i + j;
      j += 2;
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i1, (short)this.spr_u203C_.size());

      int a;
      for (int l = a = 0; l < this.spr_u203C_.size(); l = ++a) {
         sprnwy sprnwy = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u203C_.get(a), sprnwy.class);
         i1 = i + j;
         j += 4;
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i1, sprnwy.spr_u2586__u2590_/* $VF was: spr▆▐ */());
         if ((sprnwy.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 8388608) != 0) {
            i1 = i + j;
            j += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i1, sprnwy.spr_u246B__u2586_/* $VF was: spr⑫▆ */());
         }

         if ((sprnwy.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 33554432) != 0) {
            i1 = i + j;
            j += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i1, sprnwy.spr_u2243__u2590_/* $VF was: spr≃▐ */());
         }

         if ((sprnwy.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 16777216) != 0) {
            int j1 = i + j;
            j += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, j1, sprnwy.spr_u250F__u2590_/* $VF was: spr┏▐ */());
            i1 = i + j;
            j += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i1, sprnwy.spr_u2157__u258F_/* $VF was: spr⅗▏ */());
         }

         j += 4;
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + j, 0);
      }

      return j;
   }

   public spriuy() {
      this.spr_u2026_ = 4013;
   }

   public spriuy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      int k = 0;
      int i1 = k + 2;
      int a = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k);

      for (int i2 = i1; i2 < j && 0 < a--; i2 = i1) {
         sprnwy ax;
         sprnwy sprnwyx = ax = new sprnwy();
         k = i1 + 4;
         sprnwyx.spr_u2545__u2590_/* $VF was: spr╅▐ */(sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + i1));
         if ((sprnwyx.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 8388608) != 0) {
            int j2 = k;
            k += 2;
            ax.spr_u251D__u2586_/* $VF was: spr┝▆ */(sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + j2));
         }

         if ((ax.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 33554432) != 0) {
            int k1 = k;
            k += 2;
            ax.spr_u253D__u2590_/* $VF was: spr┽▐ */(sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k1));
         }

         if ((ax.spr_u2586__u2590_/* $VF was: spr▆▐ */() & 16777216) != 0) {
            int j1 = k + 2;
            ax.spr_u3028__u258F_/* $VF was: spr〨▏ */(sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k));
            k = j1 + 2;
            ax.spr_u25A0__u258F_/* $VF was: spr■▏ */(sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + j1));
         }

         i1 = k + 4;
         ax.spr_u2517__u2590_/* $VF was: spr┗▐ */(sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + k));
         if ((ax.spr_u2023__u2590_/* $VF was: spr‣▐ */() & 1048576) != 0) {
            int l1 = i1;
            i1 += 4;
            ax.spr_u2542__u258F_/* $VF was: spr╂▏ */(sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + l1));
         }

         if (this.spr_u203C_ == null) {
            this.spr_u203C_ = new sprwvn();
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, ax);
      }
   }
}
