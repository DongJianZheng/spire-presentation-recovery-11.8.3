package com.spire.presentation.packages;

@sprtea
public class sprpfp {
   private int spr_u2026_;
   public sprecp[] spr_u203C_;
   public int[] spr_u201D_;
   public int spr_u2031_;

   public int spr_u2447__u2525_/* $VF was: spr⑇┥ */(int i) {
      switch (this.spr_u2440__u00AC_/* $VF was: spr⑀¬ */()) {
         case 1:

            return (i & 65535) >= (this.spr_u2031_ & 65535) && (i & 65535) < this.spr_u201D_.length ? this.spr_u201D_[(i & 65535) - (this.spr_u2031_ & 65535)] : -1;
         case 2:
            int j;
            for (int k = j = 0; k < this.spr_u203C_.length; k = ++j) {
               sprecp sprecp;
               if (((sprecp = this.spr_u203C_[j]).spr_u201D_ & 65535) > (i & 65535)) {
                  return -1;
               }

               if ((i & 65535) <= (sprecp.spr_u203C_ & 65535)) {
                  return sprecp.spr_u2031_;
               }
            }

            return -1;
         default:
            throw new UnsupportedOperationException();
      }
   }

   public static sprpfp spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      sprpfp sprpfp;
      (sprpfp = new sprpfp()).spr_u2328__u251E_/* $VF was: spr⌨┞ */(sprujo.spr_u201C__u2514_/* $VF was: spr“└ */());
      switch (sprpfp.spr_u2440__u00AC_/* $VF was: spr⑀¬ */()) {
         case 1:

            sprpfp.spr_u2031_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
            sprpfp.spr_u201D_ = sprrzo.spr_u00AC__u251D_/* $VF was: spr¬┝ */(sprujo, sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535);
            return sprpfp;
         case 2:
            int j;
            sprecp[] asprecp1 = new sprecp[j = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()];
            boolean flag = true;
            sprecp[] asprecp = asprecp1;

            int k;
            for (int l = k = 0; l < (j & 65535); l = k) {
               int i1 = k;
               sprecp sprecp = new sprecp(sprujo.spr_u201C__u2514_/* $VF was: spr“└ */(), sprujo.spr_u201C__u2514_/* $VF was: spr“└ */(), sprujo.spr_u201C__u2514_/* $VF was: spr“└ */());
               k++;
               asprecp[i1] = sprecp;
            }

            sprpfp.spr_u203C_ = asprecp;
            return sprpfp;
         default:
            throw new UnsupportedOperationException();
      }
   }

   public void spr_u2328__u251E_/* $VF was: spr⌨┞ */(int i) {
      this.spr_u2026_ = i;
   }

   public int spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_u2026_;
   }
}
