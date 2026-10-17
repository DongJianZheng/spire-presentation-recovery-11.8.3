package com.spire.presentation.packages;

public class spriss extends sprrys {
   public static final int spr_u203C_ = 61759;
   private sprwvn spr_u201D_ = null;

   public sprwvn spr_u2514__u2556_/* $VF was: spr└╖ */() {
      if (this.spr_u201D_ != null) {
         return this.spr_u201D_;
      }

      this.spr_u201D_ = this.spr_u257D__u2556_/* $VF was: spr╽╖ */();
      return this.spr_u201D_;
   }

   private sprwvn spr_u257D__u2556_/* $VF was: spr╽╖ */() {
      sprwvn result = new sprwvn();
      for (int i = 0; i < this.spr_u251F__u2556_().size(); i++) {
         sprxys x = spresca.spr_u2527__u2158_(this.spr_u251F__u2556_().get(i), sprxys.class);
         if (x == null) return result;
         sprhds h = i + 1 < this.spr_u251F__u2556_().size() ? spresca.spr_u2527__u2158_(this.spr_u251F__u2556_().get(++i), sprhds.class) : null;
         sprdyr y = i + 1 < this.spr_u251F__u2556_().size() ? spresca.spr_u2527__u2158_(this.spr_u251F__u2556_().get(++i), sprdyr.class) : null;
         result.add(new sprtvs(x, h, y));
      }
      return result;
   }

   public spriss() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61759);
      this.spr_u25A9__u2543_/* $VF was: spr▩╃ */((short)15);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61759;
   }

   public spriss(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      this.spr_u25A9__u2543_/* $VF was: spr▩╃ */((short)15);
   }
}
