package com.spire.presentation.packages;

import java.awt.Container;
import java.awt.event.ActionEvent;
import javax.swing.JComponent;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JViewport;
import javax.swing.SwingUtilities;

public class spralea extends sprbiea {
   public final sprglea spr_u2031_;

   public spralea(sprglea sprglea, String s) {
      super(sprglea, s, -1.0);
      this.spr_u2031_ = sprglea;
   }

   @Override
   public void actionPerformed(ActionEvent actionevent) {
      JComponent jcomponent;
      if ((jcomponent = (JComponent)actionevent.getSource()) instanceof JMenuItem) {
         jcomponent = (JComponent)((JPopupMenu)SwingUtilities.getAncestorOfClass(JPopupMenu.class, jcomponent)).getInvoker();
      }

      Container container = SwingUtilities.getAncestorOfClass(JViewport.class, jcomponent);
      double d0 = (double)container.getWidth() / sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getWidth();
      double d1 = (double)container.getHeight() / sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getHeight();
      double d2 = Math.min(d0, d1);
      int i = Math.max(
         Math.min((int)(sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getWidth() * d2), sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getWidth() * 16),
         sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getWidth() / 16
      );
      int j = Math.max(
         Math.min(
            (int)(sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getHeight() * d2), sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getHeight() * 16
         ),
         sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getHeight() / 16
      );
      this.spr_u2031_.setIcon(new sprhfea(sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_), i, j, d2 > 1.0));
   }
}
