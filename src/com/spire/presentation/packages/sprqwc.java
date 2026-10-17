package com.spire.presentation.packages;

import java.util.Vector;

public class sprqwc {
   private final short spr_u203C_;
   private final byte[] spr_u201D_;
   private Vector spr_u2031_ = new Vector();

   public void spr_u2153__uFE34_/* $VF was: spr⅓︴ */(short i, int j, byte[] abyte, int k, int l, int i1) {
      int j1 = l + i1;
      if (this.spr_u203C_ == i && this.spr_u201D_.length == j && j1 <= j) {
         if (i1 == 0) {
            if (l == 0 && !this.spr_u2031_.isEmpty() && ((sprfvc)this.spr_u2031_.firstElement()).spr_u2503__uFE34_/* $VF was: spr┃︴ */() == 0) {
               this.spr_u2031_.removeElementAt(0);
            }
         } else {
            int k1;
            for (int k2 = k1 = 0; k2 < this.spr_u2031_.size(); k2 = ++k1) {
               sprfvc sprfvc;
               if ((sprfvc = (sprfvc)this.spr_u2031_.elementAt(k1)).spr_u215D__uFE34_/* $VF was: spr⅝︴ */() >= j1) {
                  return;
               }

               if (sprfvc.spr_u2503__uFE34_/* $VF was: spr┃︴ */() > l) {
                  int l1 = Math.max(sprfvc.spr_u215D__uFE34_/* $VF was: spr⅝︴ */(), l);
                  int i2;
                  int j2 = (i2 = Math.min(sprfvc.spr_u2503__uFE34_/* $VF was: spr┃︴ */(), j1)) - l1;
                  System.arraycopy(abyte, k + l1 - l, this.spr_u201D_, l1, j2);
                  if (l1 == sprfvc.spr_u215D__uFE34_/* $VF was: spr⅝︴ */()) {
                     if (i2 == sprfvc.spr_u2503__uFE34_/* $VF was: spr┃︴ */()) {
                        this.spr_u2031_.removeElementAt(k1);
                        k1--;
                     } else {
                        sprfvc.spr_u2530__uFE34_/* $VF was: spr┰︴ */(i2);
                     }
                  } else if (i2 == sprfvc.spr_u2503__uFE34_/* $VF was: spr┃︴ */()) {
                     sprfvc.spr_u2519__uFE3B_/* $VF was: spr┙︻ */(l1);
                  } else {
                     this.spr_u2031_.insertElementAt(new sprfvc(i2, sprfvc.spr_u2503__uFE34_/* $VF was: spr┃︴ */()), ++k1);
                     sprfvc.spr_u2519__uFE3B_/* $VF was: spr┙︻ */(l1);
                  }
               }
            }
         }
      }
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.removeAllElements();
      this.spr_u2031_.addElement(new sprfvc(0, this.spr_u201D_.length));
   }

   public byte[] spr_u2507__uFE3B_/* $VF was: spr┇︻ */() {
      return this.spr_u2031_.isEmpty() ? this.spr_u201D_ : null;
   }

   public sprqwc(short i, int j) {
      this.spr_u203C_ = (short)i;
      byte[] abyte = new byte[j];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2031_.addElement(new sprfvc(0, j));
   }

   public short spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u203C_;
   }
}
