package com.spire.presentation.packages;

public class sprbqq extends sprqpq {
   private byte[] spr_u2031_;

   public sprbqq(int i, int j) {
      super(i, j);
   }

   @Override
   public int spr_u232D__u252D_/* $VF was: spr⌭┭ */(char i) {
      return i >= 0 && i <= 255 ? this.spr_u2031_[i] & 0xFF : 0;
   }

   @Override
   public void spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq sprinq) {
      sprbqq sprbqq;
      label29: {
         try {
            sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
            sprinq.spr_u201C__u2514_/* $VF was: spr“└ */();
         } catch (Exception exception1) {
            sprbqq = this;
            exception1.printStackTrace();
            break label29;
         }

         sprbqq = this;
      }

      byte[] abyte = new byte[256];
      boolean flag = true;
      sprbqq.spr_u2031_ = abyte;

      int a;
      for (int j = a = 0; j < this.spr_u2031_.length; j = ++a) {
         try {
            this.spr_u2031_[a] = sprinq.spr_u232B__u252E_/* $VF was: spr⌫┮ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      super.spr_u2547__u252E_/* $VF was: spr╇┮ */(sprinq);
   }
}
