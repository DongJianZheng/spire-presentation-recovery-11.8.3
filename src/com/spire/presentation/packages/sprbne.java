package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

public abstract class sprbne extends sprvva {
   public Vector spr_u2031_ = new Vector();

   public sprbne(spra[] aspra) {
      super();
      int j = 0;
      this.spr_u2031_ = new Vector();

      for (int i = 0; j != aspra.length; j = i) {
         this.spr_u2031_.addElement(aspra[i++]);
      }
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprbne)) {
         return false;
      }

      sprbne sprbne = (sprbne)sprvva;
      if (this.spr_u2339_/* $VF was: spr⌹ */() != sprbne.spr_u2339_/* $VF was: spr⌹ */()) {
         return false;
      }

      Enumeration enumeration = this.spr_u2532__u222B_/* $VF was: spr┲∫ */();
      Enumeration enumeration1 = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      label31:
      while (true) {
         for (Enumeration enumeration2 = enumeration; enumeration2.hasMoreElements(); enumeration2 = enumeration) {
            spra sprax = this.spr_u215E__u21AE_/* $VF was: spr⅞↮ */(enumeration);
            spra sprax__local38_18 = this.spr_u215E__u21AE_/* $VF was: spr⅞↮ */(enumeration1);
            sprvva sprvvax = sprax__local38_18.spr_u201C_/* $VF was: spr“ */();
            sprvva sprvvaxx = sprax__local38_18.spr_u201C_/* $VF was: spr“ */();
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

   public sprbne(sprlre sprlre) {
      super();
      int j = 0;
      this.spr_u2031_ = new Vector();

      for (int i = 0; j != sprlre.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         this.spr_u2031_.addElement(sprlre.spr_u2534_/* $VF was: spr┴ */(i++));
      }
   }

   @Override
   public abstract void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException;

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return true;
   }

   public static sprbne spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprbne) {
         return (sprbne)object;
      }

      if (object instanceof sprao) {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(((sprao)object).spr_u201C_/* $VF was: spr“ */());
      }

      if (object instanceof byte[]) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0007\n\b\u0007\u0004\u000fA\u001f\u000eK\u0002\u0004\u000f\u0018\u0015\u0019\u0014\b\u0015K\u0012\u000e\u0010\u001e\u0004\u0005\u0002\u000eA\r\u0013\u0004\fK\u0003\u0012\u0015\u000e:6[K"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         sprvva sprvva;
         if (object instanceof spra && (sprvva = ((spra)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprbne) {
            return (sprbne)sprvva;
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0, sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014u\nu\u000el\u000f;\u000ey\u000b~\u0002oAr\u000f;\u0006~\u0015R\u000fh\u0015z\u000fx\u0004!A")
                  )
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      }
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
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

   public spra spr_u2026__u222B_/* $VF was: spr…∫ */(int i) {
      return (spra)this.spr_u2031_.elementAt(i);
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

   @Override
   public com.spire.presentation.packages.sprvva spr_u06E9__u201D_() {
      com.spire.presentation.packages.sprhle recoveredValue1 = new com.spire.presentation.packages.sprhle();
      java.util.Vector recoveredValue2 = ((com.spire.presentation.packages.sprbne)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprbne)(recoveredValue1)).spr_u2031_ = recoveredValue2;
      return (com.spire.presentation.packages.sprvva)(recoveredValue1);
   }

   public Enumeration spr_u2532__u222B_/* $VF was: spr┲∫ */() {
      return this.spr_u2031_.elements();
   }

   @Override
   public String toString() {
      return this.spr_u2031_.toString();
   }

   public static sprbne spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      if (i) {
         if (!spryte.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
            throw new IllegalArgumentException(
               sprsra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u000e\t\u000b\u000e\u0002\u001fA\u0002\f\u001b\r\u0002\u0002\u0002\u0015KLK\u0004\u0013\u0011\u0007\b\b\b\u001fA\u000e\u0019\u001b\u0004\b\u0015\u000e\u0005E"
               )
            );
         } else {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */().spr_u201C_/* $VF was: spr“ */());
         }
      } else if (spryte.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
         return spryte instanceof sprdpe ? new sprjve(spryte.spr_u2514__u2022_/* $VF was: spr└• */()) : new sprhle(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
      } else if (spryte.spr_u2514__u2022_/* $VF was: spr└• */() instanceof sprbne) {
         return (sprbne)spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014u\nu\u000el\u000f;\u000ey\u000b~\u0002oAr\u000f;\u0006~\u0015R\u000fh\u0015z\u000fx\u0004!A"))
               .append(spryte.getClass().getName())
               .toString()
         );
      }
   }

   public sprbne() {
   }

   public sprbne(spra spra) {
      this.spr_u2031_.addElement(spra);
   }

   @Override
   public com.spire.presentation.packages.sprvva spr_u253C__u201D_() {
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse();
      java.util.Vector recoveredValue2 = ((com.spire.presentation.packages.sprbne)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprbne)(recoveredValue1)).spr_u2031_ = recoveredValue2;
      return (com.spire.presentation.packages.sprvva)(recoveredValue1);
   }

   public sprao spr_u2515__u222B_/* $VF was: spr┕∫ */() {
      sprbne sprbne = this;
      return new sprpne(this, sprbne);
   }

   private spra spr_u215E__u21AE_(Enumeration arg0) {
      return (spra)arg0.nextElement();
   }
}
