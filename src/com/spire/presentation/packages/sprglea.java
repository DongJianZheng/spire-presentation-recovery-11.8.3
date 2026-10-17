package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.image.BufferedImage;
import javax.swing.JLabel;

public class sprglea extends JLabel {
   public static final String spr_u00B6_ = "zoom-actual";
   public Paint spr_u201C_;
   public static final String spr_u2018_ = "zoom-out";
   public final Paint spr_u2020_;
   public static final String spr_u2026_ = "zoom-in";
   public final Color spr_u203C_;
   public static final String spr_u201D_ = "zoom-fit";
   private BufferedImage spr_u2031_;

   

   @Override
   public void paintComponent(Graphics graphics) {
      Graphics2D graphics2d = (Graphics2D)graphics;
      graphics2d.setPaint(this.spr_u201C_);
      graphics2d.fillRect(0, 0, this.getWidth(), this.getHeight());
      super.paintComponent(graphics);
   }

   public static BufferedImage spr_u233E__uFEFF__u2014__uFEFF__u2014_(sprglea arg0) {
      return arg0.spr_u2031_;
   }

   public static java.awt.image.BufferedImage spr_u2524__u2120_(com.spire.presentation.packages.sprglea arg0, java.awt.image.BufferedImage arg1) {
      arg0.spr_u2031_ = arg1;
      return arg1;
   }

