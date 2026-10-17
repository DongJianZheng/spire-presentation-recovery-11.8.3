package com.spire.presentation.packages;

@sprtea
public class sprbdp {
   public sprwip[] spr_u2031_;

   public static sprbdp spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      sprbdp sprbdp;
      (sprbdp = new sprbdp()).spr_u222F__u2525_/* $VF was: spr∯┥ */(sprujo);
      return sprbdp;
   }


    private  void spr_u222F__u2525_(sprujo arg0) {
        int n;
        sprujo sprujo2 = arg0;
        long l = sprujo2.spr_u251A__u250B_().spr_u25A6_();
        int n2 = sprujo2.spr_u201C__u2514_();
        int[] nArray = sprrzo.spr_u00AC__u251D_(sprujo2, n2 & 0xFFFF);
        this.spr_u2031_ = new sprwip[n2];
        int n3 = n = 0;
        while (n3 < nArray.length) {
            int n4 = n;
            sprwip sprwip2 = sprwip.spr_u2554__u2525_(arg0, l + (long)(nArray[n] & 0xFFFF));
            this.spr_u2031_[n4] = sprwip2;
            n3 = ++n;
        }
    }
}
