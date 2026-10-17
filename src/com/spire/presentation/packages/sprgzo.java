package com.spire.presentation.packages;

@sprtea
public class sprgzo {
   private sprjyo[] spr_u203C_;
   private sprjyo spr_u201D_;
   private long spr_u2031_;

   public static sprgzo spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      sprgzo sprgzo = new sprgzo();
      int j = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      int k = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      sprjyo[] asprjyo1 = new sprjyo[k];
      boolean flag = true;
      sprgzo.spr_u2440__u2525_/* $VF was: spr⑀┥ */(asprjyo1);
      sprjyo[] asprjyo = sprgzo.spr_u2515__u251E_/* $VF was: spr┕┞ */();

      int l;
      for (int k1 = l = 0; k1 < (k & 65535); k1 = l) {
         int j1 = l;
         sprjyo sprjyo = new sprjyo(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */(), sprujo.spr_u201C__u2514_/* $VF was: spr“└ */());
         l++;
         asprjyo[j1] = sprjyo;
      }

      if ((j & 65535) > 0) {
         sprgzo.spr_u2513__u2525_/* $VF was: spr┓┥ */(new sprjyo(0L, j));
         sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i + (j & 65535), 0);
         sprgzo.spr_u250C__u2525_/* $VF was: spr┌┥ */().spr_u222F__u2525_/* $VF was: spr∯┥ */(sprujo);
      }

      for (int i1 = l = 0; i1 < (k & 65535); i1 = l) {
         sprjyo sprjyox = asprjyo[l];
         sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i + (sprjyox.spr_u2026_ & 65535), 0);
         l++;
         sprjyox.spr_u222F__u2525_/* $VF was: spr∯┥ */(sprujo);
      }

      return sprgzo;
   }

   public void spr_u21AE__u2525_/* $VF was: spr↮┥ */(long i) {
      this.spr_u2031_ = i;
   }

   public sprjyo spr_u250C__u2525_/* $VF was: spr┌┥ */() {
      return this.spr_u201D_;
   }

   public String spr_u2520__u251E_/* $VF was: spr┠┞ */() {
      return sprrzo.spr_u215E__u251D_/* $VF was: spr⅞┝ */(this.spr_u2581__u2525_/* $VF was: spr▁┥ */());
   }

   public sprjyo[] spr_u2515__u251E_/* $VF was: spr┕┞ */() {
      return this.spr_u203C_;
   }

   public long spr_u2581__u2525_/* $VF was: spr▁┥ */() {
      return this.spr_u2031_;
   }
   private void spr_u2440__u2525_(sprjyo[] value) {
      this.spr_u203C_ = value;
   }

   private void spr_u2513__u2525_(sprjyo value) {
      this.spr_u201D_ = value;
   }

}
