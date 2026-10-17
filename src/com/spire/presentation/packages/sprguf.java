package com.spire.presentation.packages;

import java.util.LinkedList;

public class sprguf {
   public sprncg spr_u2031_;

   public byte[] spr_u3180__u2242_/* $VF was: sprㆀ≂ */(sprweg[] asprweg, byte[] abyte, byte[] abyte1, sprydg sprydg) {
      byte[][] abyte8 = new byte[2][];
      boolean flag = true;
      byte[][] abyte2 = abyte8;
      abyte8 = new byte[this.spr_u2031_.spr_u2019_][];
      flag = true;
      byte[][] abyte3 = abyte8;
      int i = this.spr_u2031_.spr_u00A9_;
      int[] aint = spr_u00AC__u2243_/* $VF was: spr¬≃ */(abyte, this.spr_u2031_.spr_u2019_, this.spr_u2031_.spr_u00AE_);

      int j;
      for (int i1 = j = 0; i1 < this.spr_u2031_.spr_u2019_; i1 = j) {
         int k = aint[j];
         byte[] abyte4 = asprweg[j].spr_u2529__u2242_/* $VF was: spr┩≂ */();
         sprydg.spr_u2031__u2243_/* $VF was: spr‱≃ */(0);
         sprydg.spr_u2557__u2242_/* $VF was: spr╗≂ */(j * i + k);
         abyte2[0] = this.spr_u2031_.spr_u2500__u2242_/* $VF was: spr─≂ */(abyte1, sprydg, abyte4);
         byte[][] abyte5 = asprweg[j].spr_u2526__u203B_/* $VF was: spr┦※ */();
         int j1 = 0;
         sprydg.spr_u2557__u2242_/* $VF was: spr╗≂ */(j * i + k);

         for (int l = 0; j1 < this.spr_u2031_.spr_u00AE_; j1 = l) {
            sprydg.spr_u2031__u2243_/* $VF was: spr‱≃ */(l + 1);
            if (k / (1 << l) % 2 == 0) {
               abyte8 = abyte2;
               sprydg.spr_u2557__u2242_/* $VF was: spr╗≂ */(sprydg.spr_u2327__u222F_/* $VF was: spr⌧∯ */() / 2);
               abyte2[1] = this.spr_u2031_.spr_u2521__u2243_/* $VF was: spr┡≃ */(abyte1, sprydg, abyte2[0], abyte5[l]);
            } else {
               sprydg.spr_u2557__u2242_/* $VF was: spr╗≂ */((sprydg.spr_u2327__u222F_/* $VF was: spr⌧∯ */() - 1) / 2);
               abyte8 = abyte2;
               abyte2[1] = this.spr_u2031_.spr_u2521__u2243_/* $VF was: spr┡≃ */(abyte1, sprydg, abyte5[l], abyte2[0]);
            }

            byte[] abyte6 = abyte2[1];
            l++;
            abyte8[0] = abyte6;
         }

         int k1 = j;
         byte[] abyte7 = abyte2[0];
         j++;
         abyte3[k1] = abyte7;
      }

      sprydg sprydgx = new sprydg(sprydg);
      sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(4);
      sprydgx.spr_u2502__u2243_/* $VF was: spr│≃ */(sprydg.spr_u2121__u2242_/* $VF was: spr℡≂ */());
      return this.spr_u2031_.spr_u232B__u2242_/* $VF was: spr⌫≂ */(abyte1, sprydgx, sproze.spr_u2551__u2046_/* $VF was: spr║⁆ */(abyte3));
   }

   public static int[] spr_u00AC__u2243_/* $VF was: spr¬≃ */(byte[] abyte, int i, int j) {
      int k = 0;
      int[] aint1 = new int[i];
      int l1 = 1;
      int[] aint = aint1;

      int l;
      int i1;
      for (int j1 = l = 0; j1 < i; j1 = ++l) {
         for (int k1 = i1 = aint[l] = 0; k1 < j; k1 = ++i1) {
            l1 = aint[l] ^ (abyte[k >> 3] >> (k & 7) & 1) << i1;
            k++;
            aint[l] = l1;
         }
      }

      return aint;
   }

   public sprguf(sprncg sprncg) {
      this.spr_u2031_ = sprncg;
   }

