package com.spire.presentation.drawing.animation;

import com.spire.presentation.AppException;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.packages.spragr;
import com.spire.presentation.packages.sprbdr;
import com.spire.presentation.packages.sprdzq;
import com.spire.presentation.packages.sprenz;
import com.spire.presentation.packages.sprfer;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprker;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprsdn;
import java.lang.reflect.InvocationTargetException;

public class AnimationProperty extends CommonBehavior {
   public AnimationCalculationMode spr_u2018_;
   public String spr_u2020_;
   public String spr_u2026_;
   public TimeAnimationValueCollection spr_u203C_ = new sprdzq(this);
   public String spr_u201D_;
   public PropertyValueType spr_u2031_;

   public AnimationProperty() {
      this.spr_u2018_ = AnimationCalculationMode.NONE;
      this.spr_u2031_ = PropertyValueType.NONE;
   }

   public String getTo() {
      return this.spr_u2020_;
   }

   public void setBy(String s) {
      this.spr_u2026_ = s;
   }

   public String getFrom() {
      return this.spr_u201D_;
   }

   public void setFrom(String s) {
      this.spr_u201D_ = s;
   }

   public void setValueType(PropertyValueType propertyvaluetype) {
      this.spr_u2031_ = propertyvaluetype;
   }

   public TimeAnimationValueCollection getTimeAnimationValueCollection() {
      return this.spr_u203C_;
   }

   public String getBy() {
      return this.spr_u2026_;
   }

   public AnimationCalculationMode getCalcMode() {
      return this.spr_u2018_;
   }

   public void setCalcMode(AnimationCalculationMode animationcalculationmode) {
      this.spr_u2018_ = animationcalculationmode;
   }

   public boolean spr_u2447__u253A_/* $VF was: spr⑇┺ */() {
      return this.spr_u201D_ != null && this.spr_u2020_ != null && this.spr_u201D_.getClass() == this.getTo().getClass();
   }

   @Override
   public void spr_u253E__u253A_/* $VF was: spr┾┺ */(spragr[] aspragr) throws IllegalAccessException, InvocationTargetException, InstantiationException, AppException {
      boolean flag = false;
      aspragr[0] = new sprbdr();
      sprbdr a;
      sprbdr sprbdrx = a = (sprbdr)aspragr[0];
      a.spr_u2026_ = this.spr_u201D_;
      a.spr_u2019_ = this.spr_u2020_;
      a.spr_u2022_ = this.spr_u2026_;
      a.spr_u00A9_ = sprfer.spr_u258E__u2539_/* $VF was: spr▎┹ */(this.spr_u2031_.getValue());
      sprbdrx.spr_u00AE_ = sprker.spr_u21A0__u253A_/* $VF was: spr↠┺ */(this.spr_u2018_.getValue());
      if (this.spr_u203C_.getCount() != 0) {
         sprnxy sprnxy = null;

         try {
            sprnxy = this.spr_u2022_.spr_uFE3B_.spr_u2026_.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u203B__u2591_/* $VF was: spr※░ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }

         String s = sprenz.spr_u201C_;
         String s1 = sprnxy.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         a.spr_u203C_ = (sprhfr)sprnxy.createElement(s1, "tavLst", s);
         a.spr_u203C_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(a.spr_u203C_);
      }

      super.spr_u253E__u253A_/* $VF was: spr┾┺ */(aspragr);
   }

   public boolean spr_u2538__u2539_/* $VF was: spr┸┹ */(Object object) throws AppException {
      if (object.getClass() != String.class
         && object.getClass() != ColorFormat.class
         && object.getClass() != int.class
         && object.getClass() != long.class
         && object.getClass() != long.class
         && object.getClass() != long.class) {
         throw new AppException(
            sprsdn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u007f\u0005@\u0007J\u0005[\u000ej\u0011I\u0012L\u0003\u0003WF\u0019Y\u0016C\u001eKW_\u0005@\u0007J\u0005[\u000e\u000f\u0001N\u001bZ\u0012\u000f\u0003V\u0007J"
            )
         );
      } else {
         return true;
      }
   }

   public PropertyValueType getValueType() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2022__u253A_/* $VF was: spr•┺ */(spragr spragr) throws AppException {
      sprbdr a = (sprbdr)spragr;
      this.spr_u201D_ = a.spr_u2026_;
      this.spr_u2020_ = a.spr_u2019_;
      this.spr_u2026_ = a.spr_u2022_;
      this.spr_u2031_ = PropertyValueType.getPropertyValueTypeFromValue(a.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */());
      this.spr_u2018_ = AnimationCalculationMode.getAnimationCalculationModeFromValue(a.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */());
      this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(a.spr_u203C_);
      super.spr_u2022__u253A_/* $VF was: spr•┺ */(spragr);
   }

   public void setTimeAnimationValueCollection(TimeAnimationValueCollection timeanimationvaluecollection) {
      this.spr_u203C_ = timeanimationvaluecollection;
   }

   public void setTo(String s) {
      this.spr_u2020_ = s;
   }
}
