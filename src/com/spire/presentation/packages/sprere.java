package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

public abstract class sprere extends sprvva {
   public Vector spr_u201D_ = new Vector();
   private boolean spr_u2031_ = false;

   @Override
   public String toString() {
      return this.spr_u201D_.toString();
   }

   @Override
   public abstract void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException;

   public sprere(spra spra) {
      this.spr_u201D_.addElement(spra);
   }

   public sprbl spr_u2515__u222B_/* $VF was: spr┕∫ */() {
      sprere sprere = this;
      return new sprpte(this, sprere);
   }

   public static sprere spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      if (i) {
         if (!spryte.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
            throw new IllegalArgumentException(sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("cBfEoT,IaP`IoIx\u0000!\u0000iX|LeCeT,EtPiCxEh\u000e"));
         } else {
            return (sprere)spryte.spr_u2514__u2022_/* $VF was: spr└• */();
         }
      } else if (spryte.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
         return spryte instanceof sprdpe ? new sprgve(spryte.spr_u2514__u2022_/* $VF was: spr└• */()) : new sprnqe(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
      } else if (spryte.spr_u2514__u2022_/* $VF was: spr└• */() instanceof sprere) {
         return (sprere)spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      } else if (spryte.spr_u2514__u2022_/* $VF was: spr└• */() instanceof sprbne) {
         sprbne sprbne = (sprbne)spryte.spr_u2514__u2022_/* $VF was: spr└• */();
         return spryte instanceof sprdpe ? new sprgve(sprbne.spr_u2584__u222B_/* $VF was: spr▄∫ */()) : new sprnqe(sprbne.spr_u2584__u222B_/* $VF was: spr▄∫ */());
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprmcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g~y~}g|0}rxuqd2y|0uufY|cfq|sw*2")).append(spryte.getClass().getName()).toString()
         );
      }
   }

   public void spr_u2500__u222B_/* $VF was: spr─∫ */() {
      if (!this.spr_u2031_) {
         this.spr_u2031_ = true;
         if (this.spr_u201D_.size() > 1) {
            boolean flag = true;
            int i = this.spr_u201D_.size() - 1;
            boolean flag1 = flag;

            while (flag1) {
               int j = 0;
               int k = 0;
               byte[] abyte = this.spr_u252F__u222B_/* $VF was: spr┯∫ */((spra)this.spr_u201D_.elementAt(0));
               flag = false;

               for (int l = j; l != i; l = ++j) {
                  byte[] abyte1 = this.spr_u252F__u222B_/* $VF was: spr┯∫ */((spra)this.spr_u201D_.elementAt(j + 1));
                  if (this.spr_u2539__u222B_/* $VF was: spr┹∫ */(abyte, abyte1)) {
                     abyte = abyte1;
                  } else {
                     Object object = this.spr_u201D_.elementAt(j);
                     this.spr_u201D_.setElementAt(this.spr_u201D_.elementAt(j + 1), j);
                     this.spr_u201D_.setElementAt(object, j + 1);
                     flag = true;
                     k = j;
                  }
               }

               i = k;
               flag1 = flag;
            }
         }
      }
   }

   public sprere(spra[] aspra, boolean i) {
      super();
      int k = 0;
      this.spr_u201D_ = new Vector();
      this.spr_u2031_ = false;

      for (int j = 0; k != aspra.length; k = j) {
         this.spr_u201D_.addElement(aspra[j++]);
      }

      if (i) {
         this.spr_u2500__u222B_/* $VF was: spr─∫ */();
      }
   }

   public spra[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      spra[] aspra1 = new spra[this.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      spra[] aspra = aspra1;

      int i;
      for (int j = i = 0; j != this.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         spra spra = this.spr_u2026__u222B_/* $VF was: spr…∫ */(i);
         i++;
         aspra[k] = spra;
      }

      return aspra;
   }

   public sprere() {
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_.size();
   }

   @Override
   public sprvva spr_u06E9__u201D_/* $VF was: spr۩” */() {
      sprnqe sprnqe = new sprnqe();
      sprnqe.spr_u201D_ = this.spr_u201D_;
      return sprnqe;
   }

   public spra spr_u2026__u222B_/* $VF was: spr…∫ */(int i) {
      return (spra)this.spr_u201D_.elementAt(i);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return true;
   }

   @Override
   public sprvva spr_u253C__u201D_/* $VF was: spr┼” */() {
      if (this.spr_u2031_) {
         sprcwe sprcwe = new sprcwe();
         sprcwe.spr_u201D_ = this.spr_u201D_;
         return sprcwe;
      }

      Vector vector = new Vector();

      int i;
      for (int j = i = 0; j != this.spr_u201D_.size(); j = i) {
         vector.addElement(this.spr_u201D_.elementAt(i++));
      }

      sprcwe sprcwex = new sprcwe();
      sprcwex.spr_u201D_ = vector;
      sprcwex.spr_u2500__u222B_/* $VF was: spr─∫ */();
      return sprcwex;
   }

   public sprere(sprlre sprlre, boolean i) {
      super();
      int k = 0;
      this.spr_u201D_ = new Vector();
      this.spr_u2031_ = false;

      for (int j = 0; k != sprlre.spr_u2339_/* $VF was: spr⌹ */(); k = j) {
         this.spr_u201D_.addElement(sprlre.spr_u2534_/* $VF was: spr┴ */(j++));
      }

      if (i) {
         this.spr_u2500__u222B_/* $VF was: spr─∫ */();
      }
   }

   public Enumeration spr_u2532__u222B_/* $VF was: spr┲∫ */() {
      return this.spr_u201D_.elements();
   }

   @Override
   public int hashCode() {
      Enumeration enumeration = this.spr_u2532__u222B_/* $VF was: spr┲∫ */();
      int i = this.spr_u2339_/* $VF was: spr⌹ */();

      for (Enumeration enumeration1 = enumeration; enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         spra spra = this.spr_u215E__u21AE_/* $VF was: spr⅞↮ */(enumeration);
         int j;
         i = (j = i * 17) ^ spra.hashCode();
      }

      return i;
   }

   public static sprere spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprere) {
         return (sprere)object;
      }

      if (object instanceof sprbl) {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(((sprbl)object).spr_u201C_/* $VF was: spr“ */());
      }

      if (object instanceof byte[]) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprmcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("tq{|wt2d}0q\u007f|cfbgsf0auf0tb}}2rkdwKO*2"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         sprvva sprvva;
         if (object instanceof spra && (sprvva = ((spra)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprere) {
            return (sprere)sprvva;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("UbKbO{N,OnJiCx\u0000eN,GiTEN\u007fTmNoE6\u0000"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      }
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprere)) {
         return false;
      }

      sprere sprere = (sprere)sprvva;
      if (this.spr_u2339_/* $VF was: spr⌹ */() != sprere.spr_u2339_/* $VF was: spr⌹ */()) {
         return false;
      }

      Enumeration enumeration = this.spr_u2532__u222B_/* $VF was: spr┲∫ */();
      Enumeration enumeration1 = sprere.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      label31:
      while (true) {
         for (Enumeration enumeration2 = enumeration; enumeration2.hasMoreElements(); enumeration2 = enumeration) {
            spra sprax = this.spr_u215E__u21AE_/* $VF was: spr⅞↮ */(enumeration);
            spra sprax__local244_18 = this.spr_u215E__u21AE_/* $VF was: spr⅞↮ */(enumeration1);
            sprvva sprvvax = sprax__local244_18.spr_u201C_/* $VF was: spr“ */();
            sprvva sprvvaxx = sprax__local244_18.spr_u201C_/* $VF was: spr“ */();
            if (sprvvax == sprvvaxx) {
               continue label31;
            }

            if (!sprvvax.equals(sprvvaxx)) {
               return false;
            }
         }

         return true;
      }
   }

   private spra spr_u215E__u21AE_(Enumeration arg0) {
      spra var2;
      return (spra)((var2 = (spra)arg0.nextElement()) == null ? sprume.spr_u201D_ : var2);
   }

   private byte[] spr_u252F__u222B_(spra arg0) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      sprope var3 = new sprope(var2);

      try {
         var3.spr_u2158__u21C6_(arg0);
      } catch (IOException var5) {
         throw new IllegalArgumentException(sprfio.spr_u2156__u201C_("CmNbOx\u0000iNoOhE,OnJiCx\u0000mDhEh\u0000xO,sIt"));
      }

      return var2.toByteArray();
   }

   private boolean spr_u2539__u222B_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = arg1.length;
      int recoveredValue2 = java.lang.Math.min((int)(recoveredValue0), (int)(recoveredValue1));
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 == recoveredValue3) {
            int recoveredValue8 = arg0.length;
            if (recoveredValue3 != recoveredValue8) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            byte recoveredValue9 = arg0[recoveredValue5];
            byte recoveredValue10 = arg1[recoveredValue5];
            if (recoveredValue9 == recoveredValue10) {
               int recoveredValue11 = recoveredValue5 + (1);
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue5 = recoveredValue12;
               recoveredValue6 = recoveredValue13;
               continue looprecoveredValue7;
            } else {
               byte recoveredValue14 = arg0[recoveredValue5];
               int recoveredValue15 = (recoveredValue14 & 255);
               byte recoveredValue16 = arg1[recoveredValue5];
               int recoveredValue17 = (recoveredValue16 & 255);
               if (recoveredValue15 >= recoveredValue17) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }
}