   public byte[] spr_u2122__u2242_/* $VF was: spr™≂ */(byte[] abyte, int i, int j, byte[] abyte1, sprydg sprydg) {
      LinkedList linkedlist = new LinkedList();
      if (i % (1 << j) != 0) {
         return null;
      }

      sprydg sprydgx = new sprydg(sprydg);

      int k;
      for (int l = k = 0; l < 1 << j; l = k) {
         sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(6);
         sprydgx.spr_u2502__u2243_/* $VF was: spr│≃ */(sprydg.spr_u2121__u2242_/* $VF was: spr℡≂ */());
         sprydgx.spr_u2031__u2243_/* $VF was: spr‱≃ */(0);
         sprydgx.spr_u2557__u2242_/* $VF was: spr╗≂ */(i + k);
         byte[] abyte2 = this.spr_u2031_.spr_u2511__u2243_/* $VF was: spr┑≃ */(abyte1, abyte, sprydgx);
         sprydgx.spr_u2440__u2243_/* $VF was: spr⑀≃ */(3);
         byte[] abyte3 = this.spr_u2031_.spr_u2500__u2242_/* $VF was: spr─≂ */(abyte1, sprydgx, abyte2);
         sprydgx.spr_u2031__u2243_/* $VF was: spr‱≃ */(1);
         LinkedList linkedlist1 = linkedlist;

         while (!linkedlist1.isEmpty() && ((sprouf)linkedlist.get(0)).spr_u201D_ == sprydgx.spr_u258F__u222F_/* $VF was: spr▏∯ */()) {
            sprydgx.spr_u2557__u2242_/* $VF was: spr╗≂ */((sprydgx.spr_u2327__u222F_/* $VF was: spr⌧∯ */() - 1) / 2);
            sprouf sprouf = (sprouf)linkedlist.remove(0);
            abyte3 = this.spr_u2031_.spr_u2521__u2243_/* $VF was: spr┡≃ */(abyte1, sprydgx, sprouf.spr_u2031_, abyte3);
            linkedlist1 = linkedlist;
            sprydgx.spr_u2031__u2243_/* $VF was: spr‱≃ */(sprydgx.spr_u258F__u222F_/* $VF was: spr▏∯ */() + 1);
         }

         boolean flag = false;
         k++;
         linkedlist.add(0, new sprouf(abyte3, sprydgx.spr_u258F__u222F_/* $VF was: spr▏∯ */()));
      }

      return ((sprouf)linkedlist.get(0)).spr_u2031_;
   }

   public sprweg[] spr_u2541__u222F_/* $VF was: spr╁∯ */(byte[] abyte, byte[] abyte1, byte[] abyte2, sprydg sprydg) {
      sprydg sprydgx = new sprydg(sprydg);
      int[] aint = spr_u00AC__u2243_/* $VF was: spr¬≃ */(abyte, this.spr_u2031_.spr_u2019_, this.spr_u2031_.spr_u00AE_);
      sprweg[] asprweg1 = new sprweg[this.spr_u2031_.spr_u2019_];
      boolean flag = true;
      sprweg[] asprweg = asprweg1;
      int i = this.spr_u2031_.spr_u00A9_;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u2031_.spr_u2019_; j1 = j) {
         int k = aint[j];
         sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(6);
         sprydgx.spr_u2502__u2243_/* $VF was: spr│≃ */(sprydg.spr_u2121__u2242_/* $VF was: spr℡≂ */());
         sprydgx.spr_u2031__u2243_/* $VF was: spr‱≃ */(0);
         sprydgx.spr_u2557__u2242_/* $VF was: spr╗≂ */(j * i + k);
         byte[] abyte3 = this.spr_u2031_.spr_u2511__u2243_/* $VF was: spr┑≃ */(abyte2, abyte1, sprydgx);
         sprydgx.spr_u2440__u2243_/* $VF was: spr⑀≃ */(3);
         byte[][] abyte5 = new byte[this.spr_u2031_.spr_u00AE_][];
         flag = true;
         byte[][] abyte4 = abyte5;

         int l;
         for (int k1 = l = 0; k1 < this.spr_u2031_.spr_u00AE_; k1 = l) {
            int i1 = k / (1 << l) ^ 1;
            int i2 = l;
            byte[] abyte6 = this.spr_u2122__u2242_/* $VF was: spr™≂ */(abyte1, j * i + i1 * (1 << l), l, abyte2, sprydgx);
            l++;
            abyte4[i2] = abyte6;
         }

         int l1 = j;
         sprweg sprweg = new sprweg(abyte3, abyte4);
         j++;
         asprweg[l1] = sprweg;
      }

      return asprweg;
   }
}
