package com.spire.presentation.packages;



public class spropq extends sprcsq {

   private byte[] spr_u201D_;

   private sprdlq spr_u2031_;



   public spropq(sprwoq sprwoq) {

      super(sprwoq, null);

      sprcsq[] asprcsq = new sprcsq[2];

      boolean flag = true;

      boolean flag1 = false;

      asprcsq[0] = new sprknq(sprwoq, this, true, true);

      asprcsq[1] = new sprjrq(sprwoq, this);

      super.spr_u2584__u252F_/* $VF was: spr▄┯ */(asprcsq);

      byte[][] abyte = new byte[0][];

      flag = true;

      super.spr_u2018_ = abyte;

      byte[][] abyte1 = new byte[0][];

      flag = true;

      super.spr_u2026_ = abyte1;

   }



   public byte[] spr_u25D0__u2530_/* $VF was: spr◐┰ */() {

      return this.spr_u201D_;

   }



   @Override

   public byte[] spr_u2533__u252F_/* $VF was: spr┳┯ */(int i, int[] aint) {

      aint[0] = -1;

      if (i == this.spr_u00B6_.length - 1) {

         aint[0] = i;

         byte[] abyte = new byte[0];

         boolean flag = true;

         return abyte;

      } else {

         return null;

      }

   }



   @Override

   public void spr_u258A__u00A9_/* $VF was: spr▊© */(Object object) {

      sprknq sprknq;

      if ((sprknq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprknq.class)) != null) {

         this.spr_u2585__u2530_/* $VF was: spr▅┰ */().spr_u258C__u2530_/* $VF was: spr▌┰ */(sprknq.spr_u253E__u252F_/* $VF was: spr┾┯ */());

      }



      sprjrq sprjrq;

      if ((sprjrq = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprjrq.class)) != null) {

         this.spr_u3181__u2530_/* $VF was: sprㆁ┰ */(sprjrq.spr_u2582__u2530_/* $VF was: spr▂┰ */());

      }



      super.spr_u258A__u00A9_/* $VF was: spr▊© */(object);

   }



   @Override

   public void spr_u25A6__u252F_/* $VF was: spr▦┯ */(int i) {

      super.spr_u25A6__u252F_/* $VF was: spr▦┯ */(i);

   }



   public void spr_u3181__u2530_/* $VF was: sprㆁ┰ */(byte[] abyte) {

      this.spr_u201D_ = abyte;

   }



   @Override

   public void spr_u2122__u2530_/* $VF was: spr™┰ */() {

      this.spr_u252D__u252F_/* $VF was: spr┭┯ */(new sprdlq());

      this.spr_u3181__u2530_/* $VF was: sprㆁ┰ */(null);

      super.spr_u2122__u2530_/* $VF was: spr™┰ */();

   }



   public sprdlq spr_u2585__u2530_/* $VF was: spr▅┰ */() {

      return this.spr_u2031_;

   }



   public void spr_u252D__u252F_/* $VF was: spr┭┯ */(sprdlq sprdlq) {

      this.spr_u2031_ = sprdlq;

   }



   public void spr_u258D__u2530_/* $VF was: spr▍┰ */() {

      int i = 0;

      int j = 0;

      byte[] abyte = null;

      byte[][] abyte2 = new byte[1][];

      boolean flag1 = true;

      abyte2[0] = abyte;

      byte[][] abyte1 = abyte2;

      int[] aint2 = new int[1];

      flag1 = true;

      aint2[0] = j;

      int[] aint = aint2;

      boolean a = this.spr_u2243__u252F_/* $VF was: spr≃┯ */(0, abyte1, aint);
      abyte = abyte1[0];

      j = aint[0];

      if (a) {

         int[] aint3 = new int[1];

         flag1 = true;

         aint3[0] = i;

         int[] ax = aint3;

         super.spr_u258C__u252F_/* $VF was: spr▌┯ */(j, ax);

         i = aint3[0];

      }

   }



   @Override

   public boolean spr_u2243__u252F_/* $VF was: spr≃┯ */(int i, byte[][] abyte, int[] aint) {

      aint[0] = i;

      byte[] abyte1 = new byte[0];

      boolean flag = true;

      abyte[0] = abyte1;

      return true;

   }

}

