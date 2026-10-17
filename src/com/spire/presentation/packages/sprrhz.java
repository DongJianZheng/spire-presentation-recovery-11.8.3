package com.spire.presentation.packages;

import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextBulletType;

// $VF: synthetic class
public class sprrhz {
   public static final int[] spr_u201D_;
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[TextAlignmentType.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[TextAlignmentType.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror9) {
      }

      try {
         spr_u2031_[TextAlignmentType.CENTER.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         spr_u2031_[TextAlignmentType.LEFT.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         spr_u2031_[TextAlignmentType.RIGHT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         spr_u2031_[TextAlignmentType.JUSTIFY.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u2031_[TextAlignmentType.DISTRIBUTED.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      aint = new int[TextBulletType.values().length];
      flag = true;
      spr_u201D_ = aint;

      try {
         spr_u201D_[TextBulletType.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u201D_[TextBulletType.SYMBOL.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u201D_[TextBulletType.NUMBERED.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u201D_[TextBulletType.PICTURE.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
