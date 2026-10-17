package com.spire.presentation.packages;

import java.awt.Paint;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

public class sprpcea extends AbstractAction {
   public final sprglea spr_u201D_;

   public Paint spr_u2031_;

   @Override
   public void actionPerformed(ActionEvent actionevent) {
      this.spr_u201D_.spr_u201C_ = this.spr_u2031_;
      this.spr_u201D_.repaint();
   }

   public sprpcea(sprglea sprglea, String s, Paint paint) {
      super(s);
      this.spr_u201D_ = sprglea;
      this.spr_u2031_ = paint;
   }
}
