package com.spire.presentation.packages;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Serializable;
import java.io.StreamTokenizer;
import java.util.Vector;

public final class sprjfga implements Cloneable, Serializable {
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final double[][] spr_u2031_;

   public sprjfga spr_u2155__u2046__uFEFF__u2014_/* $VF was: spr⅕⁆﻿— */(sprjfga sprjfga) {
      this.spr_u2591__u2046__uFEFF__u2014_/* $VF was: spr░⁆﻿— */(sprjfga);
      sprjfga sprjfgax;
      double[][] adouble = (sprjfgax = new sprjfga(this.spr_u201D_, this.spr_u203C_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble1 = adouble[i];
            double[] adouble2 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble2[j] - sprjfga.spr_u2031_[i][j];
            j++;
            adouble1[i1] = d0;
         }
      }

      return sprjfgax;
   }

   public void spr_u2046__u2046__uFEFF__u2014_/* $VF was: spr⁆⁆﻿— */(int i, int j, int[] aint, sprjfga sprjfga) {
      try {
         int l;
         for (int k = i; k <= j; k++) {
            for (int i1 = l = 0; i1 < aint.length; i1 = l) {
               double[] adouble = this.spr_u2031_[k];
               int j1 = aint[l];
               double d0 = sprjfga.spr_u21AE__u2013_/* $VF was: spr↮– */(k - i, l);
               l++;
               adouble[j1] = d0;
            }
         }
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new ArrayIndexOutOfBoundsException(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b+*3)*:70~!0,7+;;"));
      }
   }

   public sprjfga spr_u2553__u2020__uFEFF__u2014_/* $VF was: spr╓†﻿— */(sprjfga sprjfga) {
      this.spr_u2591__u2046__uFEFF__u2014_/* $VF was: spr░⁆﻿— */(sprjfga);
      sprjfga sprjfgax;
      double[][] adouble = (sprjfgax = new sprjfga(this.spr_u201D_, this.spr_u203C_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble1 = adouble[i];
            double[] adouble2 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble2[j] / sprjfga.spr_u2031_[i][j];
            j++;
            adouble1[i1] = d0;
         }
      }

      return sprjfgax;
   }

   public double[] spr_u258D__u2020__uFEFF__u2014_/* $VF was: spr▍†﻿— */() {
      double[] adouble1 = new double[this.spr_u201D_ * this.spr_u203C_];
      boolean flag = true;
      double[] adouble = adouble1;

      int i;
      int j;
      for (int k = i = 0; k < this.spr_u201D_; k = ++i) {
         for (int l = j = 0; l < this.spr_u203C_; l = j) {
            int i1 = i + j * this.spr_u201D_;
            double d0 = this.spr_u2031_[i][j];
            j++;
            adouble[i1] = d0;
         }
      }

      return adouble;
   }

   public static sprjfga spr_u2528__u2046__uFEFF__u2014_/* $VF was: spr┨⁆﻿— */(BufferedReader bufferedreader) throws IOException {
      StreamTokenizer streamtokenizer = new StreamTokenizer(bufferedreader);
      StreamTokenizer streamtokenizer1 = streamtokenizer;
      streamtokenizer.resetSyntax();
      streamtokenizer.wordChars(0, 255);
      streamtokenizer.whitespaceChars(0, 32);
      streamtokenizer.eolIsSignificant(true);
      Vector vector = new Vector();

      while (streamtokenizer1.nextToken() == 10) {
         streamtokenizer1 = streamtokenizer;
      }

      if (streamtokenizer.ttype == -1) {
         throw new IOException(sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("/m\u001f{\nf\u0019w\u001fgZF5EZl\u0014#\u0017b\u000eq\u0013{Zq\u001fb\u001e-"));
      }

      do {
         vector.addElement(Double.valueOf(streamtokenizer.sval));
      } while (streamtokenizer.nextToken() == -3);

      int i;
      double[] adouble2 = new double[i = vector.size()];
      boolean flag = true;
      double[] adouble = adouble2;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int i1 = j;
         double d0 = (Double)vector.elementAt(j);
         j++;
         adouble[i1] = d0;
      }

