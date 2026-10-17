package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.packages.sprfcr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprica;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprvqz;
import com.spire.presentation.packages.sprzsaa;
import java.lang.reflect.InvocationTargetException;

public class FillOverlayEffect extends ImageTransformOperationEx implements sprica {
   public FillFormat spr_u203C_;
   public BlendMode spr_u201D_ = BlendMode.LIGHTEN;
   private static sprvqz spr_u2031_;

   public FillFormat getFillFormat() {
      return this.spr_u203C_;
   }

   public FillOverlayEffect() throws Exception {
      this.spr_u203C_ = new FillFormat(this);
      this.spr_u203C_.setFillType(FillFormatType.SOLID);
      this.spr_u203C_.getSolidColor().setSchemeColor(SchemeColor.ACCENT_1);
   }

   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      sprhfr.spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u2031_, "blend", "", this.spr_u201D_.getValue());
   }

   @Override
   public sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr) {
      return sprzsaa;
   }

   public FillOverlayEffect(sprhfr sprhfr) throws Exception {
      this.spr_u203C_.setFillType(FillFormatType.SOLID);
      this.spr_u203C_.getSolidColor().setSchemeColor(SchemeColor.ACCENT_1);
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "darken";
      astring[1] = "lighten";
      astring[2] = "mult";
      astring[3] = "over";
      astring[4] = "screen";
      spr_u2031_ = new sprvqz(astring);
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new sprfcr(this, activeslide, sprodr);
   }

   public void setFillFormat(FillFormat fillformat) {
      this.spr_u203C_ = fillformat;
   }

   public BlendMode getBlend() {
      return this.spr_u201D_;
   }

   @Override
   public ImageTransformOperationEx spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      FillOverlayEffect filloverlayeffect1 = null;

      FillOverlayEffect filloverlayeffect2;
      label14: {
         try {
            filloverlayeffect1 = new FillOverlayEffect();
         } catch (Exception exception) {
            filloverlayeffect2 = filloverlayeffect1;
            exception.printStackTrace();
            break label14;
         }

         filloverlayeffect2 = filloverlayeffect1;
      }

      filloverlayeffect2.getFillFormat().spr_u2589__u2539_/* $VF was: spr▉┹ */(this.spr_u203C_);
      return filloverlayeffect1;
   }

   public void setBlend(BlendMode blendmode) {
      this.spr_u201D_ = blendmode;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      this.spr_u201D_ = BlendMode.getBlendModeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "blend", "", -1));
   }
}
