package com.spire.presentation.packages;

import java.util.LinkedList;

public class sprjxf {
   public sprncg spr_u2020_;
   public sprvyf spr_u2026_;
   private final byte[] spr_u203C_;
   private final byte[] spr_u201D_;
   public final byte[] spr_u2031_;

   public byte[] spr_u2155__u2242_/* $VF was: spr⅕≂ */(byte[] abyte, long i, int j) {
      sprydg sprydg = new sprydg();
      sprydg.spr_u251D__u2243_/* $VF was: spr┝≃ */(0);
      sprydg.spr_u215F__u2242_/* $VF was: spr⅟≂ */(i);
      sprjcg sprjcg = this.spr_u06E9__u2243_/* $VF was: spr۩≃ */(abyte, this.spr_u203C_, j, this.spr_u201D_, sprydg);
      sprjcg[] asprjcg1 = new sprjcg[this.spr_u2020_.spr_u2020_];
      boolean flag = true;
      sprjcg[] asprjcg = asprjcg1;
      asprjcg[0] = sprjcg;
      sprydg.spr_u251D__u2243_/* $VF was: spr┝≃ */(0);
      sprydg.spr_u215F__u2242_/* $VF was: spr⅟≂ */(i);
      byte[] abyte1 = this.spr_u252D__u2243_/* $VF was: spr┭≃ */(j, sprjcg, abyte, this.spr_u201D_, sprydg);

      int k;
      for (int i1 = k = 1; i1 < this.spr_u2020_.spr_u2020_; i1 = ++k) {
         j = (int)(i & (1 << this.spr_u2020_.spr_u2022_) - 1);
         i >>>= this.spr_u2020_.spr_u2022_;
         sprydg.spr_u251D__u2243_/* $VF was: spr┝≃ */(k);
         sprydg.spr_u215F__u2242_/* $VF was: spr⅟≂ */(i);
         sprjcg = this.spr_u06E9__u2243_/* $VF was: spr۩≃ */(abyte1, this.spr_u203C_, j, this.spr_u201D_, sprydg);
         asprjcg[k] = sprjcg;
         if (k < this.spr_u2020_.spr_u2020_ - 1) {
            abyte1 = this.spr_u252D__u2243_/* $VF was: spr┭≃ */(j, sprjcg, abyte1, this.spr_u201D_, sprydg);
         }
      }

      byte[][] abyte3 = new byte[asprjcg.length][];
      flag = true;
      byte[][] abyte2 = abyte3;

      int l;
      for (int j1 = l = 0; j1 != abyte2.length; j1 = l) {
         int k1 = l;
         byte[] abyte4 = sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(asprjcg[l].spr_u2031_, sproze.spr_u2551__u2046_/* $VF was: spr║⁆ */(asprjcg[l].spr_u201D_));
         l++;
         abyte2[k1] = abyte4;
      }

      return sproze.spr_u2551__u2046_/* $VF was: spr║⁆ */(abyte2);
   }

   public byte[] spr_u2122__u2242_/* $VF was: spr™≂ */(byte[] abyte, int i, int j, byte[] abyte1, sprydg sprydg) {
      sprydg sprydgx = new sprydg(sprydg);
      LinkedList linkedlist = new LinkedList();
      if (i % (1 << j) != 0) {
         return null;
      }

      int k;
      for (int l = k = 0; l < 1 << j; l = k) {
         sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(0);
         sprydgx.spr_u2502__u2243_/* $VF was: spr│≃ */(i + k);
         byte[] abyte2 = this.spr_u2026_.spr_u2102__u222E_/* $VF was: sprℂ∮ */(abyte, abyte1, sprydgx);
         sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(2);
         sprydgx.spr_u2031__u2243_/* $VF was: spr‱≃ */(1);
         sprydgx.spr_u2557__u2242_/* $VF was: spr╗≂ */(i + k);
         LinkedList linkedlist1 = linkedlist;

         while (!linkedlist1.isEmpty() && ((sprouf)linkedlist.get(0)).spr_u201D_ == sprydgx.spr_u258F__u222F_/* $VF was: spr▏∯ */()) {
            sprydgx.spr_u2557__u2242_/* $VF was: spr╗≂ */((sprydgx.spr_u2327__u222F_/* $VF was: spr⌧∯ */() - 1) / 2);
            sprouf sprouf = (sprouf)linkedlist.remove(0);
            abyte2 = this.spr_u2020_.spr_u2521__u2243_/* $VF was: spr┡≃ */(abyte1, sprydgx, sprouf.spr_u2031_, abyte2);
            linkedlist1 = linkedlist;
            sprydgx.spr_u2031__u2243_/* $VF was: spr‱≃ */(sprydgx.spr_u258F__u222F_/* $VF was: spr▏∯ */() + 1);
         }

         boolean flag = false;
         k++;
         linkedlist.add(0, new sprouf(abyte2, sprydgx.spr_u258F__u222F_/* $VF was: spr▏∯ */()));
      }

      return ((sprouf)linkedlist.get(0)).spr_u2031_;
   }

