package com.spire.presentation.packages;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

public class sprbiea extends AbstractAction {
   private final sprglea spr_u2031_;
   private final double spr_u201D_;

   @Override
   public void actionPerformed(ActionEvent actionevent) {
      if (this.spr_u201D_ <= 0.0) {
         this.spr_u2031_.setIcon(new sprhfea(sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_)));
      } else {
         Icon icon = this.spr_u2031_.getIcon();
         int i = Math.max(
            Math.min((int)(icon.getIconWidth() * this.spr_u201D_), sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getWidth() * 16),
            sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getWidth() / 16
         );
         int j = Math.max(
            Math.min((int)(icon.getIconHeight() * this.spr_u201D_), sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getHeight() * 16),
            sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getHeight() / 16
         );
         this.spr_u2031_
            .setIcon(
               new sprhfea(
                  sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_),
                  Math.max(i, 2),
                  Math.max(j, 2),
                  i > sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getWidth() || j > sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_).getHeight()
               )
            );
      }
   }

   public sprbiea(sprglea sprglea, String s) {
      this(sprglea, s, 0.0);
   }

   public sprbiea(sprglea sprglea, String s, double d0) {
      super(s);
      this.spr_u2031_ = sprglea;
      this.spr_u201D_ = d0;
   }
}
