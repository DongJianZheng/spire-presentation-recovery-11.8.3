package com.spire.presentation.packages;

import java.io.Closeable;
import java.io.IOException;

public final class sprfcq implements Closeable {
   private final long[] spr_u2020_;
   private final String spr_u2026_;
   private final long spr_u201D_;
   private final sprrca[] spr_u2031_;
   private final sprfaq spr_u203C_;

   public sprfcq(sprfaq cache, String key, long sequence, sprrca[] sources, long[] lengths, sprccq marker) {
      this.spr_u203C_ = cache;
      this.spr_u2026_ = key;
      this.spr_u201D_ = sequence;
      this.spr_u2031_ = sources;
      this.spr_u2020_ = lengths;
   }

   public long spr_u2018__u250A_/* $VF was: spr‘┊ */(int i) {
      return this.spr_u2020_[i];
   }

   public String spr_u2328__u2535_/* $VF was: spr⌨┵ */() {
      return this.spr_u2026_;
   }

   public com.spire.presentation.packages.sprwdq spr_u2030__u2535_() throws java.io.IOException {
      com.spire.presentation.packages.sprfaq recoveredValue0 = this.spr_u203C_;
      java.lang.String recoveredValue1 = this.spr_u2026_;
      long recoveredValue2 = this.spr_u201D_;
      com.spire.presentation.packages.sprwdq recoveredValue3 = com.spire.presentation.packages.sprfaq.spr_u233A__u2534_((com.spire.presentation.packages.sprfaq)(recoveredValue0), (java.lang.String)(recoveredValue1), (long)(recoveredValue2));
      return (com.spire.presentation.packages.sprwdq)(recoveredValue3);
   }

   @Override
   public void close() {
      sprrca[] asprrca = this.spr_u2031_;
      int i = this.spr_u2031_.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprtpp.spr_u25A1__u2535_/* $VF was: spr□┵ */(asprrca[j++]);
      }
   }

   public sprrca spr_u233B__u2534_/* $VF was: spr⌻┴ */(int i) {
      return this.spr_u2031_[i];
   }


    public static  String spr_u251D__u2535_(sprfcq arg0) {
        return arg0.spr_u2026_;
    }
}
