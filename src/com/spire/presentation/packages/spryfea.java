package com.spire.presentation.packages;

import java.awt.BorderLayout;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;

public final class spryfea implements Runnable {
   public final java.awt.image.BufferedImage spr_u201D_;
   public final java.lang.String spr_u2031_;

   @Override
   public void run() {
      JFrame jframe = new JFrame(this.spr_u2031_);
      jframe.getRootPane().getActionMap().put(sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("'e>h?{}o<c#i"), new sprygea(this));
      jframe.getRootPane()
         .getInputMap()
         .put(KeyStroke.getKeyStroke(87, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()), sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("rukxjk(\u007fisvy"));
      jframe.addWindowListener(new spridea(null));
      jframe.setDefaultCloseOperation(2);
      jframe.setLocationByPlatform(true);
      JPanel jpanel = new JPanel(new BorderLayout());
      JScrollPane jscrollpane = new JScrollPane(this.spr_u201D_ != null ? new sprglea(this.spr_u201D_) : new JLabel(sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("$>cpe=m7iph1x1%"), 0));
      jscrollpane.setBorder(null);
      jpanel.add(jscrollpane);
      jframe.setContentPane(jpanel);
      jframe.pack();
      jframe.setVisible(true);
   }

   public spryfea(String s, BufferedImage bufferedimage) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = bufferedimage;
   }
}
