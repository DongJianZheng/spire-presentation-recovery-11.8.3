package com.spire.presentation.packages;


import com.spire.presentation.packages.spreyl;
import com.spire.presentation.packages.sprmxl;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprxwl;
import java.util.ArrayList;
import java.util.List;

public class sprwwl {
   private final sprxwl spr_u2026_;
   private final List<spreyl> spr_u203C_;
   private final List<Integer> spr_u201D_;
   private final List<Integer> spr_u2031_ = new ArrayList<>();

   public void spr_u2543__u2476_/* $VF was: spr╃⑶ */(int i, int j, spreyl spreyl) {
      this.spr_u2031_.add(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i));
      this.spr_u201D_.add(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(j));
      this.spr_u203C_.add(spreyl);
   }

   public com.spire.presentation.packages.sprmxl spr_u2535__u2013_() {
      java.util.List recoveredValue0 = this.spr_u203C_;
      boolean recoveredValue1 = ((java.util.List)(recoveredValue0)).isEmpty();
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprmxl recoveredValue15 = new com.spire.presentation.packages.sprmxl((com.spire.presentation.packages.sprxwl)((this.spr_u2026_)), (int[])((this.spr_u25D0__u2476_((java.util.List<java.lang.Integer>)((this.spr_u2031_))))), (int[])((this.spr_u25D0__u2476_((java.util.List<java.lang.Integer>)((this.spr_u201D_))))), (com.spire.presentation.packages.spreyl[])(((com.spire.presentation.packages.spreyl[])(((com.spire.presentation.packages.spreyl[])((((java.util.List)((this.spr_u203C_))).toArray((java.lang.Object[])((new com.spire.presentation.packages.spreyl[(((java.util.List)((this.spr_u203C_))).size())]))))))))));
         return (com.spire.presentation.packages.sprmxl)(recoveredValue15);
      } else {
         com.spire.presentation.packages.sprmxl recoveredValue18 = new com.spire.presentation.packages.sprmxl((com.spire.presentation.packages.sprxwl)((this.spr_u2026_)));
         return (com.spire.presentation.packages.sprmxl)(recoveredValue18);
      }
   }

   public sprwwl(sprxwl sprxwl) {
      this.spr_u201D_ = new ArrayList<>();
      this.spr_u203C_ = new ArrayList<>();
      this.spr_u2026_ = sprxwl;
   }

   private /* synthetic */ int[] spr_u25D0__u2476_(List<Integer> arg0) {
        int n;
        int[] nArray = new int[arg0.size()];
        int n2 = n = 0;
        while (n2 != nArray.length) {
            int n3 = n++;
            nArray[n3] = arg0.get(n3);
            n2 = n;
        }
        return nArray;
    }
}
