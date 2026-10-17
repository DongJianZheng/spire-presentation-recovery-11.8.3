package com.spire.presentation.packages;

import java.awt.Component;
import java.awt.Window;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.SwingUtilities;

public class sprygea extends AbstractAction {
   public final spryfea spr_u2031_;

   @Override
   public void actionPerformed(ActionEvent actionevent) {
      Window window = SwingUtilities.getWindowAncestor((Component)actionevent.getSource());
      window.setVisible(false);
      window.dispose();
   }

   public sprygea(spryfea spryfea) {
      this.spr_u2031_ = spryfea;
   }
}