      vector.removeAllElements();
      vector.addElement(adouble);

      label36:
      while (streamtokenizer.nextToken() == -3) {
         double[] adouble4 = new double[i];
         boolean flag1 = true;
         adouble = adouble4;
         vector.addElement(adouble4);
         j = 0;

         while (j < i) {
            int l = j;
            Double d1 = Double.valueOf(streamtokenizer.sval);
            j++;
            adouble[l] = d1;
            if (streamtokenizer.nextToken() != -3) {
               if (j < i) {
                  throw new IOException(
                     new StringBuilder()
                        .insert(0, sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f')h"))
                        .append(vector.size())
                        .append(sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zj\t#\u000el\u0015#\tk\u0015q\u000e-"))
                        .toString()
                  );
               }
               continue label36;
            }
         }

         throw new IOException(
            new StringBuilder()
               .insert(0, sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f')h"))
               .append(vector.size())
               .append(sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0013pZw\u0015lZo\u0015m\u001d-"))
               .toString()
         );
      }

      double[][] adouble3 = new double[vector.size()][];
      flag = true;
      double[][] adouble1 = adouble3;
      vector.copyInto(adouble1);
      return new sprjfga(adouble1);
   }

   public int spr_u2517__u2046__uFEFF__u2014_/* $VF was: spr┗⁆﻿— */() {
      return this.spr_u203C_;
   }

   public double spr_u21AE__u2013_/* $VF was: spr↮– */(int i, int j) {
      return this.spr_u2031_[i][j];
   }

   public void spr_u2539__u2046__uFEFF__u2014_/* $VF was: spr┹⁆﻿— */(int i, int j, int k, int l, sprjfga sprjfga) {
      try {
         int j1;
         for (int i1 = i; i1 <= j; i1++) {
            for (int k1 = j1 = k; k1 <= l; k1 = j1) {
               double[] adouble = this.spr_u2031_[i1];
               int i2 = i1 - i;
               int l1 = j1;
               double d0 = sprjfga.spr_u21AE__u2013_/* $VF was: spr↮– */(i2, j1 - k);
               j1++;
               adouble[l1] = d0;
            }
         }
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new ArrayIndexOutOfBoundsException(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b+*3)*:70~!0,7+;;"));
      }
   }

   public double spr_u2504__u2046__uFEFF__u2014_/* $VF was: spr┄⁆﻿— */() {
      double d0 = 0.0;

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            d0 = spradga.spr_u21A1__u2046__uFEFF__u2014_/* $VF was: spr↡⁆﻿— */(d0, this.spr_u2031_[i][j++]);
         }
      }

      return d0;
   }

   public sprjfga spr_u215B__u2046__uFEFF__u2014_/* $VF was: spr⅛⁆﻿— */(sprjfga sprjfga) {
      if (sprjfga.spr_u201D_ != this.spr_u203C_) {
         throw new IllegalArgumentException(
            sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0017N\u001bw\bj\u0002#\u0013m\u0014f\b#\u001ej\u0017f\u0014p\u0013l\u0014pZn\u000fp\u000e#\u001bd\bf\u001f-")
         );
      }

      sprjfga sprjfgax;
      double[][] adouble = (sprjfgax = new sprjfga(this.spr_u201D_, sprjfga.spr_u203C_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();
      double[] adouble3 = new double[this.spr_u203C_];
      boolean flag = true;
      double[] adouble1 = adouble3;

      int i;
      for (int l = i = 0; l < sprjfga.spr_u203C_; l = ++i) {
         int j;
         for (int i1 = j = 0; i1 < this.spr_u203C_; i1 = j) {
            int l1 = j;
            double d2 = sprjfga.spr_u2031_[j][i];
            j++;
            adouble1[l1] = d2;
         }

         for (int j1 = j = 0; j1 < this.spr_u201D_; j1 = j) {
            double[] adouble2 = this.spr_u2031_[j];
            double d0 = 0.0;

            int k;
            for (int k1 = k = 0; k1 < this.spr_u203C_; k1 = k) {
               double d1 = adouble2[k];
               double d3 = adouble1[k];
               k++;
               d0 += d1 * d3;
            }

            adouble3 = adouble[j];
            j++;
            adouble3[i] = d0;
         }
      }

      return sprjfgax;
   }

   public void spr_u2582__u2020__uFEFF__u2014_/* $VF was: spr▂†﻿— */(int[] aint, int i, int j, sprjfga sprjfga) {
      try {
         int l;
         for (int k = 0; k < aint.length; k++) {
            for (int i1 = l = i; i1 <= j; i1 = l) {
               double[] adouble = this.spr_u2031_[aint[k]];
               int j1 = l;
               double d0 = sprjfga.spr_u21AE__u2013_/* $VF was: spr↮– */(k, l - i);
               l++;
               adouble[j1] = d0;
            }
         }
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new ArrayIndexOutOfBoundsException(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b+*3)*:70~!0,7+;;"));
      }
   }

   public sprjfga spr_u3027__u2020__uFEFF__u2014_/* $VF was: spr〧†﻿— */(double d0) {
      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble = this.spr_u2031_[i];
            int i1 = j;
            double d1 = d0 * this.spr_u2031_[i][j];
            j++;
            adouble[i1] = d1;
         }
      }

      return this;
   }

   public sprjfga spr_u2592__u2020__uFEFF__u2014_/* $VF was: spr▒†﻿— */(int i, int j, int[] aint) {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(j - i + 1, aint.length)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      try {
         int l;
         for (int k = i; k <= j; k++) {
            for (int i1 = l = 0; i1 < aint.length; i1 = l) {
               double[] adouble1 = adouble[k - i];
               double[] adouble2 = this.spr_u2031_[k];
               int j1 = l;
               double d0 = adouble2[aint[l]];
               l++;
               adouble1[j1] = d0;
            }
         }

         return sprjfga;
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new ArrayIndexOutOfBoundsException(sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u000fa\u0017b\u000eq\u0013{Zj\u0014g\u0013`\u001fp"));
      }
   }

   public sprjfga spr_u2534__u2046__uFEFF__u2014_/* $VF was: spr┴⁆﻿— */() {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(this.spr_u203C_, this.spr_u201D_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble1 = adouble[j];
            double d0 = this.spr_u2031_[i][j];
            j++;
            adouble1[i] = d0;
         }
      }

      return sprjfga;
   }

   public sprjfga spr_u2243__u2046__uFEFF__u2014_/* $VF was: spr≃⁆﻿— */(double d0) {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(this.spr_u201D_, this.spr_u203C_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble1 = adouble[i];
            int i1 = j;
            double d1 = d0 * this.spr_u2031_[i][j];
            j++;
            adouble1[i1] = d1;
         }
      }

      return sprjfga;
   }

   public sprjfga spr_u233E__u2046__uFEFF__u2014_/* $VF was: spr⌾⁆﻿— */(sprjfga sprjfga) {
      int l = 0;
      this.spr_u2591__u2046__uFEFF__u2014_/* $VF was: spr░⁆﻿— */(sprjfga);

      int j;
      for (int i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble = this.spr_u2031_[i];
            double[] adouble1 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble1[j] - sprjfga.spr_u2031_[i][j];
            j++;
            adouble[i1] = d0;
         }
      }

      return this;
   }

   public sprjfga spr_u3004__u2020__uFEFF__u2014_/* $VF was: spr〄†﻿— */() {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(this.spr_u201D_, this.spr_u203C_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble1 = adouble[i];
            double[] adouble2 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = -adouble2[j];
            j++;
            adouble1[i1] = d0;
         }
      }

      return sprjfga;
   }

   public sprjfga spr_u257E__u2020__uFEFF__u2014_/* $VF was: spr╾†﻿— */(sprjfga sprjfga) {
      int l = 0;
      this.spr_u2591__u2046__uFEFF__u2014_/* $VF was: spr░⁆﻿— */(sprjfga);

      int j;
      for (int i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble = this.spr_u2031_[i];
            double[] adouble1 = sprjfga.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble1[j] / this.spr_u2031_[i][j];
            j++;
            adouble[i1] = d0;
         }
      }

      return this;
   }

   public double spr_u222B__u2046__uFEFF__u2014_/* $VF was: spr∫⁆﻿— */() {
      return new sprizfa(this).spr_u222B__u2046__uFEFF__u2014_/* $VF was: spr∫⁆﻿— */();
   }

   public int spr_u2328__u2046__uFEFF__u2014_/* $VF was: spr⌨⁆﻿— */() {
      return new sprizfa(this).spr_u2328__u2046__uFEFF__u2014_/* $VF was: spr⌨⁆﻿— */();
   }

   public static sprjfga spr_u2518__u2046__uFEFF__u2014_/* $VF was: spr┘⁆﻿— */(int i, int j) {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(i, j)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int k;
      int l;
      for (int j1 = k = 0; j1 < i; j1 = ++k) {
         for (int i1 = l = 0; i1 < j; i1 = ++l) {
            adouble[k][l] = k == l ? 1.0 : 0.0;
         }
      }

      return sprjfga;
   }

   public double spr_u2156__u2046__uFEFF__u2014_/* $VF was: spr⅖⁆﻿— */() {
      return new sprizfa(this).spr_u2156__u2046__uFEFF__u2014_/* $VF was: spr⅖⁆﻿— */();
   }

   public sprjfga spr_u222C__u2046__uFEFF__u2014_/* $VF was: spr∬⁆﻿— */(sprjfga sprjfga) {
      this.spr_u2591__u2046__uFEFF__u2014_/* $VF was: spr░⁆﻿— */(sprjfga);
      sprjfga sprjfgax;
      double[][] adouble = (sprjfgax = new sprjfga(this.spr_u201D_, this.spr_u203C_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble1 = adouble[i];
            double[] adouble2 = sprjfga.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble2[j] / this.spr_u2031_[i][j];
            j++;
            adouble1[i1] = d0;
         }
      }

      return sprjfgax;
   }

   public sprjfga(double[][] adouble) {
      this.spr_u201D_ = adouble.length;
      this.spr_u203C_ = adouble[0].length;

      int i;
      for (int j = i = 0; j < this.spr_u201D_; j = ++i) {
         if (adouble[i].length != this.spr_u203C_) {
            throw new IllegalArgumentException(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t2$~:1?-h3=-<~ ?>;h* ;h-)3-~$;&9<6f"));
         }
      }

      this.spr_u2031_ = adouble;
   }

   @Override
   public Object clone() {
      return this.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
   }

   public double[][] spr_u3004__u2046__uFEFF__u2014_/* $VF was: spr〄⁆﻿— */() {
      double[][] adouble = new double[this.spr_u201D_][this.spr_u203C_];

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble1 = adouble[i];
            double[] adouble2 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble2[j];
            j++;
            adouble1[i1] = d0;
         }
      }

      return adouble;
   }

   public sprjfga spr_u215A__u2020__uFEFF__u2014_/* $VF was: spr⅚†﻿— */(sprjfga sprjfga) {
      int l = 0;
      this.spr_u2591__u2046__uFEFF__u2014_/* $VF was: spr░⁆﻿— */(sprjfga);

      int j;
      for (int i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble = this.spr_u2031_[i];
            double[] adouble1 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble1[j] / sprjfga.spr_u2031_[i][j];
            j++;
            adouble[i1] = d0;
         }
      }

      return this;
   }

   public double[] spr_u322D__u20DF__u2046__uFEFF__u2014_/* $VF was: spr㈭⃟⁆﻿— */() {
      double[] adouble1 = new double[this.spr_u201D_ * this.spr_u203C_];
      boolean flag = true;
      double[] adouble = adouble1;

      int i;
      int j;
      for (int k = i = 0; k < this.spr_u201D_; k = ++i) {
         for (int l = j = 0; l < this.spr_u203C_; l = j) {
            int i1 = i * this.spr_u203C_ + j;
            double d0 = this.spr_u2031_[i][j];
            j++;
            adouble[i1] = d0;
         }
      }

      return adouble;
   }

   public sprjfga spr_u2532__u2046__uFEFF__u2014_/* $VF was: spr┲⁆﻿— */(sprjfga sprjfga) {
      int l = 0;
      this.spr_u2591__u2046__uFEFF__u2014_/* $VF was: spr░⁆﻿— */(sprjfga);

      int j;
      for (int i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble = this.spr_u2031_[i];
            double[] adouble1 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble1[j] * sprjfga.spr_u2031_[i][j];
            j++;
            adouble[i1] = d0;
         }
      }

      return this;
   }

   public double spr_u258C__u2046__uFEFF__u2014_/* $VF was: spr▌⁆﻿— */() {
      double d0 = 0.0;

      int i;
      for (int l = i = 0; l < this.spr_u203C_; l = i) {
         double d1 = 0.0;

         int j;
         for (int k = j = 0; k < this.spr_u201D_; k = j) {
            double d2 = this.spr_u2031_[j][i];
            j++;
            d1 += Math.abs(d2);
         }

         i++;
         d0 = Math.max(d0, d1);
      }

      return d0;
   }

   public int spr_u2520__u2046__uFEFF__u2014_/* $VF was: spr┠⁆﻿— */() {
      return this.spr_u201D_;
   }

   public static sprjfga spr_u2511__u2046__uFEFF__u2014_/* $VF was: spr┑⁆﻿— */(double[][] adouble) {
      int i = adouble.length;
      int j = adouble[0].length;
      sprjfga sprjfga;
      double[][] adouble1 = (sprjfga = new sprjfga(i, j)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int k;
      for (int j1 = k = 0; j1 < i; j1 = ++k) {
         if (adouble[k].length != j) {
            throw new IllegalArgumentException(
               sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0016oZq\u0015t\t#\u0017v\twZk\u001bu\u001f#\u000ek\u001f#\tb\u0017fZo\u001fm\u001dw\u0012-")
            );
         }

         int l;
         for (int i1 = l = 0; i1 < j; i1 = l) {
            double[] adouble2 = adouble1[k];
            double[] adouble3 = adouble[k];
            int k1 = l;
            double d0 = adouble3[l];
            l++;
            adouble2[k1] = d0;
         }
      }

      return sprjfga;
   }

   public sprjfga spr_u3020__u2020__uFEFF__u2014_/* $VF was: spr〠†﻿— */(sprjfga sprjfga) {
      int l = 0;
      this.spr_u2591__u2046__uFEFF__u2014_/* $VF was: spr░⁆﻿— */(sprjfga);

      int j;
      for (int i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble = this.spr_u2031_[i];
            double[] adouble1 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble1[j] + sprjfga.spr_u2031_[i][j];
            j++;
            adouble[i1] = d0;
         }
      }

      return this;
   }

   public sprjfga(int i, int j) {
      this.spr_u201D_ = i;
      this.spr_u203C_ = j;
      this.spr_u2031_ = new double[i][j];
   }

   public sprjfga spr_u00AE__u2042__uFEFF__u2014_/* $VF was: spr®⁂﻿— */(int[] aint, int[] aint1) {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(aint.length, aint1.length)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      try {
         int j;
         for (int i = 0; i < aint.length; i++) {
            for (int k = j = 0; k < aint1.length; k = j) {
               double[] adouble1 = adouble[i];
               double[] adouble2 = this.spr_u2031_[aint[i]];
               int l = j;
               double d0 = adouble2[aint1[j]];
               j++;
               adouble1[l] = d0;
            }
         }

         return sprjfga;
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new ArrayIndexOutOfBoundsException(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b+*3)*:70~!0,7+;;"));
      }
   }

   public sprjfga(double[] adouble, int i) {
      this.spr_u201D_ = i;
      this.spr_u203C_ = i != 0 ? adouble.length / i : 0;
      if (i * this.spr_u203C_ != adouble.length) {
         throw new IllegalArgumentException(
            sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\bq\u001bzZo\u001fm\u001dw\u0012#\u0017v\twZa\u001f#\u001b#\u0017v\u0016w\u0013s\u0016fZl\u001c#\u0017-")
         );
      }

      this.spr_u2031_ = new double[i][this.spr_u203C_];

      int j;
      int k;
      for (int i1 = j = 0; i1 < i; i1 = ++j) {
         for (int l = k = 0; l < this.spr_u203C_; l = k) {
            double[] adouble1 = this.spr_u2031_[j];
            int j1 = k;
            double d0 = adouble[j + k * i];
            k++;
            adouble1[j1] = d0;
         }
      }
   }

   public double[][] spr_u2339__u224C_/* $VF was: spr⌹≌ */() {
      return this.spr_u2031_;
   }

   public sprjfga spr_u3027__u2046__uFEFF__u2014_/* $VF was: spr〧⁆﻿— */(int[] aint, int i, int j) {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(aint.length, j - i + 1)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      try {
         int l;
         for (int k = 0; k < aint.length; k++) {
            for (int i1 = l = i; i1 <= j; i1 = l) {
               double[] adouble1 = adouble[k];
               int j1 = l - i;
               double d0 = this.spr_u2031_[aint[k]][l];
               l++;
               adouble1[j1] = d0;
            }
         }

         return sprjfga;
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new ArrayIndexOutOfBoundsException(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b+*3)*:70~!0,7+;;"));
      }
   }

   public void spr_u2103__u2020__uFEFF__u2014_/* $VF was: spr℃†﻿— */(int[] aint, int[] aint1, sprjfga sprjfga) {
      try {
         int j;
         for (int i = 0; i < aint.length; i++) {
            for (int k = j = 0; k < aint1.length; k = j) {
               double[] adouble = this.spr_u2031_[aint[i]];
               int l = aint1[j];
               double d0 = sprjfga.spr_u21AE__u2013_/* $VF was: spr↮– */(i, j);
               j++;
               adouble[l] = d0;
            }
         }
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new ArrayIndexOutOfBoundsException(sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u000fa\u0017b\u000eq\u0013{Zj\u0014g\u0013`\u001fp"));
      }
   }

   public sprjfga(double[][] adouble, int i, int j) {
      this.spr_u2031_ = adouble;
      this.spr_u201D_ = i;
      this.spr_u203C_ = j;
   }

   public sprjfga spr_u2327__u2046__uFEFF__u2014_/* $VF was: spr⌧⁆﻿— */(int i, int j, int k, int l) {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(j - i + 1, l - k + 1)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      try {
         int j1;
         for (int i1 = i; i1 <= j; i1++) {
            for (int k1 = j1 = k; k1 <= l; k1 = j1) {
               double[] adouble1 = adouble[i1 - i];
               int l1 = j1 - k;
               double d0 = this.spr_u2031_[i1][j1];
               j1++;
               adouble1[l1] = d0;
            }
         }

         return sprjfga;
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         throw new ArrayIndexOutOfBoundsException(sprnnp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b+*3)*:70~!0,7+;;"));
      }
   }

   public sprjfga spr_u2446__u2046__uFEFF__u2014_/* $VF was: spr⑆⁆﻿— */(sprjfga sprjfga) {
      this.spr_u2591__u2046__uFEFF__u2014_/* $VF was: spr░⁆﻿— */(sprjfga);
      sprjfga sprjfgax;
      double[][] adouble = (sprjfgax = new sprjfga(this.spr_u201D_, this.spr_u203C_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble1 = adouble[i];
            double[] adouble2 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble2[j] + sprjfga.spr_u2031_[i][j];
            j++;
            adouble1[i1] = d0;
         }
      }

      return sprjfgax;
   }

   public static sprjfga spr_u2120__u2020__uFEFF__u2014_/* $VF was: spr℠†﻿— */(int i, int j) {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(i, j)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int k;
      int l;
      for (int j1 = k = 0; j1 < i; j1 = ++k) {
         for (int i1 = l = 0; i1 < j; i1 = l) {
            double[] adouble1 = adouble[k];
            int k1 = l;
            double d0 = sprrgga.spr_u222D__u2539_/* $VF was: spr∭┹ */();
            l++;
            adouble1[k1] = d0;
         }
      }

      return sprjfga;
   }

   public sprjfga spr_u2508__u2046__uFEFF__u2014_/* $VF was: spr┈⁆﻿— */(sprjfga sprjfga) {
      this.spr_u2591__u2046__uFEFF__u2014_/* $VF was: spr░⁆﻿— */(sprjfga);
      sprjfga sprjfgax;
      double[][] adouble = (sprjfgax = new sprjfga(this.spr_u201D_, this.spr_u203C_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble1 = adouble[i];
            double[] adouble2 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble2[j] * sprjfga.spr_u2031_[i][j];
            j++;
            adouble1[i1] = d0;
         }
      }

      return sprjfgax;
   }

   public double spr_u2157__u2021_/* $VF was: spr⅗‡ */() {
      double d0 = 0.0;

      int i;
      for (int j = i = 0; j < Math.min(this.spr_u201D_, this.spr_u203C_); j = i) {
         d0 += this.spr_u2031_[i][i++];
      }

      return d0;
   }

   public void spr_u25A9__u2020__uFEFF__u2014_/* $VF was: spr▩†﻿— */(int i, int j, double d0) {
      this.spr_u2031_[i][j] = d0;
   }

   public sprizfa spr_u2516__u2046__uFEFF__u2014_/* $VF was: spr┖⁆﻿— */() {
      return new sprizfa(this);
   }

   public double spr_u2556__u2020__uFEFF__u2014_/* $VF was: spr╖†﻿— */() {
      double d0 = 0.0;

      int i;
      for (int l = i = 0; l < this.spr_u201D_; l = i) {
         double d1 = 0.0;

         int j;
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double d2 = this.spr_u2031_[i][j];
            j++;
            d1 += Math.abs(d2);
         }

         i++;
         d0 = Math.max(d0, d1);
      }

      return d0;
   }

   public sprjfga spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(this.spr_u201D_, this.spr_u203C_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            double[] adouble1 = adouble[i];
            double[] adouble2 = this.spr_u2031_[i];
            int i1 = j;
            double d0 = adouble2[j];
            j++;
            adouble1[i1] = d0;
         }
      }

      return sprjfga;
   }

   public sprjfga(int i, int j, double d0) {
      this.spr_u201D_ = i;
      this.spr_u203C_ = j;
      this.spr_u2031_ = new double[i][j];

      int k;
      int l;
      for (int j1 = k = 0; j1 < i; j1 = ++k) {
         for (int i1 = l = 0; i1 < j; i1 = l) {
            this.spr_u2031_[k][l++] = d0;
         }
      }
   }

   private void spr_u2591__u2046__uFEFF__u2014_(sprjfga arg0) {
      if (arg0.spr_u201D_ != this.spr_u201D_ || arg0.spr_u203C_ != this.spr_u203C_) {
         throw new IllegalArgumentException(sprgtb.spr_u2156__u201C_("i\u0017N\u001bw\bj\u0002#\u001ej\u0017f\u0014p\u0013l\u0014pZn\u000fp\u000e#\u001bd\bf\u001f-"));
      }
   }
}
