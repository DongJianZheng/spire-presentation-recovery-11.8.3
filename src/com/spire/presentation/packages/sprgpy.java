package com.spire.presentation.packages;

public class sprgpy extends sprgqy {
   private int spr_u2031_;

   public sprgpy(int i, int j, byte k) {
      super(i, (byte)k, true);
      this.spr_u2031_ = j;
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(i == 5 || i == 6);
      if (i != 5 && i != 6) {
         throw new IllegalArgumentException(
            sprmdj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "4\u0015\u0010\t@\u001f\b\u0003\u0015\u0000\u0004L\u0002\t@L%\u001f\u0003\r\u0010\t@\u0003\u0012L#\u0000\t\t\u000e\u0018%\u001f\u0003\r\u0010\tNaj<\u0001\u001e\u0001\u0001\u0005\u0018\u0005\u001e@\u0002\u0001\u0001\u0005V@\u0018\u0019\u001c\u0005"
            )
         );
      }
   }

   @Override
   public int spr_u2540_/* $VF was: spr╀ */() {
      return (this.spr_u2583_/* $VF was: spr▃ */() & 7) << 13 & 65535 | (this.spr_u00A7__u258C_/* $VF was: spr§▌ */() & 31) << 8 | this.spr_u251E__u250F_/* $VF was: spr┞┏ */() & 0xFF & 0xFF;
   }

   public int spr_u00A7__u258C_/* $VF was: spr§▌ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      String s = sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "J\u000e_\u001c{\u0015J\u000el\u001c\u007f\u0018F\u0013i\u0012\\\t}\bl\tz\u000fjG/)v\rjG/\u0006?\u0000#]\\\u0018h\u0010j\u0013{\u000e5]tLrQ/8|\u001en\rjG/\u0006=\u0000!"
      );
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = sprspy.spr_u2243_/* $VF was: spr≃ */(this.spr_u2583_/* $VF was: spr▃ */());
      aobject[1] = this.spr_u251E__u250F_/* $VF was: spr┞┏ */();
      aobject[2] = sprwry.spr_u2243_/* $VF was: spr≃ */(this.spr_u00A7__u258C_/* $VF was: spr§▌ */());
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }
}