   public sprjcg spr_u06E9__u2243_/* $VF was: spr۩≃ */(byte[] abyte, byte[] abyte1, int i, byte[] abyte2, sprydg sprydg) {
      byte[][] abyte6 = new byte[this.spr_u2020_.spr_u2022_][];
      boolean flag = true;
      byte[][] abyte3 = abyte6;
      sprydg sprydgx = new sprydg(sprydg);
      int l = 0;
      sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(2);
      sprydgx.spr_u251D__u2243_/* $VF was: spr┝≃ */(sprydg.spr_u2592__u222F_/* $VF was: spr▒∯ */());
      sprydgx.spr_u215F__u2242_/* $VF was: spr⅟≂ */(sprydg.spr_u25D0__u222E_/* $VF was: spr◐∮ */());

      for (int j = 0; l < this.spr_u2020_.spr_u2022_; l = j) {
         int k = i / (1 << j) ^ 1;
         int i1 = j;
         byte[] abyte5 = this.spr_u2122__u2242_/* $VF was: spr™≂ */(abyte1, k * (1 << j), j, abyte2, sprydgx);
         j++;
         abyte3[i1] = abyte5;
      }

      sprydgx = new sprydg(sprydg);
      sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(1);
      sprydgx.spr_u2502__u2243_/* $VF was: spr│≃ */(i);
      byte[] abyte4 = this.spr_u2026_.spr_u2541__u222F_/* $VF was: spr╁∯ */(abyte, abyte1, abyte2, sprydgx);
      return new sprjcg(abyte4, abyte3);
   }

   public byte[] spr_u222D__u2243_/* $VF was: spr∭≃ */(byte[] abyte, byte[] abyte1, sprydg sprydg) {
      return this.spr_u2122__u2242_/* $VF was: spr™≂ */(abyte, 0, this.spr_u2020_.spr_u2022_, abyte1, sprydg);
   }

   public byte[] spr_u252D__u2243_/* $VF was: spr┭≃ */(int i, sprjcg sprjcg, byte[] abyte, byte[] abyte1, sprydg sprydg) {
      sprydg sprydgx = new sprydg(sprydg);
      sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(0);
      sprydgx.spr_u2502__u2243_/* $VF was: spr│≃ */(i);
      byte[] abyte2 = sprjcg.spr_u2506__u2242_/* $VF was: spr┆≂ */();
      byte[][] abyte3 = sprjcg.spr_u2535__u2243_/* $VF was: spr┵≃ */();
      byte[] abyte4 = this.spr_u2026_.spr_u222B__u222F_/* $VF was: spr∫∯ */(abyte2, abyte, abyte1, sprydgx);
      Object object = null;
      sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(2);
      sprydgx.spr_u2557__u2242_/* $VF was: spr╗≂ */(i);

      int j;
      for (int k = j = 0; k < this.spr_u2020_.spr_u2022_; k = ++j) {
         sprydgx.spr_u2031__u2243_/* $VF was: spr‱≃ */(j + 1);
         byte[] abyte5;
         if (i / (1 << j) % 2 == 0) {
            sprydgx.spr_u2557__u2242_/* $VF was: spr╗≂ */(sprydgx.spr_u2327__u222F_/* $VF was: spr⌧∯ */() / 2);
            abyte5 = this.spr_u2020_.spr_u2521__u2243_/* $VF was: spr┡≃ */(abyte1, sprydgx, abyte4, abyte3[j]);
         } else {
            sprydgx.spr_u2557__u2242_/* $VF was: spr╗≂ */((sprydgx.spr_u2327__u222F_/* $VF was: spr⌧∯ */() - 1) / 2);
            abyte5 = this.spr_u2020_.spr_u2521__u2243_/* $VF was: spr┡≃ */(abyte1, sprydgx, abyte3[j], abyte4);
         }

         abyte4 = abyte5;
      }

      return abyte4;
   }

   public sprjxf(sprncg sprncg, byte[] abyte, byte[] abyte1) {
      this.spr_u203C_ = abyte;
      this.spr_u201D_ = abyte1;
      this.spr_u2020_ = sprncg;
      this.spr_u2026_ = new sprvyf(sprncg);
      sprydg sprydg = new sprydg();
      sprydg.spr_u251D__u2243_/* $VF was: spr┝≃ */(sprncg.spr_u2020_ - 1);
      sprydg.spr_u215F__u2242_/* $VF was: spr⅟≂ */(0L);
      if (abyte != null) {
         this.spr_u2031_ = this.spr_u222D__u2243_/* $VF was: spr∭≃ */(abyte, abyte1, sprydg);
      } else {
         this.spr_u2031_ = null;
      }
   }

   public boolean spr_u215C__u2242_/* $VF was: spr⅜≂ */(byte[] abyte, sprjcg[] asprjcg, byte[] abyte1, long i, int j, byte[] abyte2) {
      sprydg sprydg = new sprydg();
      sprjcg sprjcg = asprjcg[0];
      sprydg.spr_u251D__u2243_/* $VF was: spr┝≃ */(0);
      sprydg.spr_u215F__u2242_/* $VF was: spr⅟≂ */(i);
      byte[] abyte3 = this.spr_u252D__u2243_/* $VF was: spr┭≃ */(j, sprjcg, abyte, abyte1, sprydg);

      int k;
      for (int l = k = 1; l < this.spr_u2020_.spr_u2020_; l = k) {
         j = (int)(i & (1 << this.spr_u2020_.spr_u2022_) - 1);
         i >>>= this.spr_u2020_.spr_u2022_;
         sprjcg = asprjcg[k];
         sprydg.spr_u251D__u2243_/* $VF was: spr┝≃ */(k);
         sprydg.spr_u215F__u2242_/* $VF was: spr⅟≂ */(i);
         k++;
         abyte3 = this.spr_u252D__u2243_/* $VF was: spr┭≃ */(j, sprjcg, abyte3, abyte1, sprydg);
      }

      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte2, abyte3);
   }
}
