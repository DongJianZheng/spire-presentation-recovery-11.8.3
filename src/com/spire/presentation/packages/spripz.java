package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import java.util.ArrayList;

public class spripz {
   public long spr_u00B6_;
   public boolean spr_u201C_;
   public long spr_u2018_;
   public long spr_u2020_;
   public long spr_u2026_;
   public long spr_u203C_;
   public sprgoz spr_u201D_;
   public long spr_u2031_;

   public spripz(boolean i, long j, long k, long l, long i1, long j1, long k1, long l1, long i2) {
      this.spr_u201C_ = (boolean)i;
      this.spr_u00B6_ = j;
      this.spr_u2031_ = k;
      this.spr_u2018_ = l;
      this.spr_u2026_ = i1;
      this.spr_u203C_ = j1;
      this.spr_u2020_ = k1;
      this.spr_u201D_ = new sprgoz(l1, i2);
   }

   public spripz(boolean i, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, sprmy sprmy, ArrayList arraylist) throws DocumentReadException {
      this.spr_u201C_ = (boolean)i;
      this.spr_u00B6_ = sprepr.spr_u2444__u253E_/* $VF was: spr⑄┾ */(s, sprmy, arraylist);
      this.spr_u2031_ = sprepr.spr_u2444__u253E_/* $VF was: spr⑄┾ */(s1, sprmy, arraylist);
      this.spr_u2018_ = sprepr.spr_u2444__u253E_/* $VF was: spr⑄┾ */(s2, sprmy, arraylist);
      this.spr_u2026_ = sprepr.spr_u2444__u253E_/* $VF was: spr⑄┾ */(s3, sprmy, arraylist);
      this.spr_u203C_ = sprepr.spr_u2444__u253E_/* $VF was: spr⑄┾ */(s4, sprmy, arraylist);
      this.spr_u2020_ = sprepr.spr_u2444__u253E_/* $VF was: spr⑄┾ */(s5, sprmy, arraylist);
      this.spr_u201D_ = new sprgoz(s6, s7, sprmy, arraylist);
   }
}
