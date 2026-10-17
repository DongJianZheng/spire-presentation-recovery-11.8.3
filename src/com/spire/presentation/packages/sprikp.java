package com.spire.presentation.packages;

@sprtea
public class sprikp {
   @sprtea
   public sprdep[] spr_u201D_;
   @sprtea
   public int spr_u2031_;

   public sprikp(int i, sprdep[] asprdep) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = asprdep;
   }

   public static sprikp spr_u25A7__u2525_/* $VF was: spr▧┥ */(sprujo sprujo, long i, int j) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      int k;
      int[] aint = sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, ((k = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()) & 65535) * (j & 65535));
      sprdep[] asprdep1 = new sprdep[(k & 65535) * (j & 65535)];
      boolean flag = true;
      sprdep[] asprdep = asprdep1;

      int l;
      for (int i1 = l = 0; i1 < (k & 65535) * (j & 65535); i1 = l) {
         int j1 = l;
         sprdep sprdep = com.spire.presentation.packages.sprdep.spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo, i + (aint[l] & 65535));
         l++;
         asprdep[j1] = sprdep;
      }

      return new sprikp(j, asprdep);
   }

   public sprdep spr_u2533__u2525_/* $VF was: spr┳┥ */(int i, int j) {
      return this.spr_u201D_[i * (this.spr_u2031_ & 65535) + j];
   }
}
