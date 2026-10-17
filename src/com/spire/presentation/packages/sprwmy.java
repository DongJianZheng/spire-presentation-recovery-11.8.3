package com.spire.presentation.packages;

import com.spire.presentation.TextBulletType;

// $VF: synthetic class
public class sprwmy {
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[TextBulletType.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TextBulletType.NUMBERED.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[TextBulletType.NONE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[TextBulletType.PICTURE.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
