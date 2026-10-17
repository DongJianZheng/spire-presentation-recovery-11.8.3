package com.spire.presentation.packages;

public class sprueda extends sprleda {
   @Override
   public void spr_u2532__u215C_/* $VF was: spr┲⅜ */(sprycda sprycda, int i) {
      if (spr_u232D__u215C_/* $VF was: spr⌭⅜ */(i)) {
         if (sprmbka.spr_u2109__u252A_/* $VF was: spr℉┪ */((char)i)) {
            byte[] abyte = new byte[4];
            boolean flag = true;
            abyte[0] = sprycda.spr_u2026_[sprycda.spr_u2018_ - 4];
            abyte[1] = sprycda.spr_u2026_[sprycda.spr_u2018_ - 3];
            abyte[2] = sprycda.spr_u2026_[sprycda.spr_u2018_ - 2];
            abyte[3] = sprycda.spr_u2026_[sprycda.spr_u2018_ - 1];
            this.spr_u2517__u215C_/* $VF was: spr┗⅜ */(sprycda, abyte, sprycda.spr_u2018_ - 4);
         } else {
            this.spr_u2584__u215B_/* $VF was: spr▄⅛ */(sprycda, (char)i);
         }
      } else if (Character.isSupplementaryCodePoint(i)) {
         this.spr_u2584__u215B_/* $VF was: spr▄⅛ */(sprycda, spr_u2551__u215C_/* $VF was: spr║⅜ */(i));
         this.spr_u2584__u215B_/* $VF was: spr▄⅛ */(sprycda, spr_u2522__u215C_/* $VF was: spr┢⅜ */(i));
      } else {
         byte[] abyte1 = new byte[4];
         boolean flag1 = true;
         abyte1[0] = sprycda.spr_u2026_[sprycda.spr_u2018_ - 4];
         abyte1[1] = sprycda.spr_u2026_[sprycda.spr_u2018_ - 3];
         abyte1[2] = sprycda.spr_u2026_[sprycda.spr_u2018_ - 2];
         abyte1[3] = sprycda.spr_u2026_[sprycda.spr_u2018_ - 1];
         this.spr_u2517__u215C_/* $VF was: spr┗⅜ */(sprycda, abyte1, sprycda.spr_u2018_ - 4);
      }
   }

   @Override
   public int spr_u2525__u215B_/* $VF was: spr┥⅛ */(int[] aint) {
      int i = aint[0];
      int j = aint[1];
      int k = aint[2];
      int l = aint[3];
      return this.spr_u2031_ ? i << 24 | j << 16 | k << 8 | l : l << 24 | k << 16 | j << 8 | i;
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(
            sprzro.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0011}\rJ\u0007|\u0006}"), sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q[q\u0019qQxUk]iQ?ZjY}Qm\u0014mQnAvFzP1")
         );
      } else {
         return i / 2 + 2;
      }
   }

   public sprueda(boolean i, sprukha sprukha) {
      super((boolean)i, sprukha);
   }

   @Override
   public int[] spr_u2122__u215B_/* $VF was: spr™⅛ */(sprycda sprycda) {
      int i = sprycda.spr_u2026_[sprycda.spr_u2018_++] & 255;
      int j = sprycda.spr_u2026_[sprycda.spr_u2018_++] & 255;
      int k = sprycda.spr_u2026_[sprycda.spr_u2018_++] & 255;
      int l = sprycda.spr_u2026_[sprycda.spr_u2018_++] & 255;
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = i;
      aint[1] = j;
      aint[2] = k;
      aint[3] = l;
      return aint;
   }

   @Override
   public boolean spr_u251D__u215C_/* $VF was: spr┝⅜ */(sprycda sprycda) {
      return sprycda.spr_u2018_ < sprycda.spr_u203C_ - 3;
   }
}
