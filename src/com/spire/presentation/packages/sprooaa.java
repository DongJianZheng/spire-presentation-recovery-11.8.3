package com.spire.presentation.packages;

public class sprooaa {
   public spralq spr_u2031_;

   public sprooaa(recovery.build.EnumBase... aenum) {
      this.spr_u2031_ = new spralq(aenum.length);

      int a;
      for (int j = a = aenum.length - 2; j >= 0; j = a) {
         this.spr_u2031_.put(aenum[a], aenum[a + 1]);
         recovery.build.EnumBase oenum = aenum[a + 1];
         int k = a;
         a -= 2;
         this.spr_u2031_.put(oenum, aenum[k]);
      }
   }

   public sprooaa(Object... values) {
      this.spr_u2031_ = new spralq(values.length);
      for (int i = values.length - 2; i >= 0; i -= 2) {
         this.spr_u2031_.put(values[i], values[i + 1]);
         this.spr_u2031_.put(values[i + 1], values[i]);
      }
   }

   public sprooaa(int... aint) {
      this.spr_u2031_ = new spralq(aint.length);

      int a;
      for (int j = a = aint.length - 2; j >= 0; j = a) {
         this.spr_u2031_.put(aint[a], aint[a + 1]);
         spralq spralq = this.spr_u2031_;
         Integer integer = aint[a + 1];
         int k = a;
         a -= 2;
         spralq.put(integer, aint[k]);
      }
   }

   public Object spr_u2580__u2521_/* $VF was: spr▀┡ */(Object object) {
      return this.spr_u2031_.get(object);
   }
}
