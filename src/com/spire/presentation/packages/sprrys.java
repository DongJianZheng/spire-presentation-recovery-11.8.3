package com.spire.presentation.packages;

import java.util.Iterator;

public class sprrys extends sprtwr {
   public boolean spr_u00B6_ = true;
   public sprwvn spr_u2031_;

   public sprtwr spr_u258C__u2557_/* $VF was: spr▌╗ */(int i, short j) {
      return this.spr_u215B__u2556_/* $VF was: spr⅛╖ */(i, (short)j);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) throws Exception {
      int j = 0;

      int a;
      for (int l = a = 0; l < this.spr_u2031_.size(); l = ++a) {
         sprtwr ax;
         if (!((ax = (sprtwr)this.spr_u2031_.get(a)) instanceof sprusy) || ((sprusy)ax).spr_u2031_.size() != 0) {
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, j + i + 0, ax.spr_u232C__u2527_/* $VF was: spr⌬┧ */());
            sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, j + i + 2, ax.spr_u2339__u2543_/* $VF was: spr⌹╃ */());
            sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j + i + 4, ax.spr_u222B__u2518_/* $VF was: spr∫┘ */());
            j += ((sprtwr)this.spr_u2031_.get(a)).spr_u2449__u2543_/* $VF was: spr⑉╃ */(j + i + 8, abyte) + 8;
         }
      }

      return j;
   }

   public sprwvn spr_u251F__u2556_/* $VF was: spr┟╖ */() {
      return this.spr_u2031_;
   }

   public int[] spr_u233E__u2556_/* $VF was: spr⌾╖ */() {
      throw new UnsupportedOperationException();
   }

   @Override
   public void spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa sprsaa) {
      Iterator a;
      if (sprsaa != null) {
         for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
            ((sprtwr)a.next()).spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa);
         }
      }
   }

   public sprtwr spr_u2515__u2556_/* $VF was: spr┕╖ */(int i) {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprwvn();
      }

      sprtca sprtca = this.spr_u2031_.iterator();

      while (sprtca.hasNext()) {
         sprtwr a;
         if ((a = (sprtwr)sprtca.next()).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == i) {
            return a;
         }
      }

      return null;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() throws Exception {
      int i = 0;
      if (this.spr_u2031_ == null) {
         return 0;
      }

      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = ++a) {
         sprtwr ax;
         if (!((ax = (sprtwr)this.spr_u2031_.get(a)) instanceof sprusy) || ((sprusy)ax).spr_u2031_.size() != 0) {
            i += ax.spr_u222B__u2518_/* $VF was: spr∫┘ */() + 8;
         }
      }

      return i;
   }

   public sprtwr spr_u2122__u2556_/* $VF was: spr™╖ */(int i) {
      return this.spr_u2515__u2556_/* $VF was: spr┕╖ */(i & 65535);
   }

   public sprtwr spr_u215B__u2556_/* $VF was: spr⅛╖ */(int i, short j) {
      if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */() == null) {
         return null;
      }

      int a;
      for (int l = a = 0; l < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); l = ++a) {
         sprtwr ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u251F__u2556_/* $VF was: spr┟╖ */().get(a), sprtwr.class)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == (i & 65535)
            && ax.spr_u2591__u2543_/* $VF was: spr░╃ */() == j) {
            return ax;
         }
      }

      return null;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 0;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) throws Exception {
      if (j > 0 && abyte.length > i && abyte.length >= i + j) {
         this.spr_u2031_ = sprupy.spr_u25A8__u258F_/* $VF was: spr▨▏ */(this.spr_u2019_, abyte, i, j);
      }
   }

   public sprrys(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public int spr_u2103__u2556_/* $VF was: spr℃╖ */(sprtwr sprtwr, int[] aint) {
      byte a;
      for (byte b1 = a = 0;
         b1 + 1 < aint.length
            && (aint[a] != sprtwr.spr_u2339__u2543_/* $VF was: spr⌹╃ */() || aint[a + 1] != Integer.MAX_VALUE && aint[a + 1] != sprtwr.spr_u2591__u2543_/* $VF was: spr░╃ */());
         b1 = a
      ) {
         a += 2;
      }

      if (a + 1 >= aint.length) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprtwr);
         return this.spr_u2031_.size() - 1;
      }

      int i = 0;
      int j = 0;

      while (i < this.spr_u2031_.size()) {
         sprtwr sprtwrx = (sprtwr)this.spr_u2031_.get(i);
         if (aint[j] == sprtwrx.spr_u2339__u2543_/* $VF was: spr⌹╃ */() && (aint[j + 1] == Integer.MAX_VALUE || aint[j + 1] == sprtwrx.spr_u2591__u2543_/* $VF was: spr░╃ */())) {
            i++;
         } else {
            int ax;
            for (int l = ax = j + 2;
               l + 1 < aint.length
                  && (
                     aint[ax] != sprtwrx.spr_u2339__u2543_/* $VF was: spr⌹╃ */()
                        || aint[ax + 1] != Integer.MAX_VALUE && aint[ax + 1] != sprtwrx.spr_u2591__u2543_/* $VF was: spr░╃ */()
                  );
               l = ax
            ) {
               ax += 2;
            }

            if (ax + 1 >= aint.length) {
               this.spr_u2031_.add(i, sprtwr);
               return i;
            }

            if (ax > a) {
               this.spr_u2031_.add(i, sprtwr);
               return i;
            }

            j = ax;
         }
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprtwr);
      return this.spr_u2031_.size() - 1;
   }

   public sprtwr spr_u232D__u2556_/* $VF was: spr⌭╖ */(int i) {
      if (this.spr_u2031_ != null) {
         sprtca sprtca = this.spr_u2031_.iterator();

         while (sprtca.hasNext()) {
            sprtwr a;
            if ((a = (sprtwr)sprtca.next()).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == i) {
               return a;
            }
         }
      }

      return null;
   }

   public sprrys() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
   }
}
