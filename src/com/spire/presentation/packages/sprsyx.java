package com.spire.presentation.packages;

public class sprsyx extends sprwmx {
   private static int[] spr_u203C_;
   private sprpky spr_u201D_;
   public static final int spr_u2031_ = 1036;

   public void spr_u25CD__u2584_/* $VF was: spr◍▄ */(int i) throws Exception {
      sprpky a = new sprpky();
      a.spr_u25CD__u2584_/* $VF was: spr◍▄ */(i);
      a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)15);
      a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(a);
   }

   static {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 61442;
      aint[1] = Integer.MAX_VALUE;
      spr_u203C_ = aint;
   }

   public sprpky spr_u2519__u2589_/* $VF was: spr┙▉ */() {
      if (this.spr_u201D_ != null) {
         return this.spr_u201D_;
      }

      this.spr_u201D_ = (sprpky)this.spr_u2122__u2556_/* $VF was: spr™╖ */(61442);
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      int a = (int)(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */());
      sprpky ax;
      if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprryx.spr_u2030__u2587_/* $VF was: spr‰▇ */(sprujo), sprpky.class)) == null) {
         throw new Exception(sprdal.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u000b-\u0016-Y6\u0017\u007f<,\u001a7\u001c-Y-\u001c<\u0016-\u001dq"));
      }

      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(ax);
      if (sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() < a) {
         throw new Exception(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("j_^FGIO^KN\u000enIiADZKGDKX\u000eXKIAXJY\u0000"));
      }
   }

   public sprsyx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1036);
   }

   @Override
   public int[] spr_u233E__u2556_/* $VF was: spr⌾╖ */() {
      return spr_u203C_;
   }
}
