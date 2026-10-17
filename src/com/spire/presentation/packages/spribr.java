package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import com.spire.presentation.PptObject;
import com.spire.presentation.drawing.ColorFormat;

public class spribr extends PptObject {
   private float spr_u203C_ = Float.NaN;
   private Object spr_u201D_;
   private String spr_u2031_ = "";

   public void spr_u246B__u2507_/* $VF was: spr⑫┇ */(Object object) throws AppException {
      this.spr_u2538__u2539_/* $VF was: spr┸┹ */(object);
      this.spr_u201D_ = object;
   }

   public boolean spr_u2538__u2539_/* $VF was: spr┸┹ */(Object object) throws AppException {
      if (object.getClass() != boolean.class
         && object.getClass() != ColorFormat.class
         && object.getClass() != float.class
         && object.getClass() != int.class
         && object.getClass() != String.class) {
         throw new AppException(
            sprusc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "L\u0001d\u0002l\u001bd\u0000cA[\u000ea\u001ahC-\u0006c\u0019l\u0003d\u000b-\u001f\u007f\u0000}\n\u007f\u001btO{\u000ea\u001ahOy\u0016}\n"
            )
         );
      } else {
         return true;
      }
   }

   public void spr_u2591__u2539_/* $VF was: spr░┹ */(float f) {
      this.spr_u203C_ = f;
   }

   public void spr_u251F__u2539_/* $VF was: spr┟┹ */(String s) {
      this.spr_u2031_ = s;
   }

   public float spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      return this.spr_u203C_;
   }

   public String spr_u2508__u2539_/* $VF was: spr┈┹ */() {
      return this.spr_u2031_;
   }

   public spribr(float f, Object object, String s) {
      this.spr_u203C_ = f;
      this.spr_u201D_ = object;
      this.spr_u2031_ = s;
   }

   public spribr() {
   }

   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }
}
