package com.spire.presentation.packages;

import java.util.Iterator;

public class sprjoaa extends sprvyaa {
   private sprwvn spr_u201D_ = new spraraa(this);
   private byte[] spr_u2031_;

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      if (!this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250F__u2543_/* $VF was: spr┏╃ */()) {
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_);
      } else {
         byte[] abyte1 = new byte[this.spr_u222B__u2518_/* $VF was: spr∫┘ */() - 8];
         boolean flag = true;
         byte[] abyte = abyte1;
         int i = 0;

         int a;
         for (int k = a = 0; k < this.spr_u201D_.size(); k = a) {
            sprtwr sprtwr = (sprtwr)this.spr_u201D_.get(a);
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 0, sprtwr.spr_u232C__u2527_/* $VF was: spr⌬┧ */());
            sprtxaa.spr_u2031__u25A4_/* $VF was: spr‱▤ */(abyte, i + 2, sprtwr.spr_u2339__u2543_/* $VF was: spr⌹╃ */());
            sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 4, sprtwr.spr_u222B__u2518_/* $VF was: spr∫┘ */());
            int l = sprtwr.spr_u2449__u2543_/* $VF was: spr⑉╃ */(i + 8, abyte);
            a++;
            i += l + 8;
         }

         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte);
      }
   }

   public sprluy spr_u25D1__u2589_/* $VF was: spr◑▉ */() {
      int a;
      for (int j = a = 0; j < this.spr_u201D_.size(); j = ++a) {
         if (this.spr_u201D_.get(a) instanceof sprluy) {
            return (sprluy)this.spr_u201D_.get(a);
         }
      }

      return null;
   }

   public sprwvn spr_u251F__u2556_/* $VF was: spr┟╖ */() {
      return this.spr_u201D_;
   }

   public sprtty spr_u215D__u2589_/* $VF was: spr⅝▉ */() {
      int a;
      for (int j = a = 0; j < this.spr_u201D_.size(); j = ++a) {
         if (this.spr_u201D_.get(a) instanceof sprtty) {
            return (sprtty)this.spr_u201D_.get(a);
         }
      }

      return null;
   }

   public sprjmy spr_u2326__u25A2_/* $VF was: spr⌦▢ */() {
      int a;
      for (int j = a = 0; j < this.spr_u201D_.size(); j = ++a) {
         if (this.spr_u201D_.get(a) instanceof sprjmy) {
            return (sprjmy)this.spr_u201D_.get(a);
         }
      }

      return null;
   }

   public sprjoaa() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
   }

   public void spr_u233A__u00AE_/* $VF was: spr⌺® */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa sprsaa) {
      Iterator a;
      if (sprsaa != null) {
         for (Iterator iterator1 = a = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
            ((sprvyaa)a.next()).spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa);
         }
      }
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      if (this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250F__u2543_/* $VF was: spr┏╃ */()) {
         if (this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() > 0) {
            byte[] abyte = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */());
            this.spr_u201D_ = sprupy.spr_u25A8__u258F_/* $VF was: spr▨▏ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031_, abyte, 0, abyte.length);
         } else {
            this.spr_u201D_ = new sprmwaa(this);
         }
      } else {
         this.spr_u2031_ = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */());
      }
   }

   public sprucz spr_u21C6__u258B_/* $VF was: spr⇆▋ */() {
      int a;
      for (int j = a = 0; j < this.spr_u201D_.size(); j = ++a) {
         if (this.spr_u201D_.get(a) instanceof sprucz) {
            return (sprucz)this.spr_u201D_.get(a);
         }
      }

      return null;
   }

   public sprusy spr_u250F__u2584_/* $VF was: spr┏▄ */() {
      int a;
      for (int j = a = 0; j < this.spr_u201D_.size(); j = ++a) {
         if (this.spr_u201D_.get(a) instanceof sprusy) {
            return (sprusy)this.spr_u201D_.get(a);
         }
      }

      return null;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      if (!this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250F__u2543_/* $VF was: spr┏╃ */()) {
         return this.spr_u2031_.length + 8;
      }

      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u201D_.size(); k = ++a) {
         sprvyaa sprvyaa = (sprvyaa)this.spr_u201D_.get(a);

         try {
            i += sprvyaa.spr_u222B__u2518_/* $VF was: spr∫┘ */() + 8;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return 8 + i;
   }
}