   private static java.awt.Color spr_u2046__uFEFF__u2014__uFEFF__u2014_(java.awt.image.BufferedImage arg0) {
      java.awt.image.ColorModel recoveredValue0 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
      boolean recoveredValue1 = (recoveredValue0 instanceof java.awt.image.IndexColorModel);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         return (java.awt.Color)(null);
      } else {
         java.awt.image.ColorModel recoveredValue2 = ((java.awt.image.BufferedImage)(arg0)).getColorModel();
         java.awt.image.IndexColorModel recoveredValue3 = (java.awt.image.IndexColorModel)(recoveredValue2);
         java.awt.image.IndexColorModel recoveredValue4 = recoveredValue3;
         int recoveredValue5 = ((java.awt.image.IndexColorModel)(recoveredValue3)).getTransparentPixel();
         int recoveredValue6 = recoveredValue5;
         if (recoveredValue5 < 0) {
            return (java.awt.Color)(null);
         } else {
            java.awt.Color recoveredValue9 = new java.awt.Color((int)((((java.awt.image.IndexColorModel)(recoveredValue4)).getRGB((int)(recoveredValue6)))), (boolean)(((0 & 1) != 0)));
            return (java.awt.Color)(recoveredValue9);
         }
      }
   }

   private void spr_u21C7__uFEFF__u2014__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbiea recoveredValue3 = new com.spire.presentation.packages.sprbiea((com.spire.presentation.packages.sprglea)(this), (java.lang.String)((com.spire.presentation.packages.sprhjea.spr_u2156__u201C_((java.lang.String)(("\u001b\u0001.\u0003a\u0007/"))))), (double)(2.0D));
      java.lang.String recoveredValue4 = "zoom-in";
      javax.swing.KeyStroke[] recoveredValue5 = new javax.swing.KeyStroke[3];
      javax.swing.KeyStroke recoveredValue6 = javax.swing.KeyStroke.getKeyStroke((char)((char)(43)));
      ((java.lang.Object[])(recoveredValue5))[0] = recoveredValue6;
      java.awt.Toolkit recoveredValue7 = java.awt.Toolkit.getDefaultToolkit();
      int recoveredValue8 = ((java.awt.Toolkit)(recoveredValue7)).getMenuShortcutKeyMask();
      javax.swing.KeyStroke recoveredValue9 = javax.swing.KeyStroke.getKeyStroke((int)(521), (int)(recoveredValue8));
      ((java.lang.Object[])(recoveredValue5))[1] = recoveredValue9;
      java.awt.Toolkit recoveredValue10 = java.awt.Toolkit.getDefaultToolkit();
      int recoveredValue11 = ((java.awt.Toolkit)(recoveredValue10)).getMenuShortcutKeyMask();
      javax.swing.KeyStroke recoveredValue12 = javax.swing.KeyStroke.getKeyStroke((int)(107), (int)(recoveredValue11));
      ((java.lang.Object[])(recoveredValue5))[2] = recoveredValue12;
      this.spr_u25CD__u2120_((javax.swing.Action)(recoveredValue3), (java.lang.String)(recoveredValue4), (javax.swing.KeyStroke[])(recoveredValue5));
      com.spire.presentation.packages.sprbiea recoveredValue16 = new com.spire.presentation.packages.sprbiea((com.spire.presentation.packages.sprglea)(this), (java.lang.String)((com.spire.presentation.packages.sprjan.spr_u2156__u201C_((java.lang.String)(("X\u0014m\u0016\"\u0014w\u000f"))))), (double)(0.5D));
      java.lang.String recoveredValue17 = "zoom-out";
      javax.swing.KeyStroke[] recoveredValue18 = new javax.swing.KeyStroke[3];
      javax.swing.KeyStroke recoveredValue19 = javax.swing.KeyStroke.getKeyStroke((char)((char)(45)));
      ((java.lang.Object[])(recoveredValue18))[0] = recoveredValue19;
      java.awt.Toolkit recoveredValue20 = java.awt.Toolkit.getDefaultToolkit();
      int recoveredValue21 = ((java.awt.Toolkit)(recoveredValue20)).getMenuShortcutKeyMask();
      javax.swing.KeyStroke recoveredValue22 = javax.swing.KeyStroke.getKeyStroke((int)(45), (int)(recoveredValue21));
      ((java.lang.Object[])(recoveredValue18))[1] = recoveredValue22;
      java.awt.Toolkit recoveredValue23 = java.awt.Toolkit.getDefaultToolkit();
      int recoveredValue24 = ((java.awt.Toolkit)(recoveredValue23)).getMenuShortcutKeyMask();
      javax.swing.KeyStroke recoveredValue25 = javax.swing.KeyStroke.getKeyStroke((int)(109), (int)(recoveredValue24));
      ((java.lang.Object[])(recoveredValue18))[2] = recoveredValue25;
      this.spr_u25CD__u2120_((javax.swing.Action)(recoveredValue16), (java.lang.String)(recoveredValue17), (javax.swing.KeyStroke[])(recoveredValue18));
      com.spire.presentation.packages.sprbiea recoveredValue29 = new com.spire.presentation.packages.sprbiea((com.spire.presentation.packages.sprglea)(this), (java.lang.String)((com.spire.presentation.packages.sprhjea.spr_u2156__u201C_((java.lang.String)(("\u001b\u0001.\u0003a\u000f\"\u001a4\u000f-"))))));
      java.lang.String recoveredValue30 = "zoom-actual";
      javax.swing.KeyStroke[] recoveredValue31 = new javax.swing.KeyStroke[2];
      javax.swing.KeyStroke recoveredValue32 = javax.swing.KeyStroke.getKeyStroke((char)((char)(48)));
      ((java.lang.Object[])(recoveredValue31))[0] = recoveredValue32;
      java.awt.Toolkit recoveredValue33 = java.awt.Toolkit.getDefaultToolkit();
      int recoveredValue34 = ((java.awt.Toolkit)(recoveredValue33)).getMenuShortcutKeyMask();
      javax.swing.KeyStroke recoveredValue35 = javax.swing.KeyStroke.getKeyStroke((int)(48), (int)(recoveredValue34));
      ((java.lang.Object[])(recoveredValue31))[1] = recoveredValue35;
      this.spr_u25CD__u2120_((javax.swing.Action)(recoveredValue29), (java.lang.String)(recoveredValue30), (javax.swing.KeyStroke[])(recoveredValue31));
      com.spire.presentation.packages.spralea recoveredValue39 = new com.spire.presentation.packages.spralea((com.spire.presentation.packages.sprglea)(this), (java.lang.String)((com.spire.presentation.packages.sprjan.spr_u2156__u201C_((java.lang.String)(("X\u0014m\u0016\"\u001dk\u000f"))))));
      java.lang.String recoveredValue40 = "zoom-fit";
      javax.swing.KeyStroke[] recoveredValue41 = new javax.swing.KeyStroke[2];
      javax.swing.KeyStroke recoveredValue42 = javax.swing.KeyStroke.getKeyStroke((char)((char)(57)));
      ((java.lang.Object[])(recoveredValue41))[0] = recoveredValue42;
      java.awt.Toolkit recoveredValue43 = java.awt.Toolkit.getDefaultToolkit();
      int recoveredValue44 = ((java.awt.Toolkit)(recoveredValue43)).getMenuShortcutKeyMask();
      javax.swing.KeyStroke recoveredValue45 = javax.swing.KeyStroke.getKeyStroke((int)(57), (int)(recoveredValue44));
      ((java.lang.Object[])(recoveredValue41))[1] = recoveredValue45;
      this.spr_u25CD__u2120_((javax.swing.Action)(recoveredValue39), (java.lang.String)(recoveredValue40), (javax.swing.KeyStroke[])(recoveredValue41));
      javax.swing.Action recoveredValue46 = javax.swing.TransferHandler.getCopyAction();
      javax.swing.Action recoveredValue47 = javax.swing.TransferHandler.getCopyAction();
      java.lang.String recoveredValue48 = "Name";
      java.lang.Object recoveredValue49 = ((javax.swing.Action)(recoveredValue47)).getValue((java.lang.String)(recoveredValue48));
      java.lang.String recoveredValue50 = (java.lang.String)((java.lang.Object)(recoveredValue49));
      javax.swing.KeyStroke[] recoveredValue51 = new javax.swing.KeyStroke[1];
      java.awt.Toolkit recoveredValue52 = java.awt.Toolkit.getDefaultToolkit();
      int recoveredValue53 = ((java.awt.Toolkit)(recoveredValue52)).getMenuShortcutKeyMask();
      javax.swing.KeyStroke recoveredValue54 = javax.swing.KeyStroke.getKeyStroke((int)(67), (int)(recoveredValue53));
      ((java.lang.Object[])(recoveredValue51))[0] = recoveredValue54;
      this.spr_u25CD__u2120_((javax.swing.Action)(recoveredValue46), (java.lang.String)(recoveredValue50), (javax.swing.KeyStroke[])(recoveredValue51));
      javax.swing.Action recoveredValue55 = javax.swing.TransferHandler.getPasteAction();
      javax.swing.Action recoveredValue56 = javax.swing.TransferHandler.getPasteAction();
      java.lang.String recoveredValue57 = "Name";
      java.lang.Object recoveredValue58 = ((javax.swing.Action)(recoveredValue56)).getValue((java.lang.String)(recoveredValue57));
      java.lang.String recoveredValue59 = (java.lang.String)((java.lang.Object)(recoveredValue58));
      javax.swing.KeyStroke[] recoveredValue60 = new javax.swing.KeyStroke[1];
      java.awt.Toolkit recoveredValue61 = java.awt.Toolkit.getDefaultToolkit();
      int recoveredValue62 = ((java.awt.Toolkit)(recoveredValue61)).getMenuShortcutKeyMask();
      javax.swing.KeyStroke recoveredValue63 = javax.swing.KeyStroke.getKeyStroke((int)(86), (int)(recoveredValue62));
      ((java.lang.Object[])(recoveredValue60))[0] = recoveredValue63;
      this.spr_u25CD__u2120_((javax.swing.Action)(recoveredValue55), (java.lang.String)(recoveredValue59), (javax.swing.KeyStroke[])(recoveredValue60));
      return;
   }

   private void spr_u25CD__u2120_(javax.swing.Action arg0, java.lang.String arg1, javax.swing.KeyStroke... arg2) {
      javax.swing.KeyStroke[] recoveredValue0 = arg2;
      int recoveredValue1 = arg2.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue2) {
            javax.swing.ActionMap recoveredValue7 = ((com.spire.presentation.packages.sprglea)(this)).getActionMap();
            ((javax.swing.ActionMap)(recoveredValue7)).put((java.lang.Object)(arg1), (javax.swing.Action)(arg0));
            return;
         } else {
            javax.swing.KeyStroke recoveredValue8 = recoveredValue0[recoveredValue4];
            javax.swing.KeyStroke recoveredValue9 = recoveredValue8;
            javax.swing.InputMap recoveredValue10 = ((com.spire.presentation.packages.sprglea)(this)).getInputMap((int)(2));
            int recoveredValue11 = recoveredValue4 + (1);
            ((javax.swing.InputMap)(recoveredValue10)).put((javax.swing.KeyStroke)(recoveredValue9), (java.lang.Object)(arg1));
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (int)(recoveredValue11);
            recoveredValue4 = recoveredValue12;
            recoveredValue5 = recoveredValue13;
            continue looprecoveredValue6;
         }
      }
   }


   

   private static java.awt.Paint spr_u224B__uFEFF__u2014__uFEFF__u2014_() {
      java.awt.GraphicsEnvironment recoveredValue0 = java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment();
      java.awt.GraphicsDevice recoveredValue1 = ((java.awt.GraphicsEnvironment)(recoveredValue0)).getDefaultScreenDevice();
      java.awt.GraphicsConfiguration recoveredValue2 = ((java.awt.GraphicsDevice)(recoveredValue1)).getDefaultConfiguration();
      java.awt.image.BufferedImage recoveredValue3 = ((java.awt.GraphicsConfiguration)(recoveredValue2)).createCompatibleImage((int)(20), (int)(20));
      java.awt.image.BufferedImage recoveredValue4 = recoveredValue3;
      java.awt.Graphics2D recoveredValue5 = ((java.awt.image.BufferedImage)(recoveredValue3)).createGraphics();
      java.awt.Graphics2D recoveredValue6 = recoveredValue5;
      tryExitrecoveredValue7: {
try {
         java.awt.Color recoveredValue8 = java.awt.Color.LIGHT_GRAY;
         ((java.awt.Graphics2D)(recoveredValue6)).setColor((java.awt.Color)(recoveredValue8));
         int recoveredValue9 = ((java.awt.image.BufferedImage)(recoveredValue4)).getWidth();
         int recoveredValue10 = ((java.awt.image.BufferedImage)(recoveredValue4)).getHeight();
         ((java.awt.Graphics2D)(recoveredValue6)).fillRect((int)(0), (int)(0), (int)(recoveredValue9), (int)(recoveredValue10));
         java.awt.Color recoveredValue11 = java.awt.Color.GRAY;
         ((java.awt.Graphics2D)(recoveredValue6)).setColor((java.awt.Color)(recoveredValue11));
         int recoveredValue12 = ((java.awt.image.BufferedImage)(recoveredValue4)).getWidth();
         int recoveredValue13 = (recoveredValue12 / 2);
         int recoveredValue14 = ((java.awt.image.BufferedImage)(recoveredValue4)).getHeight();
         int recoveredValue15 = (recoveredValue14 / 2);
         ((java.awt.Graphics2D)(recoveredValue6)).fillRect((int)(0), (int)(0), (int)(recoveredValue13), (int)(recoveredValue15));
         int recoveredValue16 = ((java.awt.image.BufferedImage)(recoveredValue4)).getWidth();
         int recoveredValue17 = (recoveredValue16 / 2);
         int recoveredValue18 = ((java.awt.image.BufferedImage)(recoveredValue4)).getHeight();
         int recoveredValue19 = (recoveredValue18 / 2);
         int recoveredValue20 = ((java.awt.image.BufferedImage)(recoveredValue4)).getWidth();
         int recoveredValue21 = (recoveredValue20 / 2);
         int recoveredValue22 = ((java.awt.image.BufferedImage)(recoveredValue4)).getHeight();
         int recoveredValue23 = (recoveredValue22 / 2);
         ((java.awt.Graphics2D)(recoveredValue6)).fillRect((int)(recoveredValue17), (int)(recoveredValue19), (int)(recoveredValue21), (int)(recoveredValue23));
         
         break tryExitrecoveredValue7;
      } catch (java.lang.Throwable recoveredValue25) {
         ((java.awt.Graphics2D)(recoveredValue6)).dispose();
         throw recoveredValue25;
      }
      }
      ((java.awt.Graphics2D)(recoveredValue6)).dispose();
      java.awt.TexturePaint recoveredValue31 = new java.awt.TexturePaint((java.awt.image.BufferedImage)(recoveredValue4), (java.awt.geom.Rectangle2D)((new java.awt.Rectangle((int)((((java.awt.image.BufferedImage)(recoveredValue4)).getWidth())), (int)((((java.awt.image.BufferedImage)(recoveredValue4)).getHeight()))))));
      return (java.awt.Paint)(recoveredValue31);
   }


   public sprglea(java.awt.image.BufferedImage arg0) {
      com.spire.presentation.packages.sprhfea recoveredValue1 = new com.spire.presentation.packages.sprhfea((java.awt.image.BufferedImage)(arg0));
      super((javax.swing.Icon)(recoveredValue1));
      ((com.spire.presentation.packages.sprglea)(this)).setOpaque((boolean)(((0 & 1) != 0)));
      java.awt.Cursor recoveredValue2 = java.awt.Cursor.getPredefinedCursor((int)(1));
      ((com.spire.presentation.packages.sprglea)(this)).setCursor((java.awt.Cursor)(recoveredValue2));
      this.spr_u2031_ = arg0;
      java.awt.Paint recoveredValue3 = com.spire.presentation.packages.sprglea.spr_u224B__uFEFF__u2014__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue3;
      java.awt.Color recoveredValue4 = com.spire.presentation.packages.sprglea.spr_u2046__uFEFF__u2014__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0));
      this.spr_u203C_ = recoveredValue4;
      java.awt.Color recoveredValue5 = ((com.spire.presentation.packages.sprglea)(this)).spr_u203C_;
      if (recoveredValue5 == null) {
         java.awt.Paint recoveredValue6 = ((com.spire.presentation.packages.sprglea)(this)).spr_u2020_;
         this.spr_u201C_ = recoveredValue6;
         this.spr_u21C7__uFEFF__u2014__uFEFF__u2014_();
         javax.swing.JPopupMenu recoveredValue7 = this.spr_u322D__u20DF__u2120_();
         ((com.spire.presentation.packages.sprglea)(this)).setComponentPopupMenu((javax.swing.JPopupMenu)(recoveredValue7));
         com.spire.presentation.packages.sprfnea recoveredValue9 = new com.spire.presentation.packages.sprfnea((com.spire.presentation.packages.sprglea)(this));
         ((com.spire.presentation.packages.sprglea)(this)).addMouseListener((java.awt.event.MouseListener)(recoveredValue9));
         com.spire.presentation.packages.sprwfea recoveredValue11 = new com.spire.presentation.packages.sprwfea((com.spire.presentation.packages.sprglea)(this));
         ((com.spire.presentation.packages.sprglea)(this)).setTransferHandler((javax.swing.TransferHandler)(recoveredValue11));
         return;
      } else {
         java.awt.Color recoveredValue12 = ((com.spire.presentation.packages.sprglea)(this)).spr_u203C_;
         this.spr_u201C_ = recoveredValue12;
         this.spr_u21C7__uFEFF__u2014__uFEFF__u2014_();
         javax.swing.JPopupMenu recoveredValue13 = this.spr_u322D__u20DF__u2120_();
         ((com.spire.presentation.packages.sprglea)(this)).setComponentPopupMenu((javax.swing.JPopupMenu)(recoveredValue13));
         com.spire.presentation.packages.sprfnea recoveredValue15 = new com.spire.presentation.packages.sprfnea((com.spire.presentation.packages.sprglea)(this));
         ((com.spire.presentation.packages.sprglea)(this)).addMouseListener((java.awt.event.MouseListener)(recoveredValue15));
         com.spire.presentation.packages.sprwfea recoveredValue17 = new com.spire.presentation.packages.sprwfea((com.spire.presentation.packages.sprglea)(this));
         ((com.spire.presentation.packages.sprglea)(this)).setTransferHandler((javax.swing.TransferHandler)(recoveredValue17));
         return;
      }
   }

   private javax.swing.JPopupMenu spr_u322D__u20DF__u2120_() {
      javax.swing.JPopupMenu recoveredValue1 = new javax.swing.JPopupMenu();
      javax.swing.JPopupMenu recoveredValue2 = recoveredValue1;
      javax.swing.ActionMap recoveredValue3 = ((com.spire.presentation.packages.sprglea)(this)).getActionMap();
      java.lang.String recoveredValue4 = "zoom-fit";
      javax.swing.Action recoveredValue5 = ((javax.swing.ActionMap)(recoveredValue3)).get((java.lang.Object)(recoveredValue4));
      javax.swing.JMenuItem recoveredValue6 = ((javax.swing.JPopupMenu)(recoveredValue1)).add((javax.swing.Action)(recoveredValue5));
      javax.swing.ActionMap recoveredValue7 = ((com.spire.presentation.packages.sprglea)(this)).getActionMap();
      java.lang.String recoveredValue8 = "zoom-actual";
      javax.swing.Action recoveredValue9 = ((javax.swing.ActionMap)(recoveredValue7)).get((java.lang.Object)(recoveredValue8));
      javax.swing.JMenuItem recoveredValue10 = ((javax.swing.JPopupMenu)(recoveredValue2)).add((javax.swing.Action)(recoveredValue9));
      javax.swing.ActionMap recoveredValue11 = ((com.spire.presentation.packages.sprglea)(this)).getActionMap();
      java.lang.String recoveredValue12 = "zoom-in";
      javax.swing.Action recoveredValue13 = ((javax.swing.ActionMap)(recoveredValue11)).get((java.lang.Object)(recoveredValue12));
      javax.swing.JMenuItem recoveredValue14 = ((javax.swing.JPopupMenu)(recoveredValue2)).add((javax.swing.Action)(recoveredValue13));
      javax.swing.ActionMap recoveredValue15 = ((com.spire.presentation.packages.sprglea)(this)).getActionMap();
      java.lang.String recoveredValue16 = "zoom-out";
      javax.swing.Action recoveredValue17 = ((javax.swing.ActionMap)(recoveredValue15)).get((java.lang.Object)(recoveredValue16));
      javax.swing.JMenuItem recoveredValue18 = ((javax.swing.JPopupMenu)(recoveredValue2)).add((javax.swing.Action)(recoveredValue17));
      ((javax.swing.JPopupMenu)(recoveredValue2)).addSeparator();
      javax.swing.ButtonGroup recoveredValue20 = new javax.swing.ButtonGroup();
      javax.swing.ButtonGroup recoveredValue21 = recoveredValue20;
      javax.swing.JMenu recoveredValue25 = new javax.swing.JMenu((java.lang.String)((com.spire.presentation.packages.sprhjea.spr_u2156__u201C_((java.lang.String)((", \r*\t3\u00014\u0000%"))))));
      javax.swing.JMenu recoveredValue26 = recoveredValue25;
      javax.swing.JMenuItem recoveredValue27 = ((javax.swing.JPopupMenu)(recoveredValue2)).add((javax.swing.JMenuItem)(recoveredValue25));
      com.spire.presentation.packages.sprpcea recoveredValue32 = new com.spire.presentation.packages.sprpcea((com.spire.presentation.packages.sprglea)(this), (java.lang.String)((com.spire.presentation.packages.sprjan.spr_u2156__u201C_((java.lang.String)(("8j\u001ea\u0010g\tg\u001f"))))), (java.awt.Paint)((((com.spire.presentation.packages.sprglea)(this)).spr_u2020_)));
      com.spire.presentation.packages.sprpcea recoveredValue33 = recoveredValue32;
      java.lang.String recoveredValue34 = "=6\u0007/\t\u0012\u000b-\u000b\"\u001a$\n\n\u000b8";
      java.lang.String recoveredValue35 = com.spire.presentation.packages.sprhjea.spr_u2156__u201C_((java.lang.String)(recoveredValue34));
      java.awt.Paint recoveredValue36 = ((com.spire.presentation.packages.sprglea)(this)).spr_u201C_;
      java.awt.Paint recoveredValue37 = ((com.spire.presentation.packages.sprglea)(this)).spr_u2020_;
      int recoveredValue41;
      joinrecoveredValue38: {
if (((java.lang.Object)(recoveredValue36)) != ((java.lang.Object)(recoveredValue37))) {
         recoveredValue41 = (int)(0);
         break joinrecoveredValue38;
      } else {
         recoveredValue41 = (int)(1);
         break joinrecoveredValue38;
      }
      }
      java.lang.Boolean recoveredValue42 = java.lang.Boolean.valueOf((boolean)(((recoveredValue41 & 1) != 0)));
      ((com.spire.presentation.packages.sprpcea)(recoveredValue33)).putValue((java.lang.String)(recoveredValue35), (java.lang.Object)(recoveredValue42));
      this.spr_u2551__u2120_((javax.swing.Action)(recoveredValue33), (javax.swing.JMenu)(recoveredValue26), (javax.swing.ButtonGroup)(recoveredValue21));
      ((javax.swing.JMenu)(recoveredValue26)).addSeparator();
      com.spire.presentation.packages.sprpcea recoveredValue47 = new com.spire.presentation.packages.sprpcea((com.spire.presentation.packages.sprglea)(this), (java.lang.String)((com.spire.presentation.packages.sprjan.spr_u2156__u201C_((java.lang.String)((",j\u0012v\u001e"))))), (java.awt.Paint)((java.awt.Color.WHITE)));
      this.spr_u2551__u2120_((javax.swing.Action)(recoveredValue47), (javax.swing.JMenu)(recoveredValue26), (javax.swing.ButtonGroup)(recoveredValue21));
      com.spire.presentation.packages.sprpcea recoveredValue52 = new com.spire.presentation.packages.sprpcea((com.spire.presentation.packages.sprglea)(this), (java.lang.String)((com.spire.presentation.packages.sprhjea.spr_u2156__u201C_((java.lang.String)(("\r\u0007&\u00065"))))), (java.awt.Paint)((java.awt.Color.LIGHT_GRAY)));
      this.spr_u2551__u2120_((javax.swing.Action)(recoveredValue52), (javax.swing.JMenu)(recoveredValue26), (javax.swing.ButtonGroup)(recoveredValue21));
      com.spire.presentation.packages.sprpcea recoveredValue57 = new com.spire.presentation.packages.sprpcea((com.spire.presentation.packages.sprglea)(this), (java.lang.String)((com.spire.presentation.packages.sprjan.spr_u2156__u201C_((java.lang.String)(("E\tc\u0002"))))), (java.awt.Paint)((java.awt.Color.GRAY)));
      this.spr_u2551__u2120_((javax.swing.Action)(recoveredValue57), (javax.swing.JMenu)(recoveredValue26), (javax.swing.ButtonGroup)(recoveredValue21));
      com.spire.presentation.packages.sprpcea recoveredValue62 = new com.spire.presentation.packages.sprpcea((com.spire.presentation.packages.sprglea)(this), (java.lang.String)((com.spire.presentation.packages.sprhjea.spr_u2156__u201C_((java.lang.String)(("* \u001c*"))))), (java.awt.Paint)((java.awt.Color.DARK_GRAY)));
      this.spr_u2551__u2120_((javax.swing.Action)(recoveredValue62), (javax.swing.JMenu)(recoveredValue26), (javax.swing.ButtonGroup)(recoveredValue21));
      com.spire.presentation.packages.sprpcea recoveredValue67 = new com.spire.presentation.packages.sprpcea((com.spire.presentation.packages.sprglea)(this), (java.lang.String)((com.spire.presentation.packages.sprjan.spr_u2156__u201C_((java.lang.String)(("9n\u001aa\u0010"))))), (java.awt.Paint)((java.awt.Color.BLACK)));
      this.spr_u2551__u2120_((javax.swing.Action)(recoveredValue67), (javax.swing.JMenu)(recoveredValue26), (javax.swing.ButtonGroup)(recoveredValue21));
      ((javax.swing.JMenu)(recoveredValue26)).addSeparator();
      java.lang.String recoveredValue69;
      java.lang.String recoveredValue70;
      java.awt.Color recoveredValue71;
      java.awt.Color recoveredValue78;
      com.spire.presentation.packages.sprscea recoveredValue79 = new com.spire.presentation.packages.sprscea((switch (0) { default -> {
         recoveredValue69 = "\u0002\u0006.\u00012\u000bo@o";
         recoveredValue70 = com.spire.presentation.packages.sprhjea.spr_u2156__u201C_((java.lang.String)(recoveredValue69));
         recoveredValue71 = ((com.spire.presentation.packages.sprglea)(this)).spr_u203C_;
         joinrecoveredValue72: {
if (recoveredValue71 == null) {
         java.awt.Color recoveredValue74 = new java.awt.Color((int)(16737792));
         recoveredValue78 = (java.awt.Color)(recoveredValue74);
         break joinrecoveredValue72;
      } else {
         java.awt.Color recoveredValue76 = ((com.spire.presentation.packages.sprglea)(this)).spr_u203C_;
         recoveredValue78 = (java.awt.Color)(recoveredValue76);
         break joinrecoveredValue72;
      }
      }
         yield (com.spire.presentation.packages.sprglea)(this);
      } }), (java.lang.String)(recoveredValue70), (java.awt.Color)(recoveredValue78));
      com.spire.presentation.packages.sprscea recoveredValue80 = recoveredValue79;
      java.lang.String recoveredValue81 = "Q\fk\u0015e(g\u0017g\u0018v\u001ef0g\u0002";
      java.lang.String recoveredValue82 = com.spire.presentation.packages.sprjan.spr_u2156__u201C_((java.lang.String)(recoveredValue81));
      java.awt.Paint recoveredValue83 = ((com.spire.presentation.packages.sprglea)(this)).spr_u201C_;
      java.awt.Color recoveredValue84 = ((com.spire.presentation.packages.sprglea)(this)).spr_u203C_;
      int recoveredValue88;
      joinrecoveredValue85: {
if (((java.lang.Object)(recoveredValue83)) != ((java.lang.Object)(recoveredValue84))) {
         recoveredValue88 = (int)(0);
         break joinrecoveredValue85;
      } else {
         recoveredValue88 = (int)(1);
         break joinrecoveredValue85;
      }
      }
      java.lang.Boolean recoveredValue89 = java.lang.Boolean.valueOf((boolean)(((recoveredValue88 & 1) != 0)));
      ((com.spire.presentation.packages.sprscea)(recoveredValue79)).putValue((java.lang.String)(recoveredValue82), (java.lang.Object)(recoveredValue89));
      this.spr_u2551__u2120_((javax.swing.Action)(recoveredValue80), (javax.swing.JMenu)(recoveredValue26), (javax.swing.ButtonGroup)(recoveredValue21));
      return (javax.swing.JPopupMenu)(recoveredValue2);
   }

   private void spr_u2551__u2120_(javax.swing.Action arg0, javax.swing.JMenu arg1, javax.swing.ButtonGroup arg2) {
      javax.swing.JCheckBoxMenuItem recoveredValue1 = new javax.swing.JCheckBoxMenuItem((javax.swing.Action)(arg0));
      javax.swing.JCheckBoxMenuItem recoveredValue2 = recoveredValue1;
      ((javax.swing.ButtonGroup)(arg2)).add((javax.swing.AbstractButton)(recoveredValue2));
      javax.swing.JMenuItem recoveredValue3 = ((javax.swing.JMenu)(arg1)).add((javax.swing.JMenuItem)(recoveredValue2));
      return;
   }
}
